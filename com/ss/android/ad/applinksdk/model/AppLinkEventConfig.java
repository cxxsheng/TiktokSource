package com.ss.android.ad.applinksdk.model;

import X.C12W7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AppLinkEventConfig {
    public static final /* synthetic */ int LJIIJJI = 0;
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public boolean LJI;
    public JSONObject LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public transient Object LJIIJ;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("deeplink_success_label", this.LIZ);
            jSONObject.putOpt("deeplink_failed_label", this.LIZIZ);
            jSONObject.putOpt("open_url_app_label", this.LIZJ);
            jSONObject.putOpt("tag", this.LIZLLL);
            jSONObject.putOpt("refer", this.LJ);
            jSONObject.putOpt("open_scene", Integer.valueOf(this.LJFF));
            jSONObject.putOpt("enable_v3_event", Boolean.valueOf(this.LJI));
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, this.LJII);
            jSONObject.putOpt("extra_value", Integer.valueOf(this.LJIIIZ));
            jSONObject.putOpt("params_json", this.LJIIIIZZ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.AppLinkEventConfig", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("AppLinkEventConfig toJson", e);
            return jSONObject;
        }
    }
}
