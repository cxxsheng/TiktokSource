package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.ext;

import X.C885080Yh5;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.StyleConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class PopularRecommendCardStyle {
    public static final StyleConfig LIZ = C885080Yh5.LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(300));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(301));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(302));

    public static int LIZ() {
        Number numberValueOf;
        DistanceConfig cardMargin = LIZ.getCardMargin();
        if (cardMargin != null) {
            numberValueOf = Integer.valueOf(cardMargin.getLeft());
        } else {
            numberValueOf = Float.valueOf(16.0f);
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numberValueOf.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LIZIZ() {
        Number numberValueOf;
        DistanceConfig cardMargin = LIZ.getCardMargin();
        if (cardMargin != null) {
            numberValueOf = Integer.valueOf(cardMargin.getRight());
        } else {
            numberValueOf = Float.valueOf(16.0f);
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numberValueOf.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
