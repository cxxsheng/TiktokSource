package com.ss.android.ugc.nimbleworker.debug;

import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class DebugFile {
    public static volatile boolean enable = true;
    public static volatile Thread looper;
    public static volatile Provider provider;
    public static final AtomicInteger recordCount = new AtomicInteger(0);
    public static final LinkedBlockingQueue<String> records = new LinkedBlockingQueue<>();
    public static final AtomicBoolean start = new AtomicBoolean(false);

    public interface Provider {
        Context getContext();
    }

    public static void stopLoop() {
        Thread thread = looper;
        if (thread != null) {
            looper = null;
            thread.interrupt();
        }
    }

    public static void startLoop() {
        if (start.compareAndSet(false, true)) {
            looper = new TransmitThread(new Runnable() { // from class: com.ss.android.ugc.nimbleworker.debug.DebugFile.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    DebugFile.loop();
                }
            });
            ThreadMethodProxy.start(looper);
            if (!enable) {
                stopLoop();
            }
        }
    }

    public static void loop() throws IOException {
        String strTake;
        while (true) {
            if (!Thread.interrupted()) {
                if (looper == null && records.size() == 0) {
                    return;
                }
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(provider.getContext()), "nimble_debug_file"), true)));
                    while (true) {
                        try {
                            if (looper == null) {
                                strTake = records.poll();
                            } else {
                                strTake = records.take();
                            }
                            if (strTake == null) {
                                break;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strTake);
                            sb.append("\n");
                            bufferedWriter.write(StringBuilderCache.release(sb));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.ni.deb.deb12", "loo", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                bufferedWriter.close();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.ni.deb.deb12", "loo", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    bufferedWriter.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ni.deb.deb12", "loo", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void start(Provider provider2) {
        if (!LocalConfig.enableDebugFile) {
            return;
        }
        provider = provider2;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(provider2.getContext()), "nimble_debug_file");
        if (file.exists()) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                startLoop();
                return;
            }
            return;
        }
        startLoop();
    }

    public static void d(String str, String str2) {
        if (!enable) {
            return;
        }
        if (recordCount.incrementAndGet() > 3000000) {
            enable = false;
            stopLoop();
        } else {
            record(str, str2);
        }
    }

    public static void record(String str, String str2) {
        LinkedBlockingQueue<String> linkedBlockingQueue = records;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Process.myPid());
        sb.append(" ");
        sb.append(Process.myTid());
        sb.append(" ");
        sb.append(str);
        sb.append(": ");
        sb.append(str2);
        linkedBlockingQueue.offer(StringBuilderCache.release(sb));
    }
}
