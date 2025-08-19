package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control;

import X.C09FV;
import X.C1684710tpi;
import X.C1693080u3D;
import X.C2383509Fm;
import Y.AObjectS144S0100000_4;
import android.graphics.Bitmap;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class PreviewTimePresenter extends C09FV {
    public final String d = "试看结束";
    public final String e = "观看结束";

    public final DuxTextView b0() {
        return (DuxTextView) T(R.id.n6p);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
        DuxTextView duxTextViewB0 = b0();
        if (duxTextViewB0 != null) {
            duxTextViewB0.setVisibility(8);
        }
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        MutableLiveData<Boolean> mutableLiveData;
        StateFlow<Boolean> stateFlow;
        MutableLiveData<Long> mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3;
        MutableLiveData<Long> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        Aweme aweme;
        MutableLiveData mutableLiveData6;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null && (mutableLiveData6 = holderRootVMU.b) != null) {
            X(mutableLiveData6, new AObjectS144S0100000_4(this, 235));
        }
        HolderRootVM holderRootVMU2 = U();
        MutableLiveData<Pair<C1684710tpi, Bitmap>> mutableLiveData7 = null;
        if (holderRootVMU2 != null) {
            mutableLiveData = holderRootVMU2.c;
        } else {
            mutableLiveData = null;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 236));
        HolderRootVM holderRootVMU3 = U();
        if (holderRootVMU3 != null) {
            stateFlow = holderRootVMU3.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new PreviewTimePresenter$onBindInner$3(this, null));
        HolderRootVM holderRootVMU4 = U();
        if (holderRootVMU4 != null) {
            mutableLiveData2 = holderRootVMU4.j;
        } else {
            mutableLiveData2 = null;
        }
        X(mutableLiveData2, new AObjectS144S0100000_4(this, 237));
        C2383509Fm c2383509Fm = this.b;
        if (c2383509Fm != null && (aweme = c2383509Fm.b) != null && C1693080u3D.LJIIJ(aweme)) {
            DuxTextView duxTextViewB0 = b0();
            if (duxTextViewB0 != null) {
                duxTextViewB0.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0843eb));
            }
        } else {
            DuxTextView duxTextViewB02 = b0();
            if (duxTextViewB02 != null) {
                duxTextViewB02.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f084401));
            }
        }
        HolderRootVM holderRootVMU5 = U();
        if (holderRootVMU5 != null) {
            mutableLiveData3 = holderRootVMU5.p;
        } else {
            mutableLiveData3 = null;
        }
        X(mutableLiveData3, new AObjectS144S0100000_4(this, ReportExperiment.MASK_REPORT));
        HolderRootVM holderRootVMU6 = U();
        if (holderRootVMU6 != null) {
            mutableLiveData4 = holderRootVMU6.q;
        } else {
            mutableLiveData4 = null;
        }
        X(mutableLiveData4, new AObjectS144S0100000_4(this, 241));
        HolderRootVM holderRootVMU7 = U();
        if (holderRootVMU7 != null) {
            mutableLiveData5 = holderRootVMU7.r;
        } else {
            mutableLiveData5 = null;
        }
        X(mutableLiveData5, new AObjectS144S0100000_4(this, 242));
        HolderRootVM holderRootVMU8 = U();
        if (holderRootVMU8 != null) {
            mutableLiveData7 = holderRootVMU8.s;
        }
        X(mutableLiveData7, new AObjectS144S0100000_4(this, 243));
    }
}
