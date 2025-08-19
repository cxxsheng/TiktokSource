package com.dragon.reader.lib.utils;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes37.dex */
public final class ListUtils {
    public static boolean isEmpty(List list) {
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public static <T> T LIZ(List<T> list) {
        if (isEmpty(list)) {
            return null;
        }
        if (list instanceof LinkedList) {
            return (T) ((LinkedList) list).getLast();
        }
        return list.get(list.size() - 1);
    }
}
