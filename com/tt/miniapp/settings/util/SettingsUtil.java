package com.tt.miniapp.settings.util;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.data.SettingsDAO;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SettingsUtil {
    public static JSONObject getJsonSDKFirst(String str) {
        JSONObject sDKJson = getSDKJson(str);
        if (sDKJson != null) {
            return sDKJson;
        }
        return getHostJson(str);
    }

    public static JSONObject getHostJson(String str) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(str);
    }

    public static JSONObject getJsonHostFirst(String str) {
        JSONObject hostJson = getHostJson(str);
        if (hostJson != null && hostJson.keys().hasNext()) {
            return hostJson;
        }
        return getSDKJson(str);
    }

    public static JSONObject getSDKJson(String str) {
        JSONObject settingsJSONObject;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null || (settingsJSONObject = SettingsDAO.getSettingsJSONObject(hostApplication)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return settingsJSONObject;
        }
        return settingsJSONObject.optJSONObject(str);
    }
}
