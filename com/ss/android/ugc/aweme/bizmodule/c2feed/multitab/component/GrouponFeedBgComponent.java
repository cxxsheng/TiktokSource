package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C862003Ih;
import X.C982690bZQ;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedBgComponent extends AbstractC982700bZR {
    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        MutableLiveData<Boolean> mutableLiveData;
        NearbyDiamondVM nearbyDiamondVM = this.a.LJIIJ;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.C) != null) {
            mutableLiveData.observe(this.d, new C862003Ih(new ALambdaS907S0100000_23(this, 230)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedBgComponent(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
