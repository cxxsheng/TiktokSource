package com.tt.miniapp.report.usability.model;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ReportEvent {
    public final String key;
    public final ConcurrentHashMap<String, Object> params;

    public final String getKey() {
        return this.key;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Set<Map.Entry<String, Object>> setEntrySet = this.params.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "params.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public ReportEvent(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.params = new ConcurrentHashMap<>();
    }

    public final ReportEvent withParams(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<T> it = params.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            withParam((String) entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final ReportEvent withParam(String paramName, Object obj) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        if (obj == null) {
            return this;
        }
        this.params.put(paramName, obj);
        return this;
    }
}
