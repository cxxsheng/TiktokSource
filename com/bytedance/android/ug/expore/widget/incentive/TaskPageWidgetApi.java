package com.bytedance.android.ug.expore.widget.incentive;

import X.C1117640f55;
import X.C1117730f5E;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface TaskPageWidgetApi {
    @GET("/aweme/ug/incentive/luckyapi/v1/awemeug/weather_widget/refresh")
    Observable<C1117640f55<C1117730f5E>> getTaskPageWeatherWidgetResp(@Query("is_basic") boolean z, @Query("has_loc_permission") boolean z2, @Query("widget_install_time") String str, @Query("is_teen") boolean z3, @Query("walk_authorized") boolean z4, @Query("is_background") boolean z5, @Query("city") String str2, @Query("distinct") String str3);
}
