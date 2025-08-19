package com.ss.android.ugc.aweme.search.component.ui.input.alter;

import X.C04DI;
import X.C1202650hIC;
import Y.ACListenerS50S0100000_13;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class AiInputAlterAreaPresenter extends BaseAiInputPresenter {
    public FrameLayout i;
    public final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 400));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<Unit> nextLiveData3;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._d_res_0x7f0a0604);
        this.i = frameLayout;
        if (frameLayout != null) {
            frameLayout.addView((View) this.l.getValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.l.getValue(), new ACListenerS50S0100000_13(this, 236));
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData3 = c1202650hICZ.s) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C04DI(new ALambdaS897S0100000_13(this, 635)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData2 = c1202650hICZ2.f3063t) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C04DI(new ALambdaS897S0100000_13(this, 636)));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData = c1202650hICZ3.o) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C04DI(new ALambdaS897S0100000_13(this, 637)));
        }
    }
}
