package com.bytedance.apm.util;

import X.InterfaceC1269610j2C;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public class ListUtils {
    public static boolean isEmpty(List<?> list) {
        if (list != null && list.size() != 0) {
            return false;
        }
        return true;
    }

    public static String[] toArray(Set<String> set) {
        String[] strArr = new String[set.size()];
        Iterator<String> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        return strArr;
    }

    public static Map<String, String> listToMap(List<android.util.Pair<String, String>> list) {
        Object obj;
        if (isEmpty(list)) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        for (android.util.Pair<String, String> pair : list) {
            if (pair != null && (obj = pair.first) != null) {
                map.put(obj, pair.second);
            }
        }
        return map;
    }

    public static String arrayToString(Object[] objArr, String str) {
        if (objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : objArr) {
            if (z) {
                z = false;
            } else {
                sb.append(str);
            }
            sb.append(obj.toString());
        }
        return sb.toString();
    }

    public static String listToString(Collection collection, String str) {
        if (collection == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : collection) {
            if (z) {
                z = false;
            } else {
                sb.append(str);
            }
            sb.append(obj.toString());
        }
        return sb.toString();
    }

    public static <L, O> boolean removeAll(Collection<L> collection, O o, InterfaceC1269610j2C<? super L, O> interfaceC1269610j2C) {
        Iterator<L> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (interfaceC1269610j2C.equals(it.next(), o)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }
}
