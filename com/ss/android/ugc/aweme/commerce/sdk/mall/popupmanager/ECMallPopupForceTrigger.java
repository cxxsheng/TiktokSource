package com.ss.android.ugc.aweme.commerce.sdk.mall.popupmanager;

import X.C0LNW;
import X.C19772012Hj;
import X.InterfaceC19822612aL;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;
import kotlin.jvm.internal.Intrinsics;

@TriggerDescription(description = "商城弹窗")
@TriggerIdentify(identify = TriggerIdentifyValue.HOMEPAGE_MALL_DIALOG_SHOW)
/* loaded from: classes35.dex */
public final class ECMallPopupForceTrigger implements ForceTrigger {
    public final C19772012Hj LIZ;

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.force.ForceTrigger
    public final InterfaceC19822612aL registry() {
        return new ECMallPopupForcePopViewRegistry(this.LIZ);
    }

    public ECMallPopupForceTrigger(C19772012Hj manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
    }
}
