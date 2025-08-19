package com.ss.android.ugc.aweme.app.interceptor;

import android.content.Context;
import android.net.Uri;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ToastInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "ToastInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        if (routeIntent != null) {
            host = routeIntent.getHost();
        } else {
            host = null;
        }
        if (Intrinsics.areEqual(host, "common_ability") && Intrinsics.areEqual(routeIntent.getUri().getQueryParameter("action"), "toast")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        String queryParameter;
        if (context == null || routeIntent == null || (uri = routeIntent.getUri()) == null || (queryParameter = uri.getQueryParameter(MiPushMessage.KEY_CONTENT)) == null || queryParameter.length() == 0) {
            return false;
        }
        Intrinsics.checkNotNull(queryParameter);
        DuxToast.showText(context, queryParameter);
        return true;
    }
}
