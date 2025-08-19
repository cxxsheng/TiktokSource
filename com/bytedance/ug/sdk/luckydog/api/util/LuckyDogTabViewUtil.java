package com.bytedance.ug.sdk.luckydog.api.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogTabViewUtil {
    public static volatile LuckyDogTabViewUtil LIZJ;
    public JSONObject LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public boolean isShowCacheTab() {
        return this.LIZIZ.get();
    }

    public static LuckyDogTabViewUtil getInstance() {
        if (LIZJ == null) {
            synchronized (LuckyDogTabViewUtil.class) {
                if (LIZJ == null) {
                    LIZJ = new LuckyDogTabViewUtil();
                }
            }
        }
        return LIZJ;
    }

    public void cacheTabData(String str, String str2, long j, String str3) throws JSONException {
        this.LIZIZ.compareAndSet(true, false);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("icon_path", str);
            jSONObject.put("tab_name", str2);
            jSONObject.put("expire_time", j);
            jSONObject.put("icon_size", str3);
            if (this.LIZ == null || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ))) {
                this.LIZ = jSONObject;
                SharePrefHelper.getInstance("luckydog_tab_prefs").setPref("tab_cache", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogTabViewUtil", "cacheTabData", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
