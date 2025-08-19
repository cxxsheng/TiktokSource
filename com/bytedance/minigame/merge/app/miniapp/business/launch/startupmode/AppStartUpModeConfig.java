package com.bytedance.minigame.merge.app.miniapp.business.launch.startupmode;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppStartUpModeConfig {
    public SchemaInfo.LaunchMode launchMode;
    public String processMode = "child_single";
    public boolean preload = true;

    public static AppStartUpModeConfig fromJSON(JSONObject jSONObject) {
        boolean z;
        AppStartUpModeConfig appStartUpModeConfig = new AppStartUpModeConfig();
        try {
            String strOptString = jSONObject.optString("processMode");
            if (!TextUtils.isEmpty(strOptString)) {
                appStartUpModeConfig.processMode = strOptString;
            }
            if ("host_stack".equals(jSONObject.optString("launchMode"))) {
                appStartUpModeConfig.launchMode = SchemaInfo.LaunchMode.HOST_STACK;
            }
            if (jSONObject.optInt("preload") == 1) {
                z = true;
            } else {
                z = false;
            }
            appStartUpModeConfig.preload = z;
            return appStartUpModeConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.lau.sta55.app59", "fjson", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.i("MiniAppStartUpConfig", "parse json error", jSONObject);
            return appStartUpModeConfig;
        }
    }
}
