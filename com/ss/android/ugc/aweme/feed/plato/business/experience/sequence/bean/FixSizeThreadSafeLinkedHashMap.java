package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean;

import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class FixSizeThreadSafeLinkedHashMap<K, V> extends ThreadSafeLinkedHashMap<K, V> {
    public final int maxCapacity;

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.maxCapacity) {
            return true;
        }
        return false;
    }

    public FixSizeThreadSafeLinkedHashMap(int i, float f, boolean z) {
        super(i, f, z);
        this.maxCapacity = i;
    }
}
