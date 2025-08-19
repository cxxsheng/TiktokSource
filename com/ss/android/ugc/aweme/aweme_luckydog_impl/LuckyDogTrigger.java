package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "激励SDK的弹窗")
/* loaded from: classes33.dex */
public final class LuckyDogTrigger implements Trigger {
    public static final LuckyDogTrigger LIZ = new LuckyDogTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
