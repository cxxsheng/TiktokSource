package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C783350UhO;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.WaitShowAndBlock;

@PopViewBusiness(business = "inner_push")
@PopViewDescription(description = "站内横幅-低优")
/* loaded from: classes33.dex */
public final class InnerPushLowPopViewRegistry implements IPizzaPopViewRegistry {
    public final C11EK barrierCondition = WaitShowAndBlock.INSTANCE;

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public String getComponentId() {
        return "dialog_inner_push_forpupup";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public int getPriority() {
        return 1000;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public C11EK getBarrierCondition() {
        return this.barrierCondition;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public Trigger getTrigger() {
        return InnerPushLowTrigger.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public String getId() {
        return C783350UhO.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public AbstractC856610XcG getTask() {
        return new InnerPushLowPopViewTask();
    }
}
