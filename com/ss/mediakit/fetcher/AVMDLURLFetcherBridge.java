package com.ss.mediakit.fetcher;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.fetcher.AVMDLURLFetcherBridge;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes49.dex */
public class AVMDLURLFetcherBridge implements AVMDLURLFetcherListener {
    public static AVMDLFetcherMakerInterface fetcherMaker = null;
    public static AVMDLNewFetcherMakerInterface newFetcherMaker = null;
    public static int sJniVersion = 2;
    public String engineId;
    public AVMDLURLFetcherInterface fetcherInstance;
    public String fileKey;
    public boolean isFinish;
    public String newURL;
    public String oldURL;
    public String rawKey;
    public Lock lock = new ReentrantLock();
    public long handle = 0;

    public static native void _notifyFetcherResult(long j, String str, String str2, String str3);

    public static native void _notifyFetcherResult(long j, String str, String str2, String str3, int i);

    public boolean isFinish() {
        return this.isFinish;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$5() {
        return String.format(Locale.US, "----start release fetcher:%s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$7() {
        return String.format(Locale.US, "****end call release:%s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$6() {
        return String.format(Locale.US, "remove fetcher rawkey:%s, fileKey:%s", this.rawKey, this.fileKey);
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.newURL;
            this.lock.unlock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("****get result:");
            sb.append(str);
            AVMDLLog.d("AVMDLURLFetcherBridge", StringBuilderCache.release(sb));
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void release() {
        AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hzb
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$release$5();
            }
        });
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hzc
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$release$6();
                }
            });
            AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hzd
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$release$7();
                }
            });
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public static void setFetcherMaker(AVMDLFetcherMakerInterface aVMDLFetcherMakerInterface) {
        if (aVMDLFetcherMakerInterface != null) {
            fetcherMaker = aVMDLFetcherMakerInterface;
        }
    }

    public static void setNewFetcherMaker(AVMDLNewFetcherMakerInterface aVMDLNewFetcherMakerInterface) {
        if (aVMDLNewFetcherMakerInterface != null) {
            newFetcherMaker = aVMDLNewFetcherMakerInterface;
        }
    }

    public static /* synthetic */ String lambda$getNewUrl$4(int i) {
        return String.format(Locale.US, "****end fail start ret:%d, but getURLs null", Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onCompletion$8(int i) {
        return String.format(Locale.US, "receive completion code:%d result:%s", Integer.valueOf(i), this.newURL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onCompletion$9(int i) {
        return String.format(Locale.US, "has fetch finished not need cur completion code:%d result:%s", Integer.valueOf(i), this.newURL);
    }

    public static /* synthetic */ String lambda$start$0(Exception exc) {
        return String.format(Locale.US, "****call start failed, get exception: %s", exc.toString());
    }

    public static /* synthetic */ String lambda$start$1(int i) {
        return String.format(Locale.US, "****call start end, result:%d", Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$start$2(Exception exc) {
        return String.format(Locale.US, "****call start failed, get exception: %s", exc.toString());
    }

    public static /* synthetic */ String lambda$start$3(int i) {
        return String.format(Locale.US, "****call start end, result:%d", Integer.valueOf(i));
    }

    public int getNewUrl(AVMDLURLFetcherInterface aVMDLURLFetcherInterface, String str, String str2, String str3) {
        this.rawKey = str;
        this.fileKey = str2;
        this.oldURL = str3;
        final int iStart = aVMDLURLFetcherInterface.start(str, str2, str3, this);
        if (iStart <= 0) {
            return 0;
        }
        String[] uRLs = aVMDLURLFetcherInterface.getURLs();
        if (uRLs != null && uRLs.length != 0) {
            if (this.handle == 0) {
                return 0;
            }
            this.newURL = uRLs[0];
            AVMDLLog.d("AVMDLURLFetcherBridge", "start notify result");
            if (sJniVersion == 2) {
                try {
                    _notifyFetcherResult(this.handle, str, str2, uRLs[0], 1);
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.fet.AVMDLURLFetcherBridge", "getNewUrl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    sJniVersion = 1;
                }
            }
            if (sJniVersion == 1) {
                _notifyFetcherResult(this.handle, str, str2, uRLs[0]);
            }
            AVMDLLog.d("AVMDLURLFetcherBridge", "end notify result");
            return 1;
        }
        AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hzf
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLURLFetcherBridge.lambda$getNewUrl$4(iStart);
            }
        });
        return -2;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherListener
    public void onCompletion(final int i, String str, String str2, String[] strArr) {
        this.lock.lock();
        try {
            if (!this.isFinish) {
                if (strArr != null && strArr.length > 0) {
                    this.newURL = strArr[0];
                }
                AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hzg
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return this.LIZ.lambda$onCompletion$8(i);
                    }
                });
                this.isFinish = true;
                if (this.handle != 0) {
                    AVMDLLog.d("AVMDLURLFetcherBridge", "start notify result");
                    if (sJniVersion == 2) {
                        try {
                            _notifyFetcherResult(this.handle, str, str2, this.newURL, i);
                        } catch (UnsatisfiedLinkError e) {
                            CatcherTrace.reportThrowable(e, "c.s.mediakit.fet.AVMDLURLFetcherBridge", "ocom22", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                            sJniVersion = 1;
                        }
                    }
                    if (sJniVersion == 1) {
                        _notifyFetcherResult(this.handle, str, str2, this.newURL);
                    }
                    AVMDLLog.d("AVMDLURLFetcherBridge", "end notify result");
                }
            } else {
                AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hzh
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return this.LIZ.lambda$onCompletion$9(i);
                    }
                });
            }
        } finally {
            this.lock.unlock();
        }
    }

    public int start(long j, String str, String str2, String str3) {
        final int newUrl;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d("AVMDLURLFetcherBridge", "----old api fallback retry Jni");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("----start fetch rawkey:");
        sb.append(str);
        AVMDLLog.d("AVMDLURLFetcherBridge", StringBuilderCache.release(sb));
        if (fetcherMaker != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            AVMDLLog.d("AVMDLURLFetcherBridge", "----old api fallback retry engine");
            this.lock.lock();
            this.handle = j;
            try {
                try {
                    fetcher = fetcherMaker.getFetcher(str, str2, str3);
                    this.fetcherInstance = fetcher;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.fet.AVMDLURLFetcherBridge", "st", "java/lang/Exception", ProfileManager.VERSION);
                    AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzY
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLURLFetcherBridge.lambda$start$0(e);
                        }
                    });
                    this.lock.unlock();
                    newUrl = -999;
                }
                if (fetcher == null) {
                    AVMDLLog.d("AVMDLURLFetcherBridge", "****fail, get fetcher is null");
                    return -1;
                }
                newUrl = getNewUrl(fetcher, str, str2, str3);
                AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hza
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLURLFetcherBridge.lambda$start$1(newUrl);
                    }
                });
                return newUrl;
            } finally {
                this.lock.unlock();
            }
        }
        AVMDLLog.d("AVMDLURLFetcherBridge", "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl is null");
        return -1;
    }

    public int start(long j, String str, String str2, String str3, String str4) {
        final int newUrl;
        AVMDLURLFetcherInterface fetcher;
        AVMDLLog.d("AVMDLURLFetcherBridge", "----new api fallback retry Jni");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("----start fetch rawkey:");
        sb.append(str);
        AVMDLLog.d("AVMDLURLFetcherBridge", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("----start fetch engineID is:");
        sb2.append(str4);
        AVMDLLog.d("AVMDLURLFetcherBridge", StringBuilderCache.release(sb2));
        if (newFetcherMaker != null) {
            AVMDLLog.d("AVMDLURLFetcherBridge", "----new api fallback retry engine");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                this.lock.lock();
                this.handle = j;
                try {
                    try {
                        this.engineId = str4;
                        fetcher = newFetcherMaker.getFetcher(str, str2, str3, str4);
                        this.fetcherInstance = fetcher;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.mediakit.fet.AVMDLURLFetcherBridge", "st", "java/lang/Exception", ProfileManager.VERSION);
                        AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1HzZ
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return AVMDLURLFetcherBridge.lambda$start$2(e);
                            }
                        });
                        this.lock.unlock();
                        newUrl = -999;
                    }
                    if (fetcher == null) {
                        AVMDLLog.d("AVMDLURLFetcherBridge", "****fail, get fetcher is null");
                        return -1;
                    }
                    newUrl = getNewUrl(fetcher, str, str2, str3);
                    AVMDLLog.d("AVMDLURLFetcherBridge", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hze
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLURLFetcherBridge.lambda$start$3(newUrl);
                        }
                    });
                    return newUrl;
                } finally {
                    this.lock.unlock();
                }
            }
            AVMDLLog.d("AVMDLURLFetcherBridge", "****end fetch fail,fetcherMaker is null or rawky or filekey or originurl or engineId is null");
            return -1;
        }
        AVMDLLog.d("AVMDLURLFetcherBridge", "----old api fallback retry engine");
        return start(j, str, str2, str3);
    }
}
