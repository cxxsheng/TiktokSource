package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical;

import X.C2336108yq;
import X.C23528093r;
import X.C23529093s;
import X.C956003hj;
import android.widget.ProgressBar;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalArea;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes45.dex */
public final class OLandscapeBrightnessTipPresenter extends BasePhysicalTipPresenter {
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 428));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11108m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 333));

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.BasePhysicalTipPresenter
    public final boolean e0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.BasePhysicalTipPresenter
    public final LottieAnimationView d0() {
        return (LottieAnimationView) this.f11108m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.BasePhysicalTipPresenter
    public final ProgressBar f0() {
        return (ProgressBar) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.BasePhysicalTipPresenter, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        QArchLiveData<OPhysicalArea> qArchLiveData;
        QArchLiveData<C23528093r> qArchLiveData2;
        MutableLiveData<C2336108yq> mutableLiveData;
        super.Z();
        ((LottieAnimationView) this.f11108m.getValue()).setAnimation(R.raw.oplayer_default_top_brightness_tip);
        C23529093s c23529093sB0 = b0();
        if (c23529093sB0 != null && (mutableLiveData = c23529093sB0.u) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C956003hj(new ALambdaS888S0100000_4(this, 522)));
        }
        C23529093s c23529093sB02 = b0();
        if (c23529093sB02 != null && (qArchLiveData2 = c23529093sB02.r) != null) {
            qArchLiveData2.observe(getQContext().lifecycleOwner(), new C956003hj(new ALambdaS888S0100000_4(this, 523)));
        }
        C23529093s c23529093sB03 = b0();
        if (c23529093sB03 != null && (qArchLiveData = c23529093sB03.s) != null) {
            qArchLiveData.observe(QPresenterKt.getActivity(this), new C956003hj(new ALambdaS888S0100000_4(this, 524)));
        }
    }
}
