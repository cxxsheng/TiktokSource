package com.bytedance.services.apm.api;

import com.bytedance.news.common.service.manager.IService;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IHttpService extends IService {
    IMultipartUploader buildMultipartUpload(String str, String str2, boolean z);

    IMultipartUploader buildMultipartUpload(String str, String str2, boolean z, Map<String, String> map);

    HttpResponse doGet(String str, Map<String, String> map);

    HttpResponse doPost(String str, byte[] bArr, Map<String, String> map);

    HttpResponse uploadFiles(String str, List<File> list, Map<String, String> map);
}
