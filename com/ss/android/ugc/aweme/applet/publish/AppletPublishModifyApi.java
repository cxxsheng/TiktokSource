package com.ss.android.ugc.aweme.applet.publish;

import com.bytedance.retrofit2.http.FieldMap;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface AppletPublishModifyApi {
    @GET("/aweme/v1/douyin/xigua/edit/auth/")
    Observable<AppletEditInfoResponse> getEditInfor(@Query("item_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/douyin/xigua/edit/")
    Observable<XiguaEditResponse> postEditInfor(@FieldMap LinkedHashMap<String, String> linkedHashMap);
}
