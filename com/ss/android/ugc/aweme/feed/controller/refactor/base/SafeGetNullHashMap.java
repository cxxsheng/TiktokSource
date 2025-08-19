package com.ss.android.ugc.aweme.feed.controller.refactor.base;

import X.InterfaceC1144304Sw;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.LinkedHashMap;

/* loaded from: classes36.dex */
public class SafeGetNullHashMap<K, V> extends LinkedHashMap<K, V> {
    public final InterfaceC1144304Sw<V> defaultForValueNull;

    public SafeGetNullHashMap(InterfaceC1144304Sw<V> interfaceC1144304Sw) {
        this.defaultForValueNull = interfaceC1144304Sw;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (PlayerSettingCenter.isFixPlayerControllerMapNpeCrash().booleanValue()) {
            if (obj == null) {
                return this.defaultForValueNull.get();
            }
            V v = (V) super.get(obj);
            if (v == null) {
                return this.defaultForValueNull.get();
            }
            return v;
        }
        return (V) super.get(obj);
    }
}
