package com.google.ar.core;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class m extends LinkedHashMap<Long, AugmentedFace> {
    public m() {
        super(1, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry<Long, AugmentedFace> entry) {
        if (size() > 10) {
            return true;
        }
        return false;
    }
}
