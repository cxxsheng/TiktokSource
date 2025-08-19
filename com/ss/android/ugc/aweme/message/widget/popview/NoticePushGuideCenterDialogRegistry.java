package com.ss.android.ugc.aweme.message.widget.popview;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C15EC;
import X.C19823312aS;
import X.InterfaceC781110Udm;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.im.abtest.AbTestOpenPushPopupWindow;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;

@PopViewBusiness(business = "社交")
@PopViewOwner(owner = "zhuzhiping.lyonz")
@PopViewDescription(description = "引导打开站外Push中心弹窗")
/* loaded from: classes33.dex */
public final class NoticePushGuideCenterDialogRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    public static final NoticePushGuideCenterDialogRegistry LIZ = new NoticePushGuideCenterDialogRegistry();

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_out_notify_guide";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "PushGuideCenterDialogRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 50000;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return MessagePopViewTrigger.LIZ;
    }

    @Override // X.InterfaceC781110Udm
    public final boolean LIZ() {
        return !PushGuidePopViewExperiment.LIZ();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C15EC();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        if (AbTestOpenPushPopupWindow.LIZ()) {
            return C11ED.LIZJ;
        }
        return C19823312aS.LIZ;
    }
}
