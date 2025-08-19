package com.bytedance.ies.popviewmanager;

import X.C19527511Li;
import X.InterfaceC19823712aW;
import kotlin.jvm.internal.ALambdaS870S0100000_39;

/* loaded from: classes35.dex */
public final class CPopViewManagerTask$waitingAwakeListener$2$1 implements InterfaceC19823712aW {
    public final /* synthetic */ CPopViewManagerTask LIZ;

    @Override // X.InterfaceC19823712aW
    public final void LIZ() {
        if (this.LIZ.q.compareAndSet(1, 0)) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this.LIZ, 414));
            this.LIZ.LJIIL();
            this.LIZ.LJIILIIL();
        }
    }

    public CPopViewManagerTask$waitingAwakeListener$2$1(CPopViewManagerTask cPopViewManagerTask) {
        this.LIZ = cPopViewManagerTask;
    }
}
