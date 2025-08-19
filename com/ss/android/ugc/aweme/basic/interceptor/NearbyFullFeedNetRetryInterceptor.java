package com.ss.android.ugc.aweme.basic.interceptor;

import X.C1004360c8N;
import X.C993880brT;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbyFullFeedNetRetryInterceptor extends NearbyNetRetryInterceptor {
    @Override // com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor
    public final Request.Builder LIZ(Request request, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (request == null) {
            return null;
        }
        String url = request.getUrl();
        if ((C993880brT.LIZIZ || C1004360c8N.LIZIZ) && url != null && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=0", false, 2, (Object) null)) {
            CrashlyticsWrapper.log("NearbyFullFeedNetRetry", "retry first");
            return request.newBuilder();
        }
        if (C1004360c8N.LIZJ && url != null && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=1", false, 2, (Object) null)) {
            CrashlyticsWrapper.log("NearbyFullFeedNetRetry", "retry refresh");
            return request.newBuilder();
        }
        if (!C1004360c8N.LIZLLL || url == null || !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pull_type=2", false, 2, (Object) null)) {
            return null;
        }
        CrashlyticsWrapper.log("NearbyFullFeedNetRetry", "retry load more");
        return request.newBuilder();
    }
}
