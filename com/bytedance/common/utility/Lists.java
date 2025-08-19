package com.bytedance.common.utility;

import java.util.List;

/* loaded from: classes51.dex */
public final class Lists {
    public static <T> boolean isEmpty(List<T> list) {
        if (list != null && list.size() != 0) {
            return false;
        }
        return true;
    }

    public static <T> boolean notEmpty(List<T> list) {
        if (list != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public static <T> boolean deepEquals(List<T> list, List<T> list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!list.get(i).equals(list2.get(i))) {
                return false;
            }
        }
        return true;
    }
}
