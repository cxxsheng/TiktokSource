package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.page.AppbrandSinglePage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WebDisableScrollBounceHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        boolean zOptBoolean = false;
        Boolean boolValueOf = null;
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            zOptBoolean = jSONObject.optBoolean("disable");
            if (jSONObject.has("isScrollTop")) {
                boolValueOf = Boolean.valueOf(jSONObject.optBoolean("isScrollTop"));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.web54", "act1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        AppbrandSinglePage page = this.mRender.getPage();
        if (page != null) {
            page.setDisableRefresh(zOptBoolean);
            if (boolValueOf != null) {
                page.setScrollTop(boolValueOf.booleanValue());
            }
            return makeOkMsg();
        }
        return makeFailMsg("render type error", 1, "D");
    }
}
