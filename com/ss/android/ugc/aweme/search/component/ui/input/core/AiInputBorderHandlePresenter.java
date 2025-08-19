package com.ss.android.ugc.aweme.search.component.ui.input.core;

import X.C08RM;
import X.C1182704dC;
import X.C1203170hJ2;
import X.C938603ev;
import Y.AUListenerS223S0200000_26;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputBorderHandlePresenter extends BaseAiInputPresenter {
    public final BaseAiInputConfig i;
    public FrameLayout j;
    public View k;
    public ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public int f12082m;

    public AiInputBorderHandlePresenter(BaseAiInputConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.i = config;
    }

    public final void b0(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ConstraintLayout constraintLayout = this.l;
        ViewGroup.LayoutParams layoutParams = null;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginLayoutParams.bottomMargin, i);
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS223S0200000_26(marginLayoutParams, this, 6));
            valueAnimatorOfInt.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout constraintLayout;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        this.f12082m = QPresenterKt.getActivity(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709d5);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwz);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (frameLayout != null) {
            if (!this.i.getEnableInputBoxBlueStroke()) {
                frameLayout.setBackgroundResource(R.drawable.__res_0x7f085327);
            }
        } else {
            frameLayout = null;
        }
        this.j = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwx);
        if (C08RM.LIZ() || C08RM.LIZIZ()) {
            FrameLayout frameLayout2 = this.j;
            if (frameLayout2 != null) {
                layoutParams = frameLayout2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(-((int) C938603ev.LIZ(14)));
                marginLayoutParams.setMarginEnd(-((int) C938603ev.LIZ(14)));
            }
            FrameLayout frameLayout3 = this.j;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, marginLayoutParams);
            }
            FrameLayout frameLayout4 = this.j;
            if (frameLayout4 != null) {
                frameLayout4.requestLayout();
            }
        }
        if (this.i.getEnableInputBoxBlueStroke()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lww);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            Drawable background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
            if (background != null) {
                background.setAlpha(0);
            }
        }
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.l = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._a_res_0x7f0a0601);
        if ((this.i.getShouldHideDefaultMarginBottom() || C08RM.LIZ() || C08RM.LIZIZ()) && (constraintLayout = this.l) != null) {
            ViewExKt.LIZ(0, constraintLayout);
        }
        C1203170hJ2 c1203170hJ2U = U();
        if (c1203170hJ2U != null && (nextLiveData2 = c1203170hJ2U.b) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C1182704dC(new ALambdaS910S0100000_26(this, 453)));
        }
        C1203170hJ2 c1203170hJ2U2 = U();
        if (c1203170hJ2U2 != null && (nextLiveData = c1203170hJ2U2.c) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C1182704dC(new ALambdaS910S0100000_26(this, 454)));
        }
    }
}
