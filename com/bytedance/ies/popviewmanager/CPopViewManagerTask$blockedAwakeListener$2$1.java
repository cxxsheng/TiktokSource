package com.bytedance.ies.popviewmanager;

import X.C19527511Li;
import X.InterfaceC19823612aV;
import kotlin.jvm.internal.ALambdaS870S0100000_39;

/* loaded from: classes35.dex */
public final class CPopViewManagerTask$blockedAwakeListener$2$1 implements InterfaceC19823612aV {
    public final /* synthetic */ CPopViewManagerTask LIZ;

    @Override // X.InterfaceC19823612aV
    public final void LIZ() {
        if (this.LIZ.q.compareAndSet(2, 0)) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this.LIZ, 383));
            this.LIZ.LJIIL();
            this.LIZ.LJIILIIL();
        }
    }

    public CPopViewManagerTask$blockedAwakeListener$2$1(CPopViewManagerTask cPopViewManagerTask) {
        this.LIZ = cPopViewManagerTask;
    }
}
