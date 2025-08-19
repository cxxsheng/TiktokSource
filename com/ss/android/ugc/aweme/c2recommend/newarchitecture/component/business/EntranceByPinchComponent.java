package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0MFC;
import X.C1314050kBs;
import X.C1682680tmR;
import X.C1B8J;
import X.C1BIZ;
import X.C1BN0;
import X.C2206531BHk;
import X.C2206691BIa;
import X.C2206751BIg;
import X.C2207031BJi;
import X.C2207051BJk;
import X.C787770UoW;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import X.InterfaceC1327140kWz;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1671650tUe;
import X.ViewOnTouchListenerC1079040e4p;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Outline;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.c2feed.helper.Quadruple;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntrancePerformanceOptExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchToSingleFallbackExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchTouchInterceptorFallbackExp;
import com.ss.android.ugc.aweme.c2recommend.helper.C2RecommendGestureFrameLayout;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.EntranceByPinchComponent;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class EntranceByPinchComponent extends C1B8J {
    public C2RecommendGestureFrameLayout e;
    public boolean f;
    public boolean g;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8844m;
    public boolean n;
    public InterfaceC1665400tKZ p;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f8845t;
    public View u;
    public View v;
    public int w;
    public boolean z;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 304));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 279));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 305));
    public float h = 1.0f;
    public float o = 1.0f;
    public final int x = 1;
    public final int y = 2;

    public final void LJJIIJZLJL() {
        LJJJIL();
        LJJJJJ(8);
        LJJJJLI(false);
    }

    public final C2OtherEntranceViewModel LJJIJ() {
        return (C2OtherEntranceViewModel) this.d.getValue();
    }

    @Override // X.C1B8J
    public final void LJIL() {
        View viewLJJIJLIJ;
        if (((Boolean) C2PinchTouchInterceptorFallbackExp.LIZ.getValue()).booleanValue() && (viewLJJIJLIJ = LJJIJLIJ()) != null) {
            C2MoveAnimHelper.LIZ.getClass();
            C2MoveAnimHelper.LJIJI(viewLJJIJLIJ, "EntranceByPinchComponent_onDestroyView_reset", false);
        }
    }

    public final int[] LJJIJIIJI() {
        C0MFC value = C1682680tmR.LIZ(LJIILIIL().getFragment().getActivity()).d.getValue();
        if (value != null) {
            return value.LIZIZ;
        }
        return null;
    }

    public final void LJJJIL() {
        View view = this.r;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        LJJJJIZL(0.0f);
        View view2 = this.u;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        LJJJJI(0.0f);
        View view3 = this.v;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
    }

    public static void LJJIZ() {
        FeedC2RecommendService.INSTANCE.setIsPinchingQuitC2Feed(true);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("smoothScroll", false);
            bundle.putString("enterType", ExitMethod.PINCH_ZOOM_IN.getMethod());
            bundle.putString("parentTabId", "homepage_hot_container");
            bundle.putString("route_cid", "EntranceByPinchComponent_quitC2ByPinch");
            topTabAbility.switchToTab("homepage_hot", bundle);
        }
    }

    public final View LJJIJLIJ() {
        View viewFindViewById;
        XTabContainerCustomViewPager xTabContainerCustomViewPager;
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null) {
            viewFindViewById = activity.findViewById(R.id._4t4_res_0x7f0ac7d3);
        } else {
            viewFindViewById = null;
        }
        if (!(viewFindViewById instanceof XTabContainerCustomViewPager) || (xTabContainerCustomViewPager = (XTabContainerCustomViewPager) viewFindViewById) == null) {
            return null;
        }
        C2MoveAnimHelper.LIZ.getClass();
        return C2MoveAnimHelper.LJIILL(xTabContainerCustomViewPager);
    }

    public static float LJJIJIL(float f) {
        float fLJFF = C2PinchEntranceConfigExp.LJFF();
        if (fLJFF == 0.0f || fLJFF == 1.0f) {
            return 0.0f;
        }
        if (f > fLJFF) {
            return 1.0f;
        }
        float f2 = 1.0f / (fLJFF - 1.0f);
        return (f * f2) - f2;
    }

    public static float LJJIJL(float f) {
        C2207051BJk c2207051BJkLIZJ;
        float f2 = f - 1;
        if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
        } else {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
        }
        return (f2 * c2207051BJkLIZJ.LIZ()) + 1.0f;
    }

    public final void LJJJJIZL(float f) {
        InterfaceC1671650tUe interfaceC1671650tUe;
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (interfaceC1671650tUe = (InterfaceC1671650tUe) C787770UoW.LIZ(activity, InterfaceC1671650tUe.class)) != null) {
            interfaceC1671650tUe.mN0(f);
        }
    }

    public final void LJJJJJ(int i) {
        InterfaceC1671650tUe interfaceC1671650tUe;
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (interfaceC1671650tUe = (InterfaceC1671650tUe) C787770UoW.LIZ(activity, InterfaceC1671650tUe.class)) != null) {
            interfaceC1671650tUe.hJ0(i);
        }
    }

    public final void LJJIIZI(float f) {
        View view = this.u;
        if (view != null) {
            view.setAlpha(1 - f);
        }
        View view2 = this.r;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        LJJJJIZL(f);
        View view3 = this.v;
        if (view3 != null) {
            view3.setAlpha(1 - f);
        }
        LJJJJI(f);
    }

    public final List LJJIJIIJIL(float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS228S0100000_46(this, 4));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1BJl
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJJIIJZLJL();
                this.a.z = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJJIIJZLJL();
                this.a.z = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.z = true;
            }
        });
        return CollectionsKt__CollectionsJVMKt.listOf(valueAnimatorOfFloat);
    }

    public final void LJJJJL(boolean z) {
        C2207051BJk c2207051BJkLIZJ;
        if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
        } else {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
        }
        if (!c2207051BJkLIZJ.LIZJ()) {
            return;
        }
        if (z) {
            View view = this.s;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.s;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void LJJJJLI(boolean z) {
        if (z) {
            if (!this.j) {
                LJJJLIIL(true);
                LJJJJZI(true);
                LJJJJL(true);
                this.j = true;
                return;
            }
            return;
        }
        if (!this.j) {
            return;
        }
        LJJJLIIL(false);
        LJJJJZI(false);
        LJJJJL(false);
        this.j = false;
    }

    public final void LJJJJLL(boolean z) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "C2OtherEntranceModelupdateSingleHolderCleanMode");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZ();
        CleanModeService.INSTANCE.toggleCleanMode(LJIILIIL().getFragment().getActivity(), "homepage_hot", cleanModeCommand);
    }

    public final void LJJJJZI(boolean z) {
        C2207051BJk c2207051BJkLIZJ;
        if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
        } else {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
        }
        if (!c2207051BJkLIZJ.LIZLLL()) {
            return;
        }
        if (z) {
            ImageView imageView = this.f8845t;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f8845t;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    public final void LJJJLL(boolean z) {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "C2OtherEntranceModel_updateTabCleanMode");
        cleanModeCommand.LIZJ();
        cleanModeCommand.LIZIZ();
        CleanModeService.INSTANCE.toggleCleanMode(LJIILIIL().getFragment().getActivity(), "homepage_square", cleanModeCommand);
    }

    @Override // X.C1B8J
    public final void setUserVisibleHint(boolean z) {
        C2AcViewModel c2AcViewModel;
        QLiveData<Boolean> qLiveData;
        if (z) {
            FeedC2RecommendService feedC2RecommendService = FeedC2RecommendService.INSTANCE;
            if (feedC2RecommendService.isPinchingToC2Feed()) {
                feedC2RecommendService.setIsPinchingToC2Feed(false);
                Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
                if (C2207031BJi.LIZIZ() && (c2AcViewModel = (C2AcViewModel) this.b.getValue()) != null && (qLiveData = c2AcViewModel.g) != null) {
                    qLiveData.setValue(Boolean.TRUE);
                }
                ViewOnTouchListenerC1079040e4p.f2926m.storeBoolean("key_has_enter_by_pinch", true);
            }
        }
    }

    public final void LJJJJI(float f) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 132, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 1.0f - ((1 - (iRoundToInt3 / iRoundToInt)) * f);
        float fRoundToInt = 1.0f - (f * (1 - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / iRoundToInt2)));
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        View view = this.u;
        c2MoveAnimHelper.getClass();
        if (view != null) {
            view.setScaleX(f2);
            view.setScaleY(fRoundToInt);
        }
    }

    public final void LJJJLIIL(boolean z) {
        C2207051BJk c2207051BJkLIZJ;
        C2207051BJk c2207051BJkLIZJ2;
        if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
        } else {
            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
        }
        if (!c2207051BJkLIZJ.LIZJ()) {
            if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                c2207051BJkLIZJ2 = C2PinchEntranceConfigExp.LIZJ();
            } else {
                c2207051BJkLIZJ2 = C2PinchEntranceConfigExp.LIZ;
            }
            if (!c2207051BJkLIZJ2.LIZLLL()) {
                return;
            }
        }
        if (z) {
            if (!this.n) {
                LJJJLL(true);
                this.n = true;
                return;
            }
            return;
        }
        if (!this.n) {
            return;
        }
        LJJJLL(false);
        this.n = false;
    }

    public final void LJJIL(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C2207051BJk c2207051BJkLIZJ;
        if (!this.g) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxw);
            if (viewStub != null) {
                viewStub.inflate();
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cx3);
            if (textView != null) {
                if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                    c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
                } else {
                    c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
                }
                textView.setText(c2207051BJkLIZJ.LJIIJ());
            }
            this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxv);
            this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxu);
            this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cx2);
            this.f8845t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cx0);
            this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy__res_0x7f0a178a);
            if ((((Number) C2PinchEntrancePerformanceOptExp.LIZ.getValue()).intValue() & 1) != 0) {
                ImageView imageView = this.f8845t;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f081f1e);
                }
            } else {
                ImageView imageView2 = this.f8845t;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f081f1d);
                }
            }
            FragmentActivity activity = LJIILIIL().getFragment().getActivity();
            if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.navigationBarBackground);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.g = true;
        }
    }

    public final void LJJJJZ(boolean z) {
        XTabContainerCustomViewPager xTabContainerCustomViewPagerHl1;
        MutableLiveData<Boolean> mutableLiveData;
        int[] value;
        XTabContainerCustomViewPager xTabContainerCustomViewPagerHl12;
        int[] iArrLIZ;
        NextLiveData<int[]> nextLiveData;
        C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ;
        MutableLiveData<Boolean> mutableLiveData2;
        if (z) {
            if (!this.l) {
                View viewLJJIJLIJ = LJJIJLIJ();
                if (viewLJJIJLIJ != null) {
                    C2MoveAnimHelper.LIZ.getClass();
                    C2MoveAnimHelper.LJIJI(viewLJJIJLIJ, "show_single_in_c2_intercept", true);
                }
                C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ2 = LJJIJ();
                if (c2OtherEntranceViewModelLJJIJ2 != null && (mutableLiveData2 = c2OtherEntranceViewModelLJJIJ2.f) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                FragmentActivity activity = LJIILIIL().getFragment().getActivity();
                if (activity != null && (c2OtherEntranceViewModelLJJIJ = LJJIJ()) != null) {
                    value = c2OtherEntranceViewModelLJJIJ.Zk1(activity);
                } else {
                    value = null;
                }
                final C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ3 = LJJIJ();
                if (c2OtherEntranceViewModelLJJIJ3 != null) {
                    FragmentActivity activity2 = LJIILIIL().getFragment().getActivity();
                    if (Intrinsics.areEqual(c2OtherEntranceViewModelLJJIJ3.a.getValue(), C1BIZ.LIZ) && (xTabContainerCustomViewPagerHl12 = C2OtherEntranceViewModel.hl1(activity2)) != null) {
                        C2MoveAnimHelper.LIZ.getClass();
                        View viewLJIILL = C2MoveAnimHelper.LJIILL(xTabContainerCustomViewPagerHl12);
                        View viewLJIIJJI = C2MoveAnimHelper.LJIIJJI(xTabContainerCustomViewPagerHl12);
                        if (viewLJIILL != null && viewLJIIJJI != null) {
                            InterfaceC1665400tKZ interfaceC1665400tKZJl1 = C2OtherEntranceViewModel.jl1(activity2);
                            C2206531BHk c2206531BHkIl1 = c2OtherEntranceViewModelLJJIJ3.il1(activity2);
                            int screenHeight = UIUtils.getScreenHeight(xTabContainerCustomViewPagerHl12.getContext());
                            View viewLIZIZ = C2TabChangeHelper.LIZIZ(interfaceC1665400tKZJl1);
                            if (viewLIZIZ != null) {
                                iArrLIZ = C1314050kBs.LIZ(viewLIZIZ);
                            } else {
                                iArrLIZ = null;
                            }
                            if (value == null) {
                                if (c2206531BHkIl1 != null && (nextLiveData = c2206531BHkIl1.f) != null) {
                                    value = nextLiveData.getValue();
                                } else {
                                    value = null;
                                }
                            }
                            if (iArrLIZ != null && value != null) {
                                int i = iArrLIZ[2];
                                if (i < 0) {
                                    iArrLIZ[2] = i + xTabContainerCustomViewPagerHl12.getWidth();
                                }
                                if (value[2] > xTabContainerCustomViewPagerHl12.getWidth()) {
                                    value[2] = value[2] - xTabContainerCustomViewPagerHl12.getWidth();
                                }
                                int[] iArrDl1 = C2OtherEntranceViewModel.dl1(iArrLIZ, null, value);
                                final int iBl1 = C2OtherEntranceViewModel.bl1(screenHeight, iArrDl1[3], iArrLIZ);
                                int[] iArr = {iArrDl1[0], C2OtherEntranceViewModel.cl1(iArrDl1[1], iArrLIZ), iArrDl1[2], iBl1};
                                final int i2 = iArr[0];
                                final int i3 = iArr[1];
                                final int i4 = iArr[2];
                                Quadruple quadrupleEl1 = C2OtherEntranceViewModel.el1(value, null, viewLJIILL, xTabContainerCustomViewPagerHl12, i2, i3, i4, iBl1);
                                float fFloatValue = ((Number) quadrupleEl1.getFirst()).floatValue();
                                float fFloatValue2 = ((Number) quadrupleEl1.getSecond()).floatValue();
                                float fFloatValue3 = ((Number) quadrupleEl1.getThird()).floatValue();
                                float fFloatValue4 = ((Number) quadrupleEl1.getFourth()).floatValue();
                                viewLJIILL.setElevation(1.0f);
                                viewLJIILL.setScaleX(fFloatValue3);
                                viewLJIILL.setScaleY(fFloatValue4);
                                viewLJIILL.setTranslationX((fFloatValue - ((viewLJIILL.getWidth() - (fFloatValue3 * viewLJIILL.getWidth())) / 2.0f)) + xTabContainerCustomViewPagerHl12.getWidth());
                                viewLJIILL.setTranslationY(fFloatValue2 - ((viewLJIILL.getHeight() - (fFloatValue4 * viewLJIILL.getHeight())) / 2.0f));
                                viewLJIILL.setOutlineProvider(new ViewOutlineProvider() { // from class: X.1BJm
                                    @Override // android.view.ViewOutlineProvider
                                    public final void getOutline(View view, Outline outline) {
                                        if (outline != null) {
                                            int i5 = i2;
                                            int i6 = i3;
                                            Intrinsics.checkNotNull(view);
                                            outline.setRoundRect(i5, i6, view.getWidth() - i4, view.getHeight() - iBl1, c2OtherEntranceViewModelLJJIJ3.d);
                                        }
                                    }
                                });
                                viewLJIILL.setClipToOutline(true);
                                viewLJIILL.invalidate();
                                c2OtherEntranceViewModelLJJIJ3.n = true;
                                int width = viewLJIILL.getWidth();
                                int height = viewLJIILL.getHeight();
                                float translationX = viewLJIILL.getTranslationX();
                                float translationY = viewLJIILL.getTranslationY();
                                float scaleX = viewLJIILL.getScaleX();
                                float scaleY = viewLJIILL.getScaleY();
                                float scaleY2 = viewLJIILL.getScaleY();
                                float scaleY3 = viewLJIILL.getScaleY();
                                int[] iArr2 = new int[4];
                                int i5 = 0;
                                do {
                                    iArr2[i5] = 0;
                                    i5++;
                                } while (i5 < 4);
                                c2OtherEntranceViewModelLJJIJ3.o = new C2206751BIg(width, height, scaleX, scaleY, scaleY2, scaleY3, 1.0f, 1.0f, translationX, translationY, iArr, iArr2, c2OtherEntranceViewModelLJJIJ3.d, iArrLIZ, value, 265216);
                            }
                        }
                    }
                }
                this.l = true;
                return;
            }
            return;
        }
        if (!this.l) {
            return;
        }
        View viewLJJIJLIJ2 = LJJIJLIJ();
        if (viewLJJIJLIJ2 != null) {
            C2MoveAnimHelper.LIZ.getClass();
            C2MoveAnimHelper.LJIJI(viewLJJIJLIJ2, "hide_single_in_c2_reset", false);
        }
        C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ4 = LJJIJ();
        if (c2OtherEntranceViewModelLJJIJ4 != null && (mutableLiveData = c2OtherEntranceViewModelLJJIJ4.f) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ5 = LJJIJ();
        if (c2OtherEntranceViewModelLJJIJ5 != null) {
            FragmentActivity activity3 = LJIILIIL().getFragment().getActivity();
            if ((Intrinsics.areEqual(c2OtherEntranceViewModelLJJIJ5.a.getValue(), C1BIZ.LIZ) || Intrinsics.areEqual(c2OtherEntranceViewModelLJJIJ5.a.getValue(), C2206691BIa.LIZ)) && c2OtherEntranceViewModelLJJIJ5.n && (xTabContainerCustomViewPagerHl1 = C2OtherEntranceViewModel.hl1(activity3)) != null) {
                C2MoveAnimHelper.LIZ.getClass();
                View viewLJIILL2 = C2MoveAnimHelper.LJIILL(xTabContainerCustomViewPagerHl1);
                if (viewLJIILL2 != null) {
                    viewLJIILL2.setElevation(1.0f);
                    viewLJIILL2.setScaleX(1.0f);
                    viewLJIILL2.setScaleY(1.0f);
                    viewLJIILL2.setTranslationX(0.0f);
                    viewLJIILL2.setTranslationY(0.0f);
                    viewLJIILL2.setClipToOutline(false);
                    viewLJIILL2.invalidate();
                    c2OtherEntranceViewModelLJJIJ5.n = false;
                    c2OtherEntranceViewModelLJJIJ5.o = null;
                }
            }
        }
        this.l = false;
    }

    @Override // X.C1B8J
    public final void LJJIII(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (C2RecommendGestureFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifl);
        if (C2PinchEntranceConfigExp.LIZIZ()) {
            if ((((Number) C2PinchEntrancePerformanceOptExp.LIZ.getValue()).intValue() & 2) == 0) {
                LJJIL(view);
            }
            C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout = this.e;
            if (c2RecommendGestureFrameLayout != null) {
                c2RecommendGestureFrameLayout.setPinchActionListener(new InterfaceC1327140kWz() { // from class: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.EntranceByPinchComponent$addPinchObserverNew$1$1
                    @Override // X.InterfaceC1327140kWz
                    public final void LIZ() {
                        boolean z;
                        MutableLiveData<Boolean> mutableLiveData;
                        C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ;
                        if (this.LIZ.LJJIJIIJI() != null) {
                            if (this.LIZ.h >= C2PinchEntranceConfigExp.LJFF() && (c2OtherEntranceViewModelLJJIJ = this.LIZ.LJJIJ()) != null) {
                                C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModelLJJIJ, this.LIZ.LJIILIIL().getFragment().getActivity(), ExitMethod.PINCH_ZOOM_IN.getMethod(), "homepage_square", null, false, false, new ALambdaS877S0100000_46(this.LIZ, 300), 56);
                                return;
                            }
                            return;
                        }
                        EntranceByPinchComponent entranceByPinchComponent = this.LIZ;
                        entranceByPinchComponent.f = false;
                        if (entranceByPinchComponent.f8844m) {
                            entranceByPinchComponent.LJJJJLL(false);
                            entranceByPinchComponent.f8844m = false;
                        }
                        List listLJJIJIIJIL = null;
                        List listLJJIJIIJIL2 = null;
                        C2206751BIg c2206751BIg = null;
                        if (this.LIZ.h < C2PinchEntranceConfigExp.LJFF()) {
                            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ2 = this.LIZ.LJJIJ();
                            if (c2OtherEntranceViewModelLJJIJ2 != null) {
                                FragmentActivity activity = this.LIZ.LJIILIIL().getFragment().getActivity();
                                float fLJJIJL = EntranceByPinchComponent.LJJIJL(this.LIZ.h);
                                EntranceByPinchComponent entranceByPinchComponent2 = this.LIZ;
                                if (!entranceByPinchComponent2.z) {
                                    listLJJIJIIJIL2 = entranceByPinchComponent2.LJJIJIIJIL(EntranceByPinchComponent.LJJIJIL(entranceByPinchComponent2.h));
                                }
                                c2OtherEntranceViewModelLJJIJ2.kl1(activity, fLJJIJL, listLJJIJIIJIL2, new ALambdaS877S0100000_46(this.LIZ, 301));
                                return;
                            }
                            return;
                        }
                        EntranceByPinchComponent entranceByPinchComponent3 = this.LIZ;
                        float f = entranceByPinchComponent3.h;
                        int i = entranceByPinchComponent3.w;
                        if ((entranceByPinchComponent3.x & i) != 0 && (entranceByPinchComponent3.y & i) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (C2PinchEntranceConfigExp.LJIIIIZZ(f, z)) {
                            this.LIZ.getClass();
                            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ3 = this.LIZ.LJJIJ();
                            if (c2OtherEntranceViewModelLJJIJ3 != null) {
                                FragmentActivity activity2 = this.LIZ.LJIILIIL().getFragment().getActivity();
                                String method = ExitMethod.PINCH_ZOOM_IN.getMethod();
                                C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ4 = this.LIZ.LJJIJ();
                                if (c2OtherEntranceViewModelLJJIJ4 != null) {
                                    c2206751BIg = c2OtherEntranceViewModelLJJIJ4.o;
                                }
                                C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModelLJJIJ3, activity2, method, "homepage_square", c2206751BIg, true, false, new ALambdaS877S0100000_46(this.LIZ, 302), 32);
                            }
                            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ5 = this.LIZ.LJJIJ();
                            if (c2OtherEntranceViewModelLJJIJ5 != null && (mutableLiveData = c2OtherEntranceViewModelLJJIJ5.f) != null) {
                                mutableLiveData.setValue(Boolean.FALSE);
                            }
                            View viewLJJIJLIJ = this.LIZ.LJJIJLIJ();
                            if (viewLJJIJLIJ != null) {
                                C2MoveAnimHelper.LIZ.getClass();
                                C2MoveAnimHelper.LJIJI(viewLJJIJLIJ, "pinch_quit_c2_reset", false);
                            }
                            if (!this.LIZ.z) {
                                AnimatorSet animatorSet = new AnimatorSet();
                                EntranceByPinchComponent entranceByPinchComponent4 = this.LIZ;
                                animatorSet.setDuration(200L);
                                animatorSet.playTogether(entranceByPinchComponent4.LJJIJIIJIL(EntranceByPinchComponent.LJJIJIL(entranceByPinchComponent4.h)));
                                animatorSet.start();
                            }
                            if (!((Boolean) C2PinchToSingleFallbackExp.LIZ.getValue()).booleanValue()) {
                                return;
                            }
                            View view2 = view;
                            final EntranceByPinchComponent entranceByPinchComponent5 = this.LIZ;
                            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.1BJn
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    entranceByPinchComponent5.LJJIIJZLJL();
                                }
                            }, 200L);
                            return;
                        }
                        C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ6 = this.LIZ.LJJIJ();
                        if (c2OtherEntranceViewModelLJJIJ6 == null) {
                            return;
                        }
                        FragmentActivity activity3 = this.LIZ.LJIILIIL().getFragment().getActivity();
                        EntranceByPinchComponent entranceByPinchComponent6 = this.LIZ;
                        float fLJJIJL2 = EntranceByPinchComponent.LJJIJL(Math.min(entranceByPinchComponent6.h, entranceByPinchComponent6.o));
                        EntranceByPinchComponent entranceByPinchComponent7 = this.LIZ;
                        if (!entranceByPinchComponent7.z) {
                            listLJJIJIIJIL = entranceByPinchComponent7.LJJIJIIJIL(EntranceByPinchComponent.LJJIJIL(entranceByPinchComponent7.h));
                        }
                        c2OtherEntranceViewModelLJJIJ6.kl1(activity3, fLJJIJL2, listLJJIJIIJIL, new ALambdaS877S0100000_46(this.LIZ, 303));
                    }

                    @Override // X.InterfaceC1327140kWz
                    public final void LIZIZ() {
                        C2207051BJk c2207051BJkLIZJ;
                        float fLJIIIZ;
                        int i;
                        int[] iArrZk1;
                        InterfaceC1665400tKZ interfaceC1665400tKZ;
                        InterfaceC1671650tUe interfaceC1671650tUe;
                        if (this.LIZ.LJJIJIIJI() != null) {
                            return;
                        }
                        int i2 = 0;
                        if ((((Number) C2PinchEntrancePerformanceOptExp.LIZ.getValue()).intValue() & 2) != 0) {
                            this.LIZ.LJJIL(view);
                        }
                        EntranceByPinchComponent entranceByPinchComponent = this.LIZ;
                        entranceByPinchComponent.f = true;
                        entranceByPinchComponent.h = 1.0f;
                        entranceByPinchComponent.w = 0;
                        entranceByPinchComponent.k = false;
                        View view2 = entranceByPinchComponent.q;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        View view3 = this.LIZ.r;
                        if (view3 != null) {
                            view3.setAlpha(0.0f);
                        }
                        EntranceByPinchComponent entranceByPinchComponent2 = this.LIZ;
                        if (!entranceByPinchComponent2.i) {
                            FragmentActivity activity = entranceByPinchComponent2.LJIILIIL().getFragment().getActivity();
                            if (activity != null && (interfaceC1671650tUe = (InterfaceC1671650tUe) C787770UoW.LIZ(activity, InterfaceC1671650tUe.class)) != null) {
                                interfaceC1671650tUe.Q8();
                            }
                            this.LIZ.i = true;
                        }
                        this.LIZ.LJJJJIZL(0.0f);
                        this.LIZ.LJJJJJ(0);
                        EntranceByPinchComponent entranceByPinchComponent3 = this.LIZ;
                        entranceByPinchComponent3.getClass();
                        C0MFC value = C1682680tmR.LIZ(entranceByPinchComponent3.LJIILIIL().getFragment().getActivity()).d.getValue();
                        if (value != null && value.LIZIZ != null) {
                            fLJIIIZ = 1.1f;
                        } else {
                            if (entranceByPinchComponent3.p == null) {
                                FragmentActivity activity2 = entranceByPinchComponent3.LJIILIIL().getFragment().getActivity();
                                if (activity2 != null) {
                                    C788130Up6.LIZ.getClass();
                                    interfaceC1665400tKZ = (InterfaceC1665400tKZ) C788130Up6.LJFF(InterfaceC1665400tKZ.class, activity2);
                                } else {
                                    interfaceC1665400tKZ = null;
                                }
                                entranceByPinchComponent3.p = interfaceC1665400tKZ;
                            }
                            View viewLIZIZ = C2TabChangeHelper.LIZIZ(entranceByPinchComponent3.p);
                            if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                                c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
                            } else {
                                c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
                            }
                            fLJIIIZ = c2207051BJkLIZJ.LJIIIZ();
                            if (viewLIZIZ != null && viewLIZIZ.getWidth() != 0 && viewLIZIZ.getHeight() != 0) {
                                int height = viewLIZIZ.getHeight();
                                FragmentActivity activity3 = entranceByPinchComponent3.LJIILIIL().getFragment().getActivity();
                                if (activity3 != null && entranceByPinchComponent3.LJJIJ() != null) {
                                    int[] surfacePos = C1314050kBs.LIZ(viewLIZIZ);
                                    C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ = entranceByPinchComponent3.LJJIJ();
                                    if (c2OtherEntranceViewModelLJJIJ != null) {
                                        iArrZk1 = c2OtherEntranceViewModelLJJIJ.Zk1(activity3);
                                    } else {
                                        iArrZk1 = null;
                                    }
                                    Intrinsics.checkNotNullParameter(surfacePos, "surfacePos");
                                    int screenHeight = UIUtils.getScreenHeight(activity3);
                                    int[] iArrDl1 = C2OtherEntranceViewModel.dl1(surfacePos, null, iArrZk1);
                                    int[] iArr = {iArrDl1[0], C2OtherEntranceViewModel.cl1(iArrDl1[1], surfacePos), iArrDl1[2], C2OtherEntranceViewModel.bl1(screenHeight, iArrDl1[3], surfacePos)};
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("currentMaxCoverScale clipArray left: ");
                                    sb.append(iArr[0]);
                                    sb.append(", top: ");
                                    sb.append(iArr[1]);
                                    sb.append(", right: ");
                                    sb.append(iArr[2]);
                                    sb.append(", bottom: ");
                                    sb.append(iArr[3]);
                                    sb.append(", surfacePos: ");
                                    String string = Arrays.toString(C1314050kBs.LIZ(viewLIZIZ));
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    sb.append(string);
                                    StringBuilderCache.release(sb);
                                    i = iArr[1];
                                    i2 = iArr[3];
                                } else {
                                    i = 0;
                                }
                                if (viewLIZIZ.getWidth() / viewLIZIZ.getHeight() >= 1.0f) {
                                    fLJIIIZ *= Math.min((float) Math.sqrt((height + 800.0f) / ((height + i) + i2)), 1.0f);
                                }
                            }
                        }
                        entranceByPinchComponent3.o = fLJIIIZ;
                    }

                    @Override // X.InterfaceC1327140kWz
                    public final void LIZJ(float f) {
                        C2207051BJk c2207051BJkLIZJ;
                        boolean z;
                        C2207051BJk c2207051BJkLIZJ2;
                        EntranceByPinchComponent entranceByPinchComponent = this.LIZ;
                        entranceByPinchComponent.h = f;
                        if (f > 1.0f) {
                            entranceByPinchComponent.w |= entranceByPinchComponent.x;
                        } else if (f < 1.0f) {
                            entranceByPinchComponent.w |= entranceByPinchComponent.y;
                        }
                        if (f <= 1.0f) {
                            entranceByPinchComponent.LJJJJZ(false);
                            this.LIZ.LJJJIL();
                            this.LIZ.LJJJJLI(false);
                            return;
                        }
                        if (entranceByPinchComponent.LJJIJIIJI() != null) {
                            return;
                        }
                        EntranceByPinchComponent entranceByPinchComponent2 = this.LIZ;
                        if (f <= entranceByPinchComponent2.o) {
                            entranceByPinchComponent2.LJJJJZ(true);
                            EntranceByPinchComponent entranceByPinchComponent3 = this.LIZ;
                            if (!entranceByPinchComponent3.f8844m) {
                                entranceByPinchComponent3.LJJJJLL(true);
                                entranceByPinchComponent3.f8844m = true;
                            }
                            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ = this.LIZ.LJJIJ();
                            if (c2OtherEntranceViewModelLJJIJ != null) {
                                FragmentActivity activity = this.LIZ.LJIILIIL().getFragment().getActivity();
                                this.LIZ.getClass();
                                c2OtherEntranceViewModelLJJIJ.ll1(activity, EntranceByPinchComponent.LJJIJL(f), C2MoveAnimHelper.ScaleRule.BOTTOM_CENTER);
                            }
                        }
                        if (f <= C2PinchEntranceConfigExp.LJFF()) {
                            this.LIZ.getClass();
                            this.LIZ.LJJIIZI(EntranceByPinchComponent.LJJIJIL(f));
                            this.LIZ.LJJJJLI(false);
                            return;
                        }
                        if (!C2PinchEntranceConfigExp.LIZIZ()) {
                            return;
                        }
                        if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZJ();
                        } else {
                            c2207051BJkLIZJ = C2PinchEntranceConfigExp.LIZ;
                        }
                        if (c2207051BJkLIZJ.LJIIJ().length() <= 0) {
                            return;
                        }
                        EntranceByPinchComponent entranceByPinchComponent4 = this.LIZ;
                        float f2 = entranceByPinchComponent4.h;
                        int i = entranceByPinchComponent4.w;
                        if ((entranceByPinchComponent4.x & i) != 0 && (entranceByPinchComponent4.y & i) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!C2PinchEntranceConfigExp.LJIIIIZZ(f2, z)) {
                            return;
                        }
                        this.LIZ.LJJJJLI(true);
                        if (C2PinchEntranceConfigExp.LIZJ().LIZIZ()) {
                            c2207051BJkLIZJ2 = C2PinchEntranceConfigExp.LIZJ();
                        } else {
                            c2207051BJkLIZJ2 = C2PinchEntranceConfigExp.LIZ;
                        }
                        if (!c2207051BJkLIZJ2.LJ()) {
                            return;
                        }
                        EntranceByPinchComponent entranceByPinchComponent5 = this.LIZ;
                        if (entranceByPinchComponent5.k) {
                            return;
                        }
                        entranceByPinchComponent5.k = true;
                        C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout2 = entranceByPinchComponent5.e;
                        if (c2RecommendGestureFrameLayout2 == null) {
                            return;
                        }
                        c2RecommendGestureFrameLayout2.performHapticFeedback(0, 1);
                    }
                });
            }
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BJj
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        View viewLJJIJLIJ;
                        MutableLiveData<Boolean> mutableLiveData;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                            EntranceByPinchComponent entranceByPinchComponent = this.a;
                            if (entranceByPinchComponent.f) {
                                C2OtherEntranceViewModel c2OtherEntranceViewModelLJJIJ = entranceByPinchComponent.LJJIJ();
                                if (c2OtherEntranceViewModelLJJIJ != null && (mutableLiveData = c2OtherEntranceViewModelLJJIJ.f) != null) {
                                    mutableLiveData.setValue(Boolean.FALSE);
                                }
                                View viewLJJIJLIJ2 = this.a.LJJIJLIJ();
                                if (viewLJJIJLIJ2 != null) {
                                    C2MoveAnimHelper.LIZ.getClass();
                                    C2MoveAnimHelper.LJIJI(viewLJJIJLIJ2, "back_to_single_but_in_pinch_reset", false);
                                }
                                this.a.LJJIIJZLJL();
                            }
                            if (((Boolean) C2PinchTouchInterceptorFallbackExp.LIZ.getValue()).booleanValue() && (viewLJJIJLIJ = this.a.LJJIJLIJ()) != null) {
                                C2MoveAnimHelper.LIZ.getClass();
                                C2MoveAnimHelper.LJIJI(viewLJJIJLIJ, "back_to_single_fallback", false);
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual(tabId, "homepage_square")) {
                            return;
                        }
                        Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot");
                    }
                }, "homepage_hot_container");
                return;
            }
            return;
        }
        C2RecommendGestureFrameLayout c2RecommendGestureFrameLayout2 = this.e;
        if (c2RecommendGestureFrameLayout2 == null) {
            return;
        }
        c2RecommendGestureFrameLayout2.setOnPinchListener(new ALambdaS877S0100000_46(this, 308));
    }
}
