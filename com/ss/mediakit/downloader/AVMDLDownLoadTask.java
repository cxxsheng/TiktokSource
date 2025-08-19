package com.ss.mediakit.downloader;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.downloader.AVMDLDownLoadTask;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLThreadPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes43.dex */
public class AVMDLDownLoadTask {
    public File file;
    public FileOutputStream fos;
    public Future mFuture;
    public long mHandle;
    public boolean mIsRunning;
    public AVMDLRequest mRequest;
    public AVMDLResponse mResponse;
    public int mStep = -1;
    public Lock mHandleLock = new ReentrantLock();
    public Lock mResonseLock = new ReentrantLock();

    public static native void _notifyLoadInfo(long j, int i, long j2, long j3, String str);

    public static native int _onRecvData(long j, byte[] bArr, int i);

    public void close() {
        setHandle(0L);
        this.mIsRunning = false;
        cancelResponse();
    }

    private void cancelResponse() {
        try {
            this.mResonseLock.lock();
            if (this.mResponse != null) {
                AVMDLLog.d("AVMDLDownLoadTask", "start cancel response");
                final long jCurrentTimeMillis = System.currentTimeMillis();
                this.mResponse.cancel();
                AVMDLLog.d("AVMDLDownLoadTask", new AVMDLLog.LogMessageSupplier() { // from class: X.1C75
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDownLoadTask.lambda$cancelResponse$1(jCurrentTimeMillis);
                    }
                });
            }
        } finally {
            this.mResonseLock.unlock();
        }
    }

    private void setResponse(AVMDLResponse aVMDLResponse) {
        this.mResonseLock.lock();
        this.mResponse = aVMDLResponse;
        this.mResonseLock.unlock();
    }

    public static /* synthetic */ String lambda$cancelResponse$1(long j) {
        return String.format(Locale.US, "end cancel cost time:%d", Long.valueOf(System.currentTimeMillis() - j));
    }

    public static /* synthetic */ String lambda$httOpen$3(int i) {
        return String.format(Locale.US, "set url state forbidden index:%d", Integer.valueOf(i));
    }

    public static /* synthetic */ String lambda$setHandle$0(long j) {
        return String.format(Locale.US, "set handle:%d", Long.valueOf(j));
    }

    private void setHandle(final long j) {
        try {
            this.mHandleLock.lock();
            this.mHandle = j;
            AVMDLLog.d("AVMDLDownLoadTask", new AVMDLLog.LogMessageSupplier() { // from class: X.1C76
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDownLoadTask.lambda$setHandle$0(j);
                }
            });
        } finally {
            this.mHandleLock.unlock();
        }
    }

    public AVMDLResponse httOpen(AVMDLRequest aVMDLRequest) throws Exception {
        int i;
        AVMDLResponse aVMDLResponseExcute;
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start http open, url:");
        sb.append(aVMDLRequest.urls[aVMDLRequest.mCurlUrlIndex]);
        sb.append("object:");
        sb.append(this);
        sb.append("handle:");
        sb.append(this.mHandle);
        AVMDLLog.d("AVMDLDownLoadTask", StringBuilderCache.release(sb));
        int i3 = aVMDLRequest.mCurlUrlIndex;
        setResponse(null);
        final int length = i3;
        do {
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i4 = aVMDLRequest.mUrlState[length];
                final int i5 = aVMDLRequest.mUrlErrCount[length];
                final int i6 = aVMDLRequest.mMaxTryCout;
                final String str = aVMDLRequest.urls[length];
                AVMDLLog.d("AVMDLDownLoadTask", new AVMDLLog.LogMessageSupplier() { // from class: X.1C73
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDownLoadTask.lambda$httOpen$2(length, i4, i5, i6, str);
                    }
                });
            }
            if (aVMDLRequest.mUrlState[length] == 0 && ((i = aVMDLRequest.mMaxTryCout) <= 0 || aVMDLRequest.mUrlErrCount[length] < i)) {
                try {
                    aVMDLResponseExcute = AVMDLHttpExcutor.excute(aVMDLRequest, length);
                    if (aVMDLResponseExcute != null && aVMDLResponseExcute.isOpenSuccessful()) {
                        AVMDLLog.d("AVMDLDownLoadTask", "http open suc");
                        setResponse(aVMDLResponseExcute);
                        notifyToNative(0, aVMDLResponseExcute.statusCode, aVMDLResponseExcute.contentlength, null);
                        AVMDLLog.d("AVMDLDownLoadTask", "end http open");
                        aVMDLResponseExcute.request = aVMDLRequest;
                        return aVMDLResponseExcute;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.dow.AVMDLDownLoadTask", "httOpen", "java/io/IOException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("io exception:");
                    sb2.append(e.getLocalizedMessage());
                    sb2.append("for url:");
                    sb2.append(aVMDLRequest.urls[length]);
                    AVMDLLog.d("AVMDLDownLoadTask", StringBuilderCache.release(sb2));
                    aVMDLResponseExcute = null;
                }
                int[] iArr = aVMDLRequest.mUrlErrCount;
                iArr[length] = iArr[length] + 1;
                if (aVMDLResponseExcute != null && (i2 = aVMDLResponseExcute.statusCode) >= 400 && i2 < 600) {
                    aVMDLRequest.mUrlState[length] = 1;
                    AVMDLLog.d("AVMDLDownLoadTask", new AVMDLLog.LogMessageSupplier() { // from class: X.1C74
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLDownLoadTask.lambda$httOpen$3(length);
                        }
                    });
                }
            }
            length = (length + 1) % aVMDLRequest.urls.length;
        } while (length != i3);
        AVMDLLog.d("AVMDLDownLoadTask", "end http open");
        return null;
    }

    public AVMDLResponse httpRead(AVMDLResponse aVMDLResponse, byte[] bArr) throws IOException {
        int data = aVMDLResponse.readData(bArr);
        if (data > 0) {
            try {
                this.mHandleLock.lock();
                long j = this.mHandle;
                if (j != 0) {
                    _onRecvData(j, bArr, data);
                }
            } finally {
                this.mHandleLock.unlock();
            }
        }
        return aVMDLResponse;
    }

    public static /* synthetic */ String lambda$notifyToNative$4(int i, long j, long j2) {
        return String.format(Locale.US, "notify type:%d code:%d param:%d ", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2));
    }

    public void notifyToNative(final int i, final long j, final long j2, String str) {
        AVMDLLog.d("AVMDLDownLoadTask", new AVMDLLog.LogMessageSupplier() { // from class: X.1C77
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDownLoadTask.lambda$notifyToNative$4(i, j, j2);
            }
        });
        try {
            this.mHandleLock.lock();
            long j3 = this.mHandle;
            if (j3 != 0) {
                _notifyLoadInfo(j3, i, j, j2, str);
            }
        } finally {
            this.mHandleLock.unlock();
        }
    }

    public static /* synthetic */ String lambda$httOpen$2(int i, int i2, int i3, int i4, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.format(Locale.US, "http open index:%d state:%d trycount:%d maxTry:%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
        sb.append(" url:");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public int open(long j, Object obj, Object obj2, int i, int i2, int i3) {
        if (j != 0 && obj != null) {
            AVMDLRequest aVMDLRequest = (AVMDLRequest) obj;
            String[] strArr = aVMDLRequest.urls;
            if (strArr != null && strArr.length != 0) {
                this.mRequest = aVMDLRequest;
                setHandle(j);
                this.mStep = 0;
                this.mIsRunning = true;
                this.mFuture = AVMDLThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.mediakit.downloader.AVMDLDownLoadTask.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws Exception {
                        String str;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request start:");
                        sb.append(AVMDLDownLoadTask.this.mRequest.urls[0]);
                        if (StringBuilderCache.release(sb) != null) {
                            str = AVMDLDownLoadTask.this.mRequest.urls[0];
                        } else {
                            str = "url is null";
                        }
                        AVMDLLog.d("AVMDLDownLoadTask", str);
                        AVMDLResponse aVMDLResponse = new AVMDLResponse(AVMDLDownLoadTask.this.mRequest, null, null);
                        byte[] bArr = new byte[32768];
                        while (true) {
                            AVMDLDownLoadTask aVMDLDownLoadTask = AVMDLDownLoadTask.this;
                            if (aVMDLDownLoadTask.mIsRunning) {
                                int i4 = aVMDLDownLoadTask.mStep;
                                if (i4 != 0) {
                                    if (i4 == 1) {
                                        aVMDLDownLoadTask.httpRead(aVMDLResponse, bArr);
                                        if (!aVMDLResponse.isReadSuccessful()) {
                                            AVMDLLog.d("AVMDLDownLoadTask", "read fail try http open");
                                            AVMDLDownLoadTask.this.mStep = 0;
                                        } else if (aVMDLResponse.isFinish()) {
                                            AVMDLDownLoadTask.this.notifyToNative(3, 0L, aVMDLResponse.contentlength, null);
                                            AVMDLLog.d("AVMDLDownLoadTask", "request is finish");
                                            return;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    aVMDLResponse = aVMDLDownLoadTask.httOpen(aVMDLResponse.request);
                                    if (aVMDLResponse == null || !aVMDLResponse.isOpenSuccessful()) {
                                        break;
                                    } else {
                                        AVMDLDownLoadTask.this.mStep = 1;
                                    }
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("request is interrupt end url:");
                                sb2.append(AVMDLDownLoadTask.this.mRequest.urls[0]);
                                AVMDLLog.d("AVMDLDownLoadTask", StringBuilderCache.release(sb2));
                                AVMDLDownLoadTask.this.notifyToNative(5, 0L, 0L, null);
                                return;
                            }
                        }
                        AVMDLDownLoadTask.this.notifyToNative(2, -777L, 0L, null);
                        AVMDLLog.d("AVMDLDownLoadTask", "request is error http open fail");
                    }
                });
                return 0;
            }
            AVMDLLog.e("AVMDLDownLoadTask", "no url err");
            return -2;
        }
        AVMDLLog.e("AVMDLDownLoadTask", "handle zero err");
        return -1;
    }
}
