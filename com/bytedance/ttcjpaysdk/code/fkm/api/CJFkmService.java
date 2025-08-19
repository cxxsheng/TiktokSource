package com.bytedance.ttcjpaysdk.code.fkm.api;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor;
import com.bytedance.ttcjpaysdk.code.fkm.api.experiment.ICJFkmExperimentApi;

/* loaded from: classes35.dex */
public interface CJFkmService extends ICJService {
    ICJFkmExperimentApi getFkmExperimentApi();

    RouteInterceptor getRouteInterceptor();

    void onReceiveByteSyncEvent(String str, long j, long j2, long j3, String str2);

    void preload();

    void preloadConfigFromAB();

    void startFkmHomeActivity(Context context);
}
