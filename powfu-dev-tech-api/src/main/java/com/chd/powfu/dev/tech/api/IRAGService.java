package com.chd.powfu.dev.tech.api;

import org.springframework.web.multipart.MultipartFile;
import com.chd.powfu.dev.tech.api.response.Response;

import java.util.List;

/**
 * @className: IRAGService
 * @author: powfu
 * @date: 8/4/2026 下午5:27
 * @Version: 1.0
 * @description:
 */
public interface IRAGService {

    Response<List<String>> queryRagTagList();

    Response<String> uploadFile(String ragTag, List<MultipartFile> files);

}
