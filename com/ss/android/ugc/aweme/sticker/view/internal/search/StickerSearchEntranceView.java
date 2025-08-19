package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.C0RSW;
import X.C1825260xUP;
import X.C1825320xUV;
import X.C1826240xVz;
import X.C1826370xWC;
import X.InterfaceC1825450xUi;
import X.InterfaceC1826590xWY;
import X.InterpolatorC699070RNm;
import Y.ACListenerS73S0100000_36;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.search.ISearchGenericEffectViewModel;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class StickerSearchEntranceView implements InterfaceC1826590xWY {
    public static final /* synthetic */ int LJIIL = 0;
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final int LIZLLL;
    public final C1826370xWC LJ;
    public View LJFF;
    public final InterpolatorC699070RNm LJI;
    public final InterpolatorC699070RNm LJII;
    public final InterpolatorC699070RNm LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;

    @Override // X.InterfaceC1826590xWY
    public final boolean LIZ() {
        return this.LJIIJ;
    }

    public final float LJI() {
        if (this.LIZIZ.getHeight() > 0) {
            return this.LIZIZ.getHeight();
        }
        return this.LIZ.getResources().getDimension(R.dimen.__res_0x7f070a6b);
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            if (this.LIZLLL == 2) {
                this.LIZ.setVisibility(0);
                return;
            }
            return;
        }
        this.LIZ.setVisibility(8);
    }

    @Override // X.InterfaceC1826590xWY
    public final void LIZJ(int i) {
        this.LJIIIZ = true;
        int i2 = this.LIZLLL;
        if (i2 == 1) {
            LJIIIZ(i).start();
            this.LJIIJ = true;
            return;
        }
        if (i2 != 2) {
            return;
        }
        if (this.LJIIJ) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LIZJ.getHeight(), i);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(this.LJIIIIZZ);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 172));
            valueAnimatorOfInt.start();
            return;
        }
        LIZLLL(false);
        LJIIIZ(i).start();
        this.LJIIJ = true;
    }

    public final AnimatorSet LJIIIZ(int i) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(90L);
        objectAnimatorOfFloat.setInterpolator(this.LJI);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0xWP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ.setVisibility(8);
            }
        });
        View view = this.LJFF;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
            view = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(210L);
        objectAnimatorOfFloat2.setStartDelay(90L);
        objectAnimatorOfFloat2.setInterpolator(this.LJII);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0xWK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.LJFF;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
                    view2 = null;
                }
                view2.setVisibility(0);
            }
        });
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LIZJ.getHeight(), i);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(this.LJIIIIZZ);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 169));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    public final boolean LJIIIIZZ(int i, boolean z) {
        C1826240xVz c1826240xVz;
        C1826240xVz c1826240xVz2;
        C1826240xVz c1826240xVz3 = (C1826240xVz) this.LJIIJJI.getValue();
        if (c1826240xVz3 == null || !c1826240xVz3.LIZ || !z || (c1826240xVz = (C1826240xVz) this.LJIIJJI.getValue()) == null || c1826240xVz.LJII || (c1826240xVz2 = (C1826240xVz) this.LJIIJJI.getValue()) == null || i != ((int) c1826240xVz2.LIZJ)) {
            return true;
        }
        return false;
    }

    public final AnimatorSet LJII(int i, boolean z) {
        int iLJI;
        C1826240xVz c1826240xVz;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(210L);
        objectAnimatorOfFloat.setInterpolator(this.LJII);
        objectAnimatorOfFloat.setStartDelay(90L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0xWO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ.setVisibility(0);
            }
        });
        View view = this.LJFF;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
            view = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(90L);
        objectAnimatorOfFloat2.setInterpolator(this.LJI);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0xWJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.LJFF;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
                    view2 = null;
                }
                view2.setVisibility(8);
            }
        });
        if (i > 0 && (c1826240xVz = (C1826240xVz) this.LJIIJJI.getValue()) != null && c1826240xVz.LIZ) {
            iLJI = i;
        } else {
            iLJI = (int) LJI();
        }
        boolean zLJIIIIZZ = LJIIIIZZ(i, z);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LIZJ.getHeight(), iLJI);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(this.LJIIIIZZ);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 168));
        AnimatorSet animatorSet = new AnimatorSet();
        if (zLJIIIIZZ) {
            animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat, objectAnimatorOfFloat2);
            return animatorSet;
        }
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    @Override // X.InterfaceC1826590xWY
    public final void LIZIZ(int i, boolean z, boolean z2) {
        int iLJI;
        C1826240xVz c1826240xVz;
        boolean z3 = this.LJIIIZ;
        if (!z3 && !this.LJIIJ) {
            return;
        }
        int i2 = this.LIZLLL;
        if (i2 == 1) {
            if (z) {
                this.LIZIZ.setVisibility(0);
                this.LIZIZ.setAlpha(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(210L);
                objectAnimatorOfFloat.setInterpolator(this.LJII);
                objectAnimatorOfFloat.setStartDelay(90L);
                View view = this.LJFF;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
                    view = null;
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(90L);
                objectAnimatorOfFloat2.setInterpolator(this.LJI);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0xWM
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view2 = this.a.LJFF;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
                            view2 = null;
                        }
                        view2.setVisibility(8);
                    }
                });
                if (i > 0 && (c1826240xVz = (C1826240xVz) this.LJIIJJI.getValue()) != null && c1826240xVz.LIZ) {
                    iLJI = i;
                } else {
                    iLJI = (int) LJI();
                }
                boolean zLJIIIIZZ = LJIIIIZZ(i, z2);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LIZJ.getHeight(), iLJI);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.setInterpolator(this.LJIIIIZZ);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 170));
                AnimatorSet animatorSet = new AnimatorSet();
                if (zLJIIIIZZ) {
                    animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                } else {
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                }
                animatorSet.start();
            } else {
                LJII(i, z2).start();
            }
            this.LJIIJ = false;
        } else if (i2 == 2) {
            if (z) {
                if (z3) {
                    LIZLLL(true);
                    LJII(i, z2).start();
                    this.LJIIJ = false;
                } else {
                    LIZLLL(true);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat3.setDuration(210L);
                    objectAnimatorOfFloat3.setInterpolator(this.LJII);
                    objectAnimatorOfFloat3.setStartDelay(90L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.0xWQ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.LIZIZ.setVisibility(0);
                        }
                    });
                    View view2 = this.LJFF;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
                        view2 = null;
                    }
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat4.setDuration(90L);
                    objectAnimatorOfFloat4.setInterpolator(this.LJI);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0xWL
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view3 = this.a.LJFF;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("searchStickerView");
                                view3 = null;
                            }
                            view3.setVisibility(8);
                        }
                    });
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    animatorSet2.start();
                    this.LJIIJ = false;
                }
            } else {
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.LIZJ.getHeight(), (int) LJI());
                valueAnimatorOfInt2.setDuration(300L);
                valueAnimatorOfInt2.setInterpolator(this.LJIIIIZZ);
                valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(this, 171));
                valueAnimatorOfInt2.start();
                this.LJIIJ = true;
            }
        }
        this.LJIIIZ = false;
    }

    public StickerSearchEntranceView(View searchIcon, View stickerView, View stickerViewContainer, int i, C1826370xWC c1826370xWC) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(searchIcon, "searchIcon");
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        Intrinsics.checkNotNullParameter(stickerViewContainer, "stickerViewContainer");
        this.LIZ = searchIcon;
        this.LIZIZ = stickerView;
        this.LIZJ = stickerViewContainer;
        this.LIZLLL = i;
        this.LJ = c1826370xWC;
        float dimension = searchIcon.getResources().getDimension(R.dimen.__res_0x7f0709f2);
        this.LJI = new InterpolatorC699070RNm(0.3f, 0.0f, 0.9f, 0.6f);
        this.LJII = new InterpolatorC699070RNm(0.0f, 0.4f, 0.2f, 1.0f);
        this.LJIIIIZZ = new InterpolatorC699070RNm(0.4f, 0.0f, 0.2f, 1.0f);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 881));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchIcon, R.id.oia);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchIcon, R.id.y_4_res_0x7f0aa4a1);
        textView.setText(R.string.__res_0x7f118611);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (i != 1) {
            if (i == 2) {
                textView.setVisibility(0);
                layoutParams.width = (int) dimension;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                LIZLLL(true);
                return;
            }
            return;
        }
        LIZLLL(false);
    }

    public final SearchGenericEffectViewContainer LJ(FragmentActivity activity, LifecycleOwner lifecycleOwner, ViewGroup content, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, ISearchGenericEffectViewModel searchViewModel, C1826370xWC stickerViewConfigure) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(searchViewModel, "searchViewModel");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        SearchGenericEffectViewContainer searchGenericEffectViewContainer = new SearchGenericEffectViewContainer(activity, lifecycleOwner, content, requiredDependency, searchViewModel, 2, this.LIZLLL, stickerViewConfigure, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS73S0100000_36(searchGenericEffectViewContainer, 73));
        return searchGenericEffectViewContainer;
    }

    public final C1825320xUV LJFF(FragmentActivity activity, LifecycleOwner lifecycleOwner, ViewGroup content, C0RSW requiredDependency, C1825260xUP optionalDependency, InterfaceC1825450xUi searchStickerViewModel, C1826370xWC stickerViewConfigure) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(searchStickerViewModel, "searchStickerViewModel");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        C1825320xUV c1825320xUV = new C1825320xUV(activity, lifecycleOwner, content, requiredDependency, searchStickerViewModel, 2, this.LIZLLL, stickerViewConfigure, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS73S0100000_36(c1825320xUV, 74));
        return c1825320xUV;
    }
}
