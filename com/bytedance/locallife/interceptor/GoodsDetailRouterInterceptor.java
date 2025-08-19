package com.bytedance.locallife.interceptor;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.locallife.service.LocalLifePdpService;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;

/* loaded from: classes38.dex */
public final class GoodsDetailRouterInterceptor implements IInterceptor {
    public static final /* synthetic */ int b = 0;
    public String a;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "GoodsDetailRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013 A[PHI: r3
      0x0013: PHI (r3v5 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String) binds: [B:7:0x000b, B:9:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r3
      0x000d: PHI (r3v6 java.lang.String) = (r3v0 java.lang.String), (r3v7 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r15) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.interceptor.GoodsDetailRouterInterceptor.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        Intent extra;
        if (context == null) {
            return false;
        }
        LocalLifeService.LIZIZ().LJIIL();
        LocalLifePdpService localLifePdpService = LocalLifePdpService.LIZ;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        long longExtra = 0;
        if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
            longExtra = extra.getLongExtra("launch_timestamps", 0L);
        }
        return localLifePdpService.LJIIIIZZ(context, uri, Long.valueOf(longExtra), null, this.a, null, null);
    }
}
