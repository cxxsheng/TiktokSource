package com.ss.android.ugc.aweme.router;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletDetailInterceptorService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayletDetailInterceptor implements IPlayletDetailInterceptorService {
    public static volatile PlayletDetailInterceptor a;

    public static PlayletDetailInterceptor LIZ() {
        if (a == null) {
            synchronized (PlayletDetailInterceptor.class) {
                if (a == null) {
                    a = new PlayletDetailInterceptor();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PlayletDetailInterceptor";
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
        StringBuilder sb = StringBuilderCache.get();
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        }
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "playlet/detail");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
        Bundle extras = null;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
            Intent extra = routeIntent.getExtra();
            if (extra != null) {
                extras = extra.getExtras();
            }
        } else {
            uri = null;
        }
        iPlayletActivityStartServiceActivity.LIZJ(uri, extras);
        return false;
    }
}
