package com.bytedance.bdp.bdpbase.util;

import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class PreloadRecordUtil$sPreloadRecord$1 extends LinkedHashMap<String, PreloadRecordUtil.RecordData> {
    public PreloadRecordUtil$sPreloadRecord$1() {
        super(0, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, PreloadRecordUtil.RecordData>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, PreloadRecordUtil.RecordData>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<PreloadRecordUtil.RecordData> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<PreloadRecordUtil.RecordData> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(PreloadRecordUtil.RecordData recordData) {
        return super.containsValue((Object) recordData);
    }

    public /* bridge */ PreloadRecordUtil.RecordData get(String str) {
        return (PreloadRecordUtil.RecordData) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof PreloadRecordUtil.RecordData)) {
            return false;
        }
        return containsValue((PreloadRecordUtil.RecordData) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ PreloadRecordUtil.RecordData get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, PreloadRecordUtil.RecordData> entry) {
        if (size() >= 40) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ PreloadRecordUtil.RecordData remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ PreloadRecordUtil.RecordData remove(String str) {
        return (PreloadRecordUtil.RecordData) super.remove((Object) str);
    }

    public /* bridge */ PreloadRecordUtil.RecordData getOrDefault(String str, PreloadRecordUtil.RecordData recordData) {
        return (PreloadRecordUtil.RecordData) super.getOrDefault((Object) str, (String) recordData);
    }

    public /* bridge */ boolean remove(String str, PreloadRecordUtil.RecordData recordData) {
        return super.remove((Object) str, (Object) recordData);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (PreloadRecordUtil.RecordData) obj2);
    }

    public final /* bridge */ PreloadRecordUtil.RecordData getOrDefault(Object obj, PreloadRecordUtil.RecordData recordData) {
        if (!(obj instanceof String)) {
            return recordData;
        }
        return getOrDefault((String) obj, recordData);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof PreloadRecordUtil.RecordData)) {
            return false;
        }
        return remove((String) obj, (PreloadRecordUtil.RecordData) obj2);
    }
}
