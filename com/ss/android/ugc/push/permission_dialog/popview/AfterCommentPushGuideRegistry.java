package com.ss.android.ugc.push.permission_dialog.popview;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C15E8;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;

@PopViewBusiness(business = "评论后")
@PopViewDescription(description = "评论后打开通知弹窗")
/* loaded from: classes33.dex */
public final class AfterCommentPushGuideRegistry implements IPizzaPopViewRegistry {
    public static final AfterCommentPushGuideRegistry LIZ = new AfterCommentPushGuideRegistry();

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_out_notify_guide";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "AfterCommentPushGuideRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 1;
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
        return AfterCommentPushGuideTrigger.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C15E8();
    }
}
