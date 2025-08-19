package com.bytedance.apm6.util;

import android.util.Pair;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class ListUtils {
    public static boolean LIZIZ(List<?> list) {
        if (list != null && list.size() != 0) {
            return false;
        }
        return true;
    }

    public static String[] LIZJ(Set<String> set) {
        String[] strArr = new String[set.size()];
        Iterator<String> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        return strArr;
    }

    public static String LIZ(Object[] objArr) {
        if (objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : objArr) {
            if (z) {
                z = false;
            } else {
                sb.append("#");
            }
            sb.append(obj.toString());
        }
        return sb.toString();
    }

    public static Map<String, String> listToMap(List<Pair<String, String>> list) {
        Object obj;
        if (LIZIZ(list)) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        for (Pair<String, String> pair : list) {
            if (pair != null && (obj = pair.first) != null) {
                map.put(obj, pair.second);
            }
        }
        return map;
    }
}
