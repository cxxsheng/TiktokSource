package com.ss.android.ugc.campaign.popup.gold;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes6.dex */
public final class NormalGoldTrigger implements Trigger {
    public static final NormalGoldTrigger LIZ = new NormalGoldTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
