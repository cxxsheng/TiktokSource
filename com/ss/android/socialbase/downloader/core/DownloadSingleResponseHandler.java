package com.ss.android.socialbase.downloader.core;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.module.DownloadCommonParams;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.downloader.NetworkRetryStrategy;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.throttle.SmartThrottleInputStream;
import com.ss.android.socialbase.downloader.network.throttle.ThrottleInputStream;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import com.ss.android.socialbase.downloader.utils.DownloadFileRandomAccess;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* loaded from: classes35.dex */
public class DownloadSingleResponseHandler {
    public static String TAG = "DownloadSingleResponseHandler";
    public IDownloadRunnableCallback mCallback;
    public volatile boolean mCanceled;
    public long mCurOffset;
    public IDownloadCache mDownloadCache;
    public long mDownloadChunkContentLen;
    public DownloadInfo mDownloadInfo;
    public IDownloadHttpConnection mHttpConnection;
    public boolean mIsFirstRead = true;
    public volatile boolean mNeedUpdateThrottleNetSpeed;
    public NetworkRetryStrategy mNetworkRetryStrategy;
    public volatile boolean mPaused;
    public DownloadSetting mSetting;

    public long getCurOffset() {
        return this.mCurOffset;
    }

    private void cancelConnection() {
        if (this.mHttpConnection == null) {
            return;
        }
        DownloadComponentManager.submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.core.DownloadSingleResponseHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadSingleResponseHandler.this.mHttpConnection.end();
            }
        }, true);
    }

    private boolean isStoppedStatus() {
        if (!this.mPaused && !this.mCanceled) {
            return false;
        }
        return true;
    }

    public void cancel() {
        if (this.mCanceled) {
            return;
        }
        this.mCanceled = true;
        cancelConnection();
    }

    public void pause() {
        if (this.mPaused) {
            return;
        }
        this.mPaused = true;
        cancelConnection();
    }

    private void updateDB() {
        try {
            this.mDownloadInfo.updateRealDownloadTime(true);
            this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.DownloadSingleResponseHandler", "updateDB", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0146, code lost:
    
        throw new com.ss.android.socialbase.downloader.exception.BaseException(1051, "Fail to verify data");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0244 A[Catch: all -> 0x0473, TRY_ENTER, TryCatch #9 {all -> 0x0473, blocks: (B:147:0x0244, B:148:0x0247, B:166:0x02a7, B:209:0x03c5, B:210:0x03d5, B:216:0x03dc, B:234:0x0472), top: B:260:0x004b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x035b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0472 A[Catch: all -> 0x0473, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0473, blocks: (B:147:0x0244, B:148:0x0247, B:166:0x02a7, B:209:0x03c5, B:210:0x03d5, B:216:0x03dc, B:234:0x0472), top: B:260:0x004b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0478 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x01c3 A[EDGE_INSN: B:303:0x01c3->B:112:0x01c3 BREAK  A[LOOP:0: B:277:0x00ee->B:306:0x00ee], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b A[Catch: all -> 0x01b1, BaseException -> 0x01b4, TRY_ENTER, TryCatch #33 {BaseException -> 0x01b4, all -> 0x01b1, blocks: (B:71:0x015a, B:74:0x016b), top: B:284:0x015a }] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v116, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.ss.android.socialbase.downloader.model.RandomAccessOutputStream] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleResponse() {
        /*
            Method dump skipped, instructions count: 1247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.DownloadSingleResponseHandler.handleResponse():void");
    }

    private InputStream updateThrottleForInputStream(InputStream inputStream) {
        ThrottleInputStream smartThrottleInputStream;
        if (inputStream instanceof ThrottleInputStream) {
            smartThrottleInputStream = (ThrottleInputStream) inputStream;
        } else {
            smartThrottleInputStream = new SmartThrottleInputStream(inputStream, (float) this.mSetting.optDouble("throttle_factor_min", 0.10000000149011612d), (float) this.mSetting.optDouble("throttle_factor_max", 0.699999988079071d));
        }
        smartThrottleInputStream.setThrottleNetSpeed(this.mDownloadInfo.getThrottleNetSpeed(), this.mDownloadInfo.getThrottleSmoothness());
        return smartThrottleInputStream;
    }

    private byte[] readVerifyData(int i) {
        DownloadFileRandomAccess downloadFileRandomAccess;
        try {
            try {
                downloadFileRandomAccess = new DownloadFileRandomAccess(new FileInputStream(new File(this.mDownloadInfo.getTempPath(), this.mDownloadInfo.getTempName())));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.DownloadSingleResponseHandler", "readVerifyData", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
            try {
                downloadFileRandomAccess.seek(this.mDownloadInfo.getCurBytes(), 0L);
                byte[] bArr = new byte[i];
                if (downloadFileRandomAccess.read(bArr, 0, i) == i) {
                    try {
                        downloadFileRandomAccess.close();
                        return bArr;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.co.DownloadSingleResponseHandler", "readVerifyData", "java/lang/Throwable", ProfileManager.VERSION);
                        return bArr;
                    }
                }
                downloadFileRandomAccess.close();
                return null;
            } catch (Throwable th3) {
                th = th3;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.DownloadSingleResponseHandler", "readVerifyData", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (downloadFileRandomAccess != null) {
                        downloadFileRandomAccess.close();
                        return null;
                    }
                    return null;
                } catch (Throwable th4) {
                    if (downloadFileRandomAccess != null) {
                        try {
                            downloadFileRandomAccess.close();
                            throw th4;
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.s.a.soc26.dow.co.DownloadSingleResponseHandler", "readVerifyData", "java/lang/Throwable", ProfileManager.VERSION);
                            throw th4;
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            downloadFileRandomAccess = null;
        }
    }

    public void setThrottleNetSpeed(long j, int i) {
        this.mDownloadInfo.setThrottleNetSpeed(j, i);
        this.mNeedUpdateThrottleNetSpeed = true;
    }

    private boolean checkDataEquals(byte[] bArr, byte[] bArr2, int i) {
        if (bArr != null && bArr.length >= i && bArr2 != null && bArr2.length >= i) {
            for (int i2 = 0; i2 < i; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
        }
        return true;
    }

    public DownloadSingleResponseHandler(DownloadCommonParams downloadCommonParams, IDownloadHttpConnection iDownloadHttpConnection, long j, long j2, IDownloadRunnableCallback iDownloadRunnableCallback) {
        this.mDownloadInfo = downloadCommonParams.mDownloadInfo;
        this.mDownloadCache = downloadCommonParams.mDownloadCache;
        this.mNetworkRetryStrategy = downloadCommonParams.mRetryStrategy;
        this.mSetting = downloadCommonParams.mSetting;
        this.mHttpConnection = iDownloadHttpConnection;
        this.mCurOffset = j;
        this.mDownloadChunkContentLen = j2;
        this.mCallback = iDownloadRunnableCallback;
    }
}
