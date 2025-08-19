package com.bytedance.im.core.internal.utils;

import java.util.Collection;

/* loaded from: classes37.dex */
public class CollectionUtils {
    public static <T> boolean LIZ(Collection<T> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }
}
