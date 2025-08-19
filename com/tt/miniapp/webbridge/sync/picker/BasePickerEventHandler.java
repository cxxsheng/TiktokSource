package com.tt.miniapp.webbridge.sync.picker;

import X.C0JQ4;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class BasePickerEventHandler extends C0JQ4 {
    public boolean active;
    public String headerText;
    public int pickerId;

    public abstract String pickerAct();

    public String createOkMsg() {
        return makeOkMsg(makeMsg(null));
    }

    @Override // X.C0JQ4
    public String act() {
        init();
        if (!allowExistPicker()) {
            return makeFailMsg("picker already exist", 21100, 1, "D");
        }
        return pickerAct();
    }

    public boolean allowExistPicker() {
        return !((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).isPickerShowing();
    }

    public PickerStyleConfig createStyleConfig() {
        if (this.headerText == null) {
            return null;
        }
        PickerStyleConfig.Builder builder = new PickerStyleConfig.Builder();
        builder.setTitle(this.headerText);
        return builder.build();
    }

    private void init() {
        if (this.active) {
            return;
        }
        this.active = true;
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            this.pickerId = jSONObject.optInt("pickerId");
            this.headerText = jSONObject.optString("headerText");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.bas204", "in", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_BasePickerEventHandler", e);
        }
    }

    public void onPickerCancel() {
        if (!this.active) {
            return;
        }
        this.active = false;
        ((WebViewManager) getAppContext().getService(WebViewManager.class)).publish(this.mRender.getWebViewId(), "onPickerCancel", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(makeMsg(null)));
    }

    public String createFailMsg(String str) {
        return createFailMsg(str, 10401);
    }

    private JSONObject makeMsg(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.bas204", "makms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e);
                return jSONObject;
            }
        }
        jSONObject.put("pickerId", this.pickerId);
        return jSONObject;
    }

    public void onPickerConfirm(JSONObject jSONObject) {
        if (!this.active) {
            return;
        }
        this.active = false;
        ((WebViewManager) getAppContext().getService(WebViewManager.class)).publish(this.mRender.getWebViewId(), "onPickerConfirm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(makeMsg(jSONObject)));
    }

    public String createFailMsg(String str, int i) throws JSONException {
        JSONObject jSONObjectMakeMsg = makeMsg(null);
        try {
            jSONObjectMakeMsg.put("errNo", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.bas204", "createFailMsg", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_BasePickerEventHandler", e);
        }
        return makeFailMsg(jSONObjectMakeMsg, str);
    }
}
