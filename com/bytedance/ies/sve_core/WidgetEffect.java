package com.bytedance.ies.sve_core;

import X.C19674211rV;
import X.C19674511rY;
import X.InterfaceC19618211iT;
import X.InterfaceC19673611rP;

/* loaded from: classes35.dex */
public abstract class WidgetEffect extends BaseEffect {
    public C19674211rV b;
    public final Store c;

    public void LIZIZ() {
    }

    public void LIZJ() {
    }

    public WidgetEffect(Store store) {
        super(store);
        this.c = store;
    }

    public final void LIZLLL(InterfaceC19618211iT interfaceC19618211iT) {
        InterfaceC19673611rP<?> interfaceC19673611rP;
        C19674211rV c19674211rV = this.b;
        if (c19674211rV != null && (interfaceC19673611rP = c19674211rV.LIZ) != null) {
            interfaceC19673611rP.sendIntent(new C19674511rY(interfaceC19618211iT));
        }
    }
}
