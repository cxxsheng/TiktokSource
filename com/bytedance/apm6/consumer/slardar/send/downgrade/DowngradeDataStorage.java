package com.bytedance.apm6.consumer.slardar.send.downgrade;

import X.C1284320jPv;
import X.C1284350jPy;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DowngradeDataStorage {
    public SharedPreferences mPrefs;

    public DowngradeInfo loadFromSp() {
        String string = this.mPrefs.getString("rule", null);
        if (string != null) {
            try {
                if (C1284350jPy.LIZ()) {
                    C1284320jPv.LIZLLL("APM-Downgrade", "DowngradeData-load-".concat(string));
                }
                DowngradeInfo downgradeInfo = DowngradeInfo.parse(new JSONObject(string));
                if (System.currentTimeMillis() < downgradeInfo.expireTime) {
                    return downgradeInfo;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.dow5.DowngradeDataStorage", "loadFromSp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public DowngradeDataStorage(Context context) {
        if (this.mPrefs == null) {
            synchronized (this) {
                if (this.mPrefs == null) {
                    this.mPrefs = KevaSpAopHook.getSharedPreferences(context, "monitor_downgrade", 0);
                }
            }
        }
    }

    public void save(DowngradeInfo downgradeInfo) {
        JSONObject json;
        if (downgradeInfo != null && this.mPrefs != null && (json = downgradeInfo.toJson()) != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
            if (C1284350jPy.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DowngradeData-save-");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C1284320jPv.LIZLLL("APM-Downgrade", StringBuilderCache.release(sb));
            }
            this.mPrefs.edit().putString("rule", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json)).apply();
        }
    }
}
