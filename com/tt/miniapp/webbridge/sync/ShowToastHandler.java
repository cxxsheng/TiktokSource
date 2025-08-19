package com.tt.miniapp.webbridge.sync;

import X.C0JQ4;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ShowToastHandler extends C0JQ4 {
    public long mDuration;
    public String mIcon;
    public String mTitle;

    @Override // X.C0JQ4
    public String act() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            this.mDuration = jSONObject.optLong("duration", 1500L);
            this.mTitle = jSONObject.optString(MiPushMessage.KEY_TITLE);
            this.mIcon = jSONObject.optString("icon");
            if (this.mDuration <= 0) {
                this.mDuration = 1500L;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.sho57", "act1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ShowToastHandler", e);
            callbackFailNativeException(e);
        }
        if (TextUtils.isEmpty(this.mTitle)) {
            callbackFail("title Can't be empty ", 1, "D");
            return CharacterUtils.empty();
        }
        ((BasicUiService) getAppContext().getService(BasicUiService.class)).showToast(this.mTitle, this.mDuration, this.mIcon);
        callbackOk();
        return CharacterUtils.empty();
    }
}
