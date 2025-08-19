package com.bytedance.liko.memoryexplorer.util;

import java.util.Collection;

/* loaded from: classes49.dex */
public class CollectionsUtil {
    public static boolean isEmpty(Collection<?> collection) {
        if (collection != null && collection.size() != 0) {
            return false;
        }
        return true;
    }
}
