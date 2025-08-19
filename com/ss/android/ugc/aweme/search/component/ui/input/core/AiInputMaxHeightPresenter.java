package com.ss.android.ugc.aweme.search.component.ui.input.core;

import X.C0K2L;
import X.C1201500hGL;
import X.C1202650hIC;
import X.C1202670hIE;
import X.C1203040hIp;
import X.C938603ev;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputMaxHeightPresenter extends BaseAiInputPresenter {
    public SearchEditText i;

    public final void b0() {
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<Integer> nextLiveData5;
        NextLiveData<Boolean> nextLiveData6;
        NextLiveData<Integer> nextLiveData7;
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX != null && (nextLiveData6 = c1202670hIEX.n) != null && Intrinsics.areEqual(nextLiveData6.getValue(), Boolean.TRUE)) {
            C1202650hIC c1202650hICZ = Z();
            if (c1202650hICZ != null && (nextLiveData7 = c1202650hICZ.k) != null) {
                nextLiveData7.setValue(Integer.valueOf((int) C938603ev.LIZ(75)));
                return;
            }
            return;
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (nextLiveData4 = c1203040hIpV.a) != null && Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.TRUE)) {
            C1202650hIC c1202650hICZ2 = Z();
            if (c1202650hICZ2 != null && (nextLiveData5 = c1202650hICZ2.k) != null) {
                nextLiveData5.setValue(Integer.valueOf((int) (UIUtils.getScreenHeight(QPresenterKt.getActivity(this)) * 0.08d)));
                return;
            }
            return;
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData2 = c1201500hGLW.a) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE)) {
            C1202650hIC c1202650hICZ3 = Z();
            if (c1202650hICZ3 != null && (nextLiveData3 = c1202650hICZ3.k) != null) {
                nextLiveData3.setValue(Integer.valueOf(QPresenterKt.getActivity(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709c9)));
                return;
            }
            return;
        }
        C1202650hIC c1202650hICZ4 = Z();
        if (c1202650hICZ4 != null && (nextLiveData = c1202650hICZ4.k) != null) {
            nextLiveData.setValue(Integer.valueOf((int) C938603ev.LIZ(232)));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Integer> nextLiveData4;
        NextLiveData<Unit> nextLiveData5;
        this.i = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData5 = c1202650hICZ.l) != null) {
            nextLiveData5.observe(getQContext().lifecycleOwner(), new C0K2L(new ALambdaS910S0100000_26(this, 460)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData4 = c1202650hICZ2.k) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0K2L(new ALambdaS910S0100000_26(this, 461)));
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (nextLiveData3 = c1203040hIpV.a) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2L(new ALambdaS910S0100000_26(this, 462)));
        }
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX != null && (nextLiveData2 = c1202670hIEX.n) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2L(new ALambdaS910S0100000_26(this, 463)));
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData = c1201500hGLW.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2L(new ALambdaS910S0100000_26(this, 464)));
        }
        b0();
    }
}
