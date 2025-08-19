package com.ss.android.ugc.route_monitor.impl.route_out.control.bean;

import X.C1255040ieh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.route_monitor.utils.Logger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class DialogStyle {
    public static final C1255040ieh Companion = new C1255040ieh();
    public static final DialogStyle defaultAlertDialogStyle;
    public static final DialogStyle defaultInterceptDialogStyle;
    public long dialogDismissMs;
    public String title = "";
    public String text = "";
    public String negativeText = "";
    public String positiveText = "";

    public final long getDialogDismissMs() {
        return this.dialogDismissMs;
    }

    public final String getNegativeText() {
        return this.negativeText;
    }

    public final String getPositiveText() {
        return this.positiveText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        DialogStyle dialogStyle = new DialogStyle();
        dialogStyle.title = "提示";
        dialogStyle.text = "即将离开抖音，打开其它应用";
        dialogStyle.negativeText = "取消";
        dialogStyle.positiveText = "立即打开";
        defaultAlertDialogStyle = dialogStyle;
        DialogStyle dialogStyle2 = new DialogStyle();
        dialogStyle2.title = "风险提示";
        dialogStyle2.text = "您即将前往第三方应用，抖音无法确保其安全性，请确认是否前往？";
        dialogStyle2.negativeText = "仍要前往";
        dialogStyle2.positiveText = "返回";
        dialogStyle2.dialogDismissMs = PageSessionHandleDelay.DEFAULT;
        defaultInterceptDialogStyle = dialogStyle2;
    }

    public final JSONObject toJsonObject$route_monitor_release() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushMessage.KEY_TITLE, this.title);
            jSONObject.put("text", this.text);
            jSONObject.put("negativeText", this.negativeText);
            jSONObject.put("positiveText", this.positiveText);
            jSONObject.put("dialogDismissMs", this.dialogDismissMs);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.DialogStyle", "toJsonObject$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return jSONObject;
        }
    }

    public final void setDialogDismissMs(long j) {
        this.dialogDismissMs = j;
    }
}
