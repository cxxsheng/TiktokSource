package com.bytedance.ies.ugc.aweme.learning.utils.interceptor;

import X.C1031890cqm;
import android.content.Context;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class BookVideoDetailInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "BookVideoDetailInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String url;
        if (routeIntent == null || (url = routeIntent.getUrl()) == null || !StringsKt__StringsJVMKt.startsWith(url, "aweme://book/video_detail", false)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String url;
        if (routeIntent == null || (url = routeIntent.getUrl()) == null || ObjectExtKt.tryAsFragmentActivity(context) == null) {
            return false;
        }
        C1031890cqm.LIZIZ.openBookDetailVideo(context, null, url, null);
        return true;
    }
}
