package com.ss.android.ugc.aweme.c2feed.component;

import X.C098S;
import X.C1328480kZ9;
import X.C1690660tzJ;
import X.C18MR;
import X.C2205931BFc;
import X.C566090M2a;
import X.InterfaceC1659530tB6;
import X.InterfaceC1659860tBd;
import X.InterfaceC1669210tQi;
import X.InterfaceC1670850tTM;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutStyleExp;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedPreviewObserveComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8787m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public ViewPropertyAnimator q;
    public ViewPropertyAnimator r;
    public ObjectAnimator s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPreviewObserveComponent";
    }

    public final C2PreviewViewModel LJLJI() {
        return (C2PreviewViewModel) this.j.getValue();
    }

    public final View LJLJJLL() {
        return (View) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1659860tBd.class, (C2205931BFc) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1670850tTM.class, (C2205931BFc) this.k.getValue());
        }
    }

    public final void LJLL(final View view) {
        ViewPropertyAnimator listener = ((View) this.l.getValue()).animate().alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.03ac
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view2 = view;
                if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.l.getValue());
                }
            }
        });
        listener.start();
        this.r = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPreviewObserveComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 109));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 157));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 162));
        this.f8787m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 158));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, BalanceExecutionNormalLow.ID));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 159));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 161));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Boolean boolValueOf;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C2PreviewViewModel c2PreviewViewModelLJLJI = LJLJI();
        if (c2PreviewViewModelLJLJI != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLJLJI.bl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            if (params.LIZ == 4) {
                C2PreviewViewModel c2PreviewViewModelLJLJI2 = LJLJI();
                if (c2PreviewViewModelLJLJI2 != null && (mutableLiveData2 = c2PreviewViewModelLJLJI2.n) != null) {
                    mutableLiveData2.setValue(PreviewModeGesture.SWITCH_BOTTOM_TAB.INSTANCE);
                    return;
                }
                return;
            }
            C2PreviewViewModel c2PreviewViewModelLJLJI3 = LJLJI();
            if (c2PreviewViewModelLJLJI3 == null || (mutableLiveData = c2PreviewViewModelLJLJI3.n) == null) {
                return;
            }
            mutableLiveData.setValue(PreviewModeGesture.HANDLE_PAUSE.INSTANCE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Boolean boolValueOf;
        C2PreviewViewModel c2PreviewViewModelLJLJI;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C2PreviewViewModel c2PreviewViewModelLJLJI2 = LJLJI();
        if (c2PreviewViewModelLJLJI2 != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLJLJI2.bl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            if (params.LIZ == 4) {
                C2PreviewViewModel c2PreviewViewModelLJLJI3 = LJLJI();
                if (c2PreviewViewModelLJLJI3 != null && (mutableLiveData2 = c2PreviewViewModelLJLJI3.n) != null) {
                    mutableLiveData2.setValue(PreviewModeGesture.SWITCH_BOTTOM_TAB.INSTANCE);
                    return;
                }
                return;
            }
            if (params.LIZIZ == 1 || (c2PreviewViewModelLJLJI = LJLJI()) == null || (mutableLiveData = c2PreviewViewModelLJLJI.n) == null) {
                return;
            }
            mutableLiveData.setValue(PreviewModeGesture.HANDLE_RESUME.INSTANCE);
        }
    }

    public static void LJLJL(View view, boolean z) {
        DmtStatusView dmtStatusView;
        C566090M2a c566090M2a;
        if (view != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vli)) != null && (dmtStatusView instanceof C566090M2a) && (c566090M2a = (C566090M2a) dmtStatusView) != null) {
            c566090M2a.g = z;
            View view2 = (View) ((ArrayList) c566090M2a.a).get(2);
            if (view2 instanceof DmtDefaultView) {
                ((DmtDefaultView) view2).A = z;
            }
        }
    }

    public final void LJL(PreviewState previewState, View view) {
        float f;
        View view2 = (View) this.l.getValue();
        view2.setAlpha(1.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3_3_res_0x7f0ac4ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
                f = 1.1363636f;
            } else {
                f = 1.0869565f;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(f);
        }
        ViewPropertyAnimator viewPropertyAnimator = this.r;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        LJLIL(view, (View) this.l.getValue());
    }

    public final void LJLIL(View view, View view2) {
        ViewGroup viewGroup;
        ViewParent parent;
        ViewGroup viewGroup2;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && viewGroup.indexOfChild(view2) == -1) {
            if (view2 != null && (parent = view2.getParent()) != null && (parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view2);
            }
            viewGroup.addView(view2);
        }
    }

    public final void LJJZ(PreviewState previewState, View view) {
        View view2 = (View) this.p.getValue();
        if (C18MR.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()] == 1) {
            if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29000000"));
            } else {
                view2.setBackground(null);
            }
        }
        view2.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimator = this.q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        LJLIL(view, (View) this.p.getValue());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        LifecycleCoroutineScope lifecycleScope;
        Fragment fragment = getFragment();
        if (fragment != null) {
            view2 = fragment.getView();
        } else {
            view2 = null;
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment2)) != null) {
            lifecycleScope.launchWhenCreated(new FeedPreviewObserveComponent$observePreviewState$1(this, view2, null));
        }
        Fragment fragment3 = getFragment();
        if (fragment3 != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment3);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1659860tBd.class, (C2205931BFc) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1670850tTM.class, (C2205931BFc) this.k.getValue());
        }
    }
}
