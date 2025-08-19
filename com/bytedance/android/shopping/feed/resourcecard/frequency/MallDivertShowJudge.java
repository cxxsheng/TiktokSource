package com.bytedance.android.shopping.feed.resourcecard.frequency;

import X.C0DI4;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class MallDivertShowJudge {
    public static final Lazy<MallDivertShowJudge> LJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS303S0000000_7.get$arr$(390));
    public final int LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public String LIZLLL = "";
    public String LJ = "";
    public boolean LJFF;

    public final boolean LIZ() {
        if (this.LJFF || System.currentTimeMillis() - this.LIZJ <= this.LIZIZ) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        if (this.LIZ != 1 || !LIZ()) {
            return;
        }
        this.LIZLLL = this.LJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        C0DI4.LIZ.getClass();
        ECSPService.INSTANCE.setLong("ec_last_hit_mall_time", jCurrentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf A[PHI: r0
      0x00cf: PHI (r0v35 java.lang.Object) = (r0v28 java.lang.Object), (r0v37 java.lang.Object) binds: [B:53:0x0100, B:40:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150 A[PHI: r0
      0x0150: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:86:0x0182, B:73:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MallDivertShowJudge() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.resourcecard.frequency.MallDivertShowJudge.<init>():void");
    }
}
