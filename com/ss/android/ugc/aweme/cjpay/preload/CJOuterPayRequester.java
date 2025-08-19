package com.ss.android.ugc.aweme.cjpay.preload;

import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJOuterPayRequester implements ICJPayRequest {
    public final String LIZ;
    public ICJPayRequest LIZIZ;
    public final Lazy LIZJ;

    static {
        new ConcurrentHashMap();
    }

    @Override // com.android.ttcjpaysdk.base.network.CancelAble
    public final void cancel() {
        ICJPayRequest iCJPayRequest = this.LIZIZ;
        if (iCJPayRequest != null) {
            iCJPayRequest.cancel();
        }
    }

    public CJOuterPayRequester(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.LIZ = cacheKey;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(269));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r23, java.lang.String r24, java.lang.String r25, org.json.JSONObject r26, final X.C19523011Jp r27) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.preload.CJOuterPayRequester.LIZ(java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, X.11Jp):void");
    }
}
