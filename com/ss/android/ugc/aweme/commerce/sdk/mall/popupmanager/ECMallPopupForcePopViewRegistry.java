package com.ss.android.ugc.aweme.commerce.sdk.mall.popupmanager;

import X.C11EK;
import X.C19772012Hj;
import X.C19772212Hl;
import X.InterfaceC856540Xc9;
import com.bytedance.ies.popviewmanager.IPizzaForcePopViewRegistry;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ECMallPopupForcePopViewRegistry implements IPizzaForcePopViewRegistry {
    public final C19772012Hj LIZ;
    public final C19772212Hl LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.ies.popviewmanager.IPizzaForcePopViewRegistry, X.InterfaceC19822612aL
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaForcePopViewRegistry
    public final String getComponentId() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaForcePopViewRegistry, X.InterfaceC19822612aL
    public final InterfaceC856540Xc9 getTask() {
        C19772212Hl c19772212Hl = this.LIZIZ;
        if (c19772212Hl == null) {
            return new C19772212Hl(this.LIZ);
        }
        return c19772212Hl;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaForcePopViewRegistry, X.InterfaceC19822612aL
    public final String getId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPopupForcePopViewRegistry");
        sb.append('_');
        sb.append(getComponentId());
        return StringBuilderCache.release(sb);
    }

    public ECMallPopupForcePopViewRegistry(C19772012Hj manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZIZ = new C19772212Hl(manager);
        this.LIZJ = "dialog_homepage_mall_popup";
    }
}
