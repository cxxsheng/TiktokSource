package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11EK;
import X.C19822912aO;
import X.InterfaceC781110Udm;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;

@PopViewBusiness(business = "login")
@PopViewOwner(owner = "yangcihang.ych")
@PopViewDescription(description = "强制登录弹窗")
/* loaded from: classes33.dex */
public final class ForceLoginColdBootRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_account_force_login_guide";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "ForceLoginColdBootRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 104;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C19822912aO.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return EnterHomeTrigger.LIZ;
    }

    @Override // X.InterfaceC781110Udm
    public final boolean LIZ() {
        return !AccountLoginPanelAccessPanelManagerExperiment.LIZ();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new ForceLoginTask();
    }
}
