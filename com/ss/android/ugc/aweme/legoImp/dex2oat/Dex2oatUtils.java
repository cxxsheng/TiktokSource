package com.ss.android.ugc.aweme.legoImp.dex2oat;

import O.O;
import X.C1268490j0O;
import X.C468000IGt;
import X.C997103oM;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AOTRetryOptimizeExperiment;
import com.ss.android.ugc.aweme.legoImp.dex2oat.ab.Dex2oatPerflockBoostAB;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import java.io.File;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class Dex2oatUtils {
    public static boolean LIZIZ;
    public static int LIZLLL;
    public static int LIZ = 3;
    public static boolean LIZJ = true;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(1227));

    public static Keva LJI() {
        return (Keva) LJ.getValue();
    }

    public static void LJIIL(int i) {
        LIZ = i;
        C997103oM.LIZ.LIZIZ("load_dex_status", Integer.valueOf(LIZ));
        BootFlowMonitorLifecycle.attribute("load_dex_status", Integer.valueOf(LIZ));
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File file = new File(LJ(context));
            if (file.canWrite()) {
                file.setReadOnly();
                file.canWrite();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.dex2.dex3", "dis4profi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File file = new File(LJ(context));
            if (!file.canWrite()) {
                file.setWritable(true);
                file.canWrite();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.dex2.dex3", "enaprofi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = String.format("%s/%s/%s", Arrays.copyOf(new Object[]{"/data/misc/profiles/cur/0", context.getPackageName(), "primary.prof"}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static int LIZJ(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (((Boolean) Dex2oatPerflockBoostAB.LIZ.getValue()).booleanValue() && StringsKt__StringsKt.contains$default((CharSequence) command, (CharSequence) "compile", false, 2, (Object) null)) {
            C1268490j0O c1268490j0O = C1268490j0O.LIZ;
            int iIntValue = ((Number) Dex2oatPerflockBoostAB.LIZIZ.getValue()).intValue();
            c1268490j0O.getClass();
            C1268490j0O.LIZ(iIntValue);
        }
        try {
            Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), command);
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.waitFor();
            return processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.exitValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.dex2.dex3", "exe1com5", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public static long LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String str = String.format("%s/%s/%s", Arrays.copyOf(new Object[]{"/data/misc/profiles/ref", context.getPackageName(), "primary.prof"}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return new File(str).length();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.dex2.dex3", "getRefProfileFileSize", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static boolean LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File parentFile = new File(context.getPackageCodePath()).getParentFile();
            if (parentFile == null) {
                return false;
            }
            new StringBuilder();
            File file = new File(O.C(parentFile.getAbsolutePath(), "/oat/arm/base.odex"));
            new StringBuilder();
            File file2 = new File(O.C(parentFile.getAbsolutePath(), "/oat/arm64/base.odex"));
            if (!file.exists()) {
                if (!file2.exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.dex2.dex3", "isodfiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static int LIZLLL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((AOTRetryOptimizeExperiment.LIZ() & 16) == 16) {
            return !LJII(context) ? 1 : 0;
        }
        if (i == 0 && LJII(context)) {
            return 0;
        }
        return 1;
    }

    public static boolean LJIIIZ(Context context, String taskName) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        String strLIZ = C468000IGt.LIZIZ(context).LIZ("release_build", "default_version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskName);
        sb.append(strLIZ);
        sb.append("_start");
        if (LJI().getLong(StringBuilderCache.release(sb), 0L) > 0) {
            return true;
        }
        return false;
    }

    public static void LJIIJ(Context context, String taskName) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        String strLIZ = C468000IGt.LIZIZ(context).LIZ("release_build", "default_version");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskName);
        sb.append(strLIZ);
        sb.append("_end");
        LJI().storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
    }

    public static boolean LJIIIIZZ(Context context, String taskName) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        String strLIZ = C468000IGt.LIZIZ(context).LIZ("release_build", "default_version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskName);
        sb.append(strLIZ);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaLJI = LJI();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("_start");
        long j = kevaLJI.getLong(StringBuilderCache.release(sb2), 0L);
        Keva kevaLJI2 = LJI();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("_end");
        if (kevaLJI2.getLong(StringBuilderCache.release(sb3), 0L) == 0 && j > 0 && System.currentTimeMillis() - j < 600000) {
            return true;
        }
        return false;
    }

    public static void LJIIJJI(Context context, String taskName) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        LIZIZ = true;
        String strLIZ = C468000IGt.LIZIZ(context).LIZ("release_build", "default_version");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskName);
        sb.append(strLIZ);
        sb.append("_start");
        String strRelease = StringBuilderCache.release(sb);
        if (!LJIIIZ(context, "key_task_aot_") && !LJIIIZ(context, "key_task_retry1_") && !LJIIIZ(context, "key_task_retry2_")) {
            LJI().clear();
        }
        LJI().storeLong(strRelease, jCurrentTimeMillis);
    }
}
