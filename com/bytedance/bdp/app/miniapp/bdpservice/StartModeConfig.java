package com.bytedance.bdp.app.miniapp.bdpservice;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.entity.OatVerifyEntity;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class StartModeConfig {
    public boolean LIZIZ;
    public OatVerifyEntity LIZJ;
    public SchemaInfo.LaunchMode launchMode;
    public String processMode = "child_shared";
    public boolean LIZ = true;

    public static StartModeConfig fromJSON(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        StartModeConfig startModeConfig = new StartModeConfig();
        try {
            String strOptString = jSONObject.optString("processMode");
            if (!TextUtils.isEmpty(strOptString)) {
                startModeConfig.processMode = strOptString;
            }
            if ("host_stack".equals(jSONObject.optString("launchMode"))) {
                startModeConfig.launchMode = SchemaInfo.LaunchMode.HOST_STACK;
            }
            if (jSONObject.optInt("preload") == 1) {
                z = true;
            } else {
                z = false;
            }
            startModeConfig.LIZ = z;
            if (jSONObject.optInt("forceTTWebView") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            startModeConfig.LIZIZ = z2;
            return startModeConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bdp26.sta83", "fjson", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.i("MiniAppStartUpConfig", "parse json error", jSONObject);
            return startModeConfig;
        }
    }
}
