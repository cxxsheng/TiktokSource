package com.bytedance.ug.sdk.route;

import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.service.UgServiceMgr;

/* loaded from: classes19.dex */
public final class LuckyOpenInterceptor implements LuckyRouteInterceptor {
    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 1;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public final /* synthetic */ boolean isMustBeAwakened() {
        return LuckyRouteInterceptor.CC.$default$isMustBeAwakened(this);
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
        LuckyRouteDepend luckyRouteDepend = (LuckyRouteDepend) UgServiceMgr.get(LuckyRouteDepend.class);
        if (luckyRouteDepend != null && luckyRouteDepend.open(luckyRouteRequest)) {
            return true;
        }
        return false;
    }
}
