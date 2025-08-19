package com.ss.android.ugc.aweme.lego.tracer;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface ReportEnvProvider {
    long appBootTime();

    void reportTea(String str, JSONObject jSONObject);
}
