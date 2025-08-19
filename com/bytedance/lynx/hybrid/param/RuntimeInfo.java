package com.bytedance.lynx.hybrid.param;

import X.C1563500qgD;
import com.bytedance.lynx.hybrid.base.IKitView;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes26.dex */
public class RuntimeInfo extends HashMap<String, Object> {
    public static final C1563500qgD Companion = new Object() { // from class: X.0qgD
    };

    public Object getABParamsValue(String str) {
        return str;
    }

    public HashMap<String, Object> getCommonVarParams(IKitView iKitView) {
        return null;
    }

    public HashMap<String, Object> getPreloadSettingKeys(IKitView iKitView, String str) {
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (obj instanceof String) {
            return getOrDefault((String) obj, obj2);
        }
        return obj2;
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && obj2 != null) {
            return remove((String) obj, obj2);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object put(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.String r0 = "abParams"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2b
            X.0qf8 r0 = com.bytedance.lynx.hybrid.HybridEnvironment.LJI
            r0.getClass()
            com.bytedance.lynx.hybrid.HybridEnvironment r0 = X.C1562830qf8.LIZ()
            com.bytedance.lynx.hybrid.base.BaseInfoConfig r1 = r0.LIZLLL
            if (r1 == 0) goto L23
            java.lang.String r0 = r4.toString()
            r1.getABParamsValue(r0)
            if (r0 == 0) goto L23
        L1e:
            java.lang.Object r0 = super.put(r3, r0)
            return r0
        L23:
            java.lang.String r0 = r4.toString()
            r2.getABParamsValue(r0)
            goto L1e
        L2b:
            java.lang.Object r0 = super.put(r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.hybrid.param.RuntimeInfo.put(java.lang.String, java.lang.Object):java.lang.Object");
    }
}
