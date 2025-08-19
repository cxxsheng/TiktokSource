package com.bytedance.android.ug.expore.widget;

import X.C1117590f50;
import X.C1117640f55;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface TaskPageWidgetRefreshApi {
    @GET
    Observable<C1117640f55<C1117590f50>> getTaskPageWidgetRefreshResponse(@Url String str, @Query("bubble_type") int i, @Query("widget_size") String str2, @Query("widget_install_time") String str3, @Query("widget_type") String str4, @Query("is_first_install") boolean z, @Query("refresh_type") String str5, @Query("coin_status") String str6, @Query("coin_type") String str7, @Query("coin_style") String str8, @Query("last_refresh_time") String str9);
}
