package com.ss.android.ugc.aweme.lancet;

import X.C1274060j9N;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.net.monitor.TrafficErrorManager;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmLancet {
    public static void trafficStats(long j, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        Origin.callVoid();
        if (Lego.INSTANCE.isBootFinish()) {
            C1274060j9N.LIZ(j, str, str2);
        }
        if (!str2.equals("live") && !str2.startsWith("ttnet-stream")) {
            TrafficErrorManager.LIZ.LIZIZ(j, str, str2);
        }
    }
}
