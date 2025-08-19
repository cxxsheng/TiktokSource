package com.ss.android.ugc.aweme.search.api.network;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes40.dex */
public interface SearchWidgetApi {
    @GET("/search/suggest/widget_close/")
    Task<Object> searchWidgetCancel(@Query("widget_scene") String str, @Query("close_type") String str2);

    @GET("/search/suggest/widget/")
    Task<Object> searchWidgetFrequency(@Query("widget_scene") String str);
}
