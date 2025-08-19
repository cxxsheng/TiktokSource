package com.bytedance.ies.bullet.redirect.data;

import X.C1F5P;
import X.C1F5X;
import X.C1F5Y;
import X.C21321818Pl;
import X.C2301611EwG;
import X.C2305271F5e;
import X.C523590KYo;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class RedirectSettingsData implements Serializable {
    public static final C523590KYo Companion = new Object() { // from class: X.0KYo
    };
    public final JSONObject commonConfig;
    public String geckoCDNVersion;
    public Map<String, List<C1F5X>> mRedirectRuleMap;
    public final JSONObject redirectRules;
    public long settingsDataInitTime;

    public final RedirectSettingsData copy(JSONObject jSONObject, JSONObject jSONObject2, String str, long j) {
        return new RedirectSettingsData(jSONObject, jSONObject2, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedirectSettingsData)) {
            return false;
        }
        RedirectSettingsData redirectSettingsData = (RedirectSettingsData) obj;
        return Intrinsics.areEqual(this.redirectRules, redirectSettingsData.redirectRules) && Intrinsics.areEqual(this.commonConfig, redirectSettingsData.commonConfig) && Intrinsics.areEqual(this.geckoCDNVersion, redirectSettingsData.geckoCDNVersion) && this.settingsDataInitTime == redirectSettingsData.settingsDataInitTime;
    }

    public int hashCode() {
        JSONObject jSONObject = this.redirectRules;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.commonConfig;
        int iHashCode2 = (iHashCode + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        String str = this.geckoCDNVersion;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.settingsDataInitTime;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectSettingsData(redirectRules=");
        sb.append(this.redirectRules);
        sb.append(", commonConfig=");
        sb.append(this.commonConfig);
        sb.append(", geckoCDNVersion=");
        sb.append(this.geckoCDNVersion);
        sb.append(", settingsDataInitTime=");
        sb.append(this.settingsDataInitTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject getCommonConfig() {
        return this.commonConfig;
    }

    public final String getGeckoCDNVersion() {
        return this.geckoCDNVersion;
    }

    public final Map<String, List<C1F5X>> getMRedirectRuleMap() {
        return this.mRedirectRuleMap;
    }

    public final JSONObject getRedirectRules() {
        return this.redirectRules;
    }

    public final long getSettingsDataInitTime() {
        return this.settingsDataInitTime;
    }

    public RedirectSettingsData() {
        this(null, null, null, System.currentTimeMillis());
    }

    public final boolean isExpired() {
        long jOptLong;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.settingsDataInitTime;
        JSONObject jSONObject = this.commonConfig;
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("limit_second");
        } else {
            jOptLong = 0;
        }
        if (jCurrentTimeMillis > jOptLong * 1000) {
            return true;
        }
        return false;
    }

    public final void setGeckoCDNVersion(String str) {
        this.geckoCDNVersion = str;
    }

    public final void setSettingsDataInitTime(long j) {
        this.settingsDataInitTime = j;
    }

    public final void setMRedirectRuleMap(Map<String, List<C1F5X>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mRedirectRuleMap = map;
    }

    public final C2301611EwG getTargetInfoWithEntryKey(C1F5P info) {
        Object objOpt;
        C1F5X c1f5xLIZ;
        C1F5Y c1f5y;
        Intrinsics.checkNotNullParameter(info, "info");
        String str = info.LIZIZ;
        JSONObject jSONObject = this.redirectRules;
        if (jSONObject != null && (objOpt = jSONObject.opt(str)) != null) {
            C2305271F5e c2305271F5e = info.LJFF;
            if (c2305271F5e != null && (c1f5y = c2305271F5e.LIZIZ) != null) {
                c1f5y.LIZ(objOpt.toString());
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTargetInfoWithEntryKey: \n key: ");
            sb.append(str);
            sb.append(";\n rawRules: ");
            sb.append(objOpt);
            hybridLogger.i("AnnieXRedirectTag", StringBuilderCache.release(sb), null, null);
            List<C1F5X> arrayList = this.mRedirectRuleMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.mRedirectRuleMap.put(str, arrayList);
            }
            if (arrayList.isEmpty()) {
                if (objOpt instanceof String) {
                    return new C2301611EwG((String) objOpt);
                }
                if (objOpt instanceof JSONObject) {
                    C1F5X c1f5xLIZ2 = C21321818Pl.LIZ((JSONObject) objOpt);
                    if (c1f5xLIZ2 != null) {
                        arrayList.add(c1f5xLIZ2);
                    }
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                        if ((jSONObject2 instanceof JSONObject) && (c1f5xLIZ = C21321818Pl.LIZ(jSONObject2)) != null) {
                            arrayList.add(c1f5xLIZ);
                        }
                    }
                }
            }
            Iterator<C1F5X> it = arrayList.iterator();
            while (it.hasNext()) {
                C2301611EwG c2301611EwGLIZ = it.next().LIZ(info);
                if (c2301611EwGLIZ != null) {
                    HybridLogger.INSTANCE.i("AnnieXRedirectTag", "rule match success", null, null);
                    return c2301611EwGLIZ;
                }
                HybridLogger.INSTANCE.i("AnnieXRedirectTag", "rule match failed", null, null);
            }
            return new C2301611EwG(null, 4, "no match rule");
        }
        return new C2301611EwG(null, 3, "no entry config");
    }

    public RedirectSettingsData(JSONObject jSONObject, JSONObject jSONObject2, String str, long j) {
        this.redirectRules = jSONObject;
        this.commonConfig = jSONObject2;
        this.geckoCDNVersion = str;
        this.settingsDataInitTime = j;
        this.mRedirectRuleMap = new LinkedHashMap();
    }
}
