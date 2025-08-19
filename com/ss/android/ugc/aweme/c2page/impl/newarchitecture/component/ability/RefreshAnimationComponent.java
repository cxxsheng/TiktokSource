package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.ability;

import X.C06SV;
import X.C1B8J;
import X.C1BTA;
import X.C2204111B8c;
import X.C2205981BFh;
import X.C2205991BFi;
import X.InterfaceC202449143g;
import X.InterfaceC2206011BFk;
import Y.AObjectS80S0200000_24;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedLoadingAnimationOptExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.exp.PreviewAutoRefreshExp;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2AutoRefreshAnimFixSettings;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.ability.RefreshAnimationComponent;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutStyleExp;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBarContainer;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class RefreshAnimationComponent extends C1B8J {
    public FrameLayout b;
    public View c;
    public TextView d;
    public DoubleColorBallAnimationView e;
    public FrameLayout f;
    public View g;
    public DoubleColorBallAnimationView h;
    public boolean i = true;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 234));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 235));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 233));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8810m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 232));

    @Override // X.C1B8J
    public final void onDestroy() {
        Animation animation = (Animation) this.j.getValue();
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = (Animation) this.k.getValue();
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    public final void LJJIIJZLJL() {
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (this.i) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.h;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.stopAnimate();
            }
            Animation animation = (Animation) this.k.getValue();
            if (animation != null && (frameLayout = this.f) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.startAnimation(animation);
            }
        }
    }

    public final void LJJIIZI() {
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        FrameLayout frameLayout2 = this.b;
        if (frameLayout2 != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout2);
        }
        Animation animation = (Animation) this.j.getValue();
        if (animation != null && (frameLayout = this.b) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.startAnimation(animation);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.startAnimate();
        }
    }

    public final void LJJIJ() {
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (this.i) {
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                ViewExtensionsKt.LJIIIIZZ(frameLayout2);
            }
            Animation animation = (Animation) this.j.getValue();
            if (animation != null && (frameLayout = this.f) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.startAnimation(animation);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.h;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.startAnimate();
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C2205991BFi next;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        InterfaceC2206011BFk iMFSwipeRefreshAbility;
        Float fValueOf;
        float fRoundToInt;
        MainTitleBarContainer mainTitleBarContainerJh;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        Intrinsics.checkNotNullParameter(view, "view");
        C2205981BFh c2205981BFh = ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).e;
        if (!(c2205981BFh instanceof C2205981BFh)) {
            return;
        }
        Iterator<C2205991BFi> it = c2205981BFh.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C2204111B8c) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2205991BFi c2205991BFi = next;
        if (!(c2205991BFi instanceof C2204111B8c)) {
            return;
        }
        C2204111B8c c2204111B8c = (C2204111B8c) c2205991BFi;
        final InterfaceC202449143g interfaceC202449143g = c2204111B8c.LIZIZ;
        if (c2204111B8c.LIZJ && interfaceC202449143g != null) {
            C2Scene scene = LJIILIIL().getScene();
            C2Scene c2Scene = C2Scene.HOMEPAGE_HANGOUT;
            if (scene == c2Scene) {
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                this.b = frameLayout;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, LJIILIIL().getArguments().LIZ.LIZ.LJFF.LIZIZ);
                if (viewGroup != null) {
                    viewGroup.addView(this.b);
                }
            } else {
                FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cz_);
                if (frameLayout2 == null) {
                    return;
                } else {
                    this.b = frameLayout2;
                }
            }
            C2ViewHelper c2ViewHelper = C2ViewHelper.LIZ;
            FragmentActivity activity = LJIILIIL().getFragment().getActivity();
            c2ViewHelper.getClass();
            int iLJII = C2ViewHelper.LJII(activity);
            int iLJFF = C2ViewHelper.LJFF();
            LayoutInflater.from(LJIILIIL().getContext()).inflate(R.layout.__res_0x7f0d10fb, this.b);
            FrameLayout frameLayout3 = this.b;
            if (frameLayout3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.cxo);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (HpTabLoadingRefreshStyleExperiment.LIZJ() == 3) {
                FrameLayout frameLayout4 = this.b;
                Intrinsics.checkNotNull(frameLayout4);
                ViewExKt.LJFF(iLJII + iLJFF, frameLayout4);
                View view2 = this.c;
                if (view2 != null) {
                    ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view2);
                }
            } else if (LJIILIIL().getScene() == c2Scene) {
                FrameLayout frameLayout5 = this.b;
                Intrinsics.checkNotNull(frameLayout5);
                ViewExKt.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), frameLayout5);
            } else if (C2TopHeaderRefactor.LIZ()) {
                FrameLayout frameLayout6 = this.b;
                Intrinsics.checkNotNull(frameLayout6);
                ViewExKt.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iLJII, frameLayout6);
            } else {
                FrameLayout frameLayout7 = this.b;
                Intrinsics.checkNotNull(frameLayout7);
                ViewExKt.LJFF(iLJII + iLJFF + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), frameLayout7);
            }
            FrameLayout frameLayout8 = this.b;
            if (frameLayout8 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout8, R.id.cxr);
            } else {
                textView = null;
            }
            this.d = textView;
            FrameLayout frameLayout9 = this.b;
            if (frameLayout9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout9, 0)) != null) {
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, new Runnable() { // from class: X.08Io
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setPivotX(r1.getWidth() / 2.0f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setPivotY(r1.getHeight() / 2.0f);
                    }
                });
            }
            FrameLayout frameLayout10 = this.b;
            Intrinsics.checkNotNull(frameLayout10);
            this.e = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout10, R.id.cxn);
            this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhe);
            Lazy lazy = C2PreviewLayoutStyleExp.LIZ;
            if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
                i = R.layout.__res_0x7f0d10fc;
            } else {
                i = R.layout.__res_0x7f0d10fd;
            }
            LayoutInflater.from(LJIILIIL().getContext()).inflate(i, this.f);
            FrameLayout frameLayout11 = this.f;
            if (frameLayout11 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout11, R.id.cxo);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (C2TopHeaderRefactor.LIZ()) {
                FrameLayout frameLayout12 = this.f;
                if (frameLayout12 != null) {
                    ViewExKt.LJFF(iLJII - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), frameLayout12);
                }
            } else {
                FrameLayout frameLayout13 = this.f;
                if (frameLayout13 != null) {
                    ViewExKt.LJFF((iLJII + iLJFF) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), frameLayout13);
                }
            }
            FrameLayout frameLayout14 = this.f;
            if (frameLayout14 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout14, R.id.cxr);
            }
            FrameLayout frameLayout15 = this.f;
            if (frameLayout15 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout15, 0)) != null) {
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new Runnable() { // from class: X.08Ip
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPivotX(r1.getWidth() / 2.0f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPivotY(r1.getHeight() / 2.0f);
                    }
                });
            }
            FrameLayout frameLayout16 = this.f;
            if (frameLayout16 != null) {
                doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout16, R.id.cxn);
            } else {
                doubleColorBallAnimationView = null;
            }
            this.h = doubleColorBallAnimationView;
            C2204111B8c c2204111B8c2 = new C2204111B8c(interfaceC202449143g) { // from class: X.1BFf
                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onRefreshStartManually() {
                    this.LJJIJ();
                }

                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onReleaseAndRefresh() {
                    onReleaseAndScrollBack();
                    this.LJJIJ();
                }

                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onRefreshFinish() {
                    DoubleColorBallAnimationView doubleColorBallAnimationView2;
                    FrameLayout frameLayout17;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                    super.onRefreshFinish();
                    this.LJJIIJZLJL();
                    if (((Boolean) C2AutoRefreshAnimFixSettings.LIZ.getValue()).booleanValue() && (doubleColorBallAnimationView2 = this.e) != null && doubleColorBallAnimationView2.isAnimating()) {
                        RefreshAnimationComponent refreshAnimationComponent = this;
                        DoubleColorBallAnimationView doubleColorBallAnimationView3 = refreshAnimationComponent.e;
                        if (doubleColorBallAnimationView3 != null) {
                            doubleColorBallAnimationView3.stopAnimate();
                        }
                        Animation animation = (Animation) refreshAnimationComponent.k.getValue();
                        if (animation != null && (frameLayout17 = refreshAnimationComponent.b) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout17, 0)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.startAnimation(animation);
                        }
                    }
                }
            };
            Animation animation = (Animation) this.k.getValue();
            Intrinsics.checkNotNullExpressionValue(animation, "<get-toastExitAnim>(...)");
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1BFj
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    FrameLayout frameLayout17 = this.a.b;
                    if (frameLayout17 != null) {
                        ViewExtensionsKt.makeGone(frameLayout17);
                    }
                    FrameLayout frameLayout18 = this.a.f;
                    if (frameLayout18 != null) {
                        ViewExtensionsKt.makeGone(frameLayout18);
                    }
                }
            });
            InterfaceC2206011BFk iMFSwipeRefreshAbility2 = EzHomePage.getIMFSwipeRefreshAbility();
            if (iMFSwipeRefreshAbility2 != null && (mainTitleBarContainerJh = iMFSwipeRefreshAbility2.jh()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainTitleBarContainerJh, R.id.pxs);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            C2204111B8c c2204111B8c3 = new C2204111B8c(interfaceC202449143g) { // from class: X.1BFg
                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onRefreshStartManually() {
                    this.LJJIIZI();
                }

                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onReleaseAndRefresh() {
                    onReleaseAndScrollBack();
                    this.LJJIIZI();
                }

                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onRefreshFinish() {
                    FrameLayout frameLayout17;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                    super.onRefreshFinish();
                    RefreshAnimationComponent refreshAnimationComponent = this;
                    DoubleColorBallAnimationView doubleColorBallAnimationView2 = refreshAnimationComponent.e;
                    if (doubleColorBallAnimationView2 != null) {
                        doubleColorBallAnimationView2.stopAnimate();
                    }
                    Animation animation2 = (Animation) refreshAnimationComponent.k.getValue();
                    if (animation2 != null && (frameLayout17 = refreshAnimationComponent.b) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout17, 0)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.startAnimation(animation2);
                    }
                }

                @Override // X.C2205991BFi, X.InterfaceC202449143g
                public final void onOverScroll(float f, float f2) {
                    super.onOverScroll(f, f2);
                    View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    if (view3 != null) {
                        ViewExtensionsKt.makeGone(view3);
                    }
                }
            };
            if (C2FeedLoadingAnimationOptExp.LIZ()) {
                c2205981BFh.LIZJ(c2205991BFi);
                c2205981BFh.LIZIZ(c2204111B8c3);
            }
            if (PreviewAutoRefreshExp.LIZ()) {
                if (!c2205981BFh.LIZ.contains(c2205991BFi)) {
                    c2205991BFi = null;
                }
                if (!c2205981BFh.LIZ.contains(c2204111B8c3)) {
                    c2204111B8c3 = null;
                }
                LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new RefreshAnimationComponent$observePreviewState$1(this, c2205981BFh, c2205991BFi, c2204111B8c3, c2204111B8c2, null));
            }
            if (HpTabLoadingRefreshStyleExperiment.LIZJ() == 3) {
                Fragment fragment = LJIILIIL().getFragment();
                View view3 = this.c;
                if (view3 != null) {
                    view3.setElevation(C06SV.LIZ(fragment.getContext(), 5.0f));
                }
                C1BTA.LIZIZ.LJJ(fragment, new AObjectS80S0200000_24(this, fragment, 3));
            }
            InterfaceC2206011BFk iMFSwipeRefreshAbility3 = EzHomePage.getIMFSwipeRefreshAbility();
            if (iMFSwipeRefreshAbility3 != null && iMFSwipeRefreshAbility3.Tn0() && (iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility()) != null && (fValueOf = Float.valueOf(iMFSwipeRefreshAbility.s3())) != null && fValueOf.floatValue() > 0.0f) {
                float fFloatValue = 14 * fValueOf.floatValue();
                TextView textView2 = this.d;
                if (textView2 != null) {
                    textView2.setTextSize(1, fFloatValue);
                }
                float fFloatValue2 = 1.15f;
                if (fValueOf.floatValue() > 1.15f) {
                    fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    fFloatValue2 = fValueOf.floatValue();
                }
                int i2 = (int) (fRoundToInt * fFloatValue2);
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.e;
                if (doubleColorBallAnimationView2 != null) {
                    doubleColorBallAnimationView2.setProgressBarInfo(i2);
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.e;
                if (doubleColorBallAnimationView3 != null) {
                    doubleColorBallAnimationView3.LIZIZ();
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView4 = this.e;
                if (doubleColorBallAnimationView4 != null) {
                    ViewExKt.updateLayout(doubleColorBallAnimationView4, i2, i2);
                }
            }
        }
    }
}
