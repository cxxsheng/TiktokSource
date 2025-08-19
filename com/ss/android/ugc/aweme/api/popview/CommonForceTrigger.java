package com.ss.android.ugc.aweme.api.popview;

import X.AbstractC1279570jIG;
import X.C0LNW;
import X.C1BXN;
import X.InterfaceC19822612aL;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;

/* loaded from: classes44.dex */
public abstract class CommonForceTrigger implements ForceTrigger {
    public abstract String LIZ();

    public abstract AbstractC1279570jIG LIZIZ();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.force.ForceTrigger
    public final InterfaceC19822612aL registry() {
        return C1BXN.LIZIZ.LJ(LIZ(), this);
    }
}
