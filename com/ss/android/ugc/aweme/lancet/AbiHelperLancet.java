package com.ss.android.ugc.aweme.lancet;

import X.C459400Ht9;
import X.C459780Htl;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class AbiHelperLancet {
    public String getHostAbiForHotFix() {
        String strLIZLLL;
        System.currentTimeMillis();
        if (!C459780Htl.LIZ) {
            strLIZLLL = (String) Origin.call();
        } else {
            strLIZLLL = C459400Ht9.LIZLLL();
        }
        System.currentTimeMillis();
        return strLIZLLL;
    }

    public int getHostApkAbiBitsForHotFix() {
        int iLIZ;
        System.currentTimeMillis();
        if (!C459780Htl.LIZ) {
            iLIZ = ((Integer) Origin.call()).intValue();
        } else {
            iLIZ = C459780Htl.LIZ(C459400Ht9.LJ());
        }
        System.currentTimeMillis();
        return iLIZ;
    }
}
