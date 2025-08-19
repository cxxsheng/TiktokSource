package com.bytedance.librarian;

import O.O;
import X.C2272231Dpy;
import X.C852010XNs;
import X.C974000bLP;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.LaunchSoScheduleLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;

/* loaded from: classes14.dex */
public class Librarian {
    public static Context LIZ;
    public static volatile String LIZIZ;
    public static LibrarianMonitor LIZJ;
    public static final Object LIZLLL = new Object();

    public static UnsatisfiedLinkError[] LIZIZ() {
        return LibrarianUnsatisfiedLinkError.getErrors();
    }

    public static void LIZLLL(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis() - C2272231Dpy.LJI;
        C974000bLP.LIZIZ(str);
        LJFF(str, false, null);
        C974000bLP.LIZ(str, true);
        LaunchSoScheduleLancet.postSoLoad(jUptimeMillis, str, C2272231Dpy.LJIILLIIL);
    }

    public static void LJ(Context context, String str) {
        LJFF(str, true, context);
    }

    public static void LIZ(Context context, String str, boolean z) {
        if (z && LIZ == null) {
            LIZ = context;
        }
        LibrarianImpl librarianImpl = LibrarianImpl.LJIIL;
        if (librarianImpl != null) {
            librarianImpl.LJFF(str);
            return;
        }
        LibrarianMonitor librarianMonitor = LIZJ;
        if (librarianMonitor != null) {
            librarianMonitor.LIZIZ(str);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
        }
    }

    public static void LIZJ(Context context, String str, C852010XNs c852010XNs) {
        synchronized (LIZLLL) {
            if (LIZIZ != null) {
                return;
            }
            if (context != null && str != null) {
                LIZ = context;
                LIZIZ = str;
                LIZJ = c852010XNs;
                return;
            }
            throw new IllegalStateException("context or version is null in init");
        }
    }

    public static void LJFF(String str, boolean z, Context context) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            LIZ(context, str, z);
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
                CatcherTrace.reportThrowable(th, "c.b.librarian.Librarian", "com_bytedance_librarian_Librarian_com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibraryInternal", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("LoadSoLancet", Log.getStackTraceString(th));
                String message = th.getMessage();
                if (message != null && message.contains("目标so需要插件")) {
                    throw new RuntimeException(th);
                }
                try {
                    LIZ(context, str, z);
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.librarian.Librarian", "com_bytedance_librarian_Librarian_com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibraryInternal", "java/lang/Throwable", ProfileManager.VERSION);
                    th.addSuppressed(th2);
                    throw new RuntimeException(th);
                }
            }
        }
        LIZ(context, str, z);
    }
}
