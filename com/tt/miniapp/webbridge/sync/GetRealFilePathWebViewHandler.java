package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class GetRealFilePathWebViewHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() throws JSONException {
        try {
            String strOptString = new JSONObject(this.mArgs).optString("protocolPath");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("absPath", strOptString);
            return makeOkMsg(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.get51", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GetRealFilePathWebViewHandler", e);
            return buildNativeException(e);
        }
    }
}
