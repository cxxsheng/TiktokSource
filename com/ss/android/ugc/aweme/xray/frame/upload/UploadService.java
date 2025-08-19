package com.ss.android.ugc.aweme.xray.frame.upload;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import java.util.LinkedHashMap;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes24.dex */
public interface UploadService {
    @FormUrlEncoded
    @POST("/aweme/v1/upload/authkey/")
    ListenableFuture<UploadAuthKeyConfig> getUploadAuthKeyConfig(@FieldMap LinkedHashMap<String, String> linkedHashMap);
}
