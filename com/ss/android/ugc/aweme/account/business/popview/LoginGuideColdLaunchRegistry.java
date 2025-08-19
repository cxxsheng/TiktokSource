package com.ss.android.ugc.aweme.account.business.popview;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.InterfaceC781110Udm;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;

@PopViewBusiness(business = "登录")
@PopViewDescription(description = "引导登录弹窗，冷启")
/* loaded from: classes33.dex */
public final class LoginGuideColdLaunchRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_account_coldstart_login_guide";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "LoginGuideColdLaunchRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 700;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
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
        return new BaseOneKeyLoginGuideTask();
    }
}
