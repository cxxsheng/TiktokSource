package com.ss.android.ugc.aweme.live.widget;

import X.C422510Gak;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface LiveAppWidgetInfoApi {
    @GET("/webcast/feed/")
    Observable<C422510Gak> getData(@Query("content_type") String str, @Query("enter_source") String str2);
}
