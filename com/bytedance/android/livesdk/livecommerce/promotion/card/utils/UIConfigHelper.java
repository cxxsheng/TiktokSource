package com.bytedance.android.livesdk.livecommerce.promotion.card.utils;

import X.C0DU9;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class UIConfigHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(int i) {
        if (i == -1) {
            return -1;
        }
        if (i == -2) {
            return -2;
        }
        if (i <= 0) {
            return 0;
        }
        return UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(i));
    }

    public static void LIZLLL(View view, IPromotionUIConfig.Style style) {
        int iLIZJ;
        int iLIZJ2;
        int iLIZJ3;
        int iLIZJ4;
        int iLIZJ5;
        int iLIZJ6;
        int iLIZJ7;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(style, "style");
        Integer numValueOf = Integer.valueOf(style.getVisibility());
        int iIntValue = numValueOf.intValue();
        int iLIZJ8 = 0;
        if (iIntValue == 0 || iIntValue == 1) {
            if (numValueOf.intValue() == 0) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
        IPromotionUIConfig.Layout layout = style.getLayout();
        if (layout != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = LIZIZ(layout.getWidth());
            layoutParams.height = LIZIZ(layout.getHeight());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            Integer paddingLeft = layout.getPaddingLeft();
            if (paddingLeft != null) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(paddingLeft);
            } else {
                iLIZJ = 0;
            }
            Integer paddingTop = layout.getPaddingTop();
            if (paddingTop != null) {
                iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(paddingTop);
            } else {
                iLIZJ2 = 0;
            }
            Integer paddingRight = layout.getPaddingRight();
            if (paddingRight != null) {
                iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(paddingRight);
            } else {
                iLIZJ3 = 0;
            }
            Integer paddingBottom = layout.getPaddingBottom();
            if (paddingBottom != null) {
                iLIZJ4 = UtilityKotlinExtentionsKt.LIZJ(paddingBottom);
            } else {
                iLIZJ4 = 0;
            }
            view.setPadding(iLIZJ, iLIZJ2, iLIZJ3, iLIZJ4);
            Integer marginLeft = layout.getMarginLeft();
            if (marginLeft != null) {
                iLIZJ5 = UtilityKotlinExtentionsKt.LIZJ(marginLeft);
            } else {
                iLIZJ5 = 0;
            }
            Integer marginTop = layout.getMarginTop();
            if (marginTop != null) {
                iLIZJ6 = UtilityKotlinExtentionsKt.LIZJ(marginTop);
            } else {
                iLIZJ6 = 0;
            }
            Integer marginRight = layout.getMarginRight();
            if (marginRight != null) {
                iLIZJ7 = UtilityKotlinExtentionsKt.LIZJ(marginRight);
            } else {
                iLIZJ7 = 0;
            }
            Integer marginBottom = layout.getMarginBottom();
            if (marginBottom != null) {
                iLIZJ8 = UtilityKotlinExtentionsKt.LIZJ(marginBottom);
            }
            C0DU9.LJ(view, false, iLIZJ5, iLIZJ6, iLIZJ7, iLIZJ8);
        }
        IPromotionUIConfig.Design design = style.getDesign();
        if (design != null) {
            LIZJ(view, design);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final android.view.View r15, com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig.Design r16) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper.LIZJ(android.view.View, com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig$Design):void");
    }

    @JvmStatic
    public static final void LIZ(final GenericDraweeView genericDraweeView, final View view, final Runnable runnable) {
        if (genericDraweeView == null || view == null) {
            return;
        }
        view.setVisibility(8);
        genericDraweeView.setVisibility(0);
        genericDraweeView.setAlpha(1.0f);
        genericDraweeView.animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.04X4
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ long d = 300;
            public final /* synthetic */ AnimatorListenerAdapter e = null;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                genericDraweeView.setVisibility(8);
                view.setVisibility(0);
                view.setAlpha(0.0f);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                ViewPropertyAnimator duration = view.animate().alpha(1.0f).setDuration(this.d);
                final AnimatorListenerAdapter animatorListenerAdapter = this.e;
                duration.setListener(new AnimatorListenerAdapter() { // from class: X.04X3
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                        AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                        if (animatorListenerAdapter2 != null) {
                            animatorListenerAdapter2.onAnimationEnd(animation2);
                        }
                    }
                }).start();
            }
        }).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(androidx.constraintlayout.widget.ConstraintLayout r14, java.util.Map r15, X.C0OIG r16) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper.LJ(androidx.constraintlayout.widget.ConstraintLayout, java.util.Map, X.0OIG):void");
    }
}
