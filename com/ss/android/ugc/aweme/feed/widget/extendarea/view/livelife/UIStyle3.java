package com.ss.android.ugc.aweme.feed.widget.extendarea.view.livelife;

import X.C1EWD;
import X.C915890Zpg;
import X.C922910a10;
import X.C922930a12;
import X.InterfaceC922920a11;
import Y.AUListenerS207S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class UIStyle3 implements InterfaceC922920a11 {
    public final C922910a10 LIZIZ;
    public final TranslateAnimation LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public UIStyle3(C922910a10 itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZIZ = itemView;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        this.LIZJ = translateAnimation;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(this, 733));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(this, 732));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(this, 731));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(this, 730));
    }

    @Override // X.InterfaceC922920a11
    public final void LIZ(PreviewExtendArea previewExtendArea) {
        List<String> list;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ConstraintLayout.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        if (previewExtendArea == null) {
            return;
        }
        ViewGroup bottomGroup = this.LIZIZ.getBottomGroup();
        if (bottomGroup != null) {
            bottomGroup.setAlpha(1.0f);
        }
        this.LIZIZ.setAlpha(1.0f);
        this.LIZIZ.clearAnimation();
        ViewGroup bottomGroup2 = this.LIZIZ.getBottomGroup();
        if (bottomGroup2 != null) {
            bottomGroup2.clearAnimation();
        }
        ViewGroup midGroup = this.LIZIZ.getMidGroup();
        if (midGroup != null) {
            midGroup.clearAnimation();
        }
        FrameLayout mPreIconContainer = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer != null) {
            mPreIconContainer.clearAnimation();
        }
        FrameLayout mPreIconContainer2 = this.LIZIZ.getMPreIconContainer();
        ConstraintLayout.LayoutParams layoutParams7 = null;
        if (mPreIconContainer2 != null) {
            mPreIconContainer2.setBackground(null);
        }
        ImageModel extendIcon = previewExtendArea.getExtendIcon();
        if (extendIcon != null) {
            list = extendIcon.mUrls;
        } else {
            list = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(this.LIZIZ.getPreIcon());
        InterfaceC922920a11.LIZ.getClass();
        if (C922930a12.LIZ(previewExtendArea)) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(C915890Zpg.LIZ(4.0f));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            SmartImageView preIcon = this.LIZIZ.getPreIcon();
            if (preIcon != null) {
                preIcon.setPadding((int) C915890Zpg.LIZ(2.0f), (int) C915890Zpg.LIZ(2.0f), (int) C915890Zpg.LIZ(2.0f), (int) C915890Zpg.LIZ(2.0f));
            }
            FrameLayout mPreIconContainer3 = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer3 != null) {
                FrameLayout mPreIconContainer4 = this.LIZIZ.getMPreIconContainer();
                if (mPreIconContainer4 != null && (layoutParams6 = mPreIconContainer4.getLayoutParams()) != null) {
                    layoutParams6.height = C915890Zpg.LIZIZ(38);
                    layoutParams6.width = C915890Zpg.LIZIZ(38);
                } else {
                    layoutParams6 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer3, layoutParams6);
            }
            ViewGroup midGroup2 = this.LIZIZ.getMidGroup();
            if (midGroup2 != null) {
                ViewGroup midGroup3 = this.LIZIZ.getMidGroup();
                if (midGroup3 != null) {
                    layoutParams4 = midGroup3.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams5.bottomToBottom = -1;
                    layoutParams7 = layoutParams5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup2, layoutParams7);
            }
        } else {
            SmartImageView preIcon2 = this.LIZIZ.getPreIcon();
            if (preIcon2 != null) {
                preIcon2.setPadding(0, 0, 0, 0);
            }
            FrameLayout mPreIconContainer5 = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer5 != null) {
                FrameLayout mPreIconContainer6 = this.LIZIZ.getMPreIconContainer();
                if (mPreIconContainer6 != null && (layoutParams3 = mPreIconContainer6.getLayoutParams()) != null) {
                    layoutParams3.height = C915890Zpg.LIZIZ(20);
                    layoutParams3.width = C915890Zpg.LIZIZ(20);
                } else {
                    layoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer5, layoutParams3);
            }
            ViewGroup midGroup4 = this.LIZIZ.getMidGroup();
            if (midGroup4 != null) {
                ViewGroup midGroup5 = this.LIZIZ.getMidGroup();
                if (midGroup5 != null) {
                    layoutParams = midGroup5.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.bottomToBottom = 0;
                    layoutParams7 = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup4, layoutParams7);
            }
        }
        lightenImageRequestBuilderLoad.display();
    }

    public final void LIZJ(boolean z, boolean z2, final ExtendViewFlipper extendViewFlipper) {
        float[] fArr;
        int[] iArr;
        if (z) {
            fArr = new float[]{0.0f, 1.0f};
            iArr = new int[]{C915890Zpg.LIZIZ(20), C915890Zpg.LIZIZ(38)};
        } else {
            fArr = new float[]{1.0f, 0.0f};
            iArr = new int[]{C915890Zpg.LIZIZ(38), C915890Zpg.LIZIZ(20)};
        }
        if (z != z2) {
            this.LIZIZ.setVisibility(0);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS207S0100000_22(this, 10));
            valueAnimatorOfFloat.start();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(iArr, iArr.length));
            valueAnimatorOfInt.setDuration(400L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS207S0100000_22(this, 11));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0a2s
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    extendViewFlipper.showNext();
                }
            });
            valueAnimatorOfInt.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
        valueAnimatorOfFloat2.setDuration(200L);
        if (!z) {
            valueAnimatorOfFloat2.setStartDelay(200L);
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0a17
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ.setVisibility(0);
            }
        });
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS207S0100000_22(this, 12));
        valueAnimatorOfFloat2.start();
    }

    @Override // X.InterfaceC922920a11
    public final void LIZIZ(PreviewExtendArea previewExtendArea, PreviewExtendArea previewExtendArea2, boolean z, ExtendViewFlipper flipperView) {
        Animation animation;
        Animation animation2;
        Intrinsics.checkNotNullParameter(flipperView, "flipperView");
        C1EWD.LIZJ(4, "ExtendAreaWidget_UIStyle3", String.valueOf(z));
        flipperView.setInAnimation(null);
        flipperView.setOutAnimation(null);
        InterfaceC922920a11.LIZ.getClass();
        if (C922930a12.LIZ(previewExtendArea) && C922930a12.LIZ(previewExtendArea2)) {
            if (z) {
                animation = (Animation) this.LIZLLL.getValue();
            } else {
                animation = (Animation) this.LJ.getValue();
            }
            ViewGroup midGroup = this.LIZIZ.getMidGroup();
            if (midGroup != null) {
                midGroup.startAnimation(animation);
            }
            ViewGroup bottomGroup = this.LIZIZ.getBottomGroup();
            if (bottomGroup != null) {
                bottomGroup.startAnimation(animation);
            }
            FrameLayout mPreIconContainer = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer != null) {
                if (z) {
                    animation2 = (Animation) this.LJFF.getValue();
                } else {
                    animation2 = (Animation) this.LJI.getValue();
                }
                mPreIconContainer.startAnimation(animation2);
            }
            if (z) {
                flipperView.setInAnimation(this.LIZJ);
                flipperView.setOutAnimation(this.LIZJ);
                flipperView.showNext();
                return;
            }
            return;
        }
        if (!C922930a12.LIZ(previewExtendArea) && !C922930a12.LIZ(previewExtendArea2)) {
            if (!z) {
                return;
            }
            flipperView.showNext();
        } else if (!C922930a12.LIZ(previewExtendArea)) {
            LIZJ(true, z, flipperView);
        } else {
            LIZJ(false, z, flipperView);
        }
    }
}
