package com.bytedance.ies.bullet.service.base;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BulletMonitorIntercept {
    public void onReport(ReportInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    public void onReport(String str, String str2, String str3, JSONObject jSONObject) {
    }

    public boolean shouldReportToTea(String str, String str2, String str3) {
        return false;
    }
}
