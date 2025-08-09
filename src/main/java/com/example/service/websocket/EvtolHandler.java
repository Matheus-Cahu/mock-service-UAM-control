package com.example.service.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.service.model.EvtolData;
import com.example.service.util.MockGenerator;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Timer;
import java.util.TimerTask;

public class EvtolHandler extends TextWebSocketHandler {
  private final ObjectMapper mapper = new ObjectMapper();

  @Override
  public void afterConnectionEstablished(WebSocketSession session) throws
    Exception{
      Timer timer = new Timer();
      timer.scheduleAtFixedRate(new TimerTask(){
        @Override
        public void run(){
          try{
            EvtolData mock = MockGenerator.gerarMock();
            String json = mapper.writeValueAsString(mock);
            session.sendMessage(new TextMessage(json));
          } catch (Exception e){
            timer.cancel();
          }
        }
      }, 0, 2000);
    }
}
