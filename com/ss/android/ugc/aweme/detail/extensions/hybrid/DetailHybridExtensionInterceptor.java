package com.ss.android.ugc.aweme.detail.extensions.hybrid;

import X.C21686419nH;
import android.content.Context;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.Deprecated;

@Deprecated(message = "禁止使用，请使用新架构@wangxiaonan.master")
/* loaded from: classes41.dex */
public final class DetailHybridExtensionInterceptor implements IInterceptor {
    public final /* synthetic */ C21686419nH $$delegate_0 = C21686419nH.a;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        return this.$$delegate_0.matchInterceptRules(routeIntent);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        this.$$delegate_0.onInterceptRoute(context, routeIntent);
        return false;
    }
}
