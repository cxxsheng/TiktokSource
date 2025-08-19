package com.ss.android.ugc.aweme.c2recommend.entrance.guide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入推荐双列的时机")
/* loaded from: classes33.dex */
public final class C2RecommendTrigger implements Trigger {
    public static final C2RecommendTrigger LIZ = new C2RecommendTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
