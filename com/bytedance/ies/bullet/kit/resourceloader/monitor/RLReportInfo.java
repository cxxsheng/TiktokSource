package com.bytedance.ies.bullet.kit.resourceloader.monitor;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RLReportInfo {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public JSONObject LIZLLL;
    public Boolean LJ;
    public final JSONObject LJFF;
    public JSONObject LJI;
    public JSONObject metrics;

    public final JSONObject getMetrics() {
        return this.metrics;
    }

    public final void LIZ(JSONObject jSONObject) {
        this.metrics = jSONObject;
    }

    public RLReportInfo(String eventName) {
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.metrics = null;
        this.LJ = bool;
        this.LJFF = null;
        this.LJI = null;
    }
}
