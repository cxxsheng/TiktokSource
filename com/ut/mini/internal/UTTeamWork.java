package com.ut.mini.internal;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.a.b.a.a;
import com.alibaba.a.b.b;
import com.alibaba.a.b.c;
import com.alibaba.a.b.d.p;
import com.bytedance.memoryx.StringBuilderCache;
import com.ut.device.UTDevice;
import com.ut.mini.base.UTMIVariables;
import java.util.Map;

/* loaded from: classes41.dex */
public class UTTeamWork {
    public static UTTeamWork a;

    public static synchronized UTTeamWork getInstance() {
        if (a == null) {
            a = new UTTeamWork();
        }
        return a;
    }

    public void clearHost4Https(Context context) {
        if (context == null) {
            return;
        }
        a.a("");
        p.a(context, "utanalytics_https_host", null);
    }

    public void closeAuto1010Track() {
        c.a().b();
    }

    public void disableNetworkStatusChecker() {
    }

    public void dispatchLocalHits() {
    }

    public void enableUpload(boolean z) {
        com.alibaba.a.b.a.j = z;
    }

    public String getUtsid() {
        try {
            String strA = com.alibaba.a.b.a.d() != null ? com.alibaba.a.b.a.d().a() : null;
            String utdid = UTDevice.getUtdid(b.a().d());
            long jLongValue = Long.valueOf(com.alibaba.a.b.a.f).longValue();
            if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(utdid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(utdid);
                sb.append("_");
                sb.append(strA);
                sb.append("_");
                sb.append(jLongValue);
                return StringBuilderCache.release(sb);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public void initialized() {
    }

    public void saveCacheDataToLocal() {
        com.alibaba.a.b.c.c.a().b();
    }

    public void setHost4Https(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        a.a(str);
        p.a(context, "utanalytics_https_host", str);
    }

    public void setToAliyunOsPlatform() {
        UTMIVariables.getInstance().setToAliyunOSPlatform();
    }

    public void turnOffRealTimeDebug() {
        com.alibaba.a.a.a.a();
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        com.alibaba.a.a.a.a(map);
    }
}
