package com.ss.android.ugc.aweme.o.oplayer.modules.physical;

import X.C2336008yp;
import X.C2336108yq;
import X.C23528093r;
import X.C23529093s;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class OPhysicalTipPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 604));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 601));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 603));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 602));
    public Job e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<C23528093r> qArchLiveData;
        MutableLiveData<C2336108yq> mutableLiveData;
        ((LottieAnimationView) this.c.getValue()).setAnimation(R.raw.oplayer_default_top_volume_tip);
        ((LottieAnimationView) this.b.getValue()).setAnimation(R.raw.oplayer_default_top_brightness_tip);
        C23529093s c23529093s = (C23529093s) this.a.getValue();
        if (c23529093s != null && (mutableLiveData = c23529093s.u) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C2336008yp(new ALambdaS888S0100000_4(this, 611)));
        }
        C23529093s c23529093s2 = (C23529093s) this.a.getValue();
        if (c23529093s2 != null && (qArchLiveData = c23529093s2.r) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C2336008yp(new ALambdaS888S0100000_4(this, 612)));
        }
    }
}
