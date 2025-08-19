package com.ss.android.ugc.aweme.bizmodule.common.tabnotice;

import X.C411650FyK;
import X.C978420bSX;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2InnerPushResponse;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.intercept.Interceptor;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class TabNoticeApi {
    public static final List<Interceptor> LIZ;

    public interface ITabNoticeRetrofitApi {
        @GET("/aweme/v1/mall/tab_notice/")
        Observable<NearbyC2InnerPushResponse> requestInnerPush(@Query("page_type") Integer num, @Query("city_code") String str, @Query("location_permission") int i, @Query("api_params") String str2, @Query("enter_from") String str3, @Query("tab_city") String str4, @Query("after_homepage_refresh") int i2);

        @GET("/aweme/v1/mall/tab_notice/")
        Call<TabNoticeResponse> requestTabNotice(@Query("event_type") int i, @Query("scene_type") int i2, @Query("common_trans_info") String str);

        @POST("/aweme/v1/mall/tab_notice/")
        Call<TabNoticeResponse> requestTabNoticeForClick(@Query("event_type") int i, @Query("scene_type") int i2, @Query("location_permission") int i3, @Query("common_trans_info") String str, @Body Map<String, Object> map);
    }

    static {
        new C978420bSX();
        LIZ = new ArrayList(C411650FyK.LIZ());
    }
}
