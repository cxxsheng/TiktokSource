package com.bytedance.lynx.webview.download;

import X.C21697319p2;
import X.C21700719pa;
import X.C21704119q8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public final class DownloadPluginUtil {
    public static final AtomicInteger LJFF;
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public final C21697319p2 LJ;

    public enum DownloadStatus {
        DOWNLOAD_FINISH,
        DOWNLOAD_NEW,
        DOWNLOAD_PART
    }

    static {
        Runtime.getRuntime().availableProcessors();
        LJFF = new AtomicInteger(0);
    }

    public final boolean LIZ() {
        long j;
        RandomAccessFile randomAccessFile;
        this.LIZLLL = this.LJ.LIZ.getLong("size", -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryDownload url: ");
        sb.append(this.LIZ);
        sb.append(" length: ");
        sb.append(this.LIZLLL);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        long j2 = this.LIZLLL;
        C21704119q8.LIZLLL("downloadWithSingleThread");
        int i = this.LJ.LIZ.getInt("segNum", -1);
        int i2 = this.LIZJ;
        if (i2 > 0) {
            j = j2 / i2;
        } else {
            j = j2;
        }
        int iLJ = Setting.LIZLLL().LJ(0, "sdk_download_segments_size");
        if (iLJ <= 0 || iLJ >= i) {
            iLJ = i;
        }
        this.LJ.LIZ.edit().putInt("segNum", i).apply();
        try {
            URL url = new URL(str);
            randomAccessFile = new RandomAccessFile(new File(str2), "rwd");
            long j3 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                long j4 = (j3 + j) - 1;
                if (i3 == i - 1) {
                    j4 = j2;
                }
                try {
                    if (!this.LJ.LIZ.getBoolean(C21697319p2.LIZJ(i3), false)) {
                        boolean zLIZ = C21700719pa.LIZ(url, j3, j4, randomAccessFile);
                        this.LJ.LJ(i3, zLIZ);
                        if (zLIZ) {
                            LJFF.getAndIncrement();
                            iLJ--;
                            if (iLJ < 0) {
                                C21704119q8.LIZIZ("doDownloadTasks reach to limit.");
                                try {
                                    randomAccessFile.close();
                                    return false;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.do.DownloadPluginUtil", "downloadWithSingleThread", "java/io/IOException", ProfileManager.VERSION);
                                    C21704119q8.LIZIZ("random file close failed", e.toString());
                                    return false;
                                }
                            }
                        } else {
                            C21704119q8.LIZIZ("doDownloadTasks download segment failed");
                            try {
                                randomAccessFile.close();
                                return false;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ly.we.do.DownloadPluginUtil", "downloadWithSingleThread", "java/io/IOException", ProfileManager.VERSION);
                                C21704119q8.LIZIZ("random file close failed", e2.toString());
                                return false;
                            }
                        }
                    }
                    j3 = j4 + 1;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ly.we.do.DownloadPluginUtil", "downloadWithSingleThread", "java/lang/Throwable", ProfileManager.VERSION);
                        C21704119q8.LIZIZ("doDownloadTasks error : ", th.toString());
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                return false;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ly.we.do.DownloadPluginUtil", "downloadWithSingleThread", "java/io/IOException", ProfileManager.VERSION);
                                C21704119q8.LIZIZ("random file close failed", e3.toString());
                                return false;
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                throw th2;
                            } catch (IOException e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.ly.we.do.DownloadPluginUtil", "downloadWithSingleThread", "java/io/IOException", ProfileManager.VERSION);
                                C21704119q8.LIZIZ("random file close failed", e4.toString());
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            }
            try {
                randomAccessFile.close();
                return true;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.ly.we.do.DownloadPluginUtil", "downloadWithSingleThread", "java/io/IOException", ProfileManager.VERSION);
                C21704119q8.LIZIZ("random file close failed", e5.toString());
                return true;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    public DownloadPluginUtil(String str, String str2, C21697319p2 c21697319p2) {
        this.LIZJ = 1;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LJ = c21697319p2;
        int i = c21697319p2.LIZ.getInt("segNum", -1);
        if (i > 0) {
            this.LIZJ = i;
            return;
        }
        int iMin = Math.min(5, 100);
        this.LIZJ = iMin;
        c21697319p2.LIZ.edit().putInt("segNum", iMin).apply();
    }
}
