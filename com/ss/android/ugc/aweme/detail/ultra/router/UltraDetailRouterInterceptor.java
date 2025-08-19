package com.ss.android.ugc.aweme.detail.ultra.router;

import X.C1281530jLQ;
import X.C551550LdO;
import X.C551580LdR;
import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes21.dex */
public final class UltraDetailRouterInterceptor implements IInterceptor {
    public static final C1281530jLQ Companion = new Object() { // from class: X.0jLQ
    };
    public final List<String> schemaList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tuwen/detail", "aweme/detaillist", "aweme/detail", "detail", "user/video"});

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path = null;
        if (routeIntent != null && routeIntent.getUri() != null) {
            List<String> list = this.schemaList;
            StringBuilder sb = StringBuilderCache.get();
            Uri uri = routeIntent.getUri();
            if (uri != null) {
                host = uri.getHost();
            } else {
                host = null;
            }
            sb.append(host);
            Uri uri2 = routeIntent.getUri();
            if (uri2 != null) {
                path = uri2.getPath();
            }
            sb.append(path);
            if (list.contains(StringBuilderCache.release(sb)) && routeIntent.getExtra().getStringExtra("ultra_version") != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        if (context == null || routeIntent == null || routeIntent.getUri() == null || routeIntent.getExtra().getStringExtra("ultra_version") == null) {
            return false;
        }
        String stringExtra = routeIntent.getExtra().getStringExtra("event_type");
        if (stringExtra == null) {
            stringExtra = DetailFeedScene.GENERAL.getValue();
        }
        String stringExtra2 = routeIntent.getExtra().getStringExtra("from");
        if (stringExtra2 == null) {
            stringExtra2 = "schema";
        }
        DetailFeedScene.Companion.getClass();
        DetailFeedScene detailFeedSceneLIZ = C551580LdR.LIZ(stringExtra);
        if (detailFeedSceneLIZ == null) {
            return false;
        }
        C551550LdO.LIZ(detailFeedSceneLIZ, stringExtra2, new ALambdaS910S0100000_26(routeIntent, 24));
        return true;
    }
}
