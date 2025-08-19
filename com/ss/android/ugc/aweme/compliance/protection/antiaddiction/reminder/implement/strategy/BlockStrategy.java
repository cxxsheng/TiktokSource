package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.strategy;

import X.InterfaceC1317350kHC;
import X.InterfaceC1317430kHK;
import X.InterfaceC1317480kHP;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class BlockStrategy implements InterfaceC1317350kHC {
    public final InterfaceC1317430kHK LIZ;

    public BlockStrategy(InterfaceC1317430kHK ruleConfig) {
        Intrinsics.checkNotNullParameter(ruleConfig, "ruleConfig");
        this.LIZ = ruleConfig;
    }

    @Override // X.InterfaceC1317350kHC
    public final Sequence<InterfaceC1317480kHP> LIZ(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (!AntiAddictionNoticeExperimentHolder.LIZ()) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        if (trigger == Trigger.STATISTIC_UPDATE) {
            return SequencesKt___SequencesKt.map(this.LIZ.LIZIZ(), AFLambdaS386S0000000_28.get$arr$(38));
        }
        return SequencesKt__SequencesKt.emptySequence();
    }
}
