package com.ss.android.ugc.aweme.commerce.sdk.markanchor.intercepter;

import X.C028B;
import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MarkDialogFragmentInterceptor implements IInterceptor {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(257));

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "MarkDialogFragmentInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getHost());
            sb.append(uri.getPath());
            return Intrinsics.areEqual(StringBuilderCache.release(sb), "ecom/mark_anchor");
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null && context != null && ObjectExtKt.tryAsFragmentActivity(context) != null) {
            ((IMarkAnchorService) this.a.getValue()).LIZJ(context, uri.toString(), null, null, null, C028B.LJFF(uri, "source_btm_token"), null);
            return true;
        }
        return false;
    }
}
