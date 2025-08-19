package com.ss.android.ugc.aweme.homepage.operation.business.lottie.lottie;

import X.C11HD;
import X.C19911112oc;
import X.C1FEP;
import X.C20305914Qs;
import X.C2307601FEd;
import X.C2307621FEf;
import X.C2307631FEg;
import X.C2307651FEi;
import X.C2307681FEl;
import X.C807102yo;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.IHomeTabLottieService;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HomeTabLottieServiceImpl implements IHomeTabLottieService {
    public static volatile HomeTabLottieServiceImpl LIZ;

    public static HomeTabLottieServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (HomeTabLottieServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeTabLottieServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.lottie.IHomeTabLottieService
    public final C2307681FEl LIZ(String bizId) {
        String strLJ;
        String strLJI;
        String strLJFF;
        String strLJII;
        int iLJIIIIZZ;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        String strLIZ;
        Integer numLIZ;
        Integer numLIZIZ;
        Integer numLIZJ;
        Integer numLIZLLL;
        Integer numLIZJ2;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
        C1FEP c1fepLIZJ = HomeTabLottieConfigManager.LIZJ(bizId);
        String strLIZIZ = null;
        if (c1fepLIZJ == null) {
            return null;
        }
        String strLJ2 = c1fepLIZJ.LJ();
        if (strLJ2 == null) {
            strLJ2 = "";
        }
        C2307601FEd c2307601FEdLIZLLL = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL != null) {
            strLJ = c2307601FEdLIZLLL.LJ();
        } else {
            strLJ = null;
        }
        C2307601FEd c2307601FEdLIZLLL2 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL2 != null) {
            strLJI = c2307601FEdLIZLLL2.LJI();
        } else {
            strLJI = null;
        }
        C2307601FEd c2307601FEdLIZLLL3 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL3 != null) {
            strLJFF = c2307601FEdLIZLLL3.LJFF();
        } else {
            strLJFF = null;
        }
        C2307601FEd c2307601FEdLIZLLL4 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL4 != null) {
            strLJII = c2307601FEdLIZLLL4.LJII();
        } else {
            strLJII = null;
        }
        C2307621FEf c2307621FEf = new C2307621FEf(strLJ2, bizId, strLJ, strLJI, strLJFF, strLJII, "harm", 2);
        C2307601FEd c2307601FEdLIZLLL5 = c1fepLIZJ.LIZLLL();
        int iIntValue5 = 0;
        if (c2307601FEdLIZLLL5 != null) {
            iLJIIIIZZ = c2307601FEdLIZLLL5.LJIIIIZZ();
        } else {
            iLJIIIIZZ = 0;
        }
        c2307621FEf.LJIIIIZZ = new C19911112oc(iLJIIIIZZ, 44);
        C2307601FEd c2307601FEdLIZLLL6 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL6 != null && (numLIZJ2 = c2307601FEdLIZLLL6.LIZJ()) != null) {
            iIntValue = numLIZJ2.intValue();
        } else {
            iIntValue = 0;
        }
        C2307601FEd c2307601FEdLIZLLL7 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL7 != null && (numLIZLLL = c2307601FEdLIZLLL7.LIZLLL()) != null) {
            iIntValue2 = numLIZLLL.intValue();
        } else {
            iIntValue2 = 0;
        }
        c2307621FEf.LJIIIZ = new C20305914Qs(iIntValue, 10, 10, iIntValue2);
        C2307631FEg c2307631FEgLIZJ = c1fepLIZJ.LIZJ();
        if (c2307631FEgLIZJ != null && (numLIZJ = c2307631FEgLIZJ.LIZJ()) != null) {
            iIntValue3 = numLIZJ.intValue();
        } else {
            iIntValue3 = 0;
        }
        C2307631FEg c2307631FEgLIZJ2 = c1fepLIZJ.LIZJ();
        if (c2307631FEgLIZJ2 != null && (numLIZIZ = c2307631FEgLIZJ2.LIZIZ()) != null) {
            iIntValue4 = numLIZIZ.intValue();
        } else {
            iIntValue4 = 0;
        }
        C2307631FEg c2307631FEgLIZJ3 = c1fepLIZJ.LIZJ();
        if (c2307631FEgLIZJ3 != null && (numLIZ = c2307631FEgLIZJ3.LIZ()) != null) {
            iIntValue5 = numLIZ.intValue();
        }
        c2307621FEf.LJIIJ = new C2307651FEi(iIntValue4, iIntValue5, iIntValue3);
        C2307601FEd c2307601FEdLIZLLL8 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL8 != null) {
            strLIZ = c2307601FEdLIZLLL8.LIZ();
        } else {
            strLIZ = null;
        }
        C2307601FEd c2307601FEdLIZLLL9 = c1fepLIZJ.LIZLLL();
        if (c2307601FEdLIZLLL9 != null) {
            strLIZIZ = c2307601FEdLIZLLL9.LIZIZ();
        }
        c2307621FEf.LJIIJJI = new C11HD(strLIZ, strLIZIZ);
        List<String> lottieLocation = c1fepLIZJ.LJFF();
        if (lottieLocation == null) {
            lottieLocation = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(lottieLocation, "lottieLocation");
        c2307621FEf.LJIIL = lottieLocation;
        return c2307621FEf.LIZ();
    }
}
