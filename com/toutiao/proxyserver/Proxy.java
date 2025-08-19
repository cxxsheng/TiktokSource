package com.toutiao.proxyserver;

import X.C13V9;
import X.C13VA;
import X.C13VB;
import X.C13VE;
import X.C13VU;
import X.C13VW;
import X.C19842712da;
import X.C20059413Tx;
import X.C20061413Ur;
import X.C20141413kf;
import X.InterfaceC20059713Ua;
import X.InterfaceC20145813lN;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class Proxy {
    public static volatile C13VU LIZ = null;
    public static volatile C13VW LIZIZ = null;
    public static volatile C19842712da LIZJ = null;
    public static volatile Context LIZLLL = null;
    public static volatile String LJ = null;
    public static volatile InterfaceC20059713Ua LJFF = null;
    public static volatile C13VB LJI = null;
    public static volatile C13VA LJII = null;
    public static volatile IDownloadStateReporter LJIIIIZZ = null;
    public static volatile InterfaceC20145813lN LJIIIZ = null;
    public static volatile String LJIIJ = null;
    public static volatile boolean LJIIJJI = false;
    public static volatile boolean LJIIL = true;
    public static volatile boolean LJIILIIL = true;
    public static int LJIILJJIL = 8192;
    public static int LJIILL = 10;
    public static volatile boolean LJIILLIIL = true;
    public static boolean LJIIZILJ = false;
    public static boolean LJIJ = true;
    public static boolean LJIJI = false;
    public static boolean LJIJJ = true;
    public static boolean LJIJJLI = false;
    public static volatile int LJIL = 10;
    public static volatile boolean LJJ = false;
    public static long LJJI = 0;
    public static volatile int LJJIFFI = 0;
    public static volatile C13V9 LJJII = null;
    public static volatile boolean LJJIII = true;
    public static boolean LJJIIJ;
    public static boolean LJJIIJZLJL;

    public static void LIZIZ(int i, String str) throws JSONException {
        if (LJIIIIZZ != null) {
            LJIIIIZZ.getClass();
            if (!PlayerSettingCenter.getDisableRedundantMonitor()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", i);
                    jSONObject.put("url", str);
                    C20059413Tx.LJII().monitorCommonLog("aweme_media_play_video_data_download", "aweme_media_play_video_data_download", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.VideoCachePreloader$9", "onReportDownloadState", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public static void LIZLLL(C13VW c13vw, Context context) {
        if (context != null) {
            LIZLLL = context.getApplicationContext();
            if (LIZIZ != null) {
                return;
            }
            C13VU c13vu = LIZ;
            if (c13vu != null && c13vu.LIZ.getAbsolutePath().equals(c13vw.LIZ.getAbsolutePath())) {
                throw new IllegalArgumentException("DiskLruCache & DiskCache can not use same path");
            }
            LIZIZ = c13vw;
            C20141413kf.LIZIZ().LJI = c13vw;
            Preloader.LIZIZ().LJFF = c13vw;
            return;
        }
        throw new IllegalArgumentException("MusicDiskCache and Context can't be null");
    }

    public static void LIZJ(int i, String str, String str2) {
        if (LJII != null) {
            ((C20061413Ur) LJII).LIZ(i, str);
        }
    }

    public static String LIZ(String str, String str2, String str3, List list) {
        Object[] objArr = new Object[3];
        if (LJIIJ == null) {
            LJIIJ = String.valueOf(new Random().nextInt());
        }
        objArr[0] = LJIIJ;
        objArr[1] = str;
        objArr[2] = str2;
        StringBuilder sb = new StringBuilder(String.format("%s-%s-%s", objArr));
        if (!TextUtils.isEmpty(str3)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str3);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str4);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("------as-----:");
        sb2.append(sb.toString());
        C13VE.LIZIZ("TAG_PROXY", StringBuilderCache.release(sb2), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(sb.toString().hashCode());
        sb3.append("");
        return StringBuilderCache.release(sb3);
    }
}
