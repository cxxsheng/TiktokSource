package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.C11EK;
import X.InterfaceC19822612aL;
import X.InterfaceC856540Xc9;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.triggerbarrier.Block;

@PopViewBusiness(business = "inner_push")
@PopViewDescription(description = "站内横幅-高优")
/* loaded from: classes44.dex */
public final class InnerPushHighPopViewRegistry implements InterfaceC19822612aL {
    public final C11EK barrierCondition = Block.INSTANCE;

    @Override // X.InterfaceC19822612aL
    public String getId() {
        return "inner_push_high";
    }

    @Override // X.InterfaceC19822612aL
    public C11EK getBarrierCondition() {
        return this.barrierCondition;
    }

    @Override // X.InterfaceC19822612aL
    public InterfaceC856540Xc9 getTask() {
        return new InnerPushHighPopViewTask();
    }
}
