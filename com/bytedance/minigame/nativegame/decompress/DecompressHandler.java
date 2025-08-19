package com.bytedance.minigame.nativegame.decompress;

import Y.ARunnableS37S1200000_11;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.decompress.decoder.DecoderProvider;
import com.bytedance.minigame.nativegame.decompress.decoder.MultiDecodeFilesTask;
import com.bytedance.minigame.nativegame.decompress.writer.MultiFileSplitWriter;
import com.bytedance.minigame.nativegame.downloader.config.SBundleInfo;
import com.bytedance.minigame.nativegame.downloader.config.SFileInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.nio.MappedByteBuffer;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes4.dex */
public class DecompressHandler {
    public static String TAG = "DecompressHandler";
    public static ScheduledExecutorService executorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(4, new ThreadFactory() { // from class: com.bytedance.minigame.nativegame.decompress.DecompressHandler.1
        public volatile int threadCount;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int i;
            synchronized (this) {
                i = this.threadCount;
                this.threadCount = i + 1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sc-decode-");
            sb.append(i);
            return new TransmitThread(runnable, StringBuilderCache.release(sb));
        }
    });

    public static boolean isXZ(String str) {
        return str.equals("xz");
    }

    public static void flush(MappedByteBuffer mappedByteBuffer, String str, OnFlushCompleteListener onFlushCompleteListener) {
        executorService.execute(new ARunnableS37S1200000_11(str, mappedByteBuffer, onFlushCompleteListener, 0));
    }

    public static Future<MultiDecodeFilesTask.DecodeResult> Decompress(SBundleInfo sBundleInfo, List<SFileInfo> list, int i) {
        try {
            return executorService.submit(new MultiDecodeFilesTask(sBundleInfo.compatSaveFileName(), sBundleInfo.saveFolder(), DecoderProvider.getDecoder(i), new MultiFileSplitWriter(list)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.dec2.dec8", "dec16", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static /* synthetic */ void lambda$flush$0(MappedByteBuffer mappedByteBuffer, String str, OnFlushCompleteListener onFlushCompleteListener) {
        if (mappedByteBuffer != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                mappedByteBuffer.force();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.nat.dec2.dec8", "lam91", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e(TAG, "Exception while force data to disk!", th);
            }
            BdpLogger.d(TAG, "Force data " + str + " to disk. And use time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (onFlushCompleteListener != null) {
                onFlushCompleteListener.onFlushCompleted();
            }
        }
    }
}
