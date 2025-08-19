package com.bytedance.vcloud.cacheModule;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.cj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.CacheFileManager;
import com.bytedance.vcloud.cacheModule.CacheSettings;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderItem;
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
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes49.dex */
public class PlaylistLoader {
    public static final int FILE_ERROR;
    public static final int HTTP_ERROR_HTTP_BAD_REQUEST;
    public static final int HTTP_ERROR_HTTP_FORBIDDEN;
    public static final int HTTP_ERROR_HTTP_NOT_FOUND;
    public static final int HTTP_ERROR_HTTP_OTHER_4XX;
    public static final int HTTP_ERROR_HTTP_SERVER_ERROR;
    public static final int HTTP_ERROR_HTTP_TIMEOUT;
    public static final int HTTP_ERROR_HTTP_UNAUTHORIZED;
    public static final String TAG;
    public String mCacheDir;
    public volatile boolean mCanceled;
    public String mCurrentFileKey;
    public String mCustomHeaderEncoded;
    public ILoaderListener mListener;
    public LoadStatus mLoadStatus;
    public PlaylistLoaderItem mM3u8FileLoader;
    public PlaylistLoader mMasterUrlLoader;
    public String mMdlProxyUrl;
    public OnMasterPlaylistListener mOnMasterPlaylistListener;
    public PlaylistLoader mParentLoader;
    public String mPlaylistFileKey;
    public String mPlaylistRawKey;
    public PlaylistLoaderItem.PlayListType mPlaylistType;
    public Handler mPreloadHandler;
    public HandlerThread mPreloadThread;
    public long mPreloadedSize;
    public Handler mStatusListenerHandler;
    public List<PreloadUrlInfo> mSubPreloadUrls;
    public long mTargetPreloadSize;

    public interface ILoaderListener {
        void onCancel(String str, String str2);

        void onCompleted(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onError(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);

        void onStart(String str, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);
    }

    public static class OnMasterPlaylistListener {
        public List<PreloadUrlInfo> onSelectPreloadUrls(MasterPlaylist masterPlaylist) {
            return null;
        }
    }

    public static int mkTag(int i, int i2, int i3, int i4) {
        return -(i | (i2 << 8) | (i3 << 16) | (i4 << 24));
    }

    private void changeStatusToCancel() {
        this.mLoadStatus = LoadStatus.Cancel;
        Handler handler = this.mStatusListenerHandler;
        if (handler != null) {
            this.mStatusListenerHandler.sendMessage(handler.obtainMessage(11001));
        }
    }

    private void changeStatusToStart() {
        this.mLoadStatus = LoadStatus.Start;
        Handler handler = this.mStatusListenerHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(11000);
            messageObtainMessage.obj = null;
            this.mStatusListenerHandler.sendMessage(messageObtainMessage);
            return;
        }
        callStartListener(this.mMdlProxyUrl, null);
    }

    private String getCacheDir() {
        if (TextUtils.isEmpty(this.mCacheDir)) {
            this.mCacheDir = CacheSettings.getInstance().getStringOption(CacheSettings.OptionKey.CACHE_DIR);
        }
        return this.mCacheDir;
    }

    private void initPreloadCmdHandler() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("playlistPreloader");
        this.mPreloadThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mPreloadThread.getLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoader.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_vcloud_cacheModule_PlaylistLoader$2_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_vcloud_cacheModule_PlaylistLoader$2_fork_by_async_handleMessage(Message message) {
                int i = message.what;
                if (i == 10000) {
                    PlaylistLoader playlistLoader = PlaylistLoader.this;
                    playlistLoader.preloadM3u8File(playlistLoader.mMdlProxyUrl);
                } else if (i == 10001) {
                    PlaylistLoader.this.preLoadNextUrl();
                } else if (i == 10002) {
                    PlaylistLoader.this.cancelPreload();
                } else if (i == 12000) {
                    Bundle data = message.getData();
                    PlaylistLoader.this.processStatusChangeInner(data.getString("fileKey", null), LoadStatus.covertCode(data.getInt("status", 0)), (AVMDLDataLoaderNotifyInfo) message.obj);
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "PlaylistLoader_initPreloadCmdHandler_mPreloadHandler");
        this.mPreloadHandler = transmitHandler;
    }

    private void initStatusListenerHandler() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoader.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_vcloud_cacheModule_PlaylistLoader$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_vcloud_cacheModule_PlaylistLoader$1_fork_by_async_handleMessage(Message message) {
                String str = PlaylistLoader.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msg.what = ");
                sb.append(message.what);
                CmLog.d(str, StringBuilderCache.release(sb));
                PlaylistLoader playlistLoader = PlaylistLoader.this;
                if (playlistLoader.mListener != null) {
                    switch (message.what) {
                        case 11000:
                            playlistLoader.callStartListener(playlistLoader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11001:
                            playlistLoader.callCancelListener(playlistLoader.mPlaylistFileKey, playlistLoader.mMdlProxyUrl);
                            break;
                        case 11002:
                            playlistLoader.callCompleteListener(playlistLoader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                        case 11003:
                            playlistLoader.callErrorListener(playlistLoader.mMdlProxyUrl, (AVMDLDataLoaderNotifyInfo) message.obj);
                            break;
                    }
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "PlaylistLoader_initStatusListenerHandler_mStatusListenerHandler");
        this.mStatusListenerHandler = transmitHandler;
    }

    public synchronized void release() {
        HandlerThread handlerThread = this.mPreloadThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
        if (playlistLoaderItem != null) {
            playlistLoaderItem.release();
            this.mM3u8FileLoader = null;
        }
    }

    /* loaded from: classes35.dex */
    public static class PreloadUrlInfo {
        public Long mPreloadSize;
        public String mUrl;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreloadUrlInfo{mUrl='");
            sb.append(this.mUrl);
            sb.append('\'');
            sb.append(", mPreloadSize=");
            sb.append(this.mPreloadSize);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public synchronized void cancel() {
        if (this.mCanceled) {
            return;
        }
        this.mCanceled = true;
        PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
        if (playlistLoaderItem != null) {
            playlistLoaderItem.cancel();
        }
        PlaylistLoader playlistLoader = this.mMasterUrlLoader;
        if (playlistLoader != null) {
            playlistLoader.cancel();
        }
        Handler handler = this.mPreloadHandler;
        if (handler != null) {
            this.mPreloadHandler.sendMessage(handler.obtainMessage(com.byted.mgl.merge.local.BuildConfig.VERSION_CODE));
        } else {
            cancelPreload();
        }
    }

    public synchronized void cancelPreload() {
        if (this.mCurrentFileKey != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel ts.. mCurrentFileKey:");
            sb.append(this.mCurrentFileKey);
            CmLog.d(str, StringBuilderCache.release(sb));
            AVMDLDataLoader.getInstance().cancel(this.mCurrentFileKey);
        }
        PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
        if (playlistLoaderItem != null) {
            playlistLoaderItem.release();
            this.mM3u8FileLoader = null;
        }
        PlaylistLoader playlistLoader = this.mMasterUrlLoader;
        if (playlistLoader != null) {
            playlistLoader.release();
            this.mMasterUrlLoader = null;
        }
        changeStatusToCancel();
    }

    public int preload() {
        if (this.mCanceled) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<");
            sb.append(this);
            sb.append(">preload has been canceled");
            CmLog.w(str, StringBuilderCache.release(sb));
            return 0;
        }
        Handler handler = this.mPreloadHandler;
        if (handler != null) {
            this.mPreloadHandler.sendMessage(handler.obtainMessage(10000));
            return 0;
        }
        preloadM3u8File(this.mMdlProxyUrl);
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
        TAG = "PlaylistLoader";
        HTTP_ERROR_HTTP_BAD_REQUEST = mkTag(248, 52, 48, 48);
        HTTP_ERROR_HTTP_UNAUTHORIZED = mkTag(248, 52, 48, 49);
        HTTP_ERROR_HTTP_FORBIDDEN = mkTag(248, 52, 48, 51);
        HTTP_ERROR_HTTP_NOT_FOUND = mkTag(248, 52, 48, 52);
        HTTP_ERROR_HTTP_TIMEOUT = mkTag(248, 52, 48, 56);
        HTTP_ERROR_HTTP_OTHER_4XX = mkTag(248, 52, 88, 88);
        HTTP_ERROR_HTTP_SERVER_ERROR = mkTag(248, 53, 88, 88);
        FILE_ERROR = mkTag(73, 78, 70, 87);
    }

    private synchronized void changeStatusToCompleted() {
        this.mLoadStatus = LoadStatus.Completed;
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo.what = 4;
        aVMDLDataLoaderNotifyInfo.parameter = 2L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getCacheDir());
        sb.append("/");
        sb.append(this.mPlaylistFileKey);
        sb.append(".plc");
        aVMDLDataLoaderNotifyInfo.logInfo = String.format("%d,%d,%s,%s", Long.valueOf(CacheFileManager.getCacheSize(this.mPlaylistFileKey, CacheFileManager.CacheFileType.Preload)), -1, this.mPlaylistFileKey, StringBuilderCache.release(sb));
        PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
        if (playlistLoaderItem != null) {
            playlistLoaderItem.release();
            this.mM3u8FileLoader = null;
        }
        PlaylistLoader playlistLoader = this.mMasterUrlLoader;
        if (playlistLoader != null) {
            playlistLoader.release();
            this.mMasterUrlLoader = null;
        }
        Handler handler = this.mStatusListenerHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(11002);
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            this.mStatusListenerHandler.sendMessage(messageObtainMessage);
        } else {
            callCompleteListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
        }
    }

    public synchronized void preLoadNextUrl() {
        boolean z;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<");
        sb.append(this);
        sb.append(">preLoadNextUrl...");
        CmLog.d(str, StringBuilderCache.release(sb));
        if (this.mCanceled) {
            return;
        }
        boolean zIsEmpty = this.mSubPreloadUrls.isEmpty();
        if (this.mPreloadedSize < this.mTargetPreloadSize) {
            z = false;
        } else {
            z = true;
        }
        if (!zIsEmpty && !z) {
            PreloadUrlInfo preloadUrlInfoRemove = this.mSubPreloadUrls.remove(0);
            String str2 = preloadUrlInfoRemove.mUrl;
            if (TextUtils.isEmpty(str2)) {
                AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
                aVMDLDataLoaderNotifyInfo.what = 8;
                aVMDLDataLoaderNotifyInfo.code = -4000L;
                changeStatusToError(aVMDLDataLoaderNotifyInfo);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<");
            sb2.append(this);
            sb2.append("> preLoadNextUrl = ");
            sb2.append(str2);
            sb2.append(" , size = ");
            sb2.append(preloadUrlInfoRemove.mPreloadSize);
            CmLog.d(str, StringBuilderCache.release(sb2));
            Map<String, String> uRLParam = UriUtils.parseURLParam(str2);
            if (uRLParam.containsKey(cj.k)) {
                this.mCurrentFileKey = uRLParam.get(cj.k);
            }
            if (this.mM3u8FileLoader != null) {
                CacheFileManager.TsCacheNodeInfo tsCacheNodeInfo = new CacheFileManager.TsCacheNodeInfo();
                tsCacheNodeInfo.version = 2;
                tsCacheNodeInfo.fileKey = this.mCurrentFileKey;
                if (this.mPlaylistType == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
                    tsCacheNodeInfo.keyType = 1;
                } else {
                    tsCacheNodeInfo.keyType = 2;
                }
                this.mM3u8FileLoader.writeTsNodeInfo(tsCacheNodeInfo);
            }
            long jLongValue = this.mTargetPreloadSize - this.mPreloadedSize;
            Long l = preloadUrlInfoRemove.mPreloadSize;
            if (l != null && l.longValue() > 0) {
                jLongValue = preloadUrlInfoRemove.mPreloadSize.longValue();
            }
            if (this.mPlaylistType == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
                PlaylistLoader playlistLoader = this.mMasterUrlLoader;
                if (playlistLoader != null) {
                    playlistLoader.release();
                }
                PlaylistLoader playlistLoader2 = new PlaylistLoader(str2, jLongValue, this);
                this.mMasterUrlLoader = playlistLoader2;
                playlistLoader2.setLoaderListener(new ILoaderListener() { // from class: com.bytedance.vcloud.cacheModule.PlaylistLoader.3
                    @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                    public void onStart(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) {
                    }

                    private long getPreloadedSizeFromInfo(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) throws NumberFormatException {
                        long j = 0;
                        try {
                            String[] strArrSplit = aVMDLDataLoaderNotifyInfo2.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit == null || strArrSplit.length <= 1) {
                                return 0L;
                            }
                            j = Long.parseLong(strArrSplit[0]);
                            return j;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.PlaylistLoader$3", "getPreloadedSizeFromInfo", "java/lang/Exception", ProfileManager.VERSION);
                            return j;
                        }
                    }

                    @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                    public void onCancel(String str3, String str4) {
                        String str5 = PlaylistLoader.TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("<");
                        sb3.append(this);
                        sb3.append(">sub m3u8 canceled fileKey:");
                        sb3.append(str3);
                        CmLog.d(str5, StringBuilderCache.release(sb3));
                    }

                    @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                    public void onCompleted(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) throws NumberFormatException {
                        String str4 = PlaylistLoader.TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("<");
                        sb3.append(this);
                        sb3.append(">sub m3u8 completed info.logInfo:");
                        sb3.append(aVMDLDataLoaderNotifyInfo2.logInfo);
                        CmLog.d(str4, StringBuilderCache.release(sb3));
                        long preloadedSizeFromInfo = getPreloadedSizeFromInfo(aVMDLDataLoaderNotifyInfo2);
                        PlaylistLoader playlistLoader3 = PlaylistLoader.this;
                        playlistLoader3.mPreloadedSize += preloadedSizeFromInfo;
                        playlistLoader3.preLoadNextUrl();
                    }

                    @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.ILoaderListener
                    public void onError(String str3, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2) {
                        String str4 = PlaylistLoader.TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("<");
                        sb3.append(this);
                        sb3.append(">sub m3u8 error code : ");
                        sb3.append(aVMDLDataLoaderNotifyInfo2.code);
                        sb3.append(" info.loginfo :");
                        sb3.append(aVMDLDataLoaderNotifyInfo2.logInfo);
                        CmLog.d(str4, StringBuilderCache.release(sb3));
                        PlaylistLoader.this.changeStatusToError(aVMDLDataLoaderNotifyInfo2);
                    }
                });
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("<");
                sb3.append(this);
                sb3.append(">sub m3u8 preloadSource filekey = ");
                sb3.append(this.mCurrentFileKey);
                sb3.append(" , preloadSize = ");
                sb3.append(jLongValue);
                sb3.append(" proxyUrl = ");
                sb3.append(str2);
                CmLog.i(str, StringBuilderCache.release(sb3));
                this.mMasterUrlLoader.preload();
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("<");
                sb4.append(this);
                sb4.append(">MDL preloadSource filekey = ");
                sb4.append(this.mCurrentFileKey);
                sb4.append(" , preloadSize = ");
                sb4.append(jLongValue);
                sb4.append(" proxyUrl = ");
                sb4.append(str2);
                CmLog.i(str, StringBuilderCache.release(sb4));
                AVMDLDataLoader.getInstance().preloadResource(str2, jLongValue);
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("<");
        sb5.append(this);
        sb5.append(">preLoadNextUrl() completed. proxyUrlsEmpty:");
        sb5.append(zIsEmpty);
        sb5.append(", hasReachPreloadSize :");
        sb5.append(z);
        CmLog.i(str, StringBuilderCache.release(sb5));
        this.mCurrentFileKey = null;
        changeStatusToCompleted();
    }

    public void setLoaderListener(ILoaderListener iLoaderListener) {
        this.mListener = iLoaderListener;
    }

    public void setOnMasterPlaylistListener(OnMasterPlaylistListener onMasterPlaylistListener) {
        this.mOnMasterPlaylistListener = onMasterPlaylistListener;
    }

    private boolean isPlaylistFileKey(String str) {
        String str2 = this.mPlaylistFileKey;
        if (str2 != null && str2.equals(str)) {
            return true;
        }
        return false;
    }

    private boolean isTsFileKey(String str) {
        String str2 = this.mCurrentFileKey;
        if (str2 != null && str2.equals(str)) {
            return true;
        }
        return false;
    }

    public synchronized boolean isMyKey(String str) {
        if (!isPlaylistFileKey(str) && !isTsFileKey(str)) {
            PlaylistLoader playlistLoader = this.mMasterUrlLoader;
            if (playlistLoader != null) {
                return playlistLoader.isMyKey(str);
            }
            return false;
        }
        return true;
    }

    public enum LoadStatus {
        Unknown,
        Start,
        Cancel,
        Completed,
        Error;

        public static LoadStatus covertCode(int i) {
            LoadStatus loadStatus = Start;
            if (i == loadStatus.ordinal()) {
                return loadStatus;
            }
            LoadStatus loadStatus2 = Cancel;
            if (i == loadStatus2.ordinal()) {
                return loadStatus2;
            }
            LoadStatus loadStatus3 = Completed;
            if (i == loadStatus3.ordinal()) {
                return loadStatus3;
            }
            LoadStatus loadStatus4 = Error;
            if (i == loadStatus4.ordinal()) {
                return loadStatus4;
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

    public synchronized void changeStatusToError(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str;
        this.mLoadStatus = LoadStatus.Error;
        aVMDLDataLoaderNotifyInfo.parameter = 2L;
        if (TextUtils.isEmpty(this.mPlaylistFileKey)) {
            str = this.mMdlProxyUrl;
        } else {
            str = this.mPlaylistFileKey;
        }
        aVMDLDataLoaderNotifyInfo.logInfo = str;
        PlaylistLoaderItem playlistLoaderItem = this.mM3u8FileLoader;
        if (playlistLoaderItem != null) {
            playlistLoaderItem.release();
            this.mM3u8FileLoader = null;
        }
        PlaylistLoader playlistLoader = this.mMasterUrlLoader;
        if (playlistLoader != null) {
            playlistLoader.release();
            this.mMasterUrlLoader = null;
        }
        Handler handler = this.mStatusListenerHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(11003);
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            this.mStatusListenerHandler.sendMessage(messageObtainMessage);
        } else {
            callErrorListener(this.mMdlProxyUrl, aVMDLDataLoaderNotifyInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.util.List, java.util.List<com.bytedance.vcloud.cacheModule.PlaylistLoader$PreloadUrlInfo>] */
    /* JADX WARN: Type inference failed for: r6v5 */
    private List<PreloadUrlInfo> selectMasterPreloadUrls(MasterPlaylist masterPlaylist) {
        ?? linkedList;
        boolean z;
        float f;
        int i;
        int i2;
        if (masterPlaylist == null) {
            return new LinkedList();
        }
        OnMasterPlaylistListener onMasterPlaylistListener = this.mOnMasterPlaylistListener;
        if (onMasterPlaylistListener != null) {
            linkedList = onMasterPlaylistListener.onSelectPreloadUrls(masterPlaylist);
        } else {
            linkedList = 0;
        }
        if (linkedList == 0 || linkedList.size() == 0) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<");
            sb.append(this);
            sb.append("> select url is empty. try preload first VariantStream");
            CmLog.w(str, StringBuilderCache.release(sb));
            linkedList = new LinkedList();
            MasterPlaylist.BestStream bestStreamIndex = this.mM3u8FileLoader.getBestStreamIndex();
            if (bestStreamIndex != null) {
                MasterPlaylist.VariantStream[] variantStreamArr = masterPlaylist.mVariantStreams;
                boolean z2 = true;
                if (variantStreamArr != null && (i2 = bestStreamIndex.varIndex) >= 0 && i2 < variantStreamArr.length) {
                    z = true;
                } else {
                    z = false;
                }
                MasterPlaylist.Rendition[] renditionArr = masterPlaylist.mRenditions;
                if (renditionArr == null || (i = bestStreamIndex.rendIndex) < 0 || i >= renditionArr.length) {
                    z2 = false;
                }
                float f2 = 1.0f;
                if (z) {
                    PreloadUrlInfo preloadUrlInfo = new PreloadUrlInfo();
                    preloadUrlInfo.mUrl = masterPlaylist.mVariantStreams[bestStreamIndex.varIndex].mUri;
                    float f3 = this.mTargetPreloadSize;
                    if (z2) {
                        f = 0.8f;
                    } else {
                        f = 1.0f;
                    }
                    preloadUrlInfo.mPreloadSize = Long.valueOf((long) (f3 * f));
                    linkedList.add(preloadUrlInfo);
                }
                if (z2) {
                    PreloadUrlInfo preloadUrlInfo2 = new PreloadUrlInfo();
                    preloadUrlInfo2.mUrl = masterPlaylist.mRenditions[bestStreamIndex.rendIndex].mUri;
                    float f4 = this.mTargetPreloadSize;
                    if (z) {
                        f2 = 0.2f;
                    }
                    preloadUrlInfo2.mPreloadSize = Long.valueOf((long) (f4 * f2));
                    linkedList.add(preloadUrlInfo2);
                }
            }
        }
        CmLog.d(TAG, "<" + this + "> select urls are :" + linkedList);
        if (linkedList.isEmpty()) {
            return linkedList;
        }
        for (PreloadUrlInfo preloadUrlInfo3 : linkedList) {
            preloadUrlInfo3.mUrl = CacheModule.generateM3u8ProxyUrl(this.mPlaylistRawKey, this.mPlaylistFileKey, preloadUrlInfo3.mUrl, this.mCustomHeaderEncoded);
        }
        return linkedList;
    }

    public synchronized void preloadM3u8File(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<");
        sb.append(this);
        sb.append("> preloadM3u8File : ");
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
        PlaylistLoaderItem playlistLoaderItem = new PlaylistLoaderItem(str);
        this.mM3u8FileLoader = playlistLoaderItem;
        int iPreload = playlistLoaderItem.preload();
        if (iPreload < 0 && !this.mCanceled) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<");
            sb3.append(this);
            sb3.append(">open main m3u8 url fail : ");
            sb3.append(iPreload);
            CmLog.e(str2, StringBuilderCache.release(sb3));
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2 = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo2.what = 8;
            aVMDLDataLoaderNotifyInfo2.code = getErrorCode(iPreload);
            changeStatusToError(aVMDLDataLoaderNotifyInfo2);
            return;
        }
        long hlsCacheSizeWithoutTs = CacheFileManager.getHlsCacheSizeWithoutTs(this.mPlaylistFileKey, CacheFileManager.CacheFileType.Preload);
        this.mPreloadedSize += hlsCacheSizeWithoutTs;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("<");
        sb4.append(this);
        sb4.append(">preload main m3u8 url cost size : ");
        sb4.append(hlsCacheSizeWithoutTs);
        CmLog.v(str2, StringBuilderCache.release(sb4));
        CacheFileManager.HlsCacheNodeInfo hlsCacheNodeInfo = new CacheFileManager.HlsCacheNodeInfo();
        hlsCacheNodeInfo.version = 3;
        hlsCacheNodeInfo.fileKey = this.mPlaylistFileKey;
        hlsCacheNodeInfo.cacheStatus = CacheFileManager.NodeStatus.Cached.ordinal();
        hlsCacheNodeInfo.expireTime = this.mM3u8FileLoader.getExpireTime();
        this.mM3u8FileLoader.writeHlsNodeInfo(hlsCacheNodeInfo);
        PlaylistLoaderItem.PlayListType type = this.mM3u8FileLoader.getType();
        this.mPlaylistType = type;
        if (type == PlaylistLoaderItem.PlayListType.MasterPlaylist) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("<");
            sb5.append(this);
            sb5.append("> main url is Master ");
            CmLog.i(str2, StringBuilderCache.release(sb5));
            this.mSubPreloadUrls = selectMasterPreloadUrls(this.mM3u8FileLoader.getMasterPlaylist());
        } else {
            List<String> subUrls = this.mM3u8FileLoader.getSubUrls(this.mCustomHeaderEncoded);
            this.mSubPreloadUrls = new LinkedList();
            if (subUrls != null) {
                for (String str3 : subUrls) {
                    PreloadUrlInfo preloadUrlInfo = new PreloadUrlInfo();
                    preloadUrlInfo.mUrl = str3;
                    preloadUrlInfo.mPreloadSize = null;
                    this.mSubPreloadUrls.add(preloadUrlInfo);
                    String str4 = TAG;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("target preload url : ");
                    sb6.append(str3);
                    CmLog.d(str4, StringBuilderCache.release(sb6));
                }
            }
        }
        preLoadNextUrl();
    }

    public PlaylistLoader(String str, long j) {
        this(str, j, null);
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

    public synchronized boolean checkIfIntercept(String str, LoadStatus loadStatus) {
        if (isPlaylistFileKey(str)) {
            if (loadStatus == this.mLoadStatus) {
                return true;
            }
            if (loadStatus == LoadStatus.Error) {
                return false;
            }
            return true;
        }
        if (isTsFileKey(str)) {
            return false;
        }
        PlaylistLoader playlistLoader = this.mMasterUrlLoader;
        if (playlistLoader == null) {
            return false;
        }
        return playlistLoader.checkIfIntercept(str, loadStatus);
    }

    private void processM3u8PreloadStatus(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processM3u8PreloadStatus = ");
        sb.append(str);
        sb.append(", mCurrentFileKey = ");
        sb.append(this.mCurrentFileKey);
        sb.append(", mUrlFileKey = ");
        sb.append(this.mPlaylistFileKey);
        sb.append(", status = ");
        sb.append(loadStatus.name());
        CmLog.i(str2, StringBuilderCache.release(sb));
    }

    public boolean processStatusChange(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        boolean zCheckIfIntercept = checkIfIntercept(str, loadStatus);
        Handler handler = this.mPreloadHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(12000);
            Bundle bundle = new Bundle();
            bundle.putInt("status", loadStatus.ordinal());
            bundle.putString("fileKey", str);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            this.mPreloadHandler.sendMessage(messageObtainMessage);
        }
        return zCheckIfIntercept;
    }

    public synchronized void processStatusChangeInner(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (isPlaylistFileKey(str)) {
            processM3u8PreloadStatus(str, loadStatus, aVMDLDataLoaderNotifyInfo);
        } else if (isTsFileKey(str)) {
            processTsPreloadStatus(str, loadStatus, aVMDLDataLoaderNotifyInfo);
        } else {
            PlaylistLoader playlistLoader = this.mMasterUrlLoader;
            if (playlistLoader != null) {
                playlistLoader.processStatusChangeInner(str, loadStatus, aVMDLDataLoaderNotifyInfo);
            }
        }
    }

    public PlaylistLoader(String str, long j, PlaylistLoader playlistLoader) {
        this.mLoadStatus = LoadStatus.Unknown;
        this.mPlaylistType = PlaylistLoaderItem.PlayListType.Unknown;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<");
        sb.append(this);
        sb.append(">PlaylistLoader() parent = ");
        sb.append(playlistLoader);
        sb.append(". size = ");
        sb.append(j);
        sb.append(", mdlproxyurl = ");
        sb.append(str);
        CmLog.d(str2, StringBuilderCache.release(sb));
        getCacheDir();
        this.mParentLoader = playlistLoader;
        this.mMdlProxyUrl = str;
        this.mTargetPreloadSize = j;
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
            initPreloadCmdHandler();
        }
    }

    private void processTsPreloadStatus(String str, LoadStatus loadStatus, AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processSubPreloadStatus = ");
        sb.append(str);
        sb.append(", mCurrentFileKey = ");
        sb.append(this.mCurrentFileKey);
        sb.append(", mUrlFileKey = ");
        sb.append(this.mPlaylistFileKey);
        sb.append(", status = ");
        sb.append(loadStatus.name());
        CmLog.i(str2, StringBuilderCache.release(sb));
        if (loadStatus == LoadStatus.Completed) {
            if (this.mCanceled) {
                return;
            }
            long cacheSize = AVMDLDataLoader.getInstance().getCacheSize(this.mCurrentFileKey);
            this.mPreloadedSize += cacheSize;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<");
            sb2.append(this);
            sb2.append(">sub preload completd size = ");
            sb2.append(cacheSize);
            sb2.append(" , key = ");
            sb2.append(this.mCurrentFileKey);
            sb2.append(", cacheSize = ");
            sb2.append(cacheSize);
            sb2.append(" , mPreloadedSize = ");
            sb2.append(this.mPreloadedSize);
            sb2.append(" , mTargetPreloadSize = ");
            sb2.append(this.mTargetPreloadSize);
            CmLog.d(str2, StringBuilderCache.release(sb2));
            this.mCurrentFileKey = null;
            preLoadNextUrl();
            return;
        }
        if (loadStatus == LoadStatus.Cancel) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<");
            sb3.append(this);
            sb3.append(">mdl canceled... ");
            sb3.append(this.mCurrentFileKey);
            CmLog.d(str2, StringBuilderCache.release(sb3));
            return;
        }
        if (loadStatus != LoadStatus.Error) {
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("<");
        sb4.append(this);
        sb4.append(">mdl Error ... code : ");
        sb4.append(aVMDLDataLoaderNotifyInfo.code);
        CmLog.d(str2, StringBuilderCache.release(sb4));
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo2 = new AVMDLDataLoaderNotifyInfo();
        aVMDLDataLoaderNotifyInfo2.what = 8;
        aVMDLDataLoaderNotifyInfo2.code = aVMDLDataLoaderNotifyInfo.code;
        changeStatusToError(aVMDLDataLoaderNotifyInfo2);
    }
}
