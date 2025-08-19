package com.ss.android.ugc.aweme.update.request;

import X.C12F1;
import X.C12V0;
import X.C19768612Gb;
import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class AppVersionUpdateCheckInterceptor implements IInterceptor {
    public static final AppVersionUpdateCheckInterceptor a = new AppVersionUpdateCheckInterceptor();

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        StringBuilder sb = StringBuilderCache.get();
        String path2 = null;
        if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
            host = uri4.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            path = uri3.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "main_arch/version_update", false, 2, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("matchInterceptRules: ");
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host2 = uri2.getHost();
        } else {
            host2 = null;
        }
        sb2.append(host2);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path2 = uri.getPath();
        }
        sb2.append(path2);
        sb2.append(" isUpdateCheck ");
        sb2.append(zStartsWith$default);
        StringBuilderCache.release(sb2);
        return zStartsWith$default;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        final String queryParameter;
        Uri uri2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchInterceptRules: ");
        String queryParameter2 = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            queryParameter2 = uri2.getQueryParameter("enter_from");
        }
        sb.append(queryParameter2);
        StringBuilderCache.release(sb);
        if (routeIntent == null || (uri = routeIntent.getUri()) == null || (queryParameter = uri.getQueryParameter("enter_from")) == null || queryParameter.length() == 0) {
            return true;
        }
        C12V0.LIZIZ.requestUpdateInfoAndShowDialog(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.update.request.AppVersionUpdateCheckInterceptor.onInterceptRoute.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, new C12F1() { // from class: X.12T9
            @Override // X.C12F1
            public final String getSceneId() {
                return queryParameter;
            }
        }, new C19768612Gb(0));
        return true;
    }
}
