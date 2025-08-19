package com.bytedance.router.interceptor;

import android.content.Context;
import com.bytedance.router.RouteIntent;

/* loaded from: classes44.dex */
public interface IInterceptor extends IPriority {
    String getName();

    @Override // com.bytedance.router.interceptor.IPriority
    int getPriority();

    boolean matchInterceptRules(RouteIntent routeIntent);

    boolean onInterceptRoute(Context context, RouteIntent routeIntent);

    /* renamed from: com.bytedance.router.interceptor.IInterceptor$-CC, reason: invalid class name */
    /* loaded from: classes54.dex */
    public final /* synthetic */ class CC {
        public static int $default$getPriority(IInterceptor iInterceptor) {
            return 0;
        }
    }
}
