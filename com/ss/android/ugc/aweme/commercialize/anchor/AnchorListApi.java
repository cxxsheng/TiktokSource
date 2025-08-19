package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C20846616b7;
import X.C2123408Dl;
import X.C421701dk;
import bolts.Task;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface AnchorListApi {
    @GET("/aweme/v1/anchor/publish/alllist/")
    Observable<C20846616b7> getAllAnchorList(@Header("x-tt-request-tag") String str, @Query("request_type") String str2, @Query("zip_uri") String str3, @Query("item_type") Integer num, @Query("biz_data") String str4, @Query("open_platform_key") String str5, @Query("upload_origin") String str6, @Query("raw_biz_data") String str7);

    @GET("/aweme/v1/anchor/list/")
    Task<C421701dk> getAnchorList(@Header("x-tt-request-tag") String str, @Query("biz_data") String str2);

    @GET("/aweme/v1/anchor/publish/list/")
    Observable<C20846616b7> getRealTimeAnchorList(@Header("x-tt-request-tag") String str, @Query("request_type") String str2, @Query("zip_uri") String str3, @Query("open_platform_key") String str4, @Query("upload_origin") String str5);

    @GET("/aweme/v1/anchor/recommend_anchor/")
    Observable<C2123408Dl> getRecommendAnchors(@Query("zip_uri") String str, @Query("enable_location_auth") String str2, @Query("text") String str3, @Query(MiPushMessage.KEY_TITLE) String str4);
}
