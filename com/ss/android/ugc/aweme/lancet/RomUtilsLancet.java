package com.ss.android.ugc.aweme.lancet;

import X.C0HUB;
import X.C442350HGc;
import android.text.TextUtils;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class RomUtilsLancet {
    public static String getRomInfo() {
        if ((C0HUB.LIZ & 2) == 2) {
            String strLIZ = C442350HGc.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                return strLIZ;
            }
            String str = (String) Origin.call();
            C442350HGc.LIZIZ(str);
            return str;
        }
        return (String) Origin.call();
    }
}
