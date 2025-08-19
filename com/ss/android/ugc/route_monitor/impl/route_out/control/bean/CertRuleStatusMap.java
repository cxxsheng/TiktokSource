package com.ss.android.ugc.route_monitor.impl.route_out.control.bean;

import X.C1254470idm;
import X.C1254540idt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class CertRuleStatusMap extends LinkedHashMap<String, C1254470idm> {
    public static final C1254540idt Companion = new C1254540idt();
    public final String TAG = "CertRuleStatusMap";

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C1254470idm>> entrySet() {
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

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<C1254470idm> values() {
        return getValues();
    }

    public final JSONObject toJsonObject$route_monitor_release() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, C1254470idm> entry : entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().LIZ());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.CertRuleStatusMap", "toJsonObject$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
        }
        return jSONObject;
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C1254470idm c1254470idm) {
        return super.containsValue((Object) c1254470idm);
    }

    public /* bridge */ C1254470idm get(String str) {
        return (C1254470idm) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof C1254470idm) {
            return containsValue((C1254470idm) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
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

    public /* bridge */ C1254470idm remove(String str) {
        return (C1254470idm) super.remove((Object) str);
    }

    public /* bridge */ C1254470idm getOrDefault(String str, C1254470idm c1254470idm) {
        return (C1254470idm) super.getOrDefault((Object) str, (String) c1254470idm);
    }

    public /* bridge */ boolean remove(String str, C1254470idm c1254470idm) {
        return super.remove((Object) str, (Object) c1254470idm);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (obj instanceof String) {
            return getOrDefault((String) obj, (C1254470idm) obj2);
        }
        return obj2;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof C1254470idm)) {
            return remove((String) obj, (C1254470idm) obj2);
        }
        return false;
    }

    public final void mergeWithStatus$route_monitor_release(CertRuleStatusMap certRuleStatusMap, String str) {
        if (certRuleStatusMap != null) {
            for (Map.Entry<String, C1254470idm> entry : certRuleStatusMap.entrySet()) {
                String key = entry.getKey();
                C1254470idm value = entry.getValue();
                if (value.LIZ == 1) {
                    put(key, value);
                    Logger logger = Logger.LIZJ;
                    String str2 = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(",mergeWithStatus put data,ruleStatusData = ");
                    sb.append(value);
                    logger.i(str2, StringBuilderCache.release(sb));
                } else {
                    remove((Object) key);
                    Logger logger2 = Logger.LIZJ;
                    String str3 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(",mergeWithStatus remove data,certId = ");
                    sb2.append(key);
                    logger2.i(str3, StringBuilderCache.release(sb2));
                }
            }
            Logger.LIZJ.i(this.TAG, str + ",mergeWithStatus success,size = " + size() + ",certRuleStatusMap.size = " + certRuleStatusMap.size());
        }
    }
}
