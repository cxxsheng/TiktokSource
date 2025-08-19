package com.tt.miniapp.guide.judgment;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.guide.entity.GuideCondition;
import com.tt.miniapp.guide.entity.GuideConditionStore;

/* loaded from: classes43.dex */
public interface IConditionJudgment {
    boolean alreadyMatched(GuideCondition.TriggerConditionStruct triggerConditionStruct, BdpAppContext bdpAppContext, GuideConditionStore guideConditionStore);

    int type();
}
