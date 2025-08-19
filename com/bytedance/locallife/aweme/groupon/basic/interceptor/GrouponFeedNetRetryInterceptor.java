package com.bytedance.locallife.aweme.groupon.basic.interceptor;

import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class GrouponFeedNetRetryInterceptor extends NearbyNetRetryInterceptor {
    @Override // com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor
    public final Request.Builder LIZ(Request request, Throwable error) {
        String url;
        Intrinsics.checkNotNullParameter(error, "error");
        if (request == null || (url = request.getUrl()) == null || (!StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=0", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=1", false, 2, (Object) null))) {
            return null;
        }
        CrashlyticsWrapper.log("GrouponFeedNetRetry", "retry first");
        return request.newBuilder();
    }
}
