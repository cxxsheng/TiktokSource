package com.ss.android.ugc.aweme.legoImp.task.oom;

import X.C468000IGt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class CrashWriter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.legoImp.task.oom.CrashWriter$apkBuildTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() throws JSONException {
            String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            return Long.valueOf(Long.parseLong(strLIZ));
        }
    });

    public static File LIZ() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "sweep_java_oom");
        if (!file.exists()) {
            try {
                file.mkdir();
                return file;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.oo.cra4", "gjaoomdir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return file;
    }
}
