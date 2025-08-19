package com.ss.android.ugc.aweme.wavepublish.xigua;

import com.ss.android.ugc.aweme.shortvideo.XiguaAwemeResponse;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes11.dex */
public interface XiguaPublishApi {
    @FormUrlEncoded
    @POST("/aweme/v1/douyin/xigua/post/")
    Observable<XiguaAwemeResponse> createXiguaAweme(@FieldMap LinkedHashMap<String, String> linkedHashMap);

    @GET("/aweme/v1/douyin/xigua/struct/")
    Observable<XiguaAwemeResponse> syncXiguaToDouyinApi(@Query("xigua_item_id") String str);
}
