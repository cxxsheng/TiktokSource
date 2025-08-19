package com.ttnet.org.chromium.base.library_loader;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.base.CommandLine;
import com.ttnet.org.chromium.base.SysUtils;
import com.ttnet.org.chromium.base.library_loader.LibraryPrefetcher;
import com.ttnet.org.chromium.base.task.PostTask;
import com.ttnet.org.chromium.base.task.TaskTraits;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes48.dex */
public class LibraryPrefetcher {
    public static final AtomicBoolean sPrefetchLibraryHasBeenCalled = new AtomicBoolean();

    public interface Natives {
        void forkAndPrefetchNativeLibrary();

        int percentageOfResidentNativeLibraryCode();

        void periodicallyCollectResidency();
    }

    public static /* synthetic */ void lambda$asyncPrefetchLibrariesToMemory$0() {
        LibraryPrefetcherJni.get().periodicallyCollectResidency();
    }

    public static void asyncPrefetchLibrariesToMemory() {
        SysUtils.logPageFaultCountToTracing();
        final boolean zCompareAndSet = sPrefetchLibraryHasBeenCalled.compareAndSet(false, true);
        if (zCompareAndSet && CommandLine.getInstance().hasSwitch("log-native-library-residency")) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1HCx
                @Override // java.lang.Runnable
                public final void run() {
                    LibraryPrefetcher.lambda$asyncPrefetchLibrariesToMemory$0();
                }
            }));
        } else {
            PostTask.postTask(TaskTraits.USER_BLOCKING, new Runnable() { // from class: X.1HCy
                @Override // java.lang.Runnable
                public final void run() {
                    LibraryPrefetcher.lambda$asyncPrefetchLibrariesToMemory$1(zCompareAndSet);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:6:0x0018, B:9:0x0022, B:14:0x0033), top: B:28:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void lambda$asyncPrefetchLibrariesToMemory$1(boolean r4) {
        /*
            com.ttnet.org.chromium.base.library_loader.LibraryPrefetcher$Natives r0 = com.ttnet.org.chromium.base.library_loader.LibraryPrefetcherJni.get()
            int r3 = r0.percentageOfResidentNativeLibraryCode()
            java.lang.String r1 = "LibraryPrefetcher.asyncPrefetchLibrariesToMemory"
            java.lang.String r0 = java.lang.Integer.toString(r3)
            com.ttnet.org.chromium.base.TraceEvent r2 = com.ttnet.org.chromium.base.TraceEvent.scoped(r1, r0)
            if (r4 == 0) goto L1f
            r0 = 90
            if (r3 >= r0) goto L22
            com.ttnet.org.chromium.base.library_loader.LibraryPrefetcher$Natives r0 = com.ttnet.org.chromium.base.library_loader.LibraryPrefetcherJni.get()     // Catch: java.lang.Throwable -> L3e
            r0.forkAndPrefetchNativeLibrary()     // Catch: java.lang.Throwable -> L3e
        L1f:
            r0 = -1
            if (r3 == r0) goto L4a
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = "LibraryLoader.PercentageOfResidentCodeBeforePrefetch"
            r1.append(r0)     // Catch: java.lang.Throwable -> L3e
            if (r4 == 0) goto L2e
            goto L31
        L2e:
            java.lang.String r0 = ".WarmStartup"
            goto L33
        L31:
            java.lang.String r0 = ".ColdStartup"
        L33:
            r1.append(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L3e
            com.ttnet.org.chromium.base.metrics.RecordHistogram.recordPercentageHistogram(r0, r3)     // Catch: java.lang.Throwable -> L3e
            goto L4a
        L3e:
            r1 = move-exception
            if (r2 == 0) goto L49
            r2.close()     // Catch: java.lang.Throwable -> L45
            throw r1
        L45:
            r0 = move-exception
            r1.addSuppressed(r0)
        L49:
            throw r1
        L4a:
            if (r2 == 0) goto L4f
            r2.close()
        L4f:
            android.content.SharedPreferences r0 = com.ttnet.org.chromium.base.ContextUtils.getAppSharedPreferences()
            android.content.SharedPreferences$Editor r1 = r0.edit()
            java.lang.String r0 = "dont_prefetch_libraries"
            android.content.SharedPreferences$Editor r0 = r1.remove(r0)
            r0.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.base.library_loader.LibraryPrefetcher.lambda$asyncPrefetchLibrariesToMemory$1(boolean):void");
    }
}
