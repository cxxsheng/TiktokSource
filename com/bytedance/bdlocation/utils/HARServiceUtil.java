package com.bytedance.bdlocation.utils;

import X.C138W;
import X.C138Z;
import X.C200035138k;
import X.C200039138o;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.network.model.HARStatus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public class HARServiceUtil {
    public static int getMaxHARStatus() {
        return C200035138k.LIZ.LJI(BDLocationConfig.getHARStatusRange(), true);
    }

    public static List<HARStatus> getHARStatusList() {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        C138Z c138z = C200035138k.LIZ;
        int hARStatusRange = BDLocationConfig.getHARStatusRange();
        List<C138W> listLJIIIIZZ = c138z.LJIIIIZZ(hARStatusRange, true);
        if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
            arrayList = new ArrayList();
            int iMin = Math.min(listLJIIIIZZ.size(), hARStatusRange);
            for (int i = 0; i < iMin; i++) {
                arrayList.add(listLJIIIIZZ.get(i));
            }
        } else {
            arrayList = null;
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getLastRangeHARInfoWithoutFill out:");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
        }
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C138W c138w = (C138W) it.next();
                HARStatus hARStatus = new HARStatus();
                hARStatus.predict = c138w.LIZLLL;
                hARStatus.timestamp = c138w.LJ;
                arrayList2.add(hARStatus);
            }
        }
        return arrayList2;
    }
}
