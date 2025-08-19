package com.ss.android.ugc.aweme.share.popview;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11EK;
import X.C19821312a8;
import X.InterfaceC781110Udm;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;

@PopViewBusiness(business = "UG")
@PopViewOwner(owner = "UG")
@PopViewDescription(description = "通知权限引导弹窗：UG侧弹窗")
/* loaded from: classes33.dex */
public final class PushPermissionUseUgRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    public static final PushPermissionUseUgRegistry LIZ = new PushPermissionUseUgRegistry();

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_out_notify_guide";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "PushPermissionUseUgRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 3000;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return PublishSuccessPopViewTrigger.LIZ;
    }

    @Override // X.InterfaceC781110Udm
    public final boolean LIZ() {
        return !PushGuidePopViewExperiment.LIZ();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new PushPermissionUseUgTask();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return new C19821312a8("CouponGotDialogRegistry", "ActivityH5Registry", "ChallengeTaskPublishRegistry");
    }
}
