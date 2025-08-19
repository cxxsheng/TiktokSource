package com.ss.android.ugc.aweme.deeplink.ab;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11EK;
import X.C19822912aO;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;

@PopViewBusiness(business = "UG")
@PopViewDescription(description = "素材AB承接弹窗、热启")
/* loaded from: classes33.dex */
public final class MaterialAbLynxDialogAppForegroundRegistry implements IPizzaPopViewRegistry {
    public static final MaterialAbLynxDialogAppForegroundRegistry LIZ = new MaterialAbLynxDialogAppForegroundRegistry();

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_material_ab_lynx_popup";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "MaterialAbLynxDialogAppForegroundRegistry";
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
        return AppForegroundTrigger.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new MaterialAbLynxDialogTask();
    }
}
