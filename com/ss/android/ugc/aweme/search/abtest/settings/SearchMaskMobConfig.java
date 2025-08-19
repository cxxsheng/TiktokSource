package com.ss.android.ugc.aweme.search.abtest.settings;

import X.C1ILZ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@ABKey("search_mask_mob_config")
/* loaded from: classes49.dex */
public final class SearchMaskMobConfig {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"normal_search", "search_history", "search_sug"});

    @Group(isDefault = true, value = "默认")
    public static final C1ILZ LIZIZ = new C1ILZ();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(379));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(858));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(378));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(377));

    public static boolean LIZ() {
        if (LJFF().LIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LJFF().LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LJFF().LIZJ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static boolean LJ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static C1ILZ LJFF() {
        return (C1ILZ) LIZJ.getValue();
    }

    public static boolean LJI(String str) {
        List<String> listLIZLLL;
        if (str == null || str.length() == 0) {
            return false;
        }
        List<String> listLIZLLL2 = LJFF().LIZLLL();
        if (listLIZLLL2 == null || listLIZLLL2.isEmpty() || (listLIZLLL = LJFF().LIZLLL()) == null) {
            listLIZLLL = LIZ;
        }
        return listLIZLLL.contains(str);
    }
}
