package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control;

import X.C09FV;
import X.C1693110u3G;
import X.C1698990uCk;
import X.C2383509Fm;
import X.C2384309Fu;
import Y.AObjectS144S0100000_4;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.payment.util.TagType;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class SeriesTopLabelPresenter extends C09FV {
    public final DuxTextView c0() {
        return (DuxTextView) T(R.id.n6z);
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        StateFlow<C2384309Fu> stateFlow;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null && (mutableLiveData = holderRootVMU.b) != null) {
            X(mutableLiveData, new AObjectS144S0100000_4(this, 238));
        }
        HolderRootVM holderRootVMU2 = U();
        MutableLiveData<Boolean> mutableLiveData2 = null;
        if (holderRootVMU2 != null && (stateFlow = holderRootVMU2.e) != null) {
            Z(stateFlow, new SeriesTopLabelPresenter$onBindInner$2(this, null));
        }
        HolderRootVM holderRootVMU3 = U();
        if (holderRootVMU3 != null) {
            mutableLiveData2 = holderRootVMU3.c;
        }
        X(mutableLiveData2, new AObjectS144S0100000_4(this, 239));
    }

    public static void b0(DuxTextView duxTextView, Aweme aweme) {
        if (aweme != null && C1693110u3G.LIZIZ.LJ(aweme) != TagType.VIP.getValue()) {
            C1698990uCk.LIZIZ().LIZLLL(duxTextView, aweme);
        } else {
            if (duxTextView == null) {
                return;
            }
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }
}
