package com.example.demo.data_stream.service;

import com.example.demo.data_stream.model.dto.UserLogDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
@Slf4j
public class UserLogService {

    public void generateLog(UserLogDto userLogDto){
        log.info("user {} got number {} from {}", userLogDto.getUsername(), userLogDto.getNumber(), userLogDto.getActivity());
    }
}
