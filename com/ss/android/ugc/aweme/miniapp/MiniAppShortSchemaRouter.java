package com.ss.android.ugc.aweme.miniapp;

import X.InterfaceC1271760j5f;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class MiniAppShortSchemaRouter implements InterfaceC1271760j5f, IInterceptor {
    static {
        new Companion(0);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "MiniAppShortSchemaRouter";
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
        String path;
        Uri uri;
        Uri uri2;
        Uri uri3;
        String path2 = null;
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            host = uri3.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals("miniapp", host)) {
            if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                path = uri2.getPath();
            } else {
                path = null;
            }
            if (!StringsKt__StringsJVMKt.equals(path, "/iso_webpage", true)) {
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path2 = uri.getPath();
                }
                if (!StringsKt__StringsJVMKt.equals(path2, "/iso_webpage_allhost", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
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

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZ(Activity activity, View view, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        Intrinsics.checkNotNull(str);
        return service.handleMiniAppShortSchema(str);
    }
}
