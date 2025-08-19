package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C01AF;
import X.C1115670f1u;
import X.C11ED;
import X.C11EK;
import X.InterfaceC781110Udm;
import android.app.Activity;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "安全")
@PopViewOwner(owner = "未成年人")
@PopViewDescription(description = "未成年人弹窗、冷启")
/* loaded from: classes44.dex */
public final class TeenagerDialogColdBootRegistry implements IPizzaPopViewRegistry, InterfaceC781110Udm {
    public final WeakReference<Activity> LIZ;

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_teenager_popup";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "TeenagerDialogRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 300;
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
        if (C01AF.LIZ() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C1115670f1u(this.LIZ, ShowTeenDialogFrom.EnterHomeTrigger);
    }

    public TeenagerDialogColdBootRegistry(WeakReference<Activity> activityReference) {
        Intrinsics.checkNotNullParameter(activityReference, "activityReference");
        this.LIZ = activityReference;
    }
}
