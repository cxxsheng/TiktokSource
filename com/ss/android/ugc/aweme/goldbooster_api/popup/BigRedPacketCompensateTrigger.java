package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes19.dex */
public final class BigRedPacketCompensateTrigger implements Trigger {
    public static final BigRedPacketCompensateTrigger LIZ = new BigRedPacketCompensateTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
