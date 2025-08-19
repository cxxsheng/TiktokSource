package com.ss.android.ugc.aweme.search.component.ui.input.module;

import X.C03N1;
import X.C1201500hGL;
import X.C1201820hGr;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class AiInputHandleVoiceImageMarginPresenter extends BaseAiInputPresenter {
    public FrameLayout i;
    public View j;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FrameLayout frameLayout;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<InputMode> nextLiveData2;
        View view = getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lxs);
        } else {
            frameLayout = null;
        }
        this.i = frameLayout;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4z9_res_0x7f0ac8c8);
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.h) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new C03N1(new ALambdaS910S0100000_26(this, 483)));
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData = c1201500hGLW.a) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C03N1(new ALambdaS910S0100000_26(this, 484)));
        }
    }
}
