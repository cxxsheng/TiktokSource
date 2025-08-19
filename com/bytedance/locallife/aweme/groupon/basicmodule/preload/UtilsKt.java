package com.bytedance.locallife.aweme.groupon.basicmodule.preload;

import X.C968030bBm;
import X.C968040bBn;
import X.C974340bLx;
import X.C974600bMN;
import X.C974760bMd;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(45));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(46));

    public static final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static final boolean LIZJ() {
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LJII() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static final boolean LIZLLL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        return GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType);
    }

    public static final List LIZ(NearbyPageType nearbyPageType, Map preloadCountByUrl) {
        ArrayList arrayList;
        List<C968040bBn> listLJJIJIIJI;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(preloadCountByUrl, "preloadCountByUrl");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (!LIZJ()) {
            return new ArrayList();
        }
        ArrayList arrayList3 = new ArrayList();
        List<C968040bBn> listLJJIJIIJIL = null;
        if (!LIZJ()) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            C974340bLx c974340bLx = C974340bLx.LIZ;
            C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ != null) {
                listLJJIJIIJI = c974760bMdLIZ.LJJIJIIJI();
            } else {
                listLJJIJIIJI = null;
            }
            Iterator it = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIJIIJI)).iterator();
            while (it.hasNext()) {
                arrayList.addAll(LIZIZ(preloadCountByUrl, ModuleName.DIAMOND, (C968030bBm) it.next()));
            }
        }
        arrayList3.addAll(arrayList);
        if (!LIZJ()) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = new ArrayList();
            C974340bLx c974340bLx2 = C974340bLx.LIZ;
            C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ2 != null) {
                listLJJIJIIJIL = c974760bMdLIZ2.LJJIJIIJIL();
            }
            Iterator it2 = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIJIIJIL)).iterator();
            while (it2.hasNext()) {
                arrayList2.addAll(LIZIZ(preloadCountByUrl, ModuleName.FEEDS, (C968030bBm) it2.next()));
            }
        }
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public static final List<C974600bMN> LIZIZ(Map<String, Integer> preloadCountByUrl, ModuleName moduleName, C968030bBm lynxConfig) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(preloadCountByUrl, "preloadCountByUrl");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        String strLJ = lynxConfig.LJ();
        Integer numLIZ = lynxConfig.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (strLJ != null && strLJ.length() > 0) {
            int iLIZIZ = lynxConfig.LIZIZ();
            while (true) {
                Integer num = preloadCountByUrl.get(strLJ);
                if (num == null) {
                    num = 0;
                }
                if (iLIZIZ <= num.intValue()) {
                    break;
                }
                Integer num2 = preloadCountByUrl.get(strLJ);
                if (num2 == null) {
                    num2 = 0;
                }
                int iIntValue2 = num2.intValue();
                preloadCountByUrl.put(strLJ, Integer.valueOf(iIntValue2 + 1));
                arrayList.add(new C974600bMN(moduleName, strLJ, iIntValue2, iIntValue));
            }
        }
        return arrayList;
    }
}
