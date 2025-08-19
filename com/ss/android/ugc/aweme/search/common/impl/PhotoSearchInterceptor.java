package com.ss.android.ugc.aweme.search.common.impl;

import X.C1189770gxQ;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class PhotoSearchInterceptor implements IInterceptor {
    public static final C1189770gxQ Companion = new Object() { // from class: X.0gxQ
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "PhotoSearchInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public int getPriority() {
        return 0;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        if (!matchPhotoSearch(routeIntent) && !matchVideoSearch(routeIntent)) {
            return false;
        }
        return true;
    }

    private final boolean matchPhotoSearch(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        String path2;
        String host3;
        String path3;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        Uri uri5;
        Uri uri6;
        StringBuilder sb = StringBuilderCache.get();
        if (routeIntent != null && (uri6 = routeIntent.getUri()) != null) {
            host = uri6.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri5 = routeIntent.getUri()) != null) {
            path = uri5.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        if (!TextUtils.equals(StringBuilderCache.release(sb), "search/photo")) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
                host2 = uri4.getHost();
            } else {
                host2 = null;
            }
            sb2.append(host2);
            if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
                path2 = uri3.getPath();
            } else {
                path2 = null;
            }
            sb2.append(path2);
            if (!TextUtils.equals(StringBuilderCache.release(sb2), "search/photo")) {
                StringBuilder sb3 = StringBuilderCache.get();
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host3 = uri2.getHost();
                } else {
                    host3 = null;
                }
                sb3.append(host3);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path3 = uri.getPath();
                } else {
                    path3 = null;
                }
                sb3.append(path3);
                if (!StringsKt__StringsKt.contains$default((CharSequence) StringBuilderCache.release(sb3), (CharSequence) "search/photo", false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean matchVideoSearch(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        String path2;
        String host3;
        String path3;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        Uri uri5;
        Uri uri6;
        StringBuilder sb = StringBuilderCache.get();
        if (routeIntent != null && (uri6 = routeIntent.getUri()) != null) {
            host = uri6.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri5 = routeIntent.getUri()) != null) {
            path = uri5.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        if (!TextUtils.equals(StringBuilderCache.release(sb), "search/video_image_goods")) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
                host2 = uri4.getHost();
            } else {
                host2 = null;
            }
            sb2.append(host2);
            if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
                path2 = uri3.getPath();
            } else {
                path2 = null;
            }
            sb2.append(path2);
            if (!TextUtils.equals(StringBuilderCache.release(sb2), "search/video_image_goods")) {
                StringBuilder sb3 = StringBuilderCache.get();
                if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                    host3 = uri2.getHost();
                } else {
                    host3 = null;
                }
                sb3.append(host3);
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    path3 = uri.getPath();
                } else {
                    path3 = null;
                }
                sb3.append(path3);
                if (!StringsKt__StringsKt.contains$default((CharSequence) StringBuilderCache.release(sb3), (CharSequence) "search/video_image_goods", false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        if (context != null && routeIntent != null) {
            try {
                return ((ICommonSearchService) AsyncService.Companion.from(ICommonSearchService.class).ensureReady()).LIZLLL(context, routeIntent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.pho38", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                AsyncService.Companion.from(ISearchService.class).execute(new ALambdaS499S0200000_26(context, routeIntent, 72)).onFailure(AFLambdaS377S0000000_19.get$arr$(451));
                return true;
            }
        }
        return false;
    }
}
