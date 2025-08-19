package com.tt.miniapp.report.usability.model;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class UsabilityReportSettings {
    public final Set<String> appendEvents;
    public final Set<String> defaultAppendEvents;
    public final long diagnoseMessageTimeOut;
    public final boolean isEnable;
    public final long minStayDuration;

    public final Set<String> getAppendEvents() {
        return this.appendEvents;
    }

    public final long getDiagnoseMessageTimeOut() {
        return this.diagnoseMessageTimeOut;
    }

    public final long getMinStayDuration() {
        return this.minStayDuration;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashSet, java.util.LinkedHashSet] */
    public UsabilityReportSettings(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        ?? of = SetsKt__SetsKt.setOf((Object[]) new String[]{"jsc_loadscript_fail", "invoke_long_task", "wv_js_error", "jsc_js_error", "jsc_request_fail", "jsc_request_longtask", "api_error", "component_error"});
        this.defaultAppendEvents = of;
        String lowerCase = null;
        if (jSONObject != null && (strOptString = jSONObject.optString("diagnose_enable", "true")) != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            lowerCase = strOptString.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        this.isEnable = Intrinsics.areEqual(lowerCase, "true");
        this.minStayDuration = jSONObject != null ? jSONObject.optLong("diagnoe_page_stay_duration", 1000L) : 1000L;
        this.diagnoseMessageTimeOut = jSONObject != null ? jSONObject.optLong("diagnose_time_out", 100L) : 100L;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("diagnose_allowed_to_append_events")) != null) {
            of = new LinkedHashSet();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "eventsJson.keys()");
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                String strOptString2 = jSONObjectOptJSONObject.optString(it);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "eventsJson.optString(it)");
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
                String lowerCase2 = strOptString2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, "true")) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    of.add(it);
                }
            }
        }
        this.appendEvents = of;
    }
}
