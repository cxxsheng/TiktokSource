package com.bytedance.locallife.aweme.groupon.basic.interceptor;

import X.C1004360c8N;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbyDualFeedNetRetryInterceptor extends NearbyNetRetryInterceptor {
    @Override // com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor
    public final Request.Builder LIZ(Request request, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (request == null) {
            return null;
        }
        String url = request.getUrl();
        if (C1004360c8N.LJ && url != null && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=0", false, 2, (Object) null)) {
            CrashlyticsWrapper.log("NearbyDualFeedNetRetry", "retry first");
            return request.newBuilder();
        }
        if (C1004360c8N.LJFF && url != null && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=1", false, 2, (Object) null)) {
            CrashlyticsWrapper.log("NearbyDualFeedNetRetry", "retry refresh");
            return request.newBuilder();
        }
        if (!C1004360c8N.LJI || url == null || !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=2", false, 2, (Object) null)) {
            return null;
        }
        CrashlyticsWrapper.log("NearbyDualFeedNetRetry", "retry load more");
        return request.newBuilder();
    }
}
