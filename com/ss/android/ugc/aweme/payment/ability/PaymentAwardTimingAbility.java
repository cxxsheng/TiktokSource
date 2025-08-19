package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1695420u6z;
import X.C1CZM;
import X.C1CZY;
import X.C1CZZ;
import X.C2236651CZg;
import X.C2236671CZi;
import X.C909680Zff;
import X.C960790b06;
import X.InterfaceC2236631CZe;
import Y.AConsumerS135S0100000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.service.PaymentInjectSettingService;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PaymentAwardTimingAbility implements C1CZM {
    public C1695330u6q LIZ;
    public C909680Zff LIZIZ;
    public InterfaceC2236631CZe LIZJ;
    public Disposable LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public final int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    @Override // X.C1CZL
    public final void onHide() {
        this.LJFF = false;
        this.LJI = false;
        this.LJIIJ = false;
        this.LJIIIZ = false;
        this.LJIIJJI = false;
    }

    public PaymentAwardTimingAbility() {
        int iLIZJ;
        IPaymentInjectSettingService iPaymentInjectSettingServiceLIZLLL = PaymentInjectSettingService.LIZLLL();
        if (iPaymentInjectSettingServiceLIZLLL != null) {
            iLIZJ = iPaymentInjectSettingServiceLIZLLL.LIZJ();
        } else {
            iLIZJ = 5;
        }
        this.LJII = iLIZJ;
    }

    @Override // X.C1CZL
    public final void LIZ() {
        ALog.i(LJIJJLI(), "onViewHide");
        LJJI("viewHide");
        this.LJFF = false;
    }

    @Override // X.C1CZL
    public final void onShow() {
        C2236651CZg c2236651CZgLIZ;
        this.LJFF = true;
        C909680Zff c909680Zff = this.LIZIZ;
        if (c909680Zff != null && (c2236651CZgLIZ = c909680Zff.LIZ()) != null && (c2236651CZgLIZ instanceof C2236671CZi)) {
            LJJ();
        }
    }

    @Override // X.C1CZL
    public final void release() {
        ALog.i(LJIJJLI(), BuildConfig.BUILD_TYPE);
        this.LJIIJ = false;
        this.LJIIIZ = false;
        LJJI(BuildConfig.BUILD_TYPE);
        this.LJIIJJI = false;
    }

    @Override // X.C1CZL
    public final void LJII() {
        String str;
        C2236651CZg c2236651CZgLIZ;
        C2236651CZg c2236651CZgLIZ2;
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewShow, current state is ");
        C909680Zff c909680Zff = this.LIZIZ;
        if (c909680Zff != null && (c2236651CZgLIZ2 = c909680Zff.LIZ()) != null) {
            str = c2236651CZgLIZ2.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
        this.LJFF = true;
        C909680Zff c909680Zff2 = this.LIZIZ;
        if (c909680Zff2 != null && (c2236651CZgLIZ = c909680Zff2.LIZ()) != null && (c2236651CZgLIZ instanceof C2236671CZi)) {
            LJJ();
        }
    }

    public final String LJIJJLI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentAwardTimingAbility[");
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

    @Override // X.C1CZM
    public final boolean LJIJ() {
        Long l;
        C1695420u6z c1695420u6z;
        C1695420u6z c1695420u6z2;
        Long l2;
        C1695330u6q c1695330u6q = this.LIZ;
        boolean z = false;
        if (c1695330u6q != null && (c1695420u6z2 = c1695330u6q.LJI) != null && (l2 = c1695420u6z2.LJIILL) != null && l2.longValue() == 2) {
            z = true;
        }
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasAwardTime=");
        sb.append(z);
        sb.append(", remain duration=");
        C1695330u6q c1695330u6q2 = this.LIZ;
        if (c1695330u6q2 != null && (c1695420u6z = c1695330u6q2.LJI) != null) {
            l = c1695420u6z.LJIIJ;
        } else {
            l = null;
        }
        sb.append(l);
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.C1CZL
    public final void LJFF() {
        C1695420u6z c1695420u6z;
        Long l;
        C1695420u6z c1695420u6z2;
        Long l2;
        Long l3;
        C1695420u6z c1695420u6z3;
        Long l4;
        C1695420u6z c1695420u6z4;
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (l = c1695420u6z.LJIILL) != null && l.longValue() == 2) {
            C1695330u6q c1695330u6q2 = this.LIZ;
            long jLongValue = 0;
            if (c1695330u6q2 != null && (c1695420u6z2 = c1695330u6q2.LJI) != null && (l2 = c1695420u6z2.LJIIJ) != null && l2.longValue() > 0 && !this.LJIIIIZZ) {
                if (this.LJIIJ && !this.LJIIIZ) {
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("status", 0);
                    pairArr[1] = TuplesKt.to("is_award_timing", Boolean.valueOf(this.LJIIIIZZ));
                    C1695330u6q c1695330u6q3 = this.LIZ;
                    Unit unit = null;
                    if (c1695330u6q3 != null && (c1695420u6z4 = c1695330u6q3.LJI) != null) {
                        l3 = c1695420u6z4.LJIIJ;
                    } else {
                        l3 = null;
                    }
                    pairArr[2] = TuplesKt.to("remain_watch_time", l3);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    try {
                        InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
                        if (interfaceC2236631CZe != null) {
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry<String, ? extends Object> entry : mapMutableMapOf.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                            interfaceC2236631CZe.LJIJJLI("lvideo_iaa_award_timing_status", jSONObject);
                        }
                        InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
                        if (interfaceC2236631CZe2 != null) {
                            Pair[] pairArr2 = new Pair[1];
                            C1695330u6q c1695330u6q4 = this.LIZ;
                            if (c1695330u6q4 != null && (c1695420u6z3 = c1695330u6q4.LJI) != null && (l4 = c1695420u6z3.LJIIJ) != null) {
                                jLongValue = l4.longValue();
                            }
                            pairArr2[0] = TuplesKt.to("remain_watch_duration", String.valueOf(jLongValue));
                            interfaceC2236631CZe2.LJIIIIZZ("payment_award_timing_status_error", mapMutableMapOf, MapsKt__MapsKt.mutableMapOf(pairArr2));
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.abi.pay26", "chsta", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    this.LJIIIZ = true;
                    return;
                }
                this.LJIIJ = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00be A[PHI: r10
      0x00be: PHI (r10v1 long) = (r10v0 long), (r10v3 long) binds: [B:39:0x00bb, B:34:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            r14 = this;
            java.lang.String r3 = r14.LJIJJLI()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reportWatchTime: pingWatchDuration="
            r2.append(r0)
            long r0 = r14.LJ
            r2.append(r0)
            java.lang.String r0 = ", "
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.agilelogger.ALog.i(r3, r0)
            long r3 = r14.LJ
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 > 0) goto L29
            r14.LJ = r0
            return
        L29:
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI.LIZ
            X.0u6q r2 = r14.LIZ
            r3 = 0
            if (r2 == 0) goto Lc5
            X.0u75 r2 = r2.LJIIIZ
            if (r2 == 0) goto Lc5
            java.lang.Long r2 = r2.LIZIZ
        L36:
            java.lang.String r4 = java.lang.String.valueOf(r2)
            X.0u6q r2 = r14.LIZ
            if (r2 == 0) goto Lc3
            X.0u75 r2 = r2.LJIIIZ
            if (r2 == 0) goto Lc3
            java.lang.Long r2 = r2.LIZLLL
        L44:
            java.lang.String r5 = java.lang.String.valueOf(r2)
            X.0u6q r2 = r14.LIZ
            if (r2 == 0) goto L52
            X.0u6z r2 = r2.LJI
            if (r2 == 0) goto L52
            java.lang.Integer r3 = r2.LIZJ
        L52:
            java.lang.String r6 = java.lang.String.valueOf(r3)
            X.0u6q r2 = r14.LIZ
            if (r2 == 0) goto Lc1
            X.0u75 r2 = r2.LJIIIZ
            if (r2 == 0) goto Lc1
            java.lang.Integer r2 = r2.LIZ
            if (r2 == 0) goto Lc1
            int r7 = r2.intValue()
        L66:
            long r8 = r14.LJ
            X.0u6q r3 = r14.LIZ
            if (r3 == 0) goto Lb9
            X.0u6z r2 = r3.LJI
            if (r2 == 0) goto Lb9
            long r10 = r2.LJIIJJI
        L72:
            X.0u6z r2 = r3.LJI
            if (r2 == 0) goto Lbe
            long r12 = r2.LJIIL
        L78:
            java.lang.String r2 = "spuId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.String r2 = "skuId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.String r2 = "episodeRank"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI$API r3 = com.ss.android.ugc.aweme.payment.api.PaymentADChargeAPI.LIZ()
            io.reactivex.Observable r3 = r3.reportWatchTime(r4, r5, r6, r7, r8, r10, r12)
            io.reactivex.Scheduler r2 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r6 = r3.subscribeOn(r2)
            kotlin.jvm.internal.ALambdaS885S0100000_1 r3 = new kotlin.jvm.internal.ALambdaS885S0100000_1
            r2 = 229(0xe5, float:3.21E-43)
            r3.<init>(r14, r2)
            Y.AConsumerS135S0100000_48 r5 = new Y.AConsumerS135S0100000_48
            r2 = 66
            r5.<init>(r3, r2)
            kotlin.jvm.internal.ALambdaS885S0100000_1 r4 = new kotlin.jvm.internal.ALambdaS885S0100000_1
            r2 = 230(0xe6, float:3.22E-43)
            r4.<init>(r14, r2)
            Y.AConsumerS135S0100000_48 r3 = new Y.AConsumerS135S0100000_48
            r2 = 66
            r3.<init>(r4, r2)
            r6.subscribe(r5, r3)
            r14.LJ = r0
            return
        Lb9:
            r10 = 0
            if (r3 == 0) goto Lbe
            goto L72
        Lbe:
            r12 = 0
            goto L78
        Lc1:
            r7 = 0
            goto L66
        Lc3:
            r2 = r3
            goto L44
        Lc5:
            r2 = r3
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.ability.PaymentAwardTimingAbility.LJIL():void");
    }

    public final void LJJ() {
        Long l;
        long jLongValue;
        C1695420u6z c1695420u6z;
        Long l2;
        C1695420u6z c1695420u6z2;
        Long l3;
        C1695420u6z c1695420u6z3;
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTiming, remainWatchDuration=");
        C1695330u6q c1695330u6q = this.LIZ;
        if (c1695330u6q != null && (c1695420u6z3 = c1695330u6q.LJI) != null) {
            l = c1695420u6z3.LJIIJ;
        } else {
            l = null;
        }
        sb.append(l);
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
        C1695330u6q c1695330u6q2 = this.LIZ;
        long jLongValue2 = 0;
        if (c1695330u6q2 != null && (c1695420u6z2 = c1695330u6q2.LJI) != null && (l3 = c1695420u6z2.LJIIJ) != null) {
            jLongValue = l3.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue <= 0) {
            this.LJI = true;
            return;
        }
        if (this.LJIIIIZZ) {
            ALog.i(LJIJJLI(), "startTiming: return cuz already timing");
            return;
        }
        InterfaceC2236631CZe interfaceC2236631CZe = this.LIZJ;
        if (interfaceC2236631CZe != null) {
            Pair[] pairArr = new Pair[1];
            C1695330u6q c1695330u6q3 = this.LIZ;
            if (c1695330u6q3 != null && (c1695420u6z = c1695330u6q3.LJI) != null && (l2 = c1695420u6z.LJIIJ) != null) {
                jLongValue2 = l2.longValue();
            }
            pairArr[0] = TuplesKt.to("remain_watch_duration", String.valueOf(jLongValue2));
            interfaceC2236631CZe.LJIIIIZZ("start_award_timing", null, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        InterfaceC2236631CZe interfaceC2236631CZe2 = this.LIZJ;
        if (interfaceC2236631CZe2 != null) {
            interfaceC2236631CZe2.LJIILL();
        }
        ALog.i(LJIJJLI(), "startTiming, start timer");
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = Observable.interval(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 295), 66));
        this.LJIIIIZZ = true;
    }

    @Override // X.C1CZM
    public final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ALog.i(LJIJJLI(), "stop award timing");
        LJJI(reason);
        this.LJI = false;
    }

    @Override // X.C1CZL
    public final void LJIIJ(C1CZZ paymentDataProvider) {
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        this.LIZ = paymentDataProvider.LIZ;
        paymentDataProvider.LIZIZ.get();
        this.LIZIZ = paymentDataProvider.LIZJ;
        this.LIZJ = paymentDataProvider.LJ;
        ALog.i(LJIJJLI(), "onInit");
    }

    @Override // X.C1CZM
    public final void LJIILLIIL(Function1<? super C960790b06, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ALog.i(LJIJJLI(), "startAwardTiming");
        if (this.LJFF) {
            LJJ();
        }
    }

    public final void LJJI(String str) {
        C2236651CZg c2236651CZgLIZ;
        InterfaceC2236631CZe interfaceC2236631CZe;
        C1695420u6z c1695420u6z;
        Long l;
        String strLJIJJLI = LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop timing, pingWatchDuration=");
        sb.append(this.LJ);
        sb.append(", reason ");
        sb.append(str);
        ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        long jLongValue = 0;
        if (this.LJ > 0) {
            LJIL();
        }
        if (this.LJIIIIZZ && (interfaceC2236631CZe = this.LIZJ) != null) {
            Pair[] pairArr = new Pair[1];
            C1695330u6q c1695330u6q = this.LIZ;
            if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (l = c1695420u6z.LJIIJ) != null) {
                jLongValue = l.longValue();
            }
            pairArr[0] = TuplesKt.to("remain_watch_duration", String.valueOf(jLongValue));
            interfaceC2236631CZe.LJIIIIZZ("stop_award_timing", null, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        this.LJIIIIZZ = false;
        C909680Zff c909680Zff = this.LIZIZ;
        if (c909680Zff != null && (c2236651CZgLIZ = c909680Zff.LIZ()) != null && (c2236651CZgLIZ instanceof C2236671CZi)) {
            return;
        }
        this.LJIIJJI = false;
    }

    @Override // X.C1CZL
    public final void LJIIL(float f, long j) {
        C909680Zff c909680Zff;
        C2236651CZg c2236651CZgLIZ;
        C909680Zff c909680Zff2;
        if (this.LJI && (c909680Zff = this.LIZIZ) != null && (c2236651CZgLIZ = c909680Zff.LIZ()) != null && (c2236651CZgLIZ instanceof C2236671CZi) && (c909680Zff2 = this.LIZIZ) != null) {
            C909680Zff.LIZIZ(c909680Zff2, new C1CZY());
        }
    }
}
