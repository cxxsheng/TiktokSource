package com.ss.android.ugc.aweme.router;

import X.C1298800jnH;
import X.C1696230u8I;
import android.content.Context;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.service.IPlayletVideoInterceptorService;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletVideoInterceptor implements IPlayletVideoInterceptorService {
    public static volatile PlayletVideoInterceptor a;

    public static PlayletVideoInterceptor LIZ() {
        if (a == null) {
            synchronized (PlayletVideoInterceptor.class) {
                if (a == null) {
                    a = new PlayletVideoInterceptor();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PlayletVideoInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        String path = null;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (Intrinsics.areEqual(host, "playlet")) {
            Uri uri2 = routeIntent.getUri();
            if (uri2 != null) {
                path = uri2.getPath();
            }
            if (!Intrinsics.areEqual(path, "/detail")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String queryParameter;
        Uri uri;
        Uri uri2 = null;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            queryParameter = uri.getQueryParameter("playlet_id");
        } else {
            queryParameter = null;
        }
        C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(queryParameter, "series_play_page");
        c1696230u8ILIZIZ.getClass();
        if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJIJJ == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1696230u8ILIZIZ.LJIJJ = jCurrentTimeMillis;
            c1696230u8ILIZIZ.LJIILJJIL(jCurrentTimeMillis, "schema_interceptor_start", null, false);
        }
        if (routeIntent != null) {
            uri2 = routeIntent.getUri();
        }
        ColdStartManager.LIZ(uri2, new ALambdaS256S0300000_33(context, routeIntent, c1696230u8ILIZIZ, 23));
        return true;
    }
}
