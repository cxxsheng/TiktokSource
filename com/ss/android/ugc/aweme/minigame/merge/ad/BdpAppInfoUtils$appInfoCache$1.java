package com.ss.android.ugc.aweme.minigame.merge.ad;

import com.bytedance.bdp.appbase.core.IAppInfo;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes35.dex */
public final class BdpAppInfoUtils$appInfoCache$1 extends LinkedHashMap<Integer, IAppInfo> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Integer, IAppInfo>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<Integer, IAppInfo>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Integer> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<IAppInfo> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Integer> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<IAppInfo> values() {
        return getValues();
    }

    public BdpAppInfoUtils$appInfoCache$1() {
        super(10, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(Integer num) {
        return super.containsKey((Object) num);
    }

    public /* bridge */ boolean containsValue(IAppInfo iAppInfo) {
        return super.containsValue((Object) iAppInfo);
    }

    public /* bridge */ IAppInfo get(Integer num) {
        return (IAppInfo) super.get((Object) num);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return containsKey((Integer) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof IAppInfo)) {
            return false;
        }
        return containsValue((IAppInfo) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ IAppInfo get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get((Integer) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove((Integer) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Integer, IAppInfo> entry) {
        if (size() > 10) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get((Integer) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ IAppInfo remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove((Integer) obj);
    }

    public /* bridge */ IAppInfo remove(Integer num) {
        return (IAppInfo) super.remove((Object) num);
    }

    public /* bridge */ IAppInfo getOrDefault(Integer num, IAppInfo iAppInfo) {
        return (IAppInfo) super.getOrDefault((Object) num, (Integer) iAppInfo);
    }

    public /* bridge */ boolean remove(Integer num, IAppInfo iAppInfo) {
        return super.remove((Object) num, (Object) iAppInfo);
    }

    public final /* bridge */ IAppInfo getOrDefault(Object obj, IAppInfo iAppInfo) {
        if (!(obj instanceof Integer)) {
            return iAppInfo;
        }
        return getOrDefault((Integer) obj, iAppInfo);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Integer)) {
            return obj2;
        }
        return getOrDefault((Integer) obj, (IAppInfo) obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Integer) || !(obj2 instanceof IAppInfo)) {
            return false;
        }
        return remove((Integer) obj, (IAppInfo) obj2);
    }
}
