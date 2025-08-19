package com.bytedance.bdp.appbase.base.launchcache.meta;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PrivacyInfo {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final Set<Integer> LIZJ;
    public final boolean LIZLLL;

    public final boolean getNeedAuthorization() {
        return this.LIZLLL;
    }

    public final Set<Integer> getScopes() {
        return this.LIZJ;
    }

    public final String getVersion() {
        return this.LIZIZ;
    }

    public final String toString() {
        return String.valueOf(this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Set] */
    public PrivacyInfo(JSONObject jSONObject) {
        LinkedHashSet linkedHashSetEmptySet;
        String strOptString;
        this.LIZ = jSONObject;
        this.LIZIZ = (jSONObject == null || (strOptString = jSONObject.optString("version")) == null) ? "" : strOptString;
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("scopes") : null;
        if (jSONArrayOptJSONArray == null) {
            linkedHashSetEmptySet = SetsKt__SetsKt.emptySet();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArrayOptJSONArray.length();
            if (length >= 0) {
                int i = 0;
                while (true) {
                    try {
                        linkedHashSet.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, i)));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.pri39", "tsco1se", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            boolean z = !linkedHashSet.isEmpty();
            linkedHashSetEmptySet = linkedHashSet;
            if (z) {
                linkedHashSet.add(0);
                linkedHashSetEmptySet = linkedHashSet;
            }
        }
        this.LIZJ = linkedHashSetEmptySet;
        JSONObject jSONObject2 = this.LIZ;
        this.LIZLLL = jSONObject2 != null ? jSONObject2.optBoolean("need_authorization") : false;
    }
}
