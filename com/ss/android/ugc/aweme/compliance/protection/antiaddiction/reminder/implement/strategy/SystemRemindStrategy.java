package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy;

import X.C1316870kGQ;
import X.C1317340kHB;
import X.InterfaceC1317350kHC;
import X.InterfaceC1317430kHK;
import X.InterfaceC1317480kHP;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class SystemRemindStrategy implements InterfaceC1317350kHC {
    public final InterfaceC1317430kHK LIZ;
    public final C1316870kGQ LIZIZ;

    @Override // X.InterfaceC1317350kHC
    public final Sequence<InterfaceC1317480kHP> LIZ(Trigger trigger) {
        Sequence sequenceSequenceOf;
        Sequence sequenceFilterNotNull;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 137));
        AntiAddictionNoticeExperimentHolder.LIZ.getClass();
        if (!AntiAddictionNoticeExperimentHolder.LIZ() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            sequenceFilterNotNull = SequencesKt__SequencesKt.emptySequence();
        } else {
            int i = C1317340kHB.LIZ[trigger.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    sequenceSequenceOf = SequencesKt__SequencesKt.sequenceOf(10);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                sequenceSequenceOf = SequencesKt__SequencesKt.sequenceOf(2, 1);
            }
            sequenceFilterNotNull = SequencesKt___SequencesKt.filterNotNull(sequenceSequenceOf);
        }
        return SequencesKt___SequencesKt.flatMap(sequenceFilterNotNull, new ALambdaS501S0200000_28(this, (SystemRemindStrategy) lazy, (Lazy<Boolean>) 19));
    }

    public SystemRemindStrategy(InterfaceC1317430kHK ruleConfig, C1316870kGQ rulePersistence) {
        Intrinsics.checkNotNullParameter(ruleConfig, "ruleConfig");
        Intrinsics.checkNotNullParameter(rulePersistence, "rulePersistence");
        this.LIZ = ruleConfig;
        this.LIZIZ = rulePersistence;
    }
}
