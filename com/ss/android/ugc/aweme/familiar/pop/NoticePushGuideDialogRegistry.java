package com.ss.android.ugc.aweme.familiar.pop;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C15EB;
import X.InterfaceC781110Udm;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFeedPageSelected;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;

@PopViewBusiness(business = "社交")
@PopViewOwner(owner = "chenhong.kb")
@PopViewDescription(description = "引导打开站外push弹窗")
/* loaded from: classes33.dex */
public final class NoticePushGuideDialogRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    public static final NoticePushGuideDialogRegistry LIZ = new NoticePushGuideDialogRegistry();

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_out_notify_guide";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "NoticePushGuideDialogRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 20000;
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
        return FamiliarFeedPageSelected.LIZ;
    }

    @Override // X.InterfaceC781110Udm
    public final boolean LIZ() {
        return !PushGuidePopViewExperiment.LIZ();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C15EB();
    }
}
