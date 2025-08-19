package com.ss.android.ugc.aweme.router;

import X.C1027220cjF;
import X.InterfaceC1271570j5M;
import X.InterfaceC1271760j5f;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class CommerceInterceptor implements IInterceptor {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1351));

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "CommerceInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        InterfaceC1271570j5M commerceRoutes = C1027220cjF.LIZIZ().getCommerceRoutes();
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return commerceRoutes.LIZIZ(host);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String url = null;
        if (context instanceof Activity) {
            InterfaceC1271760j5f interfaceC1271760j5f = (InterfaceC1271760j5f) this.a.getValue();
            Activity activity = (Activity) context;
            if (routeIntent != null) {
                url = routeIntent.getUrl();
            }
            interfaceC1271760j5f.LIZIZ(activity, url);
            return true;
        }
        InterfaceC1271760j5f interfaceC1271760j5f2 = (InterfaceC1271760j5f) this.a.getValue();
        if (routeIntent != null) {
            url = routeIntent.getUrl();
        }
        interfaceC1271760j5f2.open(url);
        return true;
    }
}
