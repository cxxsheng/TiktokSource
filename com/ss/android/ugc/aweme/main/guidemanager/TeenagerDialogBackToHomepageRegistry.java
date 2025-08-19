package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C01AF;
import X.C11ED;
import X.C11EK;
import X.InterfaceC781110Udm;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;

@PopViewBusiness(business = "安全")
@PopViewOwner(owner = "未成年人")
@PopViewDescription(description = "未成年人弹窗、切换进视频Tab(非首次)")
/* loaded from: classes44.dex */
public final class TeenagerDialogBackToHomepageRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    public TeenagerDialogBackToHomepageRegistry() {
        throw null;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_teenager_popup";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return null;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 0;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return null;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return null;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // X.InterfaceC781110Udm
    public final boolean LIZ() {
        if (C01AF.LIZ() == 0) {
            return true;
        }
        return false;
    }
}
