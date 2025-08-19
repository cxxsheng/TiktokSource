package com.ss.android.ugc.aweme.player.sdk.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public class LimitSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    public final int limitSize;

    public LimitSizeLinkedHashMap(int i) {
        super(i);
        this.limitSize = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.limitSize) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (PlayerSettingCenter.isFixSomeCrash().booleanValue()) {
            try {
                return (V) super.get(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.uti.lim", "safg", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return (V) super.get(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (PlayerSettingCenter.isFixSomeCrash().booleanValue()) {
            try {
                v = (V) super.put(k, v);
                return v;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.uti.lim", "safpu", "java/lang/Throwable", ProfileManager.VERSION);
                return v;
            }
        }
        return (V) super.put(k, v);
    }
}
