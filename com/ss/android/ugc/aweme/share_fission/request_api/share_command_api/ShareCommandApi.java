package com.ss.android.ugc.aweme.share_fission.request_api.share_command_api;

import X.C412140Fz7;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface ShareCommandApi {
    public static final C412140Fz7 LIZ = C412140Fz7.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/platform/share/command/gen/")
    Observable<Object> getCommand(@Field("schema_type") Integer num, @Field("object_id") String str, @Field("share_scene") String str2, @Field("extra_params") String str3, @Field("activity_info") String str4);
}
