package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.retrofit2.http.FieldMap;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes24.dex */
public interface AuthKeyApi {
    @FormUrlEncoded
    @POST("/aweme/v1/upload/authkey/")
    Observable<UploadAuthKeyConfig> getUploadAuthKeyConfig(@FieldMap LinkedHashMap<String, String> linkedHashMap);
}
