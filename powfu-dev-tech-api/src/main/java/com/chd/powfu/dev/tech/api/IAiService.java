package com.chd.powfu.dev.tech.api;

import org.springframework.ai.chat.ChatResponse;
import reactor.core.publisher.Flux;

/**
 * @className: IAiService
 * @author: powfu
 * @date: 6/4/2026 下午5:09
 * @Version: 1.0
 * @description:
 */
public interface IAiService {

    ChatResponse generate(String model, String message);

    Flux<ChatResponse> generateStream(String model, String message);

}
