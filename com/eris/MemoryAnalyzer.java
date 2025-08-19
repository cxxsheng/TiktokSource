package com.eris;

import X.InterfaceC915050ZoK;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.eris.MemoryAnalyzer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes16.dex */
public class MemoryAnalyzer {
    public static final AtomicBoolean isAnalysing;
    public static final boolean libraryLoaded;

    public static native boolean analyseClassInstanceCount(String str, String str2, String str3, String str4, int i, int i2);

    static {
        boolean z;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("eris");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        libraryLoaded = z;
        isAnalysing = new AtomicBoolean(false);
    }

    public static void analyseClassInstanceCount(Context context, final String str, int i, final int i2, Executor executor, final InterfaceC915050ZoK interfaceC915050ZoK) {
        final int i3 = i;
        if (context == null || !libraryLoaded || interfaceC915050ZoK == null || i2 <= 0 || isAnalysing.getAndSet(true)) {
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        final Context applicationContext = context.getApplicationContext();
        Runnable runnable = new Runnable(applicationContext, str, i3, i2, interfaceC915050ZoK) { // from class: X.0aN3
            public CallbackRunnable _d_p;
            public final Context a;
            public final int b;
            public final InterfaceC915050ZoK c;
            public final String d;
            public final int e;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.a, "live.eris.memory");
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists() || fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs())) {
                    File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "dump.hprof");
                    File file2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "out.txt");
                    String strRelease = this.a.getApplicationInfo().nativeLibraryDir;
                    String str3 = File.separator;
                    if (!strRelease.endsWith(str3)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(str3);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("liberis-analyzer.so");
                    boolean zAnalyseClassInstanceCount = MemoryAnalyzer.analyseClassInstanceCount(StringBuilderCache.release(sb2), file.getAbsolutePath(), file2.getAbsolutePath(), this.d, this.b, this.e);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("child process exit: ");
                    if (zAnalyseClassInstanceCount) {
                        str2 = "successful";
                    } else {
                        str2 = "failed";
                    }
                    sb3.append(str2);
                    StringBuilderCache.release(sb3);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    if (zAnalyseClassInstanceCount && file2.exists()) {
                        this.c.LIZ(file2);
                    } else {
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                        this.c.LIZ(null);
                    }
                }
                MemoryAnalyzer.isAnalysing.set(false);
            }

            {
                this.a = applicationContext;
                this.b = i3;
                this.d = str == null ? "" : str;
                this.e = i2;
                this.c = interfaceC915050ZoK;
            }
        };
        if (executor != null) {
            executor.execute(runnable);
        } else {
            ThreadMethodProxy.start(new TransmitThread(runnable, "eris-analyse"));
        }
    }
}
