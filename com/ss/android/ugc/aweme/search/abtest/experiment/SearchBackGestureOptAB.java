package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1168140gOX;
import android.content.Context;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("search_back_gesture_opt_ab")
/* loaded from: classes20.dex */
public final class SearchBackGestureOptAB {

    @Group(isDefault = true, value = "线上对照")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(851));

    public static List LJI() {
        return (List) LIZIZ.getValue();
    }

    public static boolean LIZ(Context context) {
        if (!LIZIZ(context) && !LJFF(context) && !LIZLLL(context) && !LIZJ(context)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Context context) {
        if (!SearchBackGestureOptimize.LIZLLL() && C1168140gOX.LJIIJ(context) && LJI().contains("photo_over_scroll_left")) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Context context) {
        if (!LIZIZ(context) && !LJFF(context) && !LIZLLL(context)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Context context) {
        if (!SearchBackGestureOptimize.LIZLLL() && C1168140gOX.LJIIJ(context) && LJI().contains("vertical")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        if (SearchBackGestureOptimize.LIZLLL()) {
            return SearchBackGestureOptimize.LJFF(context);
        }
        if (C1168140gOX.LJIIJ(context) && LJI().contains("general")) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Context context) {
        if (SearchBackGestureOptimize.LIZLLL()) {
            if (SearchBackGestureOptimize.LIZJ().getSugGestureEnable() && SearchBackGestureOptimize.LIZIZ(context)) {
                return true;
            }
            return false;
        }
        if (C1168140gOX.LJIIJ(context) && LJI().contains("intermediate")) {
            return true;
        }
        return false;
    }
}
