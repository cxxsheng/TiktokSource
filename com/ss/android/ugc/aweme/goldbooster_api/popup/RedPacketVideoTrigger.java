package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes21.dex */
public final class RedPacketVideoTrigger implements Trigger {
    public static final RedPacketVideoTrigger LIZ = new RedPacketVideoTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
