package com.ss.android.ugc.aweme.compliance.protection.teenrecommend;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "首次完成未成年人友好内容推荐")
/* loaded from: classes22.dex */
public final class FirstTimeTeenRecommendTrigger implements Trigger {
    public static final FirstTimeTeenRecommendTrigger LIZ = new FirstTimeTeenRecommendTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
