package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module;

import X.C997880bxv;
import com.ss.android.ugc.aweme.feed.model.nearby.UiStyleBgAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyMultiPoiCardBgStyleHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(350));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(344));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(347));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(348));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(349));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(345));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(346));

    public static boolean LJIIIIZZ(Integer num) {
        if (LJII(num) && !LJIIIZ(num)) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(Integer num) {
        if (num != null && num.intValue() > 0 && num.intValue() <= 4) {
            return num.intValue();
        }
        return 1;
    }

    public static boolean LJII(Integer num) {
        if (num != null) {
            if (num.intValue() != UiStyleBgAB.NORMAL.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ(Integer num) {
        int value = UiStyleBgAB.AB_CARD_STYLE_2.getValue();
        if (num == null || num.intValue() != value) {
            int value2 = UiStyleBgAB.AB_CARD_STYLE_2_BTN.getValue();
            if (num != null && num.intValue() == value2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static int[] LIZ(int i, String[] colorStringArray) {
        Intrinsics.checkNotNullParameter(colorStringArray, "colorStringArray");
        if (i != colorStringArray.length) {
            return null;
        }
        int[] iArr = new int[i];
        int i2 = 0;
        for (String str : colorStringArray) {
            iArr[i2] = C997880bxv.LIZJ(str);
            i2++;
        }
        return iArr;
    }

    public static float LIZLLL(int i, int i2) {
        if (i == 0) {
            if (LJIIIIZZ(Integer.valueOf(i2))) {
                return 16.0f;
            }
            if (LJIIIZ(Integer.valueOf(i2))) {
                return 6.0f;
            }
            return 8.0f;
        }
        if (LJIIIIZZ(Integer.valueOf(i2))) {
            return 12.0f;
        }
        if (LJIIIZ(Integer.valueOf(i2))) {
            return 4.0f;
        }
        return 0.0f;
    }

    public static float LJ(int i, int i2) {
        if (i == 0) {
            if (!LJIIIIZZ(Integer.valueOf(i2)) && LJIIIZ(Integer.valueOf(i2))) {
                return 4.0f;
            }
            return 8.0f;
        }
        if (!LJIIIIZZ(Integer.valueOf(i2))) {
            if (LJIIIZ(Integer.valueOf(i2))) {
                return 1.0f;
            }
            return 2.0f;
        }
        return 8.0f;
    }

    public static float LJI(int i, int i2) {
        if (i == 0) {
            if (LJIIIZ(Integer.valueOf(i2))) {
                return 28.0f;
            }
            return 32.0f;
        }
        if (LJIIIZ(Integer.valueOf(i2))) {
            return 22.0f;
        }
        return 26.0f;
    }

    public static float LIZJ(int i, int i2, int i3) {
        if (i2 == 0) {
            if (!LJIIIIZZ(Integer.valueOf(i3))) {
                if (LJIIIZ(Integer.valueOf(i3))) {
                    return 0.0f;
                }
                return 4.0f;
            }
            return 12.0f;
        }
        if (!LJIIIIZZ(Integer.valueOf(i3))) {
            if (i <= 2) {
                return 0.0f;
            }
            return 4.0f;
        }
        return 12.0f;
    }

    public static float LJFF(int i, int i2, int i3) {
        if (i2 == 0) {
            if (!LJIIIIZZ(Integer.valueOf(i3))) {
                if (LJIIIZ(Integer.valueOf(i3))) {
                    return 32.0f;
                }
                return 24.0f;
            }
            return 28.0f;
        }
        if (!LJIIIIZZ(Integer.valueOf(i3))) {
            if (LJIIIZ(Integer.valueOf(i3))) {
                return 32.0f;
            }
            if (i <= 2) {
                return 16.0f;
            }
            return 24.0f;
        }
        return 28.0f;
    }
}
