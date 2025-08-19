package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim;

import X.C1071660dsv;
import X.C14HE;
import X.C1659230tAc;
import X.C1664320tIp;
import X.C1664480tJ5;
import X.C1667360tNj;
import X.C1667370tNk;
import X.C20224513y4;
import X.C920003bv;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS197S0100000_12;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS217S0100000_33;
import Y.AUListenerS226S0200000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HorizonViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailCropExperiment;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui.LongPressPlayControlModalUIHelper;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosOptByReviewAB;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class BottomInAnimPresenter extends BaseTransitionPresenter {

    /* renamed from: m, reason: collision with root package name */
    public final int f7762m;
    public final int n;
    public final Lazy o;
    public final Lazy p;
    public int q;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final int LJJJ() {
        return this.f7762m;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final int LJJJI() {
        return this.n;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final void LJJJJJL() {
        int screenHeight;
        if (this.i) {
            return;
        }
        Integer numValueOf = Integer.valueOf(LJJIJL().getImageHeight());
        if (numValueOf.intValue() > 0) {
            screenHeight = numValueOf.intValue();
        } else {
            int iLJIIJJI = C14HE.LJIIJJI();
            int i = C14HE.LJIJ;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity fragmentActivity = this.h;
            c14he.getClass();
            screenHeight = ((ScreenUtils.getScreenHeight(this.h) - i) - iLJIIJJI) - C14HE.LJ(fragmentActivity);
        }
        this.q = screenHeight;
    }

    public final C1667370tNk LJJJJLI() {
        View viewFindViewById;
        View viewYk1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.i || (viewFindViewById = this.h.findViewById(R.id.jje)) == null || (viewYk1 = LJJJJ().Yk1()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewYk1, R.id.tbe)) == null) {
            return null;
        }
        return new C1667370tNk(viewFindViewById, viewYk1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final void LJJJJI() {
        int screenHeight;
        View viewFindViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1667370tNk c1667370tNkLJJJJLI = LJJJJLI();
        if (c1667370tNkLJJJJLI == null) {
            C1071660dsv c1071660dsvLJJJJ = LJJJJ();
            c1071660dsvLJJJJ.f = false;
            c1071660dsvLJJJJ.g.LJIIIIZZ(Unit.INSTANCE);
            FragmentActivity fragmentActivity = this.h;
            StatusBarUtil.setStatusBarColor(fragmentActivity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060004));
            return;
        }
        AnimatorSet duration = new AnimatorSet().setDuration(200L);
        final List<View> listLJJJJL = LJJJJL(c1667370tNkLJJJJLI);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(listLJJJJL, 76));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03YH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Iterator it = listLJJJJL.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setAlpha(1.0f);
                }
            }
        });
        AnimatorSet.Builder builderPlay = duration.play(valueAnimatorOfFloat);
        Intrinsics.checkNotNull(builderPlay);
        LJJJJLL(builderPlay, c1667370tNkLJJJJLI, true);
        final View view = c1667370tNkLJJJJLI.LIZJ;
        final int i = view.getLayoutParams().height;
        int i2 = this.q;
        if (i2 != i) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 72));
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.041k
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    View view2 = view;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.height = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            });
            builderPlay.with(valueAnimatorOfInt);
        }
        if (Intrinsics.areEqual("locate_page_center", LJJIJL().getEnterLocate()) && (screenHeight = ((int) ((ScreenUtils.getScreenHeight(getContext()) - StatusBarUtil.getStatusBarHeight()) / 2.0f)) - (i + ((Number) this.o.getValue()).intValue())) < 0 && (viewFindViewById = this.h.findViewById(R.id.jje)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.a06)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                if (behavior instanceof AppBarLayout.Behavior) {
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, screenHeight);
                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS197S0100000_12(behavior, 0));
                    builderPlay.with(valueAnimatorOfInt2);
                }
            }
        }
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0tNi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1071660dsv c1071660dsvLJJJJ2 = this.a.LJJJJ();
                c1071660dsvLJJJJ2.f = false;
                c1071660dsvLJJJJ2.g.LJIIIIZZ(Unit.INSTANCE);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1071660dsv c1071660dsvLJJJJ2 = this.a.LJJJJ();
                c1071660dsvLJJJJ2.f = false;
                c1071660dsvLJJJJ2.g.LJIIIIZZ(Unit.INSTANCE);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.LJJJJ().f = true;
            }
        });
        duration.start();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final void LJJJJIZL() {
        HorizonViewPager horizonViewPager;
        int size;
        String str;
        ImageUrlStruct imageUrlStruct;
        Integer numLIZ;
        C1667370tNk c1667370tNkLJJJJLI = LJJJJLI();
        if (c1667370tNkLJJJJLI == null) {
            LJJIZ(1);
            return;
        }
        if (PhotosOptByReviewAB.LIZ().getFlowPageOutAnim() && !Intrinsics.areEqual(LJJJJ().k.getValue(), Boolean.TRUE)) {
            LJJIZ(1);
            return;
        }
        View view = c1667370tNkLJJJJLI.LIZJ;
        int i = view.getLayoutParams().height;
        LJJJJ().f2897t.setValue(0);
        AnimatorSet duration = new AnimatorSet().setDuration(200L);
        List<View> listLJJJJL = LJJJJL(c1667370tNkLJJJJLI);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(listLJJJJL, 78));
        AnimatorSet.Builder builderPlay = duration.play(valueAnimatorOfFloat);
        try {
            C1664480tJ5 c1664480tJ5 = PhotoDetailCropExperiment.LIZ;
            if (PhotoDetailCropExperiment.LIZLLL(LJJIJLIJ()) && (horizonViewPager = (HorizonViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1667370tNkLJJJJLI.LIZJ, R.id.wjc)) != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004);
                View viewLIZ = C1667360tNj.LIZ(horizonViewPager);
                if (viewLIZ != null && (numLIZ = LongPressPlayControlModalUIHelper.LIZ(viewLIZ)) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = numLIZ.intValue();
                }
                int currentItem = horizonViewPager.getCurrentItem();
                List<ImageUrlStruct> list = LJJIJLIJ().images;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (currentItem < size) {
                    List<ImageUrlStruct> list2 = LJJIJLIJ().images;
                    if (list2 != null && (imageUrlStruct = list2.get(horizonViewPager.getCurrentItem())) != null) {
                        str = imageUrlStruct.uri;
                    } else {
                        str = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06011b);
                    C1659230tAc c1659230tAcLIZIZ = C1664320tIp.LIZIZ.LIZIZ(LJJIJLIJ(), str);
                    if (c1659230tAcLIZIZ != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = c1659230tAcLIZIZ.LIZ;
                    }
                    if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 != iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22) {
                        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                        valueAnimatorOfArgb.addUpdateListener(new AUListenerS217S0100000_33(horizonViewPager, 4));
                        builderPlay.with(valueAnimatorOfArgb);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.ani2.BottomInAnimPresenter", "startBottomExitAnim", "java/lang/Exception", ProfileManager.VERSION);
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(e, "BottomInAnimPresenter: startBottomExitAnim");
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060004);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f0603d9);
        if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 != iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24) {
            ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
            valueAnimatorOfArgb2.addUpdateListener(new AUListenerS226S0200000_33(this, c1667370tNkLJJJJLI, 0));
            builderPlay.with(valueAnimatorOfArgb2);
        }
        Intrinsics.checkNotNull(builderPlay);
        LJJJJLL(builderPlay, c1667370tNkLJJJJLI, false);
        int i2 = this.q;
        if (i != i2) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 77));
            builderPlay.with(valueAnimatorOfInt);
        }
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0tNh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJJIZ(2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJJIZ(2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C846220X1l.LIZ(this.a.h).Zk1(new NavigationBarHelper.ColorInfo(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24, Boolean.FALSE));
            }
        });
        duration.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomInAnimPresenter(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f7762m = R.anim.__res_0x7f0102d4;
        this.n = R.anim.__res_0x7f0102d5;
        this.o = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24(this, 92));
        this.p = CommonUtilsKt.LJJIIZ(AFLambdaS323S0000000_25.get$arr$(122));
    }

    public final List<View> LJJJJL(C1667370tNk c1667370tNk) {
        ArrayList arrayList = new ArrayList();
        C20224513y4.LIZIZ(arrayList, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1667370tNk.LIZ, ((Number) this.p.getValue()).intValue()));
        C20224513y4.LIZIZ(arrayList, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1667370tNk.LIZ, R.id.syk));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1667370tNk.LIZIZ, R.id.ta9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getId() != R.id.tbb) {
                arrayList.add(childAt);
            } else {
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup2 = (ViewGroup) childAt;
                int childCount2 = viewGroup2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt2 = viewGroup2.getChildAt(i2);
                    if (Intrinsics.areEqual(childAt2, c1667370tNk.LIZJ)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt2, R.id.progress_bar);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null || !Boolean.valueOf(ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)).booleanValue()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        C20224513y4.LIZIZ(arrayList, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    } else {
                        C20224513y4.LIZIZ(arrayList, childAt2);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LJJJJLL(AnimatorSet.Builder builder, C1667370tNk c1667370tNk, boolean z) {
        final float f;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1667370tNk.LIZ, ((Number) this.p.getValue()).intValue());
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1667370tNk.LIZ, R.id.fht);
        float f2 = 0.0f;
        if (z) {
            f2 = -((Number) this.o.getValue()).intValue();
            f = 0.0f;
        } else {
            f = -((Number) this.o.getValue()).intValue();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 11));
        if (z) {
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07lK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTranslationY(f);
                }
            });
        }
        builder.with(valueAnimatorOfFloat);
    }
}
