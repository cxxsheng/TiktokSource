package com.bytedance.ttcjpaysdk.code.common.route;

import android.content.Context;
import android.content.Intent;
import com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class DefaultRouteInterceptor implements RouteInterceptor {
    @Override // com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor
    public final boolean needIntercept() {
        return true;
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor
    public List<String> getInterceptPath() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor
    public final void interceptRoute(Context context, Intent intent, RouteInterceptor.InterceptCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onHandleResult(false);
    }
}
