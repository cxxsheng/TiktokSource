package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.root;

import X.C09FV;
import X.C2383509Fm;
import Y.AObjectS144S0100000_4;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class LVRecommendCardMobPresenter extends C09FV {
    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        StateFlow<Boolean> stateFlow;
        QLiveData<Boolean> qLiveData;
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        MutableLiveData<Boolean> mutableLiveData = null;
        if (holderRootVMU != null) {
            stateFlow = holderRootVMU.i;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new LVRecommendCardMobPresenter$onBindInner$1(this, null));
        HolderRootVM holderRootVMU2 = U();
        if (holderRootVMU2 != null) {
            qLiveData = holderRootVMU2.f11153t;
        } else {
            qLiveData = null;
        }
        AObjectS144S0100000_4 aObjectS144S0100000_4 = new AObjectS144S0100000_4(this, 230);
        C2383509Fm c2383509Fm = this.b;
        if (c2383509Fm != null && (lifecycleOwner = c2383509Fm.j) != null && qLiveData != null) {
            qLiveData.observe(lifecycleOwner, aObjectS144S0100000_4);
        }
        HolderRootVM holderRootVMU3 = U();
        if (holderRootVMU3 != null) {
            mutableLiveData = holderRootVMU3.c;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 231));
    }
}
