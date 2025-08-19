package com.ss.android.mannor.api.applink;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AppLinkEventConfig {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public JSONObject LJFF;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("deeplink_success_label", this.LIZ);
            jSONObject.putOpt("deeplink_failed_label", this.LIZIZ);
            jSONObject.putOpt("open_url_app_label", this.LIZJ);
            jSONObject.putOpt("tag", this.LIZLLL);
            jSONObject.putOpt("refer", this.LJ);
            jSONObject.putOpt("open_scene", 0);
            jSONObject.putOpt("enable_v3_event", Boolean.FALSE);
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, this.LJFF);
            jSONObject.putOpt("extra_value", 0);
            jSONObject.putOpt("params_json", null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.api.applink.AppLinkEventConfig", "tj", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
