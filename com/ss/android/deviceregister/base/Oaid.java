package com.ss.android.deviceregister.base;

import X.C0ICA;
import X.C0ICB;
import X.C0ICE;
import X.C466420IAr;
import X.C466800ICd;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.LogUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class Oaid {
    public static Oaid sOaid;
    public final Context mContext;

    public String getOaidId() {
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            return com.bytedance.bdinstall.oaid.Oaid.instance(this.mContext).getOaidId();
        }
        return C0ICE.LIZJ(this.mContext).LIZ();
    }

    public boolean maySupport() {
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            com.bytedance.bdinstall.oaid.Oaid oaidInstance = com.bytedance.bdinstall.oaid.Oaid.instance(this.mContext);
            oaidInstance.LIZJ();
            return oaidInstance.LIZJ;
        }
        C0ICE c0iceLIZJ = C0ICE.LIZJ(this.mContext);
        c0iceLIZJ.LIZIZ();
        return c0iceLIZJ.LIZJ;
    }

    public Oaid(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static Oaid instance(Context context) {
        if (sOaid == null) {
            synchronized (Oaid.class) {
                if (sOaid == null) {
                    sOaid = new Oaid(context);
                }
            }
        }
        return sOaid;
    }

    public Map<String, String> getOaid(long j) {
        long j2 = j;
        boolean zShouldSkip = HeliosOptimize.shouldSkip(9000001, this);
        int i = 0;
        Object[] objArr = {Long.valueOf(j2)};
        if (!(HeliosOptimize.shouldSkip(9000001, this, objArr) | zShouldSkip)) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(J)Ljava/util/Map;");
            extraInfo.setHashTokenValue(958303261);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000001, "com/ss/android/deviceregister/base/Oaid", "getOaid", this, objArr, "java.util.Map", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (Map) resultPreInvoke.getReturnValue();
            }
        }
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            return com.bytedance.bdinstall.oaid.Oaid.instance(this.mContext).LIZIZ(j2);
        }
        C0ICE c0iceLIZJ = C0ICE.LIZJ(this.mContext);
        HashMap map = null;
        if (c0iceLIZJ.LIZJ) {
            c0iceLIZJ.LIZIZ();
            C0ICA c0ica = C466420IAr.LIZ().LIZJ;
            c0ica.getClass();
            c0ica.LIZ = System.currentTimeMillis();
            C0ICB c0icb = c0iceLIZJ.LJI;
            if (c0icb == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    if (c0iceLIZJ.LIZ instanceof C466800ICd) {
                        j2 += 100;
                    }
                    String str = LogUtils.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Oaid#getOaid timeoutMills=");
                    sb.append(j2);
                    LogUtils.d(str, StringBuilderCache.release(sb));
                    C0ICB c0icb2 = c0iceLIZJ.LJFF.get(j2, TimeUnit.MILLISECONDS);
                    String str2 = LogUtils.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Oaid#getOaid  took ");
                    sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    sb2.append(" ms");
                    LogUtils.d(str2, StringBuilderCache.release(sb2));
                    c0icb = c0icb2;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.OaidWrapper", "goa", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    } finally {
                        String str3 = LogUtils.TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Oaid#getOaid  took ");
                        sb3.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        sb3.append(" ms");
                        LogUtils.d(str3, StringBuilderCache.release(sb3));
                    }
                }
            }
            if (c0icb == null) {
                c0icb = c0iceLIZJ.LJI;
            }
            if (c0icb != null) {
                map = new HashMap();
                C0ICE.LJFF(map, "id", c0icb.LIZ);
                C0ICE.LJFF(map, "req_id", c0icb.LIZIZ);
                C0ICE.LJFF(map, "is_track_limited", String.valueOf(c0icb.LIZJ));
                C0ICE.LJFF(map, "take_ms", String.valueOf(c0icb.LIZLLL));
                C0ICE.LJFF(map, "time", String.valueOf(c0icb.LJ));
                C0ICE.LJFF(map, "query_times", String.valueOf(c0icb.LJFF));
                C0ICE.LJFF(map, "hw_id_version_code", String.valueOf(c0icb.LJI));
            }
            String str4 = LogUtils.TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Oaid#getOaid return apiMap=");
            sb4.append(map);
            LogUtils.d(str4, StringBuilderCache.release(sb4));
            C0ICA c0ica2 = C466420IAr.LIZ().LIZJ;
            c0ica2.getClass();
            c0ica2.LIZIZ = System.currentTimeMillis();
            C466420IAr.LIZ().LIZJ.LJ = 1;
            if (c0icb != null) {
                C0ICA c0ica3 = C466420IAr.LIZ().LIZJ;
                if (c0icb.LIZJ == Boolean.TRUE) {
                    i = 1;
                }
                c0ica3.LJI = i;
                C466420IAr.LIZ().LIZJ.LJFF = !TextUtils.isEmpty(c0icb.LIZ) ? 1 : 0;
            }
            C466420IAr.LIZ().LIZJ.LJFF();
        }
        return map;
    }
}
