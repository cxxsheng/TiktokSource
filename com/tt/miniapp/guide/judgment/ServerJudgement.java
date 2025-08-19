package com.tt.miniapp.guide.judgment;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.guide.entity.GuideCondition;
import com.tt.miniapp.guide.entity.GuideConditionStore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ServerJudgement implements IConditionJudgment {
    @Override // com.tt.miniapp.guide.judgment.IConditionJudgment
    public int type() {
        return 4;
    }

    @Override // com.tt.miniapp.guide.judgment.IConditionJudgment
    public boolean alreadyMatched(GuideCondition.TriggerConditionStruct triggerCheck, BdpAppContext appContext, GuideConditionStore conditionStore) {
        Intrinsics.checkNotNullParameter(triggerCheck, "triggerCheck");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conditionStore, "conditionStore");
        if (triggerCheck.getTriggerStatus() == 2) {
            return false;
        }
        if (triggerCheck.getTriggerStatus() != 1 && triggerCheck.getTriggerStatus() != 1) {
            return false;
        }
        return true;
    }
}
