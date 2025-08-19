package com.ss.android.ugc.aweme.profile.cardentry;

import X.C856600XcF;
import X.InterpolatorC836940Wld;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class DiamondCardEntryUtils {
    public static final DiamondCardEntryUtils LIZ = new DiamondCardEntryUtils();
    public static final int LIZIZ = UnitUtils.dp2px(16.0d);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(507));
    public static final int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static boolean LIZJ() {
        Keva keva = (Keva) LIZJ.getValue();
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card_entry_has_shown_diamond_guide");
        sb.append(strTryGetDeviceId);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static void LJ() {
        Keva keva = (Keva) LIZJ.getValue();
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card_entry_has_shown_diamond_guide");
        sb.append(strTryGetDeviceId);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public static boolean LIZLLL(IProfileCardEntryView.CardAppearance cardAppearance) {
        if (cardAppearance == null) {
            return false;
        }
        IProfileCardEntryView.CardAppearance.CardShowingStyle cardShowingStyle = cardAppearance.LIZJ;
        if (cardShowingStyle != IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_ICON && cardShowingStyle != IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_WITH_BACKGROUND) {
            return false;
        }
        return true;
    }

    public static int LIZ(int i) {
        if (i <= 1) {
            return 0;
        }
        int screenWidth = ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - (LIZIZ * 2);
        ProfileLargeFontModeUtil.LIZ.getClass();
        return (screenWidth - (ProfileLargeFontModeUtil.LJIIJJI(67) * i)) / (i - 1);
    }

    public static AnimatorSet LIZIZ(CardEntriesScrollView cardEntriesScrollView, final C856600XcF wrapper) {
        int measuredWidth;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (cardEntriesScrollView == null) {
            wrapper.LIZJ();
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(cardEntriesScrollView, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        int measuredWidth2 = (measuredWidth - cardEntriesScrollView.getMeasuredWidth()) + (LIZIZ * 2);
        float f = 104;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (measuredWidth2 >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) || measuredWidth2 <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            if (measuredWidth2 <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                wrapper.LIZJ();
                return null;
            }
            measuredWidth2 = iRoundToInt;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(cardEntriesScrollView, "scrollX", 0, measuredWidth2);
        objectAnimatorOfInt.setDuration(800L);
        objectAnimatorOfInt.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(cardEntriesScrollView, "scrollX", measuredWidth2, 0);
        objectAnimatorOfInt2.setStartDelay(800L);
        objectAnimatorOfInt2.setDuration(200L);
        objectAnimatorOfInt2.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
        float f2 = 48;
        ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(cardEntriesScrollView, "scrollX", 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        objectAnimatorOfInt3.setStartDelay(1000L);
        objectAnimatorOfInt3.setDuration(200L);
        objectAnimatorOfInt3.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
        ObjectAnimator objectAnimatorOfInt4 = ObjectAnimator.ofInt(cardEntriesScrollView, "scrollX", MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        objectAnimatorOfInt4.setStartDelay(1200L);
        objectAnimatorOfInt4.setDuration(200L);
        objectAnimatorOfInt4.setInterpolator(new InterpolatorC836940Wld(0.37f, 0.0f, 0.63f, 1.0f));
        float f3 = 8;
        ObjectAnimator objectAnimatorOfInt5 = ObjectAnimator.ofInt(cardEntriesScrollView, "scrollX", 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        objectAnimatorOfInt5.setStartDelay(1400L);
        objectAnimatorOfInt5.setDuration(200L);
        objectAnimatorOfInt5.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
        ObjectAnimator objectAnimatorOfInt6 = ObjectAnimator.ofInt(cardEntriesScrollView, "scrollX", MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        objectAnimatorOfInt6.setStartDelay(1600L);
        objectAnimatorOfInt6.setDuration(200L);
        objectAnimatorOfInt6.setInterpolator(new InterpolatorC836940Wld(0.37f, 0.0f, 0.63f, 1.0f));
        animatorSet.playTogether(objectAnimatorOfInt, objectAnimatorOfInt2, objectAnimatorOfInt3, objectAnimatorOfInt4, objectAnimatorOfInt5, objectAnimatorOfInt6);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0erN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                wrapper.LIZJ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                wrapper.LIZIZ();
            }
        });
        return animatorSet;
    }
}
