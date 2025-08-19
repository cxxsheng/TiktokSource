package com.bytedance.im.core.model.read;

import java.util.HashSet;

/* loaded from: classes37.dex */
public class NeedUpdateReadStateItem {
    public final HashSet<Long> LIZ = new HashSet<>();
    public final HashSet<Long> LIZIZ = new HashSet<>();

    public HashSet<Long> getNeedDeleteSet() {
        return this.LIZIZ;
    }

    public HashSet<Long> getNeedUpdateSet() {
        return this.LIZ;
    }

    public final boolean LIZ() {
        HashSet<Long> hashSet = this.LIZ;
        if (hashSet == null || hashSet.isEmpty()) {
            HashSet<Long> hashSet2 = this.LIZIZ;
            if (hashSet2 != null && !hashSet2.isEmpty()) {
                return true;
            }
            return false;
        }
        return true;
    }
}
