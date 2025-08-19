package com.bytedance.android.shopping.mall.opt;

import X.C404400Fmd;
import X.C584210Moy;
import X.C584280Mp5;
import X.C584290Mp6;
import X.C584300Mp7;
import X.C584310Mp8;
import X.C584320Mp9;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.list.ListEngineOptConfig;
import com.bytedance.android.shopping.mall.feed.help.ECMallGulPrefetch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallOptUtil {
    public static String LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(350));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(360));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(359));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(363));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(362));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(356));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(361));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(354));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(358));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(357));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(348));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(349));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(355));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(351));

    public static C584210Moy LIZLLL() {
        return (C584210Moy) LIZIZ.getValue();
    }

    public static C404400Fmd LJ() {
        return (C404400Fmd) LJIILJJIL.getValue();
    }

    public static C584320Mp9 LJFF() {
        return (C584320Mp9) LJIIIZ.getValue();
    }

    public static C584290Mp6 LJI() {
        return (C584290Mp6) LJII.getValue();
    }

    public static boolean LIZIZ(String str) {
        return LIZ(str, AFLambdaS311S0000000_14.get$arr$(352));
    }

    public static boolean LIZJ(String str) {
        return LIZ(str, AFLambdaS311S0000000_14.get$arr$(353));
    }

    public static boolean LIZ(String str, Function0 function0) {
        List<String> listLIZIZ;
        if (str == null || LJ().LIZIZ() == null || (listLIZIZ = LJ().LIZIZ()) == null || !listLIZIZ.contains(str)) {
            return false;
        }
        return ((Boolean) function0.invoke()).booleanValue();
    }

    public static int LJIIIIZZ(int i, String str) {
        Integer numLJ;
        Integer numLIZLLL;
        if (str != null && (numLJ = LJI().LJ()) != null) {
            int iIntValue = numLJ.intValue();
            if (!Intrinsics.areEqual(str, "xtab_homepage") ? !Intrinsics.areEqual(str, "order_homepage") ? ((iIntValue >> 2) & 1) != 1 : ((iIntValue >> 1) & 1) != 1 : (iIntValue & 1) != 1) {
                return -1;
            }
            Integer numLJFF = LJI().LJFF();
            if (numLJFF != null && ((numLJFF.intValue() >> i) & 1) == 1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3 || (numLIZLLL = LJI().LIZLLL()) == null) {
                                return -1;
                            }
                            return numLIZLLL.intValue();
                        }
                        Integer numLIZIZ = LJI().LIZIZ();
                        if (numLIZIZ == null) {
                            return -1;
                        }
                        return numLIZIZ.intValue();
                    }
                    Integer numLIZJ = LJI().LIZJ();
                    if (numLIZJ == null) {
                        return -1;
                    }
                    return numLIZJ.intValue();
                }
                Integer numLIZ = LJI().LIZ();
                if (numLIZ != null) {
                    return numLIZ.intValue();
                }
            }
        }
        return -1;
    }

    public static ListEngineOptConfig LJII(C584310Mp8 c584310Mp8, C584210Moy c584210Moy, String str) {
        C584300Mp7 c584300Mp7LJIIJJI;
        Integer numLIZJ;
        Integer numLIZIZ;
        Integer numLIZ;
        Integer num;
        Integer num2;
        Map<String, Integer> mapLJI;
        Set<String> setKeySet;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList<String> arrayListLJFF = c584210Moy.LJFF();
        if (arrayListLJFF != null && arrayListLJFF.contains(str) && (mapLJI = c584210Moy.LJI()) != null && (setKeySet = mapLJI.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(it.next());
            }
        }
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        Integer num3 = null;
        if (iHybridHostABServiceAbService != null) {
            c584300Mp7LJIIJJI = iHybridHostABServiceAbService.LJIIJJI();
        } else {
            c584300Mp7LJIIJJI = null;
        }
        if (c584310Mp8 != null) {
            numLIZJ = c584310Mp8.LIZJ();
            numLIZIZ = c584310Mp8.LIZIZ();
            numLIZ = c584310Mp8.LIZ();
        } else {
            numLIZJ = null;
            numLIZIZ = null;
            numLIZ = null;
        }
        Lazy<C584280Mp5> lazy = ECMallGulPrefetch.LJII;
        Integer numLJI = ECMallGulPrefetch.Companion.LIZ().LJI(str);
        Integer numLJII = ECMallGulPrefetch.Companion.LIZ().LJII(str);
        Integer numLIZJ2 = ECMallGulPrefetch.Companion.LIZ().LIZJ();
        boolean zLIZ = ECMallGulPrefetch.Companion.LIZ().LIZ(str);
        if (c584300Mp7LJIIJJI != null) {
            num3 = c584300Mp7LJIIJJI.LJFF;
            num = c584300Mp7LJIIJJI.LJI;
            num2 = c584300Mp7LJIIJJI.LJII;
        } else {
            num = null;
            num2 = null;
        }
        return new ListEngineOptConfig(numLIZJ, numLIZIZ, numLIZ, numLJI, numLJII, numLIZJ2, null, Boolean.valueOf(zLIZ), linkedHashSet, num3, num, num2, 64);
    }
}
