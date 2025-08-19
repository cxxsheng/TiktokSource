package com.ss.videoarch.liveplayer.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    public final String LIZ;
    public final c LIZIZ;

    public b(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject, "options"), "default_quality");
            JSONObjectProtectorUtils.getString(jSONObject2, "name");
            this.LIZ = JSONObjectProtectorUtils.getString(jSONObject2, "sdk_key");
            this.LIZIZ = new c(new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "stream_data")));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.mo.LivePullData", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
