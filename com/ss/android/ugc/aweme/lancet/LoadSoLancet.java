package com.ss.android.ugc.aweme.lancet;

import O.O;
import X.C02NV;
import X.C0I7T;
import X.C1754190vdm;
import X.C1774090w9s;
import X.C821930W6a;
import X.C974000bLP;
import X.C997103oM;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.librarian.Librarian;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.service.wcdb.ABEnablePreloadWCDBSo;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.net.preload.TTnetSoPreloadTask;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LoadSoLancet {
    public static boolean isMainThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static boolean isReport() {
        if (isMainThread() && C997103oM.LIZ.LJ) {
            return true;
        }
        return false;
    }

    public static String buildKeyName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_so_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void load(String str) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (!C1774090w9s.LJ(str) || C0I7T.LIZIZ(str)) {
            return;
        }
        IPluginInternalService iPluginInternalServiceLJIIL = MiraPluginInternalServiceImpl.LJIIL();
        if (iPluginInternalServiceLJIIL.LIZJ(str)) {
            try {
                if (iPluginInternalServiceLJIIL.loadSo(str)) {
                    return;
                } else {
                    throw new RuntimeException("the so in plugin load failed");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.loa7", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("LoadSoLancet", Log.getStackTraceString(th));
                throw new RuntimeException(th);
            }
        }
        Origin.callVoid();
    }

    public static void loadLibrary(String str) {
        if (C821930W6a.LIZ) {
            String libName = O.C("lib", str, ".so");
            Lazy lazy = PluginMonitorEntrance.LIZ;
            Intrinsics.checkNotNullParameter(libName, "libName");
            IPluginTriggerMonitor iPluginTriggerMonitor = (IPluginTriggerMonitor) PluginMonitorEntrance.LIZ.getValue();
            if (iPluginTriggerMonitor != null) {
                iPluginTriggerMonitor.LIZLLL(libName);
            }
        }
        C974000bLP.LIZIZ(str);
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            try {
                Origin.callVoid();
                C974000bLP.LIZ(str, true);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.loa7", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                C974000bLP.LIZ(str, false);
                throw th;
            }
        }
        if (!C1774090w9s.LJFF(str)) {
            C974000bLP.LIZ(str, false);
            return;
        }
        if (C0I7T.LIZ(str) || C02NV.LIZ(str)) {
            return;
        }
        if ("metasec_ml".equals(str)) {
            TTnetSoPreloadTask.LIZJ();
            C974000bLP.LIZ(str, true);
            return;
        }
        if ("wcdb2".equals(str)) {
            Lazy lazy2 = ABEnablePreloadWCDBSo.LIZ;
            if (((Number) lazy2.getValue()).intValue() == 1 || ((Number) lazy2.getValue()).intValue() == 2) {
                C1754190vdm.LIZ.LIZ();
                C974000bLP.LIZ(str, true);
                return;
            }
        }
        Librarian.LIZLLL(str);
        C974000bLP.LIZ(str, true);
    }

    public static void statSoLoad(long j, String str) {
        if (isReport()) {
            C997103oM.LIZ.LIZ(SystemClock.uptimeMillis() - j, "load_so_total");
        }
    }

    public static void loadLibraryInternal(String str, boolean z, boolean z2, Context context) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        String strC = O.C("lib", str, ".so");
        IPluginInternalService iPluginInternalServiceLJIIL = MiraPluginInternalServiceImpl.LJIIL();
        if (iPluginInternalServiceLJIIL.LIZJ(strC)) {
            try {
                if (iPluginInternalServiceLJIIL.loadSo(strC)) {
                    return;
                } else {
                    ALog.e("LoadSoLancet", O.C("SoLoader load:", strC, " failed!", Log.getStackTraceString(new Throwable("SoLoader failed!"))));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.loa7", "lolibint1", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("LoadSoLancet", Log.getStackTraceString(th));
                String message = th.getMessage();
                if (message != null && message.contains("目标so需要插件")) {
                    throw new RuntimeException(th);
                }
                try {
                    Origin.callVoid();
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.loa7", "lolibint1", "java/lang/Throwable", ProfileManager.VERSION);
                    th.addSuppressed(th2);
                    throw new RuntimeException(th);
                }
            }
        }
        Origin.callVoid();
    }
}
