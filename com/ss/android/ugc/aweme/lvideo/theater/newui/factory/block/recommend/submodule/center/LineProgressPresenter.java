package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center;

import X.C09FV;
import X.C2383509Fm;
import Y.AObjectS144S0100000_4;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class LineProgressPresenter extends C09FV {
    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
        LineProgressBar lineProgressBar = (LineProgressBar) getQuery().viewNullable();
        if (lineProgressBar != null) {
            lineProgressBar.onDestroyView();
        }
    }

    public final void b0(boolean z) {
        int i;
        LineProgressBar lineProgressBar = (LineProgressBar) getQuery().viewNullable();
        if (lineProgressBar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            lineProgressBar.setVisibility(i);
            if (z) {
                lineProgressBar.startAnimation();
            } else {
                lineProgressBar.stopAnimation();
            }
        }
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        StateFlow<Boolean> stateFlow;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null && (mutableLiveData = holderRootVMU.l) != null) {
            X(mutableLiveData, new AObjectS144S0100000_4(this, 225));
        }
        HolderRootVM holderRootVMU2 = U();
        if (holderRootVMU2 != null) {
            stateFlow = holderRootVMU2.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new LineProgressPresenter$onBindInner$2(this, null));
    }
}
