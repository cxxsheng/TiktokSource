package com.bytedance.vcloud.cacheModule;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.cj;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.PlaylistDownloaderItem;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.bytedance.vcloud.cacheModule.utils.UriUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes49.dex */
public class PlaylistDownloader {
    public static final int FILE_ERROR;
    public static final int HTTP_ERROR_HTTP_BAD_REQUEST;
    public static final int HTTP_ERROR_HTTP_FORBIDDEN;
    public static final int HTTP_ERROR_HTTP_NOT_FOUND;
    public static final int HTTP_ERROR_HTTP_OTHER_4XX;
    public static final int HTTP_ERROR_HTTP_SERVER_ERROR;
    public static final int HTTP_ERROR_HTTP_TIMEOUT;
    public static final int HTTP_ERROR_HTTP_UNAUTHORIZED;
    public static final String TAG;
    public float baseDownloadPercent;
    public volatile boolean mCanceled;
    public String mCurrentFileKey;
    public String mCustomHeaderEncoded;
    public Handler mDownloadCmdHandler;
    public String mDownloadM3u8FilePath;
    public DownloadStatus mDownloadStatus;
    public HandlerThread mDownloadThread;
    public IDownloadListener mListener;
    public PlaylistDownloaderItem mM3u8FileDownloader;
    public String mMdlProxyUrl;
    public PlaylistDownloader mMediaListDownloader;
    public PlaylistDownloader mParentLoader;
    public String mPlaylistFileKey;
    public String mPlaylistRawKey;
    public PlaylistDownloaderItem.PlayListType mPlaylistType;
    public Handler mStatusListenerHandler;
    public List<DownloadUrlInfo> mSubMdlProxyUrls;
    public float mSubUrlStepPercent;
    public float mTotalPercent;

    public static class DownloadLogInfo {
        public long downloadedSize;
        public String key;
        public String localFilePath;
        public long mediaSize;
    }

    public static class DownloadUrlInfo {
        public String mUrl;
    }

    public interface IDownloadListener {
        void onCancel(String str, String str2);

        void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onProgress(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);
    }

    public static int mkTag(int i, int i2, int i3, int i4) {
        return -(i | (i2 << 8) | (i3 << 16) | (i4 << 24));
    }

    private void changeStatusToStart() {
        this.mDownloadStatus = DownloadStatus.Start;
        Message messageObtainMessage = this.mStatusListenerHandler.obtainMessage(11000);
        messageObtainMessage.obj = null;
        this.mStatusListenerHandler.sendMessage(messageObtainMessage);
    }

    private void initDownloadCmdHandler() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("playlistDownloader");
        this.mDownloadThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mDownloadThread.getLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistDownloader.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_vcloud_cacheModule_PlaylistDownloader$2_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_vcloud_cacheModule_PlaylistDownloader$2_fork_by_async_handleMessage(Message message) {
                int i = message.what;
                if (i == 10000) {
                    PlaylistDownloader playlistDownloader = PlaylistDownloader.this;
                    playlistDownloader.downloadM3u8File(playlistDownloader.mMdlProxyUrl);
                } else if (i == 12000) {
                    Bundle data = message.getData();
                    PlaylistDownloader.this.processStatusChangeInner(data.getString("fileKey", null), DownloadStatus.covertCode(data.getInt("status", 0)), (AVMDLDataLoaderNotifyInfo) message.obj);
                } else if (i == 10002) {
                    PlaylistDownloader.this.cancelDownload();
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "PlaylistDownloader_initDownloadCmdHandler_mDownloadCmdHandler");
        this.mDownloadCmdHandler = transmitHandler;
    }

    private void initStatusListenerHandler() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistDownloader.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_vcloud_cacheModule_PlaylistDownloader$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_vcloud_cacheModule_PlaylistDownloader$1_fork_by_async_handleMessage(Message message) {
                String str = PlaylistDownloader.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<");
                sb.append(this);
                sb.append(">msg.what = ");
                sb.append(message.what);
                CmLog.d(str, StringBuilderCache.release(sb));
                PlaylistDownloader playlistDownloader = PlaylistDownloader.this;
                if (playlistDownloader.mListener != null) {
                    switch (message.what) {
                        case 11000:
                            playlistDownloader.callStartListener(playlistDownloader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11001:
                            playlistDownloader.callCancelListener(playlistDownloader.mPlaylistFileKey, playlistDownloader.mMdlProxyUrl);
                            break;
                        case 11002:
                            playlistDownloader.callCompleteListener(playlistDownloader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11003:
                            playlistDownloader.callErrorListener(playlistDownloader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11004:
                            playlistDownloader.callProgressListener(playlistDownloader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                    }
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "PlaylistDownloader_initStatusListenerHandler_mStatusListenerHandler");
        this.mStatusListenerHandler = transmitHandler;
    }

    public synchronized void release() {
        HandlerThread handlerThread = this.mDownloadThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
        if (playlistDownloaderItem != null) {
            playlistDownloaderItem.release();
            this.mM3u8FileDownloader = null;
        }
    }

    public synchronized void cancel() {
        if (this.mCanceled) {
            return;
        }
        this.mCanceled = true;
        PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
        if (playlistDownloaderItem != null) {
            playlistDownloaderItem.cancel();
        }
        PlaylistDownloader playlistDownloader = this.mMediaListDownloader;
        if (playlistDownloader != null) {
            playlistDownloader.cancel();
        }
        Handler handler = this.mDownloadCmdHandler;
        if (handler != null) {
            this.mDownloadCmdHandler.sendMessage(handler.obtainMessage(com.byted.mgl.merge.local.BuildConfig.VERSION_CODE));
        }
    }

    public synchronized void cancelDownload() {
        if (this.mCurrentFileKey != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel ts.. mCurrentFileKey:");
            sb.append(this.mCurrentFileKey);
            CmLog.d(str, StringBuilderCache.release(sb));
            AVMDLDataLoader.getInstance().cancel(this.mCurrentFileKey);
        }
        PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
        if (playlistDownloaderItem != null) {
            playlistDownloaderItem.release();
            this.mM3u8FileDownloader = null;
        }
        PlaylistDownloader playlistDownloader = this.mMediaListDownloader;
        if (playlistDownloader != null) {
            playlistDownloader.release();
            this.mMediaListDownloader = null;
        }
        changeStatusToCancel();
    }

    public int download() {
        if (this.mCanceled) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<");
            sb.append(this);
            sb.append(">download has been cancled");
            CmLog.w(str, StringBuilderCache.release(sb));
            return 0;
        }
        Handler handler = this.mDownloadCmdHandler;
        if (handler != null) {
            this.mDownloadCmdHandler.sendMessage(handler.obtainMessage(10000));
            return 0;
        }
        downloadM3u8File(this.mMdlProxyUrl);
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        return StringBuilderCache.release(sb);
    }

    static {
        CacheModuleLoader.loadLibrary();
        TAG = "PlaylistDownloader";
        HTTP_ERROR_HTTP_BAD_REQUEST = mkTag(248, 52, 48, 48);
        HTTP_ERROR_HTTP_UNAUTHORIZED = mkTag(248, 52, 48, 49);
        HTTP_ERROR_HTTP_FORBIDDEN = mkTag(248, 52, 48, 51);
        HTTP_ERROR_HTTP_NOT_FOUND = mkTag(248, 52, 48, 52);
        HTTP_ERROR_HTTP_TIMEOUT = mkTag(248, 52, 48, 56);
        HTTP_ERROR_HTTP_OTHER_4XX = mkTag(248, 52, 88, 88);
        HTTP_ERROR_HTTP_SERVER_ERROR = mkTag(248, 53, 88, 88);
        FILE_ERROR = mkTag(73, 78, 70, 87);
    }

    private synchronized void changeStatusToCancel() {
        this.mDownloadStatus = DownloadStatus.Cancel;
        if (this.mCurrentFileKey != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<");
            sb.append(this);
            sb.append(">cancel ts.. mCurrentFileKey:");
            sb.append(this.mCurrentFileKey);
            CmLog.d(str, StringBuilderCache.release(sb));
            AVMDLDataLoader.getInstance().suspendDownload(this.mCurrentFileKey);
        }
        PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
        if (playlistDownloaderItem != null) {
            playlistDownloaderItem.release();
            this.mM3u8FileDownloader = null;
        }
        this.mStatusListenerHandler.sendMessage(this.mStatusListenerHandler.obtainMessage(11001));
    }

    private synchronized void changeStatusToCompleted() {
        this.mDownloadStatus = DownloadStatus.Completed;
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo.what = 21;
        aVMDLDataLoaderNotifyInfo.parameter = 3L;
        aVMDLDataLoaderNotifyInfo.logInfo = String.format("%d,%d,%s,%s", Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT), Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT), this.mPlaylistFileKey, this.mDownloadM3u8FilePath);
        if (this.mStatusListenerHandler == null) {
            callCompleteListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
        } else {
            PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
            if (playlistDownloaderItem != null) {
                playlistDownloaderItem.release();
                this.mM3u8FileDownloader = null;
            }
            Message messageObtainMessage = this.mStatusListenerHandler.obtainMessage(11002);
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            this.mStatusListenerHandler.sendMessage(messageObtainMessage);
        }
    }

    private int removeDownloadedSubUrls() {
        CacheFileManager.TsCacheNodeInfo[] tsCacheInfos;
        if (this.mSubMdlProxyUrls.isEmpty() || (tsCacheInfos = CacheFileManager.getTsCacheInfos(this.mPlaylistFileKey, CacheFileManager.CacheFileType.Download)) == null || tsCacheInfos.length == 0) {
            return -1;
        }
        int i = 0;
        for (CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo : tsCacheInfos) {
            String str = tsCacheNodeInfo.fileKey;
            if (!TextUtils.isEmpty(str) && tsCacheNodeInfo.cacheStatus != CacheFileManager.NodeStatus.Caching.ordinal()) {
                Iterator<DownloadUrlInfo> it = this.mSubMdlProxyUrls.iterator();
                while (true) {
                    if (it.hasNext()) {
                        DownloadUrlInfo next = it.next();
                        if (!TextUtils.isEmpty(next.mUrl)) {
                            Map<String, String> uRLParam = UriUtils.parseURLParam(next.mUrl);
                            if (uRLParam.containsKey(cj.k) && str.equals(uRLParam.get(cj.k))) {
                                i++;
                                this.mSubMdlProxyUrls.remove(next);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    private synchronized void downloadNextUrl() {
        if (this.mCanceled) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<");
            sb.append(this);
            sb.append(">downloadNextUrl...but canceled");
            CmLog.w(str, StringBuilderCache.release(sb));
            return;
        }
        if (this.mDownloadStatus == DownloadStatus.Error) {
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<");
            sb2.append(this);
            sb2.append(">downloadNextUrl...but error before");
            CmLog.w(str2, StringBuilderCache.release(sb2));
            return;
        }
        this.mCurrentFileKey = null;
        if (this.mSubMdlProxyUrls.isEmpty()) {
            String str3 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<");
            sb3.append(this);
            sb3.append(">downloadNextUrl() completed. proxyUrlsEmpty");
            CmLog.i(str3, StringBuilderCache.release(sb3));
            PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
            if (playlistDownloaderItem != null) {
                playlistDownloaderItem.allDownloadCompleted();
            }
            updateDownloadProgress(this.mTotalPercent);
            this.mCurrentFileKey = null;
            changeStatusToCompleted();
            return;
        }
        String str4 = this.mSubMdlProxyUrls.remove(0).mUrl;
        String str5 = TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("<");
        sb4.append(this);
        sb4.append("> downloadNextUrl = ");
        sb4.append(str4);
        CmLog.d(str5, StringBuilderCache.release(sb4));
        if (TextUtils.isEmpty(str4)) {
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo.what = 8;
            aVMDLDataLoaderNotifyInfo.code = -4000L;
            changeStatusToError(aVMDLDataLoaderNotifyInfo);
            return;
        }
        Map<String, String> uRLParam = UriUtils.parseURLParam(str4);
        if (uRLParam.containsKey(cj.k)) {
            this.mCurrentFileKey = uRLParam.get(cj.k);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("<");
        sb5.append(this);
        sb5.append(">MDL downloadResource filekey = ");
        sb5.append(this.mCurrentFileKey);
        sb5.append(" proxyUrl = ");
        sb5.append(str4);
        CmLog.i(str5, StringBuilderCache.release(sb5));
        if (this.mM3u8FileDownloader != null) {
            CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo = new CacheFileManager.TsCacheNodeInfo();
            tsCacheNodeInfo.version = 3;
            tsCacheNodeInfo.fileKey = this.mCurrentFileKey;
            tsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Caching.ordinal();
            if (this.mPlaylistType == PlaylistDownloaderItem.PlayListType.MasterPlaylist) {
                tsCacheNodeInfo.keyType = 1;
            } else {
                tsCacheNodeInfo.keyType = 2;
            }
            this.mM3u8FileDownloader.writeTsNodeInfo(tsCacheNodeInfo);
        }
        if (this.mPlaylistType == PlaylistDownloaderItem.PlayListType.MasterPlaylist) {
            PlaylistDownloader playlistDownloader = this.mMediaListDownloader;
            if (playlistDownloader != null) {
                playlistDownloader.release();
            }
            PlaylistDownloader playlistDownloader2 = new PlaylistDownloader(str4, this);
            this.mMediaListDownloader = playlistDownloader2;
            playlistDownloader2.setLoaderListener(new IDownloadListener() { // from class: com.bytedance.vcloud.cacheModule.PlaylistDownloader.3
                @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
                public void onStart(String str6, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) {
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
                public void onCancel(String str6, String str7) {
                    String str8 = PlaylistDownloader.TAG;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("<");
                    sb6.append(this);
                    sb6.append(">sub m3u8 canceled fileKey:");
                    sb6.append(str6);
                    CmLog.d(str8, StringBuilderCache.release(sb6));
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
                public void onProgress(String str6, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) {
                    if (PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo2.logInfo) != null) {
                        PlaylistDownloader playlistDownloader3 = PlaylistDownloader.this;
                        playlistDownloader3.updateDownloadProgress(playlistDownloader3.baseDownloadPercent + ((r2.downloadedSize * playlistDownloader3.mSubUrlStepPercent) / r2.mediaSize));
                    }
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
                public void onCompleted(String str6, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) {
                    String str7 = PlaylistDownloader.TAG;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("<");
                    sb6.append(this);
                    sb6.append(">sub m3u8 completed info.logInfo:");
                    sb6.append(aVMDLDataLoaderNotifyInfo2.logInfo);
                    CmLog.d(str7, StringBuilderCache.release(sb6));
                    DownloadLogInfo downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo2.logInfo);
                    if (downloadLogInfo != null) {
                        PlaylistDownloader.this.processTsPreloadStatus(downloadLogInfo.key, DownloadStatus.Completed, aVMDLDataLoaderNotifyInfo2);
                    }
                }

                @Override // com.bytedance.vcloud.cacheModule.PlaylistDownloader.IDownloadListener
                public void onError(String str6, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) {
                    String str7 = PlaylistDownloader.TAG;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("<");
                    sb6.append(this);
                    sb6.append(">sub m3u8 error code : ");
                    sb6.append(aVMDLDataLoaderNotifyInfo2.code);
                    sb6.append(" info.loginfo :");
                    sb6.append(aVMDLDataLoaderNotifyInfo2.logInfo);
                    CmLog.d(str7, StringBuilderCache.release(sb6));
                    PlaylistDownloader.this.changeStatusToError(aVMDLDataLoaderNotifyInfo2);
                }
            });
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("<");
            sb6.append(this);
            sb6.append(">sub m3u8 downloadSource filekey = ");
            sb6.append(this.mCurrentFileKey);
            sb6.append(" proxyUrl = ");
            sb6.append(str4);
            CmLog.i(str5, StringBuilderCache.release(sb6));
            this.mMediaListDownloader.download();
        } else {
            AVMDLDataLoader.getInstance().downloadResource(str4);
        }
    }

    public void setLoaderListener(IDownloadListener iDownloadListener) {
        this.mListener = iDownloadListener;
    }

    public PlaylistDownloader(String str) {
        this(str, null);
    }

    private boolean isPlaylistFileKey(String str) {
        String str2 = this.mPlaylistFileKey;
        if (str2 != null && str2.equals(str)) {
            return true;
        }
        return false;
    }

    public boolean isTsFileKey(String str) {
        String str2 = this.mCurrentFileKey;
        if (str2 != null && str2.equals(str)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isMediaFileKey(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            com.bytedance.vcloud.cacheModule.PlaylistDownloader r0 = r1.mMediaListDownloader     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            boolean r0 = r0.isMyKey(r2)     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.PlaylistDownloader.isMediaFileKey(java.lang.String):boolean");
    }

    public boolean isMyKey(String str) {
        if (!isPlaylistFileKey(str) && !isTsFileKey(str) && !isMediaFileKey(str)) {
            return false;
        }
        return true;
    }

    public enum DownloadStatus {
        Unknown,
        Start,
        Cancel,
        Completed,
        Error,
        Progress;

        public static DownloadStatus covertCode(int i) {
            DownloadStatus downloadStatus = Start;
            if (i == downloadStatus.ordinal()) {
                return downloadStatus;
            }
            DownloadStatus downloadStatus2 = Cancel;
            if (i == downloadStatus2.ordinal()) {
                return downloadStatus2;
            }
            DownloadStatus downloadStatus3 = Completed;
            if (i == downloadStatus3.ordinal()) {
                return downloadStatus3;
            }
            DownloadStatus downloadStatus4 = Error;
            if (i == downloadStatus4.ordinal()) {
                return downloadStatus4;
            }
            DownloadStatus downloadStatus5 = Progress;
            if (i == downloadStatus5.ordinal()) {
                return downloadStatus5;
            }
            return Unknown;
        }
    }

    public static int getErrorCode(int i) {
        if (i != HTTP_ERROR_HTTP_BAD_REQUEST && i != HTTP_ERROR_HTTP_UNAUTHORIZED && i != HTTP_ERROR_HTTP_FORBIDDEN && i != HTTP_ERROR_HTTP_NOT_FOUND && i != HTTP_ERROR_HTTP_TIMEOUT && i != HTTP_ERROR_HTTP_OTHER_4XX) {
            if (i == HTTP_ERROR_HTTP_SERVER_ERROR) {
                return -3001;
            }
            if (i == FILE_ERROR) {
                return -5000;
            }
            return i;
        }
        return -3000;
    }

    public static DownloadLogInfo parseDownloadLogInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length < 4) {
            return null;
        }
        DownloadLogInfo downloadLogInfo = new DownloadLogInfo();
        downloadLogInfo.downloadedSize = Long.parseLong(strArrSplit[0]);
        downloadLogInfo.mediaSize = Long.parseLong(strArrSplit[1]);
        downloadLogInfo.key = strArrSplit[2];
        downloadLogInfo.localFilePath = strArrSplit[3];
        return downloadLogInfo;
    }

    public synchronized void changeStatusToError(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str;
        this.mDownloadStatus = DownloadStatus.Error;
        aVMDLDataLoaderNotifyInfo.parameter = 3L;
        if (TextUtils.isEmpty(this.mPlaylistFileKey)) {
            str = this.mMdlProxyUrl;
        } else {
            str = this.mPlaylistFileKey;
        }
        aVMDLDataLoaderNotifyInfo.logInfo = str;
        PlaylistDownloaderItem playlistDownloaderItem = this.mM3u8FileDownloader;
        if (playlistDownloaderItem != null) {
            playlistDownloaderItem.release();
            this.mM3u8FileDownloader = null;
        }
        Handler handler = this.mStatusListenerHandler;
        if (handler == null) {
            callErrorListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
        } else {
            Message messageObtainMessage = handler.obtainMessage(11003);
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            this.mStatusListenerHandler.sendMessage(messageObtainMessage);
        }
    }

    public void updateDownloadProgress(float f) {
        long j = (long) (this.mTotalPercent * 100.0f);
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo.what = 3;
        aVMDLDataLoaderNotifyInfo.parameter = 3L;
        aVMDLDataLoaderNotifyInfo.logInfo = String.format("%d,%d,%s,%s", Long.valueOf((long) (f * 100.0f)), Long.valueOf(j), this.mPlaylistFileKey, this.mDownloadM3u8FilePath);
        Handler handler = this.mStatusListenerHandler;
        if (handler == null) {
            callProgressListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(11004);
        messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
        this.mStatusListenerHandler.sendMessage(messageObtainMessage);
    }

    private List<DownloadUrlInfo> getAllMasterDownloadUrls(MasterPlaylist masterPlaylist) {
        LinkedList linkedList = new LinkedList();
        if (masterPlaylist == null) {
            return linkedList;
        }
        MasterPlaylist.VariantStream[] variantStreamArr = masterPlaylist.mVariantStreams;
        if (variantStreamArr != null) {
            for (MasterPlaylist.VariantStream variantStream : variantStreamArr) {
                DownloadUrlInfo downloadUrlInfo = new DownloadUrlInfo();
                downloadUrlInfo.mUrl = variantStream.mUri;
                linkedList.add(downloadUrlInfo);
            }
        }
        MasterPlaylist.IFrameStream[] iFrameStreamArr = masterPlaylist.mIFrameStreams;
        if (iFrameStreamArr != null) {
            for (MasterPlaylist.IFrameStream iFrameStream : iFrameStreamArr) {
                DownloadUrlInfo downloadUrlInfo2 = new DownloadUrlInfo();
                downloadUrlInfo2.mUrl = iFrameStream.mUri;
                linkedList.add(downloadUrlInfo2);
            }
        }
        MasterPlaylist.Rendition[] renditionArr = masterPlaylist.mRenditions;
        if (renditionArr != null) {
            for (MasterPlaylist.Rendition rendition : renditionArr) {
                DownloadUrlInfo downloadUrlInfo3 = new DownloadUrlInfo();
                downloadUrlInfo3.mUrl = rendition.mUri;
                linkedList.add(downloadUrlInfo3);
            }
        }
        MasterPlaylist.SessionData[] sessionDataArr = masterPlaylist.mSessionDatas;
        if (sessionDataArr != null) {
            for (MasterPlaylist.SessionData sessionData : sessionDataArr) {
                DownloadUrlInfo downloadUrlInfo4 = new DownloadUrlInfo();
                downloadUrlInfo4.mUrl = sessionData.mUri;
                linkedList.add(downloadUrlInfo4);
            }
        }
        MasterPlaylist.SessionKey[] sessionKeyArr = masterPlaylist.mSessionKeys;
        if (sessionKeyArr != null) {
            for (MasterPlaylist.SessionKey sessionKey : sessionKeyArr) {
                DownloadUrlInfo downloadUrlInfo5 = new DownloadUrlInfo();
                downloadUrlInfo5.mUrl = sessionKey.mUri;
                linkedList.add(downloadUrlInfo5);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            DownloadUrlInfo downloadUrlInfo6 = (DownloadUrlInfo) it.next();
            downloadUrlInfo6.mUrl = CacheModule.generateM3u8ProxyUrl(this.mPlaylistRawKey, this.mPlaylistFileKey, downloadUrlInfo6.mUrl, this.mCustomHeaderEncoded);
        }
        return linkedList;
    }

    public synchronized void downloadM3u8File(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<");
        sb.append(this);
        sb.append("> downloadM3u8File : ");
        sb.append(str);
        CmLog.d(str2, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<");
            sb2.append(this);
            sb2.append("> main url is empty. ");
            CmLog.e(str2, StringBuilderCache.release(sb2));
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo.what = 8;
            aVMDLDataLoaderNotifyInfo.code = -4000L;
            changeStatusToError(aVMDLDataLoaderNotifyInfo);
            return;
        }
        this.mM3u8FileDownloader = new PlaylistDownloaderItem(str);
        CacheFileManager.HlsCacheNodeInfo hlsCacheNodeInfo = new CacheFileManager.HlsCacheNodeInfo();
        hlsCacheNodeInfo.version = 2;
        hlsCacheNodeInfo.fileKey = this.mPlaylistFileKey;
        hlsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Caching.ordinal();
        this.mM3u8FileDownloader.writeHlsNodeInfo(hlsCacheNodeInfo);
        this.mDownloadM3u8FilePath = null;
        int iDownload = this.mM3u8FileDownloader.download();
        if (iDownload < 0 && !this.mCanceled) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<");
            sb3.append(this);
            sb3.append(">open main m3u8 url fail : ");
            sb3.append(iDownload);
            CmLog.e(str2, StringBuilderCache.release(sb3));
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2 = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo2.what = 8;
            aVMDLDataLoaderNotifyInfo2.code = getErrorCode(iDownload);
            changeStatusToError(aVMDLDataLoaderNotifyInfo2);
            return;
        }
        hlsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Cached.ordinal();
        this.mM3u8FileDownloader.writeHlsNodeInfo(hlsCacheNodeInfo);
        this.mDownloadM3u8FilePath = this.mM3u8FileDownloader.getDownloadFilePath();
        PlaylistDownloaderItem.PlayListType type = this.mM3u8FileDownloader.getType();
        this.mPlaylistType = type;
        if (type == PlaylistDownloaderItem.PlayListType.MasterPlaylist) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("<");
            sb4.append(this);
            sb4.append("> main url is Master ");
            CmLog.i(str2, StringBuilderCache.release(sb4));
            this.mSubMdlProxyUrls = getAllMasterDownloadUrls(this.mM3u8FileDownloader.getMasterPlaylist());
        } else {
            List<String> subUrls = this.mM3u8FileDownloader.getSubUrls(this.mCustomHeaderEncoded);
            this.mSubMdlProxyUrls = new LinkedList();
            if (subUrls != null && subUrls.size() > 0) {
                for (String str3 : subUrls) {
                    DownloadUrlInfo downloadUrlInfo = new DownloadUrlInfo();
                    downloadUrlInfo.mUrl = str3;
                    this.mSubMdlProxyUrls.add(downloadUrlInfo);
                }
            }
        }
        if (this.mSubMdlProxyUrls.isEmpty()) {
            return;
        }
        this.mSubUrlStepPercent = (this.mTotalPercent - 0.5f) / this.mSubMdlProxyUrls.size();
        this.baseDownloadPercent += 0.5f;
        int iRemoveDownloadedSubUrls = removeDownloadedSubUrls();
        String str4 = TAG;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("<");
        sb5.append(this);
        sb5.append(">removeDownloadedSubUrls : ");
        sb5.append(iRemoveDownloadedSubUrls);
        CmLog.d(str4, StringBuilderCache.release(sb5));
        if (iRemoveDownloadedSubUrls > 0) {
            int i = 0;
            do {
                this.baseDownloadPercent += this.mSubUrlStepPercent;
                i++;
            } while (i < iRemoveDownloadedSubUrls);
        }
        downloadNextUrl();
    }

    public void callCancelListener(String str, String str2) {
        this.mListener.onCancel(str, str2);
    }

    public void callCompleteListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        this.mListener.onCompleted(str, aVMDLDataLoaderNotifyInfo);
    }

    public void callErrorListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        this.mListener.onError(str, aVMDLDataLoaderNotifyInfo);
    }

    public void callStartListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        this.mListener.onStart(str, aVMDLDataLoaderNotifyInfo);
    }

    public void callProgressListener(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callProgressListener out info:");
        sb.append(aVMDLDataLoaderNotifyInfo.logInfo);
        CmLog.d(str2, StringBuilderCache.release(sb));
        this.mListener.onProgress(str, aVMDLDataLoaderNotifyInfo);
    }

    public synchronized boolean checkIfIntercept(String str, DownloadStatus downloadStatus) {
        if (isPlaylistFileKey(str)) {
            if (downloadStatus == DownloadStatus.Progress) {
                return false;
            }
            if (downloadStatus == this.mDownloadStatus) {
                return true;
            }
            if (downloadStatus == DownloadStatus.Error) {
                return false;
            }
            return true;
        }
        if (isTsFileKey(str)) {
            return true;
        }
        if (!isMediaFileKey(str)) {
            return false;
        }
        return this.mMediaListDownloader.checkIfIntercept(str, downloadStatus);
    }

    public PlaylistDownloader(String str, PlaylistDownloader playlistDownloader) {
        this.mDownloadStatus = DownloadStatus.Unknown;
        this.mPlaylistType = PlaylistDownloaderItem.PlayListType.Unknown;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<");
        sb.append(this);
        sb.append(">");
        CmLog.d(str2, StringBuilderCache.release(sb));
        this.mParentLoader = playlistDownloader;
        this.mTotalPercent = 100.0f;
        this.mMdlProxyUrl = str;
        Map<String, String> uRLParam = UriUtils.parseURLParam(str);
        if (uRLParam.containsKey(cj.k)) {
            this.mPlaylistFileKey = uRLParam.get(cj.k);
        }
        if (uRLParam.containsKey("rk")) {
            this.mPlaylistRawKey = uRLParam.get("rk");
        } else {
            this.mPlaylistRawKey = this.mPlaylistFileKey;
        }
        if (uRLParam.containsKey("h")) {
            this.mCustomHeaderEncoded = uRLParam.get("h");
        }
        if (this.mParentLoader == null) {
            initStatusListenerHandler();
            initDownloadCmdHandler();
        }
    }

    private void processM3u8PreloadStatus(String str, DownloadStatus downloadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do nothing ... processM3u8PreloadStatus = ");
        sb.append(str);
        sb.append(", mCurrentFileKey = ");
        sb.append(this.mCurrentFileKey);
        sb.append(", mUrlFileKey = ");
        sb.append(this.mPlaylistFileKey);
        sb.append(", status = ");
        sb.append(downloadStatus.name());
        CmLog.i(str2, StringBuilderCache.release(sb));
    }

    public boolean processStatusChange(String str, DownloadStatus downloadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        boolean zCheckIfIntercept = checkIfIntercept(str, downloadStatus);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processStatusChange checkIfIntercept: ");
        sb.append(zCheckIfIntercept);
        CmLog.e(str2, StringBuilderCache.release(sb));
        Message messageObtainMessage = this.mDownloadCmdHandler.obtainMessage(12000);
        Bundle bundle = new Bundle();
        bundle.putInt("status", downloadStatus.ordinal());
        bundle.putString("fileKey", str);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
        this.mDownloadCmdHandler.sendMessage(messageObtainMessage);
        return zCheckIfIntercept;
    }

    public synchronized void processStatusChangeInner(String str, DownloadStatus downloadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (isPlaylistFileKey(str)) {
            processM3u8PreloadStatus(str, downloadStatus, aVMDLDataLoaderNotifyInfo);
        } else if (isTsFileKey(str)) {
            processTsPreloadStatus(str, downloadStatus, aVMDLDataLoaderNotifyInfo);
        } else if (isMediaFileKey(str)) {
            this.mMediaListDownloader.processStatusChangeInner(str, downloadStatus, aVMDLDataLoaderNotifyInfo);
        }
    }

    public synchronized void processTsPreloadStatus(String str, DownloadStatus downloadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processTsPreloadStatus = ");
        sb.append(str);
        sb.append(", status = ");
        sb.append(downloadStatus.name());
        sb.append(", info.loginfo = ");
        sb.append(aVMDLDataLoaderNotifyInfo.logInfo);
        CmLog.i(str2, StringBuilderCache.release(sb));
        if (downloadStatus == DownloadStatus.Completed) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<");
            sb2.append(this);
            sb2.append(">sub download completed  , key = ");
            sb2.append(this.mCurrentFileKey);
            CmLog.i(str2, StringBuilderCache.release(sb2));
            if (str.equals(this.mCurrentFileKey)) {
                if (this.mM3u8FileDownloader != null) {
                    CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo = new CacheFileManager.TsCacheNodeInfo();
                    tsCacheNodeInfo.version = 3;
                    tsCacheNodeInfo.fileKey = this.mCurrentFileKey;
                    tsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Cached.ordinal();
                    if (this.mPlaylistType == PlaylistDownloaderItem.PlayListType.MasterPlaylist) {
                        tsCacheNodeInfo.keyType = 1;
                    } else {
                        tsCacheNodeInfo.keyType = 2;
                    }
                    this.mM3u8FileDownloader.writeTsNodeInfo(tsCacheNodeInfo);
                }
                float f = this.baseDownloadPercent + this.mSubUrlStepPercent;
                this.baseDownloadPercent = f;
                updateDownloadProgress(f);
                downloadNextUrl();
            }
        } else if (downloadStatus == DownloadStatus.Cancel) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<");
            sb3.append(this);
            sb3.append(">mdl canceled... ");
            sb3.append(this.mCurrentFileKey);
            CmLog.d(str2, StringBuilderCache.release(sb3));
        } else if (downloadStatus == DownloadStatus.Error) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("<");
            sb4.append(this);
            sb4.append(">mdl Error ... ");
            sb4.append(this.mCurrentFileKey);
            sb4.append(" , info :");
            sb4.append(aVMDLDataLoaderNotifyInfo.logInfo);
            CmLog.d(str2, StringBuilderCache.release(sb4));
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2 = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo2.what = 8;
            aVMDLDataLoaderNotifyInfo2.code = aVMDLDataLoaderNotifyInfo.code;
            changeStatusToError(aVMDLDataLoaderNotifyInfo2);
        } else if (downloadStatus == DownloadStatus.Progress) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("<");
            sb5.append(this);
            sb5.append(">mdl progress ... ");
            sb5.append(this.mCurrentFileKey);
            sb5.append(" , info :");
            sb5.append(aVMDLDataLoaderNotifyInfo.logInfo);
            CmLog.d(str2, StringBuilderCache.release(sb5));
            if (parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo) != null) {
                updateDownloadProgress(this.baseDownloadPercent + ((r2.downloadedSize * this.mSubUrlStepPercent) / r2.mediaSize));
            }
        }
    }
}
