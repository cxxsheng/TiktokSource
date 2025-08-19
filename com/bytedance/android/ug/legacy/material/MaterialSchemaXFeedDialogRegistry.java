package com.bytedance.android.ug.legacy.material;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C1115410f1U;
import X.C11EK;
import X.C19822912aO;
import com.bytedance.android.ug.legacy.material.settings.XFeedTrigger;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;

@PopViewBusiness(business = "UG")
@PopViewOwner(owner = "lishuai.efls")
@PopViewDescription(description = "素材承接弹窗、Feed切换触发")
/* loaded from: classes33.dex */
public final class MaterialSchemaXFeedDialogRegistry implements IPizzaPopViewRegistry {
    public static final MaterialSchemaXFeedDialogRegistry LIZ = new MaterialSchemaXFeedDialogRegistry();

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        return "dialog_material_ab_lynx_popup";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        return "MaterialSchemaXFeedDialogRegistry";
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 120;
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
        return XFeedTrigger.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C1115410f1U(XFeedTrigger.LIZ);
    }
}
