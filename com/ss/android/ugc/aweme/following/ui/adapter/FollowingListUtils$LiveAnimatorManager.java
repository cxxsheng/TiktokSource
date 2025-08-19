package com.ss.android.ugc.aweme.following.ui.adapter;

import X.C10931049e;
import X.C1832090xfQ;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class FollowingListUtils$LiveAnimatorManager {
    public static final Map<FrameLayout, C1832090xfQ> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS334S0000000_36.get$arr$(259));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS334S0000000_36.get$arr$(260));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS334S0000000_36.get$arr$(258));
    }

    public static void LIZIZ() {
        AnimatorSet animatorSet = (AnimatorSet) LIZIZ.getValue();
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimator = (ValueAnimator) LIZLLL.getValue();
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) LIZJ.getValue();
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    public static void LIZ(FrameLayout frameLayout) {
        if (frameLayout != null) {
            LIZ.put(frameLayout, new C1832090xfQ((C10931049e) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.jfg), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.avatar_live_tag), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.iv_avatar)));
        }
        if (!LIZ.isEmpty()) {
            Lazy lazy = LIZIZ;
            AnimatorSet animatorSet = (AnimatorSet) lazy.getValue();
            if (animatorSet != null) {
                animatorSet.play((Animator) LIZJ.getValue());
            }
            AnimatorSet animatorSet2 = (AnimatorSet) lazy.getValue();
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }
    }
}
