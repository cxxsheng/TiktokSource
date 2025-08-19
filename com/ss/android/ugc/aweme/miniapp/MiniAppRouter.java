package com.ss.android.ugc.aweme.miniapp;

import X.InterfaceC1271760j5f;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;

/* loaded from: classes35.dex */
public final class MiniAppRouter implements InterfaceC1271760j5f, IInterceptor {
    static {
        new Companion(0);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "MiniAppRouter";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean open(String str) {
        return LIZ(null, null, str);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        String host2 = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        if (!TextUtils.equals("microapp", host)) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                host2 = uri.getHost();
            }
            if (!TextUtils.equals("microgame", host2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZIZ(Activity activity, String str) {
        return LIZ(activity, null, str);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Activity activity;
        String url = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (routeIntent != null) {
            url = routeIntent.getUrl();
        }
        LIZIZ(activity, url);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context] */
    @Override // X.InterfaceC1271760j5f
    public final boolean LIZ(Activity activity, View view, String str) {
        Activity applicationContext = activity;
        if (activity == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!TextUtils.isEmpty(str) && MiniAppServiceProxy.inst().getService().openMiniApp(applicationContext, str, (ExtraParams) null)) {
            return true;
        }
        return false;
    }
}
