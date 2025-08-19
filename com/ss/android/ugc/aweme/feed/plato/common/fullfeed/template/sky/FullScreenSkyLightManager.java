package com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky;

import X.C03ZF;
import X.C1007540cDV;
import X.C1009220cGD;
import X.C1009230cGE;
import X.C14HE;
import X.C202392141b;
import X.C514140JzF;
import X.C920003bv;
import X.C962580b2z;
import X.ViewTreeObserverOnGlobalLayoutListenerC1009240cGF;
import Y.AObjectS127S0300000_23;
import Y.AObjectS161S0100000_23;
import Y.AUListenerS4S0100001_23;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky.FullScreenSkyLightManager;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.ui.SkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class FullScreenSkyLightManager {
    public final C1009230cGE LIZ;
    public final FullFeedExtensionsFactory LIZIZ;
    public ViewGroup LIZJ;
    public SkyLightTouchEventFrameLayout LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public Context LJII;
    public View LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final ViewTreeObserverOnGlobalLayoutListenerC1009240cGF LJIILIIL;
    public AnimatorSet LJIILJJIL;

    public final void LIZJ() {
        String packageName;
        ViewParent parent;
        Context context;
        Context context2;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLLLJ()) {
            try {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                ViewGroup viewGroup = this.LIZJ;
                String name = null;
                if (viewGroup != null && (context2 = viewGroup.getContext()) != null) {
                    packageName = context2.getPackageName();
                } else {
                    packageName = null;
                }
                accessibilityEventObtain.setPackageName(packageName);
                ViewGroup viewGroup2 = this.LIZJ;
                if (viewGroup2 != null && (context = viewGroup2.getContext()) != null) {
                    name = context.getClass().getName();
                }
                accessibilityEventObtain.setClassName(name);
                accessibilityEventObtain.setSource(this.LIZJ);
                accessibilityEventObtain.getText().add("已展开，双指上滑可关闭天窗");
                ViewGroup viewGroup3 = this.LIZJ;
                if (viewGroup3 != null && (parent = viewGroup3.getParent()) != null) {
                    ViewGroup viewGroup4 = this.LIZJ;
                    Intrinsics.checkNotNull(viewGroup4);
                    parent.requestSendAccessibilityEvent(viewGroup4, accessibilityEventObtain);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.com.fu.tem.sky15.ful20", "reacce", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZ(boolean z) {
        int iLJIIJJI;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (this.LIZLLL == null) {
            return;
        }
        this.LIZ.a = false;
        View view2 = this.LJ;
        if (view2 == null || (iLJIIJJI = view2.getHeight()) <= 0) {
            iLJIIJJI = C14HE.LJIIJJI();
        }
        LJ((this.LJIIIZ + (UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight())) - iLJIIJJI, 0.0f, z, false);
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZLLL;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setNeedIntercept(false);
        }
        if (C1007540cDV.LIZ().LIZJ(this.LJIIJJI, false).booleanValue()) {
            this.LIZ.o.setValue(Boolean.valueOf(C1007540cDV.LIZ().LIZIZ(this.LJIIJJI)));
        }
        this.LIZ.f2793m.setValue(2);
        Context context = this.LJII;
        if (context != null) {
            ViewGroup viewGroup = this.LIZJ;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                this.LIZIZ.LJIJ().II(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            } else {
                return;
            }
        }
        if (this.LJIIL && (view = this.LJIIIIZZ) != null) {
            C03ZF.LIZ(view, false, 300L, false, null, null, 28);
        }
    }

    public final void LIZLLL(boolean z) {
        int iLJIIJJI;
        View view;
        if (this.LJIIIZ <= 0 || this.LIZLLL == null) {
            return;
        }
        this.LIZ.a = true;
        View view2 = this.LJ;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        View view3 = this.LJ;
        if (view3 == null || (iLJIIJJI = view3.getHeight()) <= 0) {
            iLJIIJJI = C14HE.LJIIJJI();
        }
        LJ(0.0f, (this.LJIIIZ + (UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight())) - iLJIIJJI, z, true);
        if (C1007540cDV.LIZ().LIZJ(this.LJIIJJI, true).booleanValue()) {
            this.LIZ.o.setValue(Boolean.valueOf(C1007540cDV.LIZ().LIZIZ(this.LJIIJJI)));
        }
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZLLL;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setNeedIntercept(true);
        }
        this.LIZ.f2793m.setValue(1);
        if (this.LJIIL && (view = this.LJIIIIZZ) != null) {
            C03ZF.LIZ(view, true, 300L, false, null, null, 28);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0cGF] */
    public FullScreenSkyLightManager(FullFeedExtensionsFactory extensions, C1009230cGE mSkylightViewModel) {
        Intrinsics.checkNotNullParameter(mSkylightViewModel, "mSkylightViewModel");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.LIZ = mSkylightViewModel;
        this.LIZIZ = extensions;
        this.LJIIJJI = extensions.LJIJI().getEventType();
        int i = C14HE.LJIIL;
        this.LJIIL = C920003bv.LIZ.LJIIIIZZ;
        this.LJIILIIL = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0cGF
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws Resources.NotFoundException {
                float translationY;
                ViewGroup viewGroup = this.a.LIZJ;
                if (viewGroup != null) {
                    int height = viewGroup.getHeight();
                    FullScreenSkyLightManager fullScreenSkyLightManager = this.a;
                    SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = fullScreenSkyLightManager.LIZLLL;
                    if (skyLightTouchEventFrameLayout != null) {
                        translationY = skyLightTouchEventFrameLayout.getTranslationY();
                    } else {
                        translationY = 0.0f;
                    }
                    int i2 = fullScreenSkyLightManager.LJIIIZ;
                    boolean z = true;
                    if (i2 == height && translationY > 0.0f && translationY - i2 == (UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight()) - C14HE.LJIIJJI()) {
                        return;
                    }
                    if (fullScreenSkyLightManager.LIZ.a) {
                        UnitUtils.dp2px(50.0d);
                        ScreenUtils.getStatusBarHeight();
                        C14HE.LJIIJJI();
                        float fDp2px = ((UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight()) - C14HE.LJIIJJI()) + height;
                        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout2 = fullScreenSkyLightManager.LIZLLL;
                        if (skyLightTouchEventFrameLayout2 != null) {
                            skyLightTouchEventFrameLayout2.animate().cancel();
                            skyLightTouchEventFrameLayout2.setTag(Float.valueOf(fDp2px));
                            skyLightTouchEventFrameLayout2.setTranslationY(fDp2px);
                        }
                        MutableLiveData<C962580b2z> mutableLiveData = fullScreenSkyLightManager.LIZ.h;
                        C962580b2z value = mutableLiveData.getValue();
                        if (value == null || !value.LIZ) {
                            z = false;
                        }
                        mutableLiveData.setValue(new C962580b2z(z, fDp2px));
                    }
                    fullScreenSkyLightManager.LJIIIZ = height;
                }
            }
        };
    }

    public final void LIZIZ(Context context, C1009220cGD followLiveSkyLightFragment, Fragment fragment) {
        Context context2;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(followLiveSkyLightFragment, "followLiveSkyLightFragment");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJIIIIZZ = followLiveSkyLightFragment.H2;
        ViewGroup viewGroup = followLiveSkyLightFragment.u2;
        MutableLiveData<Boolean> mutableLiveData = null;
        if (viewGroup != null) {
            ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LJIILIIL);
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin += UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        } else {
            viewGroup = null;
        }
        this.LIZJ = viewGroup;
        View mTopSpace = followLiveSkyLightFragment.mTopSpace;
        Intrinsics.checkNotNullExpressionValue(mTopSpace, "mTopSpace");
        this.LJ = mTopSpace;
        mTopSpace.setAlpha(0.0f);
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = followLiveSkyLightFragment.y2;
        this.LIZLLL = skyLightTouchEventFrameLayout;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setCallBack(new ALambdaS854S0100000_23(this, 374));
        }
        this.LJFF = followLiveSkyLightFragment.v2;
        this.LJI = followLiveSkyLightFragment.x2;
        this.LJII = context;
        this.LIZ.h.observe(fragment, new C514140JzF(new ALambdaS496S0200000_23(this, fragment, 47)));
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            context2 = viewGroup2.getContext();
        } else {
            context2 = null;
        }
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
            mutableLiveData = ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).h;
        }
        this.LIZ.f.observe(fragment, new AObjectS127S0300000_23(this, mutableLiveData, fragment, 0));
        this.LIZ.i.setValue(4);
        this.LIZ.k.setValue(Integer.valueOf(R.color.__res_0x7f06015b));
        this.LIZ.f2793m.observe(fragment, new AObjectS161S0100000_23(this, 71));
    }

    public final void LJ(float f, final float f2, boolean z, final boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        if (this.LIZLLL == null || this.LJFF == null) {
            return;
        }
        AnimatorSet animatorSet = this.LJIILJJIL;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
        }
        this.LJIILJJIL = null;
        if (z2) {
            ViewGroup viewGroup = this.LIZJ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view = this.LJFF;
            if (view != null) {
                view.setVisibility(0);
            }
            C1009230cGE c1009230cGE = this.LIZ;
            if (c1009230cGE.b) {
                c1009230cGE.i.setValue(3);
            }
        }
        if (z) {
            SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZLLL;
            Intrinsics.checkNotNull(skyLightTouchEventFrameLayout);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(skyLightTouchEventFrameLayout, "translationY", f, f2);
            objectAnimatorOfFloat2.addUpdateListener(new AUListenerS4S0100001_23(this, f, 1));
            if (z2) {
                View view2 = this.LJFF;
                Intrinsics.checkNotNull(view2);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            } else {
                View view3 = this.LJFF;
                Intrinsics.checkNotNull(view3);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
            }
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = new AnimatorSet();
            }
            AnimatorSet animatorSet2 = this.LJIILJJIL;
            Intrinsics.checkNotNull(animatorSet2);
            animatorSet2.setDuration(300L);
            AnimatorSet animatorSet3 = this.LJIILJJIL;
            Intrinsics.checkNotNull(animatorSet3);
            animatorSet3.setInterpolator(new DecelerateInterpolator());
            AnimatorSet animatorSet4 = this.LJIILJJIL;
            Intrinsics.checkNotNull(animatorSet4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0cGG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout2 = this.a.LIZLLL;
                    if (skyLightTouchEventFrameLayout2 != null) {
                        skyLightTouchEventFrameLayout2.setTranslationY(f2);
                    }
                    if (!z2) {
                        ViewGroup viewGroup2 = this.a.LIZJ;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(4);
                        }
                        View view4 = this.a.LJFF;
                        if (view4 != null) {
                            view4.setVisibility(4);
                        }
                    } else {
                        View view5 = this.a.LJFF;
                        if (view5 != null) {
                            view5.setAlpha(1.0f);
                        }
                    }
                    if (z2) {
                        C1009230cGE c1009230cGE2 = this.a.LIZ;
                        if (c1009230cGE2.b) {
                            c1009230cGE2.i.setValue(4);
                        }
                    }
                }
            });
            AnimatorSet animatorSet5 = this.LJIILJJIL;
            Intrinsics.checkNotNull(animatorSet5);
            animatorSet5.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            AnimatorSet animatorSet6 = this.LJIILJJIL;
            Intrinsics.checkNotNull(animatorSet6);
            animatorSet6.start();
            this.LIZ.h.setValue(new C962580b2z(z2, f2));
            return;
        }
        if (!z2) {
            ViewGroup viewGroup2 = this.LIZJ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            View view4 = this.LJFF;
            if (view4 != null) {
                view4.setVisibility(4);
            }
        } else {
            View view5 = this.LJFF;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
        }
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout2 = this.LIZLLL;
        if (skyLightTouchEventFrameLayout2 != null) {
            skyLightTouchEventFrameLayout2.setTranslationY(f2);
        }
        if (z2) {
            C1009230cGE c1009230cGE2 = this.LIZ;
            if (c1009230cGE2.b) {
                c1009230cGE2.i.setValue(4);
            }
        }
        this.LIZ.h.setValue(new C962580b2z(z2, f2));
    }
}
