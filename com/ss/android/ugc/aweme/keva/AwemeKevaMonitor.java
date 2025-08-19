package com.ss.android.ugc.aweme.keva;

import X.C0I7T;
import X.C1249440iVf;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.KevaMonitor;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AwemeKevaMonitor extends KevaMonitor {
    @Override // com.bytedance.keva.KevaMonitor
    public void loadLibrary(String str) {
        boolean z;
        Application context = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullParameter(context, "context");
        C1249440iVf.LIZ(context);
        int i = C1249440iVf.LIZIZ;
        if ((i & 1) > 0 && (i & 4) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("c++_shared");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.AwemeKevaMonitor", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Librarian.LIZLLL("c++_shared");
        if (C0I7T.LIZ(str)) {
            return;
        }
        Librarian.LIZLLL(str);
    }

    @Override // com.bytedance.keva.KevaMonitor
    public void onLoadRepo(String str, int i) {
        super.onLoadRepo(str, i);
    }

    @Override // com.bytedance.keva.KevaMonitor
    public void reportThrowable(int i, String str, String str2, Object obj, Throwable th) {
        AwemeKeva.reportThrowable(i, str, str2, obj, th);
    }

    @Override // com.bytedance.keva.KevaMonitor
    public void reportWarning(int i, String str, String str2, Object obj, String str3) {
        AwemeKeva.reportWarning(i, str, str2, obj, str3);
    }
}
