package com.ss.android.ugc.aweme.lancet;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import java.util.logging.Logger;
import me.ele.lancet.base.Origin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class OnRequestPermissionResultLancet {
    public static JSONArray getResultArray(int[] iArr) {
        JSONArray jSONArray = new JSONArray();
        for (int i : iArr) {
            if (i == 0) {
                jSONArray.put(4);
            } else if (-1 == i) {
                jSONArray.put(3);
            } else {
                jSONArray.put(0);
            }
        }
        return jSONArray;
    }

    public static void monitor(String[] strArr, int[] iArr) {
        Logger logger = Logger.getLogger("OnRequestPermissionResultLancet");
        JSONObject jSONObject = new JSONObject();
        if (strArr != null) {
            try {
                jSONObject.put("permissions", new JSONArray(strArr));
                jSONObject.put("permissionStates", getResultArray(iArr));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.onr", "mo", "org/json/JSONException", ProfileManager.VERSION);
                logger.info(e.toString());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("timon_on_request_permission_result", jSONObject, "com.ss.android.ugc.aweme.lancet.OnRequestPermissionResultLancet", "com.ss.android.ugc.aweme.lancet.OnRequestPermissionResultLancet", "monitor", "([Ljava/lang/String;[I)V", ProfileManager.VERSION);
            ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).reportEventByLocalTestTimon("timon_on_request_permission_result", jSONObject);
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (SettingsManager.getInstance().getBooleanValue("enable_permission_result", false)) {
            monitor(strArr, iArr);
        }
        Origin.callVoid();
    }
}
