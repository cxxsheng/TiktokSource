package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom;

import X.C098S;
import X.C1225190hsY;
import X.C513950Jyw;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedFixedPanelAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS96S0110000_26;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DPPBottomAreaPresenter extends C1225190hsY {
    public static final int x = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public DetailPagePanelLayout f9866t;
    public View u;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(314));
    public ViewPropertyAnimator w;

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        DetailPagePanelLayout detailPagePanelLayout;
        Boolean boolValueOf;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        QArchLiveData<Integer> qArchLiveData5;
        super.LJJJJJL(qModel);
        View viewLJJJJLI = LJJJJLI(R.id.fz9);
        if (viewLJJJJLI instanceof DetailPagePanelLayout) {
            detailPagePanelLayout = (DetailPagePanelLayout) viewLJJJJLI;
        } else {
            detailPagePanelLayout = null;
        }
        this.f9866t = detailPagePanelLayout;
        this.u = LJJJJLI(R.id.fz8);
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL == null) {
            return;
        }
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams != null) {
            boolValueOf = Boolean.valueOf(detailPagePanelParams.f9845m);
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        View view = this.s;
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        if (DetailPagePanelC2FeedFixedPanelAB.LIZ()) {
            LJJJLL(true, false);
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData5 = detailPagePanelViewModelLJJJJZ.h) != null) {
                qArchLiveData5.observe(fragmentLJJJJLL, new C513950Jyw(new ALambdaS910S0100000_26(this, 165)));
                return;
            }
            return;
        }
        if (DetailPagePanelC2FeedEnableFollowAB.LIZ()) {
            LJJJLL(true, false);
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData4 = detailPagePanelViewModelLJJJJZ2.j) != null) {
                qArchLiveData4.observe(fragmentLJJJJLL, new C513950Jyw(new ALambdaS910S0100000_26(this, 166)));
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ3 == null || (qArchLiveData3 = detailPagePanelViewModelLJJJJZ3.k) == null) {
                return;
            }
            qArchLiveData3.observe(fragmentLJJJJLL, new C513950Jyw(new ALambdaS910S0100000_26(this, 167)));
            return;
        }
        LJJJLL(true, false);
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ4 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ4 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ4.d) != null) {
            qArchLiveData2.observe(fragmentLJJJJLL, new C513950Jyw(new ALambdaS96S0110000_26(zLIZIZ, this, 1)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ5 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ5 == null || (qArchLiveData = detailPagePanelViewModelLJJJJZ5.i) == null) {
            return;
        }
        qArchLiveData.observe(fragmentLJJJJLL, new C513950Jyw(new ALambdaS96S0110000_26(zLIZIZ, this, 2)));
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Fragment fragment;
        View view;
        super.mustBind(qModel, qUIManager);
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams != null && (fragment = detailPagePanelParams.a) != null && (view = fragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oay);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJJJLL(boolean z, boolean z2) {
        QArchLiveData<Pair<Boolean, View>> qArchLiveData;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData2;
        Pair<Boolean, View> value;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData3;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData4;
        Pair<Boolean, View> value2;
        final View view = this.s;
        if (view == null) {
            return;
        }
        if (z) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData4 = detailPagePanelViewModelLJJJJZ.p) != null && (value2 = qArchLiveData4.getValue()) != null && value2.getFirst().booleanValue()) {
                return;
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ2.p) != null) {
                qArchLiveData3.setValue(TuplesKt.to(Boolean.TRUE, view));
            }
            ViewPropertyAnimator viewPropertyAnimator = this.w;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            this.w = null;
            if (view.getVisibility() != 0) {
                view.setVisibility(0);
            }
            if (z2) {
                view.setAlpha(0.0f);
                ViewPropertyAnimator interpolator = view.animate().alpha(1.0f).setDuration(160L).setInterpolator((Interpolator) this.v.getValue());
                this.w = interpolator;
                if (interpolator == null) {
                    return;
                }
                interpolator.start();
                return;
            }
            view.setAlpha(1.0f);
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ3.p) != null && (value = qArchLiveData2.getValue()) != null && !value.getFirst().booleanValue()) {
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ4 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ4 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ4.p) != null) {
            qArchLiveData.setValue(TuplesKt.to(Boolean.FALSE, view));
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.w;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        this.w = null;
        if (z2) {
            view.setAlpha(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().alpha(0.0f).setDuration(160L).setInterpolator((Interpolator) this.v.getValue()).withEndAction(new Runnable() { // from class: X.0hsk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.setVisibility(4);
                }
            });
            this.w = viewPropertyAnimatorWithEndAction;
            if (viewPropertyAnimatorWithEndAction == null) {
                return;
            }
            viewPropertyAnimatorWithEndAction.start();
            return;
        }
        if (view.getVisibility() == 4) {
            return;
        }
        view.setVisibility(4);
        view.setAlpha(0.0f);
    }
}
