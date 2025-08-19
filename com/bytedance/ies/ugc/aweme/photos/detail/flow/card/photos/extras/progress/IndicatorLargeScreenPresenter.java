package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.progress;

import X.AbstractC1071590dso;
import X.C867203Kh;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class IndicatorLargeScreenPresenter extends AbstractC1071590dso {
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 59), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((LargeScreenPageVM) this.i.getValue()).e.LIZLLL(getOwner(), new C867203Kh(new ALambdaS908S0100000_24(this, 35)));
    }
}
