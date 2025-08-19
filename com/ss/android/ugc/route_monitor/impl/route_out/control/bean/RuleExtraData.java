package com.ss.android.ugc.route_monitor.impl.route_out.control.bean;

import X.C1254560idv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RuleExtraData {
    public static final C1254560idv Companion = new C1254560idv();
    public DialogStyle dialogStyle;
    public String toastText = "该链接存在高风险内容，无法打开";

    public final DialogStyle getDialogStyle() {
        return this.dialogStyle;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final JSONObject toJsonObject$route_monitor_release() {
        JSONObject jSONObject = new JSONObject();
        try {
            DialogStyle dialogStyle = this.dialogStyle;
            if (dialogStyle != null) {
                jSONObject.put("dialogStyle", dialogStyle.toJsonObject$route_monitor_release());
                jSONObject.put("toastText", this.toastText);
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.RuleExtraData", "toJsonObject$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
        }
        return jSONObject;
    }
}
