package com.ss.android.ugc.aweme.feed.api;

import X.C01EK;
import X.C1276820jDp;
import X.C1276830jDq;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.ml.api.SmartCDNRankService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CdnScoreInterceptor implements Interceptor {
    public final String a = "x-tt-cs";

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        boolean z;
        List<C1276830jDq> list;
        List<C1276830jDq> list2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        ArrayList arrayList = new ArrayList();
        SmartCDNRankService.LIZ.getClass();
        Lazy<SmartCDNRankService> lazy = SmartCDNRankService.Companion.LIZIZ;
        SmartCDNRankService value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1276820jDp c1276820jDpAcquireCdnScores = value.acquireCdnScores();
        if (c1276820jDpAcquireCdnScores != null && (list2 = c1276820jDpAcquireCdnScores.LIZ) != null) {
            arrayList.addAll(list2);
        }
        SmartCDNRankService value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        C1276820jDp c1276820jDpAcquireCdnScores2 = value2.acquireCdnScores();
        if (c1276820jDpAcquireCdnScores2 != null && (list = c1276820jDpAcquireCdnScores2.LIZIZ) != null) {
            arrayList.addAll(list);
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(58), 30, null);
        if (strJoinToString$default.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            List<Header> headers = chain.request().getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
            arrayList2.addAll(headers);
            arrayList2.add(new Header(this.a, strJoinToString$default));
            Request.Builder builderNewBuilder = chain.request().newBuilder();
            builderNewBuilder.headers(arrayList2);
            Request requestBuild = builderNewBuilder.build();
            if (C01EK.LIZ()) {
                SsResponse<?> ssResponseProceedWithoutHook = chain.proceedWithoutHook(requestBuild);
                Intrinsics.checkNotNullExpressionValue(ssResponseProceedWithoutHook, "proceedWithoutHook(...)");
                return ssResponseProceedWithoutHook;
            }
            SsResponse<?> ssResponseProceed = chain.proceed(requestBuild);
            Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
            return ssResponseProceed;
        }
        if (C01EK.LIZ()) {
            SsResponse<?> ssResponseProceedWithoutHook2 = chain.proceedWithoutHook(chain.request());
            Intrinsics.checkNotNullExpressionValue(ssResponseProceedWithoutHook2, "proceedWithoutHook(...)");
            return ssResponseProceedWithoutHook2;
        }
        SsResponse<?> ssResponseProceed2 = chain.proceed(chain.request());
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed2, "proceed(...)");
        return ssResponseProceed2;
    }
}
