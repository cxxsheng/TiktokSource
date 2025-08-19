package com.bytedance.android.openlive.realtime;

import X.C0LYD;
import com.bytedance.android.live.base.IService;
import com.bytedance.retrofit2.intercept.Interceptor;

/* loaded from: classes27.dex */
public interface IUserRealtimeSignalFeature extends IService {
    C0LYD getCenter();

    Interceptor getDislikeInterceptor();

    Interceptor getFeedApiInterceptor();
}
