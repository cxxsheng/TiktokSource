package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1168140gOX;
import android.content.Context;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_back_gesture_optimize")
/* loaded from: classes20.dex */
public final class SearchBackGestureOptimize {

    @Group(isDefault = true, value = "线上对照")
    public static final SearchBackGestureOptimizeConfig LIZ = new SearchBackGestureOptimizeConfig(false, 60, 0.4f, false, true, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(494));

    public static SearchBackGestureOptimizeConfig LIZJ() {
        return (SearchBackGestureOptimizeConfig) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        return LIZJ().getEnable();
    }

    public static boolean LIZ(Context context) {
        if (LIZJ().getDetailBackGestureEnable() && LIZIZ(context)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        if (LIZJ().getEnable() && C1168140gOX.LJIIJ(context)) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Context context) {
        if (LIZJ().getLynxDetailBackGestureEnable() && LIZ(context)) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Context context) {
        if (LIZJ().getResultGestureEnable() && LIZIZ(context)) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Context context) {
        if (LIZIZ(context) && LIZJ().getSlideByActivityEnable()) {
            return true;
        }
        return false;
    }
}
