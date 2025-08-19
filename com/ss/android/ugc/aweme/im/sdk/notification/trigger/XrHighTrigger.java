package com.ss.android.ugc.aweme.im.sdk.notification.trigger;

import X.C0LNW;
import X.InterfaceC19822612aL;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;

/* loaded from: classes44.dex */
public final class XrHighTrigger implements ForceTrigger {
    public static final XrHighTrigger LIZ = new XrHighTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.force.ForceTrigger
    public final InterfaceC19822612aL registry() {
        return new XrHighPopViewRegistry();
    }
}
