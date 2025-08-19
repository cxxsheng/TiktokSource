package com.ss.android.ugc.aweme.projectscreen_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("short_video_cast_config")
/* loaded from: classes45.dex */
public final class SVCastIconShowExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(844));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(846));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(847));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(848));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(843));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(845));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZJ(String str) {
        List list;
        List list2;
        List list3;
        if (str == null) {
            return false;
        }
        Lazy lazy = LIZLLL;
        List list4 = (List) lazy.getValue();
        if (list4 != null && list4.contains(str)) {
            return true;
        }
        List list5 = (List) lazy.getValue();
        if (list5 != null && list5.isEmpty() && (list3 = (List) LJ.getValue()) != null && list3.contains(str)) {
            return false;
        }
        List list6 = (List) lazy.getValue();
        if (list6 != null && list6.isEmpty()) {
            Lazy lazy2 = LJ;
            List list7 = (List) lazy2.getValue();
            if (list7 != null && !list7.isEmpty() && (list2 = (List) lazy2.getValue()) != null && !list2.contains(str)) {
                return true;
            }
        }
        List list8 = (List) lazy.getValue();
        if (list8 == null || !list8.isEmpty() || (list = (List) LJ.getValue()) == null || !list.isEmpty()) {
            return false;
        }
        return true;
    }
}
