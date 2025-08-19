package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import X.C411650FyK;
import X.C976760bPr;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.List;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class CommonResourceApi {
    public static final C976760bPr LIZ = new C976760bPr();
    public static final List<Interceptor> LIZIZ = new ArrayList(C411650FyK.LIZ());

    public interface ICommonResourceRetrofitApi {
        @GET("/aweme/v1/life/mall/resource/")
        Call<CommonResourceResponse> requestCommonResource(@Query("city_code") String str, @Query("location_permission") boolean z, @Query("source") int i, @Query("roam_city_name") String str2, @Query("roam_city_code") String str3, @Query("roam_to_level") int i2, @Query("is_cold_start") boolean z2, @Query("is_pad") boolean z3, @Query("first_pull_scene") int i3, @Query("nearby_request_mode") int i4, @Query("nearby_app_session") String str4, @Query("page_type") int i5, @Query("diamond_trans_info") String str5, @Query("guide_param") String str6, @Query("nearby_diamond_message") String str7, @Query("resource_trans_info") String str8, @Query("custom_trans_param") String str9, @Query("request_resource_type") String str10, @Query("common_trans_info") String str11, @Query("float_info") String str12, @Query("lynx_request_param") String str13, @Query("restart_store_param") String str14);
    }
}
