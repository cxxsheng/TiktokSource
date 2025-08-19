package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C2236601CZb;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;

/* loaded from: classes44.dex */
public final class PaymentAdAuthenticationAbility extends C2236601CZb {
    public Disposable LIZLLL;

    @Override // X.C2236601CZb, X.C1CZL
    public final void onHide() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C2236601CZb, X.C1CZL
    public final void release() {
        super.release();
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String LJIJJLI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentAuthenticationAbility[");
        sb.append(hashCode());
        sb.append("][");
        C1695330u6q c1695330u6q = this.LIZ;
        Integer num = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("][");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null) {
            num = c1695330u6q2.LIZLLL;
        }
        sb.append(num);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[PHI: r4
      0x0028: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:12:0x0026, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C2236601CZb, X.C1CZP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(kotlin.jvm.functions.Function0<kotlin.Unit> r10) {
        /*
            r9 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r1 = r9.LJIJJLI()
            java.lang.String r0 = "refreshRightStatus: start"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            X.0u6q r2 = r9.LIZ
            if (r2 == 0) goto L8a
            io.reactivex.disposables.Disposable r0 = r9.LIZLLL
            if (r0 == 0) goto L19
            r0.dispose()
        L19:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI.LIZ
            X.0u75 r0 = r2.LJIIIZ
            java.lang.String r8 = ""
            if (r0 == 0) goto L25
            java.lang.String r4 = r0.LIZJ
            if (r4 != 0) goto L28
        L25:
            r4 = r8
            if (r0 == 0) goto L2d
        L28:
            java.lang.String r0 = r0.LJ
            if (r0 == 0) goto L2d
            r8 = r0
        L2d:
            X.0u6z r0 = r2.LJI
            if (r0 == 0) goto L8d
            java.lang.Integer r0 = r0.LIZJ
            if (r0 == 0) goto L8d
            int r0 = r0.intValue()
        L39:
            java.lang.String r7 = java.lang.String.valueOf(r0)
            X.0u75 r0 = r2.LJIIIZ
            if (r0 == 0) goto L8b
            java.lang.Integer r0 = r0.LIZ
            if (r0 == 0) goto L8b
            int r5 = r0.intValue()
        L49:
            java.lang.String r0 = "episodeRank"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI$API r3 = com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI.LIZ()
            r6 = 1
            io.reactivex.Observable r1 = r3.getProductRight(r4, r5, r6, r7, r8)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS270S0300000_48 r1 = new kotlin.jvm.internal.ALambdaS270S0300000_48
            r0 = 18
            r1.<init>(r2, r9, r10, r0)
            Y.AConsumerS89S0100000_1 r3 = new Y.AConsumerS89S0100000_1
            r0 = 18
            r3.<init>(r1, r0)
            r0 = 461(0x1cd, float:6.46E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r2
            Y.AConsumerS89S0100000_1 r1 = new Y.AConsumerS89S0100000_1
            r0 = 18
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            r9.LIZLLL = r0
        L8a:
            return
        L8b:
            r5 = 0
            goto L49
        L8d:
            r0 = 1
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.ability.PaymentAdAuthenticationAbility.LJIIJJI(kotlin.jvm.functions.Function0):void");
    }
}
