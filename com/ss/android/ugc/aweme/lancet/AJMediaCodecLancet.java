package com.ss.android.ugc.aweme.lancet;

import X.C393601Yd;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class AJMediaCodecLancet {
    public static Map<String, String> codecNameToTypeMap = new ConcurrentHashMap();

    public int createByCodecName(String str) {
        String str2;
        int iIntValue = ((Integer) Origin.call()).intValue();
        if (iIntValue < 0 && (str2 = codecNameToTypeMap.get(str)) != null) {
            C393601Yd.LIZIZ(str2);
            codecNameToTypeMap.remove(str);
        }
        return iIntValue;
    }

    public String getBestCodecName(String str) {
        String strLIZJ = C393601Yd.LIZJ(str);
        if (strLIZJ != null) {
            codecNameToTypeMap.put(strLIZJ, str);
            return strLIZJ;
        }
        String str2 = (String) Origin.call();
        if (str2 != null) {
            C393601Yd.LIZLLL(str, str2);
            codecNameToTypeMap.put(str2, str);
        }
        return str2;
    }
}
