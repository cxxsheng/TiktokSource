package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class NearbyCouponApiRetryInterceptor extends NearbyNetRetryInterceptor {
    public int b;

    @Override // com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor
    public final Request.Builder LIZ(Request request, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        int i = this.b;
        if (i >= 1) {
            return null;
        }
        this.b = i + 1;
        return super.LIZ(request, error);
    }
}
