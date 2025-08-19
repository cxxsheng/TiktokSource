package com.ss.android.ugc.aweme.material;

import X.C01MZ;
import X.C01XZ;
import X.C1325030kTa;
import X.C1325050kTc;
import X.C1325060kTd;
import X.C1325070kTe;
import X.C1994107km;
import X.C20984083v;
import X.C366801Nv;
import com.bytedance.retrofit2.http.HeaderMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model.VideoCutDetailAwemeList;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes22.dex */
public interface VideoCutDetailApi {
    public static final C1325050kTc LIZ = C1325050kTc.LIZ;

    @GET
    Observable<String> doGet(@Url String str, @QueryMap(encoded = true) Map<String, String> map, @HeaderMap Map<String, String> map2);

    @POST("/luckycat/cn/jianying/task/v1/get_templates")
    ListenableFuture<C01XZ> getLVTaskTemplates(@Body C1325060kTd c1325060kTd);

    @GET("/aweme/v1/ulike/merged/template/detail/")
    ListenableFuture<C20984083v> getMergedMvDetail(@Query("templates") String str, @Query("cut_same_sdk_version") String str2, @Query("city_code") String str3, @Query("template_source") int i, @Query("effect_sdk_version") String str4, @Query("simply_result") boolean z);

    @GET("/aweme/v1/ulike/merged/template/detail/")
    Observable<C20984083v> getMergedMvDetailObservable(@Query("templates") String str, @Query("cut_same_sdk_version") String str2, @Query("city_code") String str3, @Query("template_source") int i, @Query("effect_sdk_version") String str4, @Query("simply_result") boolean z);

    @GET("/aweme/v1/mv/aweme/")
    ListenableFuture<VideoCutDetailAwemeList> getMockVideoCutTemplateAwemeList(@Query("mv_id") String str, @Query("cursor") long j);

    @POST("https://t.zijieimg.com/getQueryToken")
    Observable<C366801Nv> getQueryToken(@Body C1325070kTe c1325070kTe);

    @GET("https://safe.usergrowth.com.cn/safe")
    ListenableFuture<C1325030kTa> getVideoCutComplianceInfo(@Query("ChannelName") String str);

    @GET("https://safe.usergrowth.com.cn/safe")
    Observable<C1325030kTa> getVideoCutComplianceInfoObservable(@Query("ChannelName") String str);

    @GET("/aweme/v1/ulike/merged/template/aweme/")
    ListenableFuture<VideoCutDetailAwemeList> getVideoCutTemplateAwemeList(@Query("template_id") long j, @Query("cut_same_sdk_version") String str, @Query("cursor") long j2, @Query("city_code") String str2);

    @POST("https://zlink.toutiao.com/api/cb_e")
    Observable<C01MZ> getZlinkClipboardText(@Body C1994107km c1994107km);
}
