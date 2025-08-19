package com.ss.android.ugc.aweme.link;

import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface RetrofitApi {
    @FormUrlEncoded
    @POST("/aweme/v2/qrcode_report/")
    ListenableFuture<JSONObject> reportShort2LongResult(@Field("schema") String str, @Field("schema_type") String str2);
}
