package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.C0LNW;
import X.InterfaceC19822612aL;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;

/* loaded from: classes44.dex */
public final class InnerPushHighTrigger implements ForceTrigger {
    public static final InnerPushHighTrigger INSTANCE = new InnerPushHighTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.force.ForceTrigger
    public InterfaceC19822612aL registry() {
        return new InnerPushHighPopViewRegistry();
    }
}
