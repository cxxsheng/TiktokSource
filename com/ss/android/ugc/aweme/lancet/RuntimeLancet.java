package com.ss.android.ugc.aweme.lancet;

import X.C0I80;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RuntimeLancet {
    public static String TAG = "RuntimeLancet";
    public static String romCache;
    public static String romVersionCache;

    public static void packRom(JSONObject jSONObject) throws JSONException {
        if (!C0I80.LIZ) {
            Origin.callVoid();
            if (TextUtils.isEmpty(romCache) || TextUtils.isEmpty(romVersionCache)) {
                romCache = jSONObject.optString("rom");
                romVersionCache = jSONObject.optString("rom_version");
                return;
            }
            return;
        }
        try {
            if (!TextUtils.isEmpty(romCache) && !TextUtils.isEmpty(romVersionCache)) {
                jSONObject.put("rom", romCache);
                jSONObject.put("rom_version", romVersionCache);
            } else {
                Origin.callVoid();
                romCache = jSONObject.optString("rom");
                romVersionCache = jSONObject.optString("rom_version");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.run5", "pac1rom", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
