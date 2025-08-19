package com.bytedance.minigame.merge.app.miniapp.business.block.contextservice;

import X.C486640Ivz;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BlockPageMonitor {
    public static void pushGeneralDataFail(BdpAppContext bdpAppContext, String str) throws JSONException {
        monitor(bdpAppContext, 1003, str);
    }

    public static void requestFail(BdpAppContext bdpAppContext, String str) throws JSONException {
        monitor(bdpAppContext, 1000, str);
    }

    public static void showErrorNotFirstPage(BdpAppContext bdpAppContext, String str) throws JSONException {
        monitor(bdpAppContext, 1004, str);
    }

    public static void monitor(BdpAppContext bdpAppContext, int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
            C486640Ivz.LIZJ(bdpAppContext, null, null, "mp_block_page", i, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.blo.con8.blo13", "mo", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("BlockPageMonitor", e);
        }
    }
}
