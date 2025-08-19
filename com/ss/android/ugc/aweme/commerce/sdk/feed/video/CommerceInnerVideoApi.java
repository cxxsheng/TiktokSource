package com.ss.android.ugc.aweme.commerce.sdk.feed.video;

import X.C01SF;
import X.C1030620coj;
import X.C1030630cok;
import X.C1046990dF8;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface CommerceInnerVideoApi {
    public static final C1046990dF8 LIZ = C1046990dF8.LIZ;

    @GET("/aweme/v2/commerce/inner/video/feed")
    Observable<C1030620coj> getFeedVideo(@Query("page_name") String str, @Query("enter_from") String str2, @Query("ecom_scene_id") String str3, @Query("rec_filters") String str4, @Query("rec_related") String str5, @Query("rec_page_num") int i, @Query("page_count") int i2, @Query("page_cursor") int i3);

    @GET("/aweme/v2/commerce/inner/video/pack")
    Observable<C1030630cok> getMainVideo(@Query("page_name") String str, @Query("enter_from") String str2, @Query("ecom_scene_id") String str3, @Query("ids") String str4);

    @POST("/aweme/v2/commerce/common/impression")
    Observable<String> impression(@Query("page_name") String str, @Query("enter_from") String str2, @Body C01SF c01sf);
}
