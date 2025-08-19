package com.ss.android.ugc.aweme.o.oplayer.modules.multispeed;

import X.C1683920toR;
import X.C23529093s;
import Y.AObjectS166S0100000_29;
import android.animation.ObjectAnimator;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OMultiSpeedTipsPresenter extends OBasePlayerPresenter {
    public final C1683920toR b;
    public LottieAnimationView c;
    public ObjectAnimator d;
    public final Lazy e;
    public final AObjectS166S0100000_29 f;

    public final void T() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.d;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.d = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Boolean> qArchLiveData;
        this.a = null;
        C23529093s c23529093s = (C23529093s) this.e.getValue();
        if (c23529093s != null && (qArchLiveData = c23529093s.o) != null) {
            qArchLiveData.removeObserver(this.f);
        }
        T();
    }

    public OMultiSpeedTipsPresenter(DClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.b = clientConfig.LJIILIIL;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 717));
        this.f = new AObjectS166S0100000_29(this, 169);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<Boolean> qArchLiveData;
        super.onBind(qModel);
        if (this.b == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.ro4).viewNullable();
        this.c = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(-1);
        }
        TextView textView = (TextView) getQuery().find(R.id.ro6).viewNullable();
        if (textView != null) {
            textView.setText(getQContext().context().getString(R.string.__res_0x7f116592, Float.valueOf(2.0f)));
        }
        C23529093s c23529093s = (C23529093s) this.e.getValue();
        if (c23529093s != null && (qArchLiveData = c23529093s.o) != null) {
            qArchLiveData.observeForever(this.f, true);
        }
    }
}
