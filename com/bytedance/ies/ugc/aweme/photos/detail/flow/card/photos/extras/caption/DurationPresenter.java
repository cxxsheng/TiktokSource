package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption;

import X.AbstractC1071590dso;
import X.C1075030dyM;
import X.C866903Ke;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class DurationPresenter extends AbstractC1071590dso {
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 55), null);
    public long j = -1;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.j = -1L;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1075030dyM) this.i.getValue()).c.LJFF(getOwner(), new C866903Ke(new ALambdaS908S0100000_24(this, 33)));
    }
}
