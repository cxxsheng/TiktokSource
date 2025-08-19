package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C855830Xb0;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("homepage_long_press_setting")
/* loaded from: classes14.dex */
public final class C2HomePageLongPressExp {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"direct_switch_c2", "refresh", "preview_mode"});

    @Group(isDefault = true, value = "线上对照")
    public static final C855830Xb0 LIZIZ = new C855830Xb0(0, 0, 0, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preview_mode", "展示视图预览"), TuplesKt.to("direct_switch_c2", "切换单双列"), TuplesKt.to("refresh", "刷新内容")), "", 0, 0, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(182));

    public static C855830Xb0 LIZLLL() {
        return (C855830Xb0) LIZJ.getValue();
    }

    public static boolean LIZ() {
        if (LIZJ() && LIZLLL().LIZJ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZJ() && LIZLLL().LJFF() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZLLL().LJ() == 1 && C2FeedSwitchPreviewEntry.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static Map LJFF() {
        Map<String, String> mapLJII = LIZLLL().LJII();
        mapLJII.keySet().retainAll(LIZ);
        return mapLJII;
    }

    public static List LJ() {
        if (!LIZIZ()) {
            return null;
        }
        List<String> listLJI = LIZLLL().LJI();
        if (listLJI != null) {
            listLJI.retainAll(LIZ);
        }
        if (!LIZ() && listLJI != null) {
            listLJI.remove("direct_switch_c2");
        }
        return listLJI;
    }
}
