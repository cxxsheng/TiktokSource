package com.bytedance.gkfs;

import X.C1560200qat;
import X.C2010807nT;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UtilsKt$debuggable$2) new Function0<Boolean>() { // from class: com.bytedance.gkfs.UtilsKt$debuggable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.geckox.debugtool.ui.GkFSDebugActivity");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gkfs.UtilsKt$debuggable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Boolean.valueOf(Result.m1873isSuccessimpl(objCreateFailure));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((UtilsKt$isMainProcess$2) new Function0<Boolean>() { // from class: com.bytedance.gkfs.UtilsKt$isMainProcess$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            String packageName;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function0[]{(UtilsKt$isMainProcess$2$getProcessNameFuncs$1) new Function0<String>() { // from class: com.bytedance.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$1
                /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.String invoke() {
                    /*
                        r6 = this;
                        r5 = 0
                        int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1f
                        r0 = 28
                        if (r1 < r0) goto L1a
                        java.lang.String r1 = android.app.Application.getProcessName()     // Catch: java.lang.Throwable -> L1f
                        if (r1 == 0) goto L1a
                        int r0 = r1.length()     // Catch: java.lang.Throwable -> L1f
                        if (r0 <= 0) goto L14
                        goto L16
                    L14:
                        r0 = 0
                        goto L17
                    L16:
                        r0 = 1
                    L17:
                        if (r0 == 0) goto L1a
                        goto L1b
                    L1a:
                        r1 = r5
                    L1b:
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1f
                        goto L32
                    L1f:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$1"
                        java.lang.String r0 = "inv1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L32:
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                        if (r0 != 0) goto L39
                        r5 = r1
                    L39:
                        java.lang.String r5 = (java.lang.String) r5
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$1.invoke():java.lang.Object");
                }
            }, (UtilsKt$isMainProcess$2$getProcessNameFuncs$2) new Function0<String>() { // from class: com.bytedance.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    Object objCreateFailure;
                    Object obj = null;
                    try {
                        Method it = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        it.setAccessible(true);
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(it, null, new Object[]{null});
                        if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String)) {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                        }
                        objCreateFailure = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    return (String) obj;
                }
            }, (UtilsKt$isMainProcess$2$getProcessNameFuncs$3) new Function0<String>() { // from class: com.bytedance.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    Object objCreateFailure;
                    int i;
                    Object obj = null;
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("/proc/");
                        sb.append(Process.myPid());
                        sb.append("/cmdline");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            do {
                                i = bufferedReader.read();
                                sb2.append(i);
                            } while (i > 0);
                            objCreateFailure = sb2.toString();
                            CloseableKt.closeFinally(bufferedReader, null);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    CloseableKt.closeFinally(bufferedReader, th);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = null;
                            }
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.gkfs.UtilsKt$isMainProcess$2$getProcessNameFuncs$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    return (String) obj;
                }
            }, AFLambdaS306S0000000_10.get$arr$(61)});
            AtomicBoolean atomicBoolean = C1560200qat.LIZ;
            Context contextLIZIZ = C1560200qat.LIZIZ();
            if (contextLIZIZ != null) {
                packageName = contextLIZIZ.getPackageName();
            } else {
                packageName = null;
            }
            Iterator it = listListOf.iterator();
            String str = "";
            while (it.hasNext()) {
                str = (String) ((Function0) it.next()).invoke();
                if (str == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    break;
                }
            }
            return Boolean.valueOf(Intrinsics.areEqual(str, packageName));
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static final void LIZIZ(String str) {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        Context contextLIZIZ = C1560200qat.LIZIZ();
        if (contextLIZIZ != null) {
            TransmitHandler transmitHandler = C2010807nT.LIZ;
            C2010807nT.LIZ(new ALambdaS196S1100000_20(contextLIZIZ, str, 5));
        }
    }

    public static final void LIZJ(File file, Function1<? super File, Unit> function1) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.offer(file);
        while (arrayDeque.size() > 0) {
            File file2 = (File) arrayDeque.poll();
            Intrinsics.checkExpressionValueIsNotNull(file2, "file");
            if (file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        arrayDeque.offer(file3);
                    }
                }
            } else if (file2.isFile()) {
                function1.invoke(file2);
            }
        }
    }
}
