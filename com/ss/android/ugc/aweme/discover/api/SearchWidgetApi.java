package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes40.dex */
public interface SearchWidgetApi {
    @GET("/search/suggest/widget_close/")
    Task<Object> searchWidgetCancel(@Query("widget_scene") String str, @Query("close_type") String str2);

    @GET("/search/suggest/widget/")
    Task<Object> searchWidgetFrequency(@Query("widget_scene") String str);

    @GET("/aweme/v1/search/popup/report")
    Task<Object> searchWidgetPopReport(@Query("biz_key") String str, @Query("expire_at") String str2, @Query("pop_name") String str3, @Query("search_type") String str4);
}
