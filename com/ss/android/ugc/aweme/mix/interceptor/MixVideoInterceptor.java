package com.ss.android.ugc.aweme.mix.interceptor;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.mix.service.ActivityStartService;
import com.ss.android.ugc.aweme.mix.service.IMixActivityStartService;
import com.ss.android.ugc.aweme.mix.service.IMixDetailInterceptorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixVideoInterceptor implements IMixDetailInterceptorService {
    public static volatile MixVideoInterceptor a;

    public static MixVideoInterceptor LIZ() {
        if (a == null) {
            synchronized (MixVideoInterceptor.class) {
                if (a == null) {
                    a = new MixVideoInterceptor();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "MixVideoInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals(host, "mix_video")) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path = uri.getPath();
            }
            if (TextUtils.equals(path, "/panel_table")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        IMixActivityStartService iMixActivityStartServiceLIZIZ;
        Uri uri;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixActivityStartService.class, false);
        if (serviceFromMap != null) {
            iMixActivityStartServiceLIZIZ = (IMixActivityStartService) serviceFromMap;
        } else {
            iMixActivityStartServiceLIZIZ = ActivityStartService.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iMixActivityStartServiceLIZIZ, "getService(...)");
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        iMixActivityStartServiceLIZIZ.LIZ(context, uri, null);
        return true;
    }
}
