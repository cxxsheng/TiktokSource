package com.bytedance.oscar.logger;

import X.C856900Xcj;
import X.C856910Xck;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LLog {
    public static boolean LIZ;
    public static Context LIZIZ;
    public static final C856910Xck LIZJ;
    public static File LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static boolean LJI;
    public static final C856900Xcj LJII;
    public static final String LJIIIIZZ;
    public static final LLog LJIIIZ = new LLog();

    private final native void nativePrintCompleteLog(String str, String str2);

    static {
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        LIZJ = new C856910Xck();
        LJII = new C856900Xcj();
        LJIIIIZZ = System.getProperty("line.separator");
    }

    public static String LIZLLL() {
        String absolutePath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        File file = LIZLLL;
        String absolutePath2 = null;
        if (file != null) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        if (TextUtils.isEmpty(absolutePath)) {
            Context context = LIZIZ;
            if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) != null) {
                absolutePath2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "caseai_empty.log").getAbsolutePath();
            }
            absolutePath = absolutePath2;
        }
        if (absolutePath == null) {
            Intrinsics.throwNpe();
        }
        return absolutePath;
    }

    public static void LJIIIZ(String str) {
        if (LJ == 3) {
            LIZLLL = null;
            return;
        }
        try {
            File file = LIZLLL;
            if (file != null) {
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics.checkExpressionValueIsNotNull(charsetDefaultCharset, "Charset.defaultCharset()");
                FilesKt__FileReadWriteKt.appendText(file, str, charsetDefaultCharset);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.log3.llo", "wrl", "java/lang/Exception", ProfileManager.VERSION);
            LJ++;
        }
    }

    public static void LJII(String str, String str2) {
        LIZIZ("LLog", "start record", new Object[0]);
        if (!LJI) {
            LIZLLL = LIZ(str, str2);
            LJI = true;
        }
    }

    public static File LIZ(String str, String str2) throws IOException {
        int i;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        Object obj;
        Object obj2;
        File file = null;
        try {
            LIZIZ("LLog", "prepare 2 createCaseAILog", new Object[0]);
            Context context = LIZIZ;
            if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("caseai_log_");
                if (str != null) {
                    obj = str;
                } else {
                    obj = 0;
                }
                sb.append(obj);
                sb.append('_');
                if (str2 != null) {
                    obj2 = str2;
                } else {
                    obj2 = 0;
                }
                sb.append(obj2);
                sb.append(".log");
                file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, StringBuilderCache.release(sb));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.log3.llo", "createCaseAILog", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (file != null && file.exists()) {
            LIZIZ("LLog", "已有日志文件，不需要再创建!", new Object[0]);
            return file;
        }
        LIZIZ("LLog", "创建了新的文件!", new Object[0]);
        if (file != null) {
            file.createNewFile();
        }
        LJFF = 0;
        if (file != null && !file.exists() && (i = LJFF) < 3) {
            LJFF = i + 1;
            return LIZ(str, str2);
        }
        return file;
    }

    public static void LJI(String str, boolean z) {
        String packageName = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ.LIZ(System.currentTimeMillis()));
            sb.append(' ');
            sb.append(Process.myPid());
            sb.append('-');
            sb.append(Process.myTid());
            sb.append('/');
            Context context = LIZIZ;
            if (context != null) {
                packageName = context.getPackageName();
            }
            sb.append(packageName);
            sb.append(" E/");
            sb.append(str);
            sb.append(": \"╔═══════════════════════════════════════════════════════════════════════════════════════\"\n");
            LJIIIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ.LIZ(System.currentTimeMillis()));
        sb2.append(' ');
        sb2.append(Process.myPid());
        sb2.append('-');
        sb2.append(Process.myTid());
        sb2.append('/');
        Context context2 = LIZIZ;
        if (context2 != null) {
            packageName = context2.getPackageName();
        }
        sb2.append(packageName);
        sb2.append(" E/");
        sb2.append(str);
        sb2.append(": \"╚═══════════════════════════════════════════════════════════════════════════════════════\"\n");
        LJIIIZ(StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, Object... objArr) {
        C856900Xcj c856900Xcj = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OSCAR_");
        sb.append(str);
        c856900Xcj.LIZ(StringBuilderCache.release(sb), str2, Arrays.copyOf(objArr, objArr.length));
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2, Object... objArr) {
        String packageName;
        if (LIZ) {
            C856900Xcj c856900Xcj = LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OSCAR_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            c856900Xcj.getClass();
            LJIIIZ.getClass();
            if (LIZ) {
                if (objArrCopyOf.length != 0) {
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
                    Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(LIZJ.LIZ(System.currentTimeMillis()));
                sb2.append(' ');
                sb2.append(Process.myPid());
                sb2.append('-');
                sb2.append(Process.myTid());
                sb2.append('/');
                Context context = LIZIZ;
                if (context != null) {
                    packageName = context.getPackageName();
                } else {
                    packageName = null;
                }
                sb2.append(packageName);
                sb2.append(" D/");
                sb2.append(strRelease);
                sb2.append(": ");
                sb2.append(str2);
                sb2.append('\n');
                LJIIIZ(sb2.toString());
            }
        }
    }

    public static void LJ(String str, String str2, Object... objArr) {
        String packageName;
        C856900Xcj c856900Xcj = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OSCAR_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        c856900Xcj.getClass();
        if (objArrCopyOf.length != 0) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
        }
        LLog lLog = LJIIIZ;
        StringBuilder sb2 = new StringBuilder();
        lLog.getClass();
        sb2.append(LIZJ.LIZ(System.currentTimeMillis()));
        sb2.append(' ');
        sb2.append(Process.myPid());
        sb2.append('-');
        sb2.append(Process.myTid());
        sb2.append('/');
        Context context = LIZIZ;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        sb2.append(packageName);
        sb2.append(" I/");
        sb2.append(strRelease);
        sb2.append(": ");
        sb2.append(str2);
        sb2.append('\n');
        LJIIIZ(sb2.toString());
    }

    public static void LJIIIIZZ(String str, String str2, Object... objArr) {
        String packageName;
        C856900Xcj c856900Xcj = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OSCAR_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        c856900Xcj.getClass();
        if (objArrCopyOf.length != 0) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
        }
        LLog lLog = LJIIIZ;
        StringBuilder sb2 = new StringBuilder();
        lLog.getClass();
        sb2.append(LIZJ.LIZ(System.currentTimeMillis()));
        sb2.append(' ');
        sb2.append(Process.myPid());
        sb2.append('-');
        sb2.append(Process.myTid());
        sb2.append('/');
        Context context = LIZIZ;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        sb2.append(packageName);
        sb2.append(" W/");
        sb2.append(strRelease);
        sb2.append(": ");
        sb2.append(str2);
        sb2.append('\n');
        LJIIIZ(sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r4, java.lang.Throwable r5, java.lang.String r6, java.lang.Object... r7) {
        /*
            X.0Xcj r3 = com.bytedance.oscar.logger.LLog.LJII
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "OSCAR_"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = r7.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r7, r0)
            r3.getClass()
            int r0 = r1.length
            if (r0 != 0) goto L95
            if (r6 == 0) goto Lac
        L1f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            java.lang.String r0 = "  "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r5)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            com.bytedance.oscar.logger.LLog r0 = com.bytedance.oscar.logger.LLog.LJIIIZ
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r0.getClass()
            X.0Xck r3 = com.bytedance.oscar.logger.LLog.LIZJ
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = r3.LIZ(r0)
            r4.append(r0)
            r0 = 32
            r4.append(r0)
            int r0 = android.os.Process.myPid()
            r4.append(r0)
            r0 = 45
            r4.append(r0)
            int r0 = android.os.Process.myTid()
            r4.append(r0)
            r0 = 47
            r4.append(r0)
            android.content.Context r0 = com.bytedance.oscar.logger.LLog.LIZIZ
            if (r0 == 0) goto L93
            java.lang.String r0 = r0.getPackageName()
        L73:
            r4.append(r0)
            java.lang.String r0 = " E/"
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ": "
            r4.append(r0)
            r4.append(r5)
            r0 = 10
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            LJIIIZ(r0)
            return
        L93:
            r0 = 0
            goto L73
        L95:
            if (r6 == 0) goto Lac
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            int r0 = r1.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r6 = java.lang.String.format(r6, r0)
            java.lang.String r0 = "java.lang.String.format(format, *args)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r0)
            goto L1f
        Lac:
            java.lang.String r6 = ""
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.logger.LLog.LJFF(java.lang.String, java.lang.Throwable, java.lang.String, java.lang.Object[]):void");
    }
}
