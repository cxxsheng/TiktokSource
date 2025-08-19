package com.ss.android.ugc.aweme.pad_impl.performance.ability.impl;

import X.C789990Us6;
import X.InterfaceC789930Us0;
import android.os.Process;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.boost.sched.PriorityManagerV2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "绑架业务了，后面还是切到单独的绑核和优先级能力实现")
/* loaded from: classes13.dex */
public final class SpecialThreadBoostAbility implements InterfaceC789930Us0<C789990Us6> {
    public final C789990Us6 LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;

    public final int LIZIZ() {
        return ((Number) this.LIZJ.getValue()).intValue();
    }

    @Override // X.InterfaceC789930Us0
    public final void LIZ() {
        int rThreadTid;
        if (this.LIZIZ.LIZ) {
            JatoXL.resetCoreBind(LIZIZ());
            JatoXL.setPriority(LIZIZ(), this.LIZLLL);
        }
        if (this.LIZIZ.LIZJ && (rThreadTid = PriorityManagerV2.getRThreadTid()) > 0) {
            JatoXL.resetCoreBind(rThreadTid);
            JatoXL.setPriority(rThreadTid, this.LIZLLL);
        }
    }

    @Override // X.InterfaceC789930Us0
    public final void invoke() throws IllegalArgumentException {
        int rThreadTid;
        if (this.LIZIZ.LIZ) {
            this.LIZLLL = Process.getThreadPriority(LIZIZ());
            JatoXL.bindBigCore(LIZIZ());
            JatoXL.setPriority(LIZIZ(), this.LIZIZ.LIZIZ);
        }
        if (this.LIZIZ.LIZJ && (rThreadTid = PriorityManagerV2.getRThreadTid()) > 0) {
            Process.getThreadPriority(rThreadTid);
            JatoXL.bindBigCore(rThreadTid);
            JatoXL.setPriority(rThreadTid, this.LIZIZ.LIZLLL);
        }
    }

    public SpecialThreadBoostAbility(C789990Us6 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(445));
    }
}
