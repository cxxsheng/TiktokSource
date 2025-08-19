package com.ss.android.ugc.aweme.lancet;

import X.C282410AvM;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ApplogFilterAllowLancet {
    public final List<String> prepareInterestEvents() {
        List<String> list = (List) Origin.call();
        if (C282410AvM.LIZIZ && list != null) {
            HashSet hashSet = new HashSet();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String strFindRealEventName = findRealEventName(it.next());
                if (strFindRealEventName != null) {
                    hashSet.add(strFindRealEventName);
                }
            }
            C282410AvM.LIZ(hashSet);
        }
        return list;
    }

    public static String findRealEventName(String str) {
        int iLastIndexOf;
        int i;
        if (str != null && (iLastIndexOf = str.lastIndexOf("#")) >= 0 && (i = iLastIndexOf + 1) < str.length() - 1) {
            return str.substring(i);
        }
        return null;
    }
}
