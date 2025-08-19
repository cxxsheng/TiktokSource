package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy;

import X.C1316870kGQ;
import X.C855730Xaq;
import X.InterfaceC1317350kHC;
import X.InterfaceC1317430kHK;
import X.InterfaceC1317480kHP;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* loaded from: classes22.dex */
public final class ExtraSystemToastStrategy implements InterfaceC1317350kHC {
    public final InterfaceC1317430kHK LIZ;
    public final C1316870kGQ LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1317350kHC
    public final Sequence<InterfaceC1317480kHP> LIZ(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1316870kGQ rulePersistence = this.LIZIZ;
        Intrinsics.checkNotNullParameter(rulePersistence, "rulePersistence");
        rulePersistence.getClass();
        if (C855730Xaq.LIZJ.LIZ(1, rulePersistence.LIZJ) != 0 && rulePersistence.LIZ() <= 0) {
            if (trigger == Trigger.STATISTIC_UPDATE) {
                return SequencesKt__SequencesKt.sequenceOf(this.LIZJ.getValue(), this.LIZLLL.getValue());
            }
            return SequencesKt__SequencesKt.emptySequence();
        }
        return SequencesKt__SequencesKt.emptySequence();
    }

    public ExtraSystemToastStrategy(InterfaceC1317430kHK ruleConfig, C1316870kGQ persistence) {
        Intrinsics.checkNotNullParameter(ruleConfig, "ruleConfig");
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        this.LIZ = ruleConfig;
        this.LIZIZ = persistence;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 136));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 135));
    }
}
