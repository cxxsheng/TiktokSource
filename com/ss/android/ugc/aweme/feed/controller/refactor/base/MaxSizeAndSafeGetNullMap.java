package com.ss.android.ugc.aweme.feed.controller.refactor.base;

import X.InterfaceC1144304Sw;
import java.util.Map;

/* loaded from: classes36.dex */
public class MaxSizeAndSafeGetNullMap<K, V> extends SafeGetNullHashMap<K, V> {
    public static final /* synthetic */ int a = 0;
    public final int maxSize;

    public MaxSizeAndSafeGetNullMap(int i) {
        this(i, new InterfaceC1144304Sw() { // from class: X.14JM
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return null;
            }
        });
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.maxSize) {
            return true;
        }
        return false;
    }

    public MaxSizeAndSafeGetNullMap(int i, InterfaceC1144304Sw<V> interfaceC1144304Sw) {
        super(interfaceC1144304Sw);
        this.maxSize = i;
    }

    public MaxSizeAndSafeGetNullMap(int i, final V v) {
        this(i, new InterfaceC1144304Sw() { // from class: X.14JN
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return v;
            }
        });
    }
}
