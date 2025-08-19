package com.ss.android.ugc.aweme.specact.utils;

import X.C1115960f2N;
import X.C19920412q7;
import X.C2310591FPq;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.specact.util.CleanHistory;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes47.dex */
public final class CleanHistoryImpl implements CleanHistory {
    public static volatile CleanHistoryImpl LIZ;

    public static CleanHistoryImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CleanHistoryImpl.class) {
                if (LIZ == null) {
                    LIZ = new CleanHistoryImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.util.CleanHistory
    public final void LIZ() {
        C2310591FPq c2310591FPq = C19920412q7.LIZ;
        for (String str : ((LinkedHashMap) c2310591FPq.LIZ).keySet()) {
            Keva kevaLJIILIIL = c2310591FPq.LJIILIIL(str);
            C1115960f2N c1115960f2NLJIIJ = c2310591FPq.LJIIJ(str);
            kevaLJIILIIL.clear();
            c1115960f2NLJIIJ.LIZLLL(c1115960f2NLJIIJ.LIZIZ(-100, C1115960f2N.LIZ()));
            c2310591FPq.LJIIIZ().LIZLLL(new ArrayList());
        }
    }
}
