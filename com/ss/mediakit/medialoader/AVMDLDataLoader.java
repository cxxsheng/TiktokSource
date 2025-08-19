package com.ss.mediakit.medialoader;

import O.O;
import X.C0HT0;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.mediakit.downloader.AVMDLHttpExcutor;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLDNSInfo;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.mediakit.net.AVMDLMultiNetwork;
import com.ss.mediakit.net.IPCache;
import com.ss.mediakit.utils.AVMDLDeviceUtil;
import com.ss.mediakit.vcnlib.VcnlibloadWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class AVMDLDataLoader implements Handler.Callback {
    public static final int KeyIsLoaderFactoryP2PLevel = 8216;
    public static boolean isSupportQueryEncode = true;
    public static Context mGlobalApplicationContext = null;
    public static volatile AVMDLDataLoader mInstance = null;
    public static Boolean mIsByteMediaNetInit = Boolean.FALSE;
    public static volatile boolean mIsLibraryLoaded = false;
    public static volatile boolean mIsMdlByteMediaNetPluginLoaded = false;
    public static volatile boolean mIsMdlTtnetPluginLoaded = false;
    public static String mLoadFailMsg = "";
    public boolean isSupportGetAuth;
    public AVMDLDataLoaderConfigure mConfigure;
    public MDLDownloaderCallback mDownloaderCallback;
    public long mEndTime;
    public LoaderListener mEventListener;
    public long mHandle;
    public Handler mHandler;
    public AVMDLDataLoaderListener mLiveListener;
    public Handler mLogHandler;
    public Map<Integer, MDLDownloader> mMDLDownloaderMap;
    public Thread mMsgThread;
    public IAVMDLLibraryLoader mPluginLibraryLoader;
    public final ReentrantReadWriteLock.ReadLock mReadLock;
    public final ReentrantReadWriteLock mReadWritedLock;
    public long mSartTime;
    public AVMDLStartCompleteListener mStartCompleteListener;
    public volatile int mState;
    public AVMDLTaskEventListener mTaskListener;
    public AVMDLDataLoaderListener mVodListener;
    public Map<String, AVMDLCopyOperation> mWaitingCopyItem;
    public final ReentrantReadWriteLock.WriteLock mWriteLock;

    public static native void _addDataSource(long j, int i, String str);

    public static native void _cancel(long j, String str);

    public static native void _cancelAll(long j);

    public static native void _cancelAllPreloadWaitReqs(long j);

    public static native void _cleanCacheDir(long j, long j2);

    public static native void _cleanSpecifiedCacheDir(long j, String str, int i);

    public static native void _clearAllCaches(long j);

    public static native long _clearAndGetCachesByUsedTime(long j, long j2, int i);

    public static native void _clearCachesByUsedTime(long j, long j2);

    public static native void _clearNetinfoCache(long j);

    public static native void _close(long j);

    public static native int _copyFile(long j, String str, String str2);

    public static native long _copyFile64(long j, String str, String str2);

    public static native int _copyFileWithCustomDir(long j, String str, String str2, String str3);

    public static native long _copyFileWithCustomDir64(long j, String str, String str2, String str3);

    public static native int _copyFileWithForceFlag(long j, String str, String str2, int i);

    public static native long _copyFileWithForceFlag64(long j, String str, String str2, int i);

    private final native long _create();

    public static native int _dhAsyncStart(long j, long j2, MDLDownloader.MDLTaskCallback mDLTaskCallback);

    public static native String _dhGetValue(long j, long j2, String str);

    public static native int _dhRead(long j, long j2, long j3, int i, byte[] bArr, int i2);

    public static native int _dhSetValue(long j, long j2, String str, String str2);

    public static native int _dhStop(long j, long j2, int i);

    public static native int _dmBussinessInit(long j, int i, String str, MDLDownloaderCallback mDLDownloaderCallback);

    public static native long _dmCreateHandler(long j, int i, String str, Map<String, String> map, Map<String, String> map2, String str2);

    public static native int _dmDeleteHandler(long j, int i, long j2);

    public static native String _dmGetValue(long j, int i, String str);

    public static native int _dmSetValue(long j, int i, String str, String str2);

    public static native void _downloadResource(long j, String str);

    public static native String _encodeUrl(String str, int i);

    public static native void _forceClearAllCaches(long j);

    public static native void _forceRemoveCacheFile(long j, String str);

    public static native String _getAuth(long j, String str);

    public static native String _getCDNLog(long j, String str);

    public static native long _getContinueCacheSize(long j, String str, int i, long j2);

    public static native int _getIsFileCacheComplete(long j, String str);

    public static native long _getLongValue(long j, int i);

    public static native long _getLongValueByStr(long j, String str, int i);

    public static native long _getLongValueByStrStr(long j, String str, String str2, int i);

    public static native String _getStringValue(long j, int i);

    public static native String _getStringValueByStr(long j, String str, int i);

    public static native String _getStringValueByStrStr(long j, String str, String str2, int i);

    public static native int _haveRunningPlayTask(long j, String str);

    public static native void _makeFileAutoDeleteFlag(long j, String str, int i);

    public static native String _makeTsFileKey(String str, String str2);

    public static native int _onCellularAlwaysUp(long j, long j2, int i);

    public static native int _onInitMultiNetworkEnv(long j, int i);

    public static native void _p2pPredown(long j, String str);

    public static native void _preConnectByHost(long j, String str, int i);

    public static native void _preloadGroupResource(long j, String str, String str2, long j2, long j3);

    public static native void _preloadResource(long j, String str, long j2);

    public static native void _preloadResourceWithOffset(long j, String str, long j2, long j3);

    public static native void _removeCacheFile(long j, String str);

    public static native void _resetPreloadTraceId(long j, String str);

    public static native void _resumeFileWriteIO(long j);

    public static native void _setInt64Value(long j, int i, long j2);

    public static native void _setInt64ValueByStrKey(long j, int i, String str, long j2);

    public static native void _setIntValue(long j, int i, int i2);

    public static native void _setStringValue(long j, int i, String str);

    public static native int _start(long j);

    public static native int _startPcdn(long j);

    public static native void _stop(long j);

    public static native void _suspendedDownload(long j, String str);

    public static native int _tryDownloadPlayReqByKey(long j, String str);

    public static native void _updateDNSInfo(long j, String str, String str2, long j2, String str3, int i);

    public static native int _writeDataToFile(long j, String str, long j2, long j3, int i, byte[] bArr);

    private boolean isNotifyInfo(int i) {
        return i == 4 || i == 20 || i == 50 || i == 8 || i == 3 || i == 21 || i == 51 || i == 7 || i == 22 || i == 52 || i == 901 || i == 24 || i == 902;
    }

    public static boolean isVCBasekitStaticLinked() {
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_mediakit_medialoader_AVMDLDataLoader_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    private void setConfigureInternal(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        if (this.mHandle == 0 || aVMDLDataLoaderConfigure == null) {
            return;
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mCacheDir)) {
            String strCreateFilePathBaseDir = createFilePathBaseDir(aVMDLDataLoaderConfigure.mCacheDir, "loaderFactory");
            if (!TextUtils.isEmpty(strCreateFilePathBaseDir)) {
                _setStringValue(this.mHandle, 9, strCreateFilePathBaseDir);
            }
            if (TextUtils.isEmpty(this.mConfigure.mNetCacheDir)) {
                aVMDLDataLoaderConfigure.mNetCacheDir = createFilePathBaseDir(aVMDLDataLoaderConfigure.mCacheDir, "netCache");
            }
            _setStringValue(this.mHandle, 0, aVMDLDataLoaderConfigure.mCacheDir);
        }
        if (!TextUtils.isEmpty(this.mConfigure.mNetCacheDir)) {
            _setStringValue(this.mHandle, 5510, aVMDLDataLoaderConfigure.mNetCacheDir);
            String strCreateFilePathBaseDir2 = createFilePathBaseDir(aVMDLDataLoaderConfigure.mNetCacheDir, "ttquiche");
            aVMDLDataLoaderConfigure.mTTquicheCacheDir = strCreateFilePathBaseDir2;
            _setStringValue(this.mHandle, 6513, strCreateFilePathBaseDir2);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mAppInfo)) {
            _setStringValue(this.mHandle, 10, aVMDLDataLoaderConfigure.mAppInfo);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDownloadDir)) {
            _setStringValue(this.mHandle, 7300, aVMDLDataLoaderConfigure.mDownloadDir);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mMdlExtensionOptsStr)) {
            _setStringValue(this.mHandle, 7500, aVMDLDataLoaderConfigure.mMdlExtensionOptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mMdlTTQuicHeOptsStr)) {
            _setStringValue(this.mHandle, 7504, aVMDLDataLoaderConfigure.mMdlTTQuicHeOptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mTemporaryOptStr)) {
            _setStringValue(this.mHandle, 7502, aVMDLDataLoaderConfigure.mTemporaryOptStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mN80OptsStr)) {
            _setStringValue(this.mHandle, 7503, aVMDLDataLoaderConfigure.mN80OptsStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mSpeedEngineSetting)) {
            _setStringValue(this.mHandle, 8226, aVMDLDataLoaderConfigure.mSpeedEngineSetting);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mPrecisePreloadConfigStr)) {
            _setStringValue(this.mHandle, 7434, aVMDLDataLoaderConfigure.mPrecisePreloadConfigStr);
        }
        _setIntValue(this.mHandle, 8001, aVMDLDataLoaderConfigure.mLiveP2pAllow);
        _setIntValue(this.mHandle, 8000, aVMDLDataLoaderConfigure.mLiveLoaderType);
        _setIntValue(this.mHandle, 8005, aVMDLDataLoaderConfigure.mLiveWatchDurationThreshold);
        _setIntValue(this.mHandle, 8006, aVMDLDataLoaderConfigure.mLiveCacheThresholdHttpToP2p);
        _setIntValue(this.mHandle, 8007, aVMDLDataLoaderConfigure.mLiveCacheThresholdP2pToHttp);
        _setIntValue(this.mHandle, 8008, aVMDLDataLoaderConfigure.mLiveMaxTrySwitchP2pTimes);
        _setIntValue(this.mHandle, 8009, aVMDLDataLoaderConfigure.mLiveWaitP2pReadyThreshold);
        _setIntValue(this.mHandle, 8010, aVMDLDataLoaderConfigure.mLiveMobileUploadAllow);
        _setIntValue(this.mHandle, 8011, aVMDLDataLoaderConfigure.mLiveMobileDownloadAllow);
        _setIntValue(this.mHandle, 8012, aVMDLDataLoaderConfigure.mLiveRecvDataTimeout);
        _setStringValue(this.mHandle, 8021, aVMDLDataLoaderConfigure.mLiveContainerString);
        _setIntValue(this.mHandle, 1, aVMDLDataLoaderConfigure.mMaxCacheSize);
        _setIntValue(this.mHandle, 2, aVMDLDataLoaderConfigure.mRWTimeOut);
        _setIntValue(this.mHandle, 3, aVMDLDataLoaderConfigure.mOpenTimeOut);
        _setIntValue(this.mHandle, 5, aVMDLDataLoaderConfigure.mTryCount);
        _setIntValue(this.mHandle, 7, aVMDLDataLoaderConfigure.mMaxCacheSize);
        _setIntValue(this.mHandle, 8, aVMDLDataLoaderConfigure.mLoaderFactoryMaxMemorySize);
        int i = aVMDLDataLoaderConfigure.mEnablePcdnAuto;
        if (i == 1) {
            _setIntValue(this.mHandle, 12, i);
        } else {
            _setIntValue(this.mHandle, 6, aVMDLDataLoaderConfigure.mLoaderType);
        }
        _setIntValue(this.mHandle, 102, aVMDLDataLoaderConfigure.mPreloadParallelNum);
        _setIntValue(this.mHandle, 800, aVMDLDataLoaderConfigure.mIsCloseFileCache);
        int i2 = aVMDLDataLoaderConfigure.mMaxCacheAge;
        if (i2 > 0) {
            _setIntValue(this.mHandle, 104, i2);
        }
        _setIntValue(this.mHandle, 111, aVMDLDataLoaderConfigure.mEnableMaxCacheAgeForAllDir);
        _setIntValue(this.mHandle, 1030, aVMDLDataLoaderConfigure.mPreloadStrategy);
        _setIntValue(this.mHandle, 1040, aVMDLDataLoaderConfigure.mPreloadWaitListType);
        _setIntValue(this.mHandle, 105, aVMDLDataLoaderConfigure.mEnablePreloadReUse);
        _setIntValue(this.mHandle, 700, aVMDLDataLoaderConfigure.mEnableExternDNS);
        _setIntValue(this.mHandle, 701, aVMDLDataLoaderConfigure.mEnableSocketReuse);
        _setIntValue(this.mHandle, 703, aVMDLDataLoaderConfigure.mControlCDNRangeType);
        _setIntValue(this.mHandle, 702, aVMDLDataLoaderConfigure.mSocketIdleTimeOut);
        _setIntValue(this.mHandle, 800, aVMDLDataLoaderConfigure.mIsCloseFileCache);
        _setIntValue(this.mHandle, 1502, aVMDLDataLoaderConfigure.mTestSpeedTypeVersion);
        _setIntValue(this.mHandle, 1504, aVMDLDataLoaderConfigure.mCheckSumLevel);
        _setIntValue(this.mHandle, 1505, aVMDLDataLoaderConfigure.mEncryptVersion);
        _setIntValue(this.mHandle, 1507, aVMDLDataLoaderConfigure.mSpeedCoefficientValue);
        _setIntValue(this.mHandle, 900, aVMDLDataLoaderConfigure.mMaxIpCountEachDomain);
        _setIntValue(this.mHandle, 901, aVMDLDataLoaderConfigure.mEnableIpBucket);
        _setIntValue(this.mHandle, 902, aVMDLDataLoaderConfigure.mErrorStateTrustTime);
        _setIntValue(this.mHandle, 2508, aVMDLDataLoaderConfigure.mEnablePreconnect);
        _setIntValue(this.mHandle, 2509, aVMDLDataLoaderConfigure.mPreconnectNum);
        _setIntValue(this.mHandle, 2510, aVMDLDataLoaderConfigure.mEnableLoaderPreempt);
        _setIntValue(this.mHandle, 2511, aVMDLDataLoaderConfigure.mNextDownloadThreshold);
        _setIntValue(this.mHandle, 7216, aVMDLDataLoaderConfigure.mOnlyUseCdn);
        _setIntValue(this.mHandle, 3511, aVMDLDataLoaderConfigure.mAccessCheckLevel);
        _setIntValue(this.mHandle, 5511, aVMDLDataLoaderConfigure.mEnableSessionReuse);
        _setIntValue(this.mHandle, 5512, aVMDLDataLoaderConfigure.mMaxTlsVersion);
        _setIntValue(this.mHandle, 6512, aVMDLDataLoaderConfigure.mCheckPreloadLevel);
        _setIntValue(this.mHandle, 8217, aVMDLDataLoaderConfigure.mXYLibValue);
        _setIntValue(this.mHandle, 7340, aVMDLDataLoaderConfigure.mEnableP2PPreDown);
        _setIntValue(this.mHandle, 7341, aVMDLDataLoaderConfigure.mEnablePlayLog);
        _setIntValue(this.mHandle, 7342, aVMDLDataLoaderConfigure.mEnableNetScheduler);
        _setIntValue(this.mHandle, 7358, aVMDLDataLoaderConfigure.mEnableCacheReqRange);
        _setIntValue(this.mHandle, 7343, aVMDLDataLoaderConfigure.mNetSchedulerBlockAllNetErr);
        _setIntValue(this.mHandle, 7344, aVMDLDataLoaderConfigure.mNetSchedulerBlockErrCount);
        _setIntValue(this.mHandle, 7345, aVMDLDataLoaderConfigure.mNetSChedulerBlockDurationMs);
        _setIntValue(this.mHandle, 7346, aVMDLDataLoaderConfigure.mFirstRangeLeftThreshold);
        _setIntValue(this.mHandle, 7394, aVMDLDataLoaderConfigure.mNetSchedulerBlockHostIpErrCount);
        _setIntValue(this.mHandle, 5513, aVMDLDataLoaderConfigure.mMaxFileMemCacheSize);
        _setIntValue(this.mHandle, 5515, aVMDLDataLoaderConfigure.mMaxFileMemCacheNum);
        _setIntValue(this.mHandle, 110, aVMDLDataLoaderConfigure.mWriteFileNotifyIntervalMS);
        _setIntValue(this.mHandle, 7359, aVMDLDataLoaderConfigure.mP2PPreDownPeerCount);
        _setIntValue(this.mHandle, 7372, aVMDLDataLoaderConfigure.mP2PFirstRangeLoaderType);
        int i3 = aVMDLDataLoaderConfigure.mSocketSendBufferKB;
        if (i3 > 0) {
            _setIntValue(this.mHandle, 7220, i3);
        }
        int i4 = aVMDLDataLoaderConfigure.mRingBufferSizeKB;
        if (i4 > 0) {
            _setIntValue(this.mHandle, 7221, i4);
        }
        _setIntValue(this.mHandle, 7222, aVMDLDataLoaderConfigure.mEnableFileCacheV2);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpABTestId)) {
            _setStringValue(this.mHandle, 7223, aVMDLDataLoaderConfigure.mVdpABTestId);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpGroupId)) {
            _setStringValue(this.mHandle, 7224, aVMDLDataLoaderConfigure.mVdpGroupId);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mNetSchedulerConfigStr)) {
            _setStringValue(this.mHandle, 7403, aVMDLDataLoaderConfigure.mNetSchedulerConfigStr);
        }
        _setIntValue(this.mHandle, 7225, aVMDLDataLoaderConfigure.mAlogEnable);
        _setIntValue(this.mHandle, 7226, aVMDLDataLoaderConfigure.mEnableSyncDnsForPcdn);
        _setIntValue(this.mHandle, 7228, aVMDLDataLoaderConfigure.mEnableFileRingBuffer);
        _setIntValue(this.mHandle, 7332, aVMDLDataLoaderConfigure.mEnableLazyBufferpool);
        _setIntValue(this.mHandle, 7334, aVMDLDataLoaderConfigure.mEnableNewBufferpool);
        _setIntValue(this.mHandle, 7335, aVMDLDataLoaderConfigure.mNewBufferPoolBlockSize);
        _setIntValue(this.mHandle, 7336, aVMDLDataLoaderConfigure.mNewBufferPoolResidentSize);
        _setIntValue(this.mHandle, 7337, aVMDLDataLoaderConfigure.mNewBufferPoolGrowBlockCount);
        _setIntValue(this.mHandle, 7229, aVMDLDataLoaderConfigure.mEnableUseFileExtendLoaderBuffer);
        _setIntValue(this.mHandle, 7330, aVMDLDataLoaderConfigure.mMaxIPV6Num);
        _setIntValue(this.mHandle, 7331, aVMDLDataLoaderConfigure.mMaxIPV4Num);
        _setIntValue(this.mHandle, 1510, aVMDLDataLoaderConfigure.mForbidByPassCookie);
        _setIntValue(this.mHandle, 7333, aVMDLDataLoaderConfigure.mSessionTimeout);
        _setIntValue(this.mHandle, 7339, aVMDLDataLoaderConfigure.mEnablePlayInfoCache);
        _setIntValue(this.mHandle, 7347, aVMDLDataLoaderConfigure.mEnableDownloaderLog);
        _setIntValue(this.mHandle, 7348, aVMDLDataLoaderConfigure.mEnableTTNetLoader);
        _setIntValue(this.mHandle, 7349, aVMDLDataLoaderConfigure.mTTNetLoaderCronetBufSizeKB);
        _setIntValue(this.mHandle, 7357, aVMDLDataLoaderConfigure.mIsAllowTryTheLastUrl);
        _setIntValue(this.mHandle, 7368, aVMDLDataLoaderConfigure.mSpeedSampleInterval);
        _setIntValue(this.mHandle, 7400, aVMDLDataLoaderConfigure.mUseNewSpeedTestForSingle);
        _setIntValue(this.mHandle, 7352, aVMDLDataLoaderConfigure.mEnableTTQuicHeLoader);
        _setIntValue(this.mHandle, 7353, aVMDLDataLoaderConfigure.mEnableTTQuicHeLoaderCheckWithNetworkType);
        _setIntValue(this.mHandle, 7391, aVMDLDataLoaderConfigure.mEnableIOManager);
        _setIntValue(this.mHandle, 7369, aVMDLDataLoaderConfigure.mEnableLoaderSeek);
        _setIntValue(this.mHandle, 7370, aVMDLDataLoaderConfigure.mGlobalSpeedSampleInterval);
        _setIntValue(this.mHandle, 7362, aVMDLDataLoaderConfigure.mEnableDynamicTimeout);
        _setIntValue(this.mHandle, 7360, aVMDLDataLoaderConfigure.mSocketInitialTimeout);
        _setIntValue(this.mHandle, 7361, aVMDLDataLoaderConfigure.mMaxSocketReuseCount);
        _setIntValue(this.mHandle, 7371, aVMDLDataLoaderConfigure.mEnableReportTaskLog);
        _setInt64Value(this.mHandle, 8218, aVMDLDataLoaderConfigure.mP2PStragetyLevel);
        _setInt64Value(this.mHandle, 7363, aVMDLDataLoaderConfigure.mConnectPoolStragetyValue);
        _setIntValue(this.mHandle, 7364, aVMDLDataLoaderConfigure.mMaxAliveHostNum);
        _setIntValue(this.mHandle, 7392, aVMDLDataLoaderConfigure.mFileExtendSizeKB);
        _setIntValue(this.mHandle, 7393, aVMDLDataLoaderConfigure.mMinAllowSpeed);
        _setIntValue(this.mHandle, 7395, aVMDLDataLoaderConfigure.mEnableOwnVDPPreloadNotify);
        _setIntValue(this.mHandle, 8219, aVMDLDataLoaderConfigure.mEnableEarlyData);
        _setIntValue(this.mHandle, 8220, aVMDLDataLoaderConfigure.mEnableSpeedPredict);
        _setIntValue(this.mHandle, 8224, aVMDLDataLoaderConfigure.mEnableSpeedEngine);
        _setIntValue(this.mHandle, 8225, aVMDLDataLoaderConfigure.mEnableSpeedReport);
        _setIntValue(this.mHandle, 7404, aVMDLDataLoaderConfigure.mEnableUseOriginalUrl);
        _setIntValue(this.mHandle, 7405, aVMDLDataLoaderConfigure.mEnableLoaderLogExtractUrls);
        _setIntValue(this.mHandle, 7406, aVMDLDataLoaderConfigure.mMaxLoaderLogNum);
        _setIntValue(this.mHandle, 7407, aVMDLDataLoaderConfigure.mCheckContentTypeMethod);
        _setIntValue(this.mHandle, 7412, aVMDLDataLoaderConfigure.mThreadStackSizeLevel);
        _setIntValue(this.mHandle, 7413, aVMDLDataLoaderConfigure.mEnableThreadPoolCheckIdle);
        _setIntValue(this.mHandle, 7414, aVMDLDataLoaderConfigure.mThreadPoolTTLSecond);
        _setIntValue(this.mHandle, 7415, aVMDLDataLoaderConfigure.mThreadPoolMinCount);
        _setIntValue(this.mHandle, 7416, aVMDLDataLoaderConfigure.mNonBlockRangeMode);
        int i5 = aVMDLDataLoaderConfigure.mNonBlockRangeMaxSizeKB;
        if (i5 > 0) {
            _setIntValue(this.mHandle, 7417, i5);
        }
        _setIntValue(this.mHandle, 7418, aVMDLDataLoaderConfigure.mNetUnreachableStopRetry);
        _setIntValue(this.mHandle, 7419, aVMDLDataLoaderConfigure.mEnableWaitNetReachable);
        _setInt64Value(this.mHandle, 7397, aVMDLDataLoaderConfigure.mMonitorMinAllowLoadSize);
        _setInt64Value(this.mHandle, 7396, aVMDLDataLoaderConfigure.mMonitorTimeInternal);
        _setStringValue(this.mHandle, 7398, aVMDLDataLoaderConfigure.mSocketTraingCenterConfigStr);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mEnginePortraitStr)) {
            _setStringValue(this.mHandle, 7445, aVMDLDataLoaderConfigure.mEnginePortraitStr);
        }
        _setStringValue(this.mHandle, 7399, aVMDLDataLoaderConfigure.mCacheDirListsStr);
        _setStringValue(this.mHandle, 8221, aVMDLDataLoaderConfigure.mP2PConfigStr);
        _setIntValue(this.mHandle, 7401, aVMDLDataLoaderConfigure.mSocketRecvBufferSize);
        _setIntValue(this.mHandle, 7350, aVMDLDataLoaderConfigure.mEnableByteMediaNetLoader);
        _setIntValue(this.mHandle, 7351, aVMDLDataLoaderConfigure.mByteMediaNetLoaderCronetBufSizeKB);
        _setIntValue(this.mHandle, 8215, aVMDLDataLoaderConfigure.mEnableCellularUp);
        _setIntValue(this.mHandle, 7408, aVMDLDataLoaderConfigure.mCloseThreadPool);
        _setIntValue(this.mHandle, 8301, aVMDLDataLoaderConfigure.mMaxIpNum);
        _setIntValue(this.mHandle, 7427, aVMDLDataLoaderConfigure.mIgnoreTextSpeedTest);
        _setIntValue(this.mHandle, 7428, aVMDLDataLoaderConfigure.mEnableOptimizeRange);
        _setIntValue(this.mHandle, 7430, aVMDLDataLoaderConfigure.mCheckCacheDir);
        _setIntValue(this.mHandle, 7431, aVMDLDataLoaderConfigure.mEnableUseGroupId);
        _setIntValue(this.mHandle, 7438, aVMDLDataLoaderConfigure.mEnableMissReason);
        _setIntValue(this.mHandle, 7439, aVMDLDataLoaderConfigure.mPreloadInfoRecordMaxCnt);
        _setIntValue(this.mHandle, 7440, aVMDLDataLoaderConfigure.mEnableTraceIdPreloadLog);
        int i6 = aVMDLDataLoaderConfigure.mCloseLocalServer;
        if (i6 > 0) {
            _setIntValue(this.mHandle, 7441, i6);
        }
        int i7 = aVMDLDataLoaderConfigure.mGetCookieTokenLevel;
        if (i7 > 0) {
            _setIntValue(this.mHandle, 8303, i7);
        }
        _setIntValue(this.mHandle, 7435, aVMDLDataLoaderConfigure.mDisableRecentCache);
        _setIntValue(this.mHandle, 7436, aVMDLDataLoaderConfigure.mUpdateCacheFileInternal);
        _setIntValue(this.mHandle, 7447, aVMDLDataLoaderConfigure.mEnableCustomDirSearchAllPath);
        _setIntValue(this.mHandle, 12001, aVMDLDataLoaderConfigure.mHlsTsFileKeyGenerateType);
        _setStringValue(this.mHandle, 7444, aVMDLDataLoaderConfigure.mProtectCacheDirsStr);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mBusinessDirControlConfigStr)) {
            _setStringValue(this.mHandle, 7448, aVMDLDataLoaderConfigure.mBusinessDirControlConfigStr);
        }
        long j = aVMDLDataLoaderConfigure.mMaxCacheSize64;
        if (j > 0) {
            _setInt64Value(this.mHandle, 7449, j);
        }
        int i8 = aVMDLDataLoaderConfigure.mEnableEventInfo;
        if (i8 > 0) {
            _setIntValue(this.mHandle, 9999, i8);
        }
        int i9 = aVMDLDataLoaderConfigure.mDownLogMaxSize;
        if (i9 > 0) {
            _setIntValue(this.mHandle, 7429, i9);
        }
        int i10 = aVMDLDataLoaderConfigure.mEnableStorageModule;
        if (i10 > 0) {
            _setIntValue(this.mHandle, 10000, i10);
            int i11 = aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBNM;
            if (i11 > 0) {
                _setIntValue(this.mHandle, 10001, i11);
            }
            int i12 = aVMDLDataLoaderConfigure.mStoPlayDldWinSizeKBLS;
            if (i12 > 0) {
                _setIntValue(this.mHandle, com.byted.mgl.merge.local.BuildConfig.VERSION_CODE, i12);
            }
            int i13 = aVMDLDataLoaderConfigure.mStoRingBufferSizeKB;
            if (i13 > 0) {
                _setIntValue(this.mHandle, 10003, i13);
            }
            int i14 = aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh1;
            if (i14 > 0) {
                _setIntValue(this.mHandle, 10004, i14);
            }
            int i15 = aVMDLDataLoaderConfigure.mStoMaxIdleTimeSec;
            if (i15 > 0) {
                _setIntValue(this.mHandle, 10006, i15);
            }
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mStoStrategyConfig)) {
            _setStringValue(this.mHandle, 10007, aVMDLDataLoaderConfigure.mStoStrategyConfig);
        }
        int i16 = aVMDLDataLoaderConfigure.mStoIoWriteLimitKBTh2;
        if (i16 > 0) {
            _setIntValue(this.mHandle, 10005, i16);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mP2PCostTag)) {
            _setStringValue(this.mHandle, 7423, aVMDLDataLoaderConfigure.mP2PCostTag);
        }
        _setIntValue(this.mHandle, 9400, aVMDLDataLoaderConfigure.mIgnorePlayInfo);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mSettingsDomain)) {
            _setStringValue(this.mHandle, 9401, aVMDLDataLoaderConfigure.mSettingsDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDmDomain)) {
            _setStringValue(this.mHandle, 9402, aVMDLDataLoaderConfigure.mDmDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mForesightDomain)) {
            _setStringValue(this.mHandle, 9403, aVMDLDataLoaderConfigure.mForesightDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDomains)) {
            _setStringValue(this.mHandle, 9404, aVMDLDataLoaderConfigure.mDomains);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mKeyDomain)) {
            _setStringValue(this.mHandle, 9405, aVMDLDataLoaderConfigure.mKeyDomain);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mKeyToken)) {
            _setStringValue(this.mHandle, 9406, aVMDLDataLoaderConfigure.mKeyToken);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mDynamicPreconnectConfigStr)) {
            _setStringValue(this.mHandle, 7501, aVMDLDataLoaderConfigure.mDynamicPreconnectConfigStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mCustomUA)) {
            _setStringValue(this.mHandle, 8222, aVMDLDataLoaderConfigure.mCustomUA);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mFileRingBufferOptStr)) {
            _setStringValue(this.mHandle, 8302, aVMDLDataLoaderConfigure.mFileRingBufferOptStr);
        }
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mFileKeyRule)) {
            _setStringValue(this.mHandle, 12000, aVMDLDataLoaderConfigure.mFileKeyRule);
        }
        _setIntValue(this.mHandle, 9300, aVMDLDataLoaderConfigure.mEnableOkHttpLoader);
        _setIntValue(this.mHandle, 11000, aVMDLDataLoaderConfigure.mEnableP2pUpload);
        _setIntValue(this.mHandle, 11002, aVMDLDataLoaderConfigure.mDevDiskSizeMB);
        _setIntValue(this.mHandle, 11004, aVMDLDataLoaderConfigure.mDevMemorySizeMB);
        if (!TextUtils.isEmpty(aVMDLDataLoaderConfigure.mVdpExtGlobalInfo)) {
            _setStringValue(this.mHandle, 11001, aVMDLDataLoaderConfigure.mVdpExtGlobalInfo);
        }
        _setIntValue(this.mHandle, 7411, aVMDLDataLoaderConfigure.mEnableMultiDownloadPath);
        _setIntValue(this.mHandle, 7420, aVMDLDataLoaderConfigure.mEnableFileMutexOptimize);
        _setIntValue(this.mHandle, 7421, aVMDLDataLoaderConfigure.mSkipCDNBeforeExpiredSec);
        _setIntValue(this.mHandle, 7422, aVMDLDataLoaderConfigure.mNetUnreachableTimeout);
        int i17 = aVMDLDataLoaderConfigure.mDeviceScoreEx;
        if (i17 > 0) {
            _setIntValue(this.mHandle, 7426, i17);
        }
        int i18 = aVMDLDataLoaderConfigure.mSessionCacheInterval;
        if (i18 > 0) {
            _setIntValue(this.mHandle, 7442, i18);
        }
        int i19 = aVMDLDataLoaderConfigure.mFileManagerInterval;
        if (i19 > 0) {
            _setIntValue(this.mHandle, 7443, i19);
        }
        AVMDLDNSParser.setIntValue(0, this.mConfigure.mDNSMainType);
        AVMDLDNSParser.setIntValue(1, this.mConfigure.mDNSBackType);
        AVMDLDNSParser.setIntValue(2, this.mConfigure.mDefaultExpiredTime);
        AVMDLDNSParser.setIntValue(3, this.mConfigure.mMainToBackUpDelayedTime);
    }

    public boolean isRunning() {
        if (this.mState == 1) {
            return true;
        }
        return false;
    }

    public void resumePreConnect() {
        setIntValue(8223, 0);
    }

    public void suspendPreconnect() {
        setIntValue(8223, 1);
    }

    public static Context getApplicationContext() {
        Context context;
        synchronized (AVMDLDataLoader.class) {
            context = mGlobalApplicationContext;
        }
        return context;
    }

    public static synchronized String getLoadFailMsg() {
        return mLoadFailMsg;
    }

    public static synchronized boolean tryLoadByteMediaNetLoaderPlugin() {
        return mIsMdlByteMediaNetPluginLoaded;
    }

    public static synchronized boolean tryLoadTTNetLoaderPlugin() {
        return mIsMdlTtnetPluginLoaded;
    }

    public AVMDLDataLoaderConfigure getConfig() {
        if (this.mState != 1) {
            return null;
        }
        return this.mConfigure;
    }

    private void hijack() {
        AVMDLLog.d("ttmdljava", "----hijack start");
        AVMDLDNSParser.processHijack();
        AVMDLLog.d("ttmdljava", "hijack clear net cache: ");
        clearNetinfoCache();
        AVMDLLog.d("ttmdljava", "****hijack end");
    }

    public static synchronized int initDependency() {
        C0HT0.LIZ();
        VcnlibloadWrapper.tryLoadVcnlib();
        VcnlibloadWrapper.tryLoadVcnverifylib();
        return 0;
    }

    public static synchronized int initWithLibraryManager() {
        int i = 0;
        if (mIsLibraryLoaded) {
            return 0;
        }
        if (AVMDLLibraryManager.loadLibraries()) {
            mIsLibraryLoaded = true;
        }
        if (!mIsLibraryLoaded) {
            i = -1;
        }
        return i;
    }

    private void tryLoadQuicPluginInternal() {
        IAVMDLLibraryLoader iAVMDLLibraryLoader = this.mPluginLibraryLoader;
        if (iAVMDLLibraryLoader != null) {
            try {
                iAVMDLLibraryLoader.loadLibrary("mdlttquicheloader");
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "tryLoadQuicPluginInternal", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.mediakit.medialoader.AVMDLDataLoader", "tryLoadQuicPluginInternal", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean tryLoadVcnverifylib() {
        if (!VcnlibloadWrapper.tryLoadVcnlib()) {
            AVMDLLog.d("vcn", "load vcnverify fail");
            return false;
        }
        AVMDLLog.d("vcn", "load vcnverify suc");
        return true;
    }

    public int start() {
        if (this.mState == 1) {
            return 0;
        }
        initNativeHandle();
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.this;
                aVMDLDataLoader.getDownloader(-1, aVMDLDataLoader.mDownloaderCallback);
                AVMDLDataLoader.this.startInternal();
            }
        }));
        return 0;
    }

    public int startPcdn() {
        if (this.mState != 1) {
            return -1;
        }
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVMDLDataLoader.this.startPcdnInternal();
            }
        }));
        return 0;
    }

    public static AVMDLDataLoader getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDataLoader.class) {
                if (mInstance == null) {
                    try {
                        mInstance = new AVMDLDataLoader(null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gins1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        mInstance = null;
                    }
                }
            }
        }
        return mInstance;
    }

    public static synchronized void loadAVMDLBaseLibrary() {
        initDependency();
        try {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("avmdlbase");
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "loadAVMDLBaseLibrary", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.mediakit.medialoader.AVMDLDataLoader", "loadAVMDLBaseLibrary", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void tryLoadP2pPluginInternal() {
        if (this.mPluginLibraryLoader != null) {
            try {
                AVMDLLog.e("AVMDLDataLoader", "try to load p2p lib by mdl");
                boolean zLoadLibrary = this.mPluginLibraryLoader.loadLibrary("avmdlp2pv2");
                Locale locale = Locale.US;
                int i = 1;
                Object[] objArr = new Object[1];
                if (!zLoadLibrary) {
                    i = 0;
                }
                objArr[0] = Integer.valueOf(i);
                AVMDLLog.e("AVMDLDataLoader", String.format(locale, "load p2p lib by mdl result:%d", objArr));
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "tryLoadP2pPluginInternal", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.mediakit.medialoader.AVMDLDataLoader", "tryLoadP2pPluginInternal", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void cancelAll() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancelAll(j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "cancelAll", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cancelAllPreloadWaitReqs() {
        if (this.mState != 1) {
            return;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancelAllPreloadWaitReqs(j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "cancelAllPreloadWaitReqs", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void clearAllCaches() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _clearAllCaches(j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "clealcac2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void clearNetinfoCache() {
        if (this.mState != 1) {
            return;
        }
        IPCache.getInstance().clear();
        this.mWriteLock.lock();
        try {
            try {
                _clearNetinfoCache(this.mHandle);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "clenet7ca", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void forceClearAllCaches() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _forceClearAllCaches(j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "forceClearAllCaches", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long getAllCacheSize() {
        long j_getLongValue = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValue = _getLongValue(j, 100);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "galcasi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValue;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getLocalAddr() {
        String str_getStringValue = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValue = _getStringValue(j, 4);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getLocalAddr", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return str_getStringValue;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void startPcdnInternal() {
        this.mWriteLock.lock();
        try {
            try {
                if (this.mState == 1) {
                    long j = this.mHandle;
                    if (j != 0 && _startPcdn(j) >= 0) {
                        AVMDLLog.d("AVMDLDataLoader", "delay start pcdn succ");
                    }
                }
            } finally {
                this.mWriteLock.unlock();
            }
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "startPcdnInternal", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.mediakit.medialoader.AVMDLDataLoader", "startPcdnInternal", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void stop() {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _stop(j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "sto", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getProxyUrl() {
        /*
            r5 = this;
            java.lang.String r0 = "----try get proxyaddr"
            java.lang.String r3 = "AVMDLProxy"
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r0)
            java.lang.String r0 = "http.proxyHost"
            java.lang.String r4 = java.lang.System.getProperty(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "proxy host:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L76
            java.lang.String r0 = "http.proxyPort"
            java.lang.String r2 = java.lang.System.getProperty(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "proxy port:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L76
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "http://"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ":"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "/"
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L62:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "****end get proxyaddr, result:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r0)
            return r2
        L76:
            r2 = 0
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.getProxyUrl():java.lang.String");
    }

    private void initNativeHandle() {
        if (this.mHandle != 0) {
            return;
        }
        try {
            this.mHandle = _create();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.mediakit.medialoader.AVMDLDataLoader", "initNativeHandle", "java/lang/Throwable", ProfileManager.VERSION);
            this.mHandle = 0L;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (this.mHandle != 0 && this.mHandler == null) {
            if (Looper.myLooper() != null) {
                TransmitHandler transmitHandler = new TransmitHandler(this);
                QmiHandler.setName2(transmitHandler, "AVMDLDataLoader_initNativeHandle_mHandler");
                this.mHandler = transmitHandler;
            } else {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
                QmiHandler.setName2(transmitHandler2, "AVMDLDataLoader_initNativeHandle_mHandler");
                this.mHandler = transmitHandler2;
            }
        }
    }

    public void close() {
        this.mWriteLock.lock();
        if (this.mState != 1) {
            return;
        }
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _close(j);
                    this.mHandle = 0L;
                    this.mState = 5;
                    Handler handler = this.mHandler;
                    if (handler != null) {
                        QmiHandler.removeCallbacksAndMessages2(handler, null);
                        this.mHandler = null;
                    }
                    Handler handler2 = this.mLogHandler;
                    if (handler2 != null) {
                        QmiHandler.removeCallbacksAndMessages2(handler2, null);
                        ThreadMethodProxy.quit(this.mLogHandler.getLooper());
                        this.mLogHandler = null;
                        this.mMsgThread = null;
                    }
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "clo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public int onInitMultiNetworkEnv() {
        AVMDLLog.d("AVMDLDataLoader", "start on init multinetwork env");
        this.mWriteLock.lock();
        int i_onInitMultiNetworkEnv = -1;
        try {
            long j = this.mHandle;
            if (j != 0) {
                i_onInitMultiNetworkEnv = _onInitMultiNetworkEnv(j, Build.VERSION.SDK_INT);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "onInitMultiNetworkEnv", "java/lang/Exception", ProfileManager.VERSION);
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "onInitMultiNetworkEnv", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
        AVMDLLog.d("AVMDLDataLoader", "end on init multinetwork env");
        return i_onInitMultiNetworkEnv;
    }

    public void resumeFileWriteIO() {
        if (this.mState != 1) {
            return;
        }
        AVMDLLog.d("AVMDLDataLoader", "resume file write io: ");
        this.mWriteLock.lock();
        try {
            if (this.mConfigure.mMaxFileMemCacheSize > 0) {
                _resumeFileWriteIO(this.mHandle);
                this.mConfigure.mMaxFileMemCacheSize = 0;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "resumeFileWriteIO", "java/lang/Exception", ProfileManager.VERSION);
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "resumeFileWriteIO", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private int testFileIOSpeed() {
        String str;
        double dTestFileIO;
        int i = -1;
        if (TextUtils.isEmpty(this.mConfigure.mCacheDir)) {
            return -1;
        }
        String str2 = this.mConfigure.mCacheDir;
        if (str2.charAt(str2.length() - 1) == '/') {
            str = String.format(Locale.US, "%siospeed", this.mConfigure.mCacheDir);
        } else {
            str = String.format(Locale.US, "%s/iospeed", this.mConfigure.mCacheDir);
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, "iospeed.cach");
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            int i2 = 0;
            double d = 0.0d;
            i = 0;
            double d2 = 0.0d;
            do {
                try {
                    dTestFileIO = testFileIO(str, i2, randomAccessFile);
                } catch (Exception e) {
                    e = e;
                    dTestFileIO = 0.0d;
                }
                try {
                    AVMDLLog.d("BENCHMARKIO", String.format(Locale.US, "num:%d result:%f", Integer.valueOf(i2), Double.valueOf(dTestFileIO)));
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "testFileIOSpeed", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("test fileio exception:");
                    sb.append(e);
                    AVMDLLog.d("BENCHMARKIO", StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (dTestFileIO > 0.0d) {
                        try {
                            d += dTestFileIO;
                            d2 += 1.0d;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.mediakit.medialoader.AVMDLDataLoader", "testFileIOSpeed", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    i2++;
                }
                if (dTestFileIO > 0.0d && i2 >= 20) {
                    d += dTestFileIO;
                    d2 += 1.0d;
                }
                i2++;
            } while (i2 < 30);
            randomAccessFile.close();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            if (d2 <= 0.0d) {
                return 0;
            }
            return (int) (d / d2);
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.mediakit.medialoader.AVMDLDataLoader", "testFileIOSpeed", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create accefile exception:");
            sb2.append(e4);
            AVMDLLog.d("BENCHMARKIO", StringBuilderCache.release(sb2));
            return i;
        }
    }

    public void startInternal() {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                initLogThread(this);
                if (this.mHandle != 0) {
                    tryLoadP2pPluginInternal();
                    tryLoadQuicPluginInternal();
                    setConfigureInternal(this.mConfigure);
                    if (_start(this.mHandle) >= 0) {
                        this.mState = 1;
                    }
                }
            }
            this.mWriteLock.unlock();
            if (this.mConfigure.mEnableBenchMarkIOSpeed > 0) {
                int iTestFileIOSpeed = testFileIOSpeed();
                AVMDLLog.d("BENCHMARKIO", String.format(Locale.US, "test io average speed:%d", Integer.valueOf(iTestFileIOSpeed)));
                if (iTestFileIOSpeed > 0) {
                    setIntValue(1508, iTestFileIOSpeed);
                }
            }
            AVMDLStartCompleteListener aVMDLStartCompleteListener = this.mStartCompleteListener;
            if (aVMDLStartCompleteListener != null) {
                aVMDLStartCompleteListener.onStartComplete();
            }
            if (this.mState == 1 && this.mConfigure.mEnableCellularUp > 0) {
                AVMDLLog.d("AVMDLDataLoader", "start try up cellular");
                AVMDLMultiNetwork.alwayUpCellular(getApplicationContext());
                AVMDLLog.d("AVMDLDataLoader", "end try up cellular");
            }
            AVMDLMultiNetwork.registerNetworkChangeCallback(getApplicationContext());
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public static void setOkhttpClient(OkHttpClient okHttpClient) {
        AVMDLHttpExcutor.setOkHttpClient(okHttpClient);
    }

    public void setDownloaderCallback(MDLDownloaderCallback mDLDownloaderCallback) {
        this.mDownloaderCallback = mDLDownloaderCallback;
    }

    public void setStartCompleteListener(AVMDLStartCompleteListener aVMDLStartCompleteListener) {
        this.mStartCompleteListener = aVMDLStartCompleteListener;
    }

    public class MDLDownloader {
        public MDLDownloadConfig mConfig;

        public class MDLDownloadTask {
            public int asyncStart(MDLTaskCallback mDLTaskCallback) {
                return -1;
            }

            public String getValue(String str) {
                return null;
            }

            public int read(long j, int i, byte[] bArr, int i2) {
                return -1;
            }

            public int setValue(String str, String str2) {
                return -1;
            }

            public int stop(int i) {
                return -1;
            }

            public MDLDownloadTask() {
            }
        }

        public class MDLTaskCallback {
            public int onData(int i, long j, long j2, byte[] bArr) {
                return 0;
            }

            public int onError(int i, int i2, String str) {
                return 0;
            }

            public int onInfos(int i, String str, String str2) {
                return 0;
            }

            public int onResponse(int i, int i2, long j, String str) {
                return 0;
            }

            public MDLTaskCallback() {
            }
        }

        public MDLDownloader() {
        }

        public String getValue(int i, String str) {
            return AVMDLDataLoader._dmGetValue(AVMDLDataLoader.this.mHandle, i, str);
        }

        public int setValue(int i, String str, String str2) {
            return AVMDLDataLoader._dmSetValue(AVMDLDataLoader.this.mHandle, i, str, str2);
        }

        public class MDLDownloadConfig {
            public long mBid;
            public Map<String, String> mOptions;

            public MDLDownloadConfig(long j, String str) {
                this.mBid = j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MDLDownloadConfig mBid: ");
                sb.append(this.mBid);
                AVMDLLog.d("MDLDownloader", StringBuilderCache.release(sb));
            }
        }

        public int Init(int i, String str, MDLDownloaderCallback mDLDownloaderCallback) {
            this.mConfig = new MDLDownloadConfig(i, str);
            return AVMDLDataLoader._dmBussinessInit(AVMDLDataLoader.this.mHandle, i, str, mDLDownloaderCallback);
        }

        public MDLDownloadTask createTask(int i, String str, Map<String, String> map, Map<String, String> map2, String str2) {
            long j_dmCreateHandler = AVMDLDataLoader._dmCreateHandler(AVMDLDataLoader.this.mHandle, i, str, map, map2, str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createHandler dlHandler: ");
            sb.append(j_dmCreateHandler);
            AVMDLLog.d("MDLDownloader", StringBuilderCache.release(sb));
            if (j_dmCreateHandler == 0) {
                AVMDLLog.d("MDLDownloader", "createHandler dlHandler = 0 ");
                return null;
            }
            MDLDownloadTask mDLDownloadTask = new MDLDownloadTask(i, j_dmCreateHandler) { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.1
                public int mBid;
                public long mDlHandler;
                public long mMdlMgr;
                public final /* synthetic */ long val$dlHandler;
                public final /* synthetic */ int val$taskBid;

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int asyncStart(MDLTaskCallback mDLTaskCallback) {
                    return AVMDLDataLoader._dhAsyncStart(this.mMdlMgr, this.mDlHandler, mDLTaskCallback);
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public String getValue(String str3) {
                    return AVMDLDataLoader._dhGetValue(this.mMdlMgr, this.mDlHandler, str3);
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int stop(int i2) {
                    long j = this.mDlHandler;
                    if (j <= 0) {
                        return -1;
                    }
                    int i_dhStop = AVMDLDataLoader._dhStop(this.mMdlMgr, j, i2);
                    AVMDLDataLoader._dmDeleteHandler(this.mMdlMgr, this.mBid, this.mDlHandler);
                    this.mDlHandler = 0L;
                    return i_dhStop;
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int setValue(String str3, String str4) {
                    return AVMDLDataLoader._dhSetValue(this.mMdlMgr, this.mDlHandler, str3, str4);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                    this.val$taskBid = i;
                    this.val$dlHandler = j_dmCreateHandler;
                    this.mBid = i;
                    this.mMdlMgr = AVMDLDataLoader.this.mHandle;
                    this.mDlHandler = j_dmCreateHandler;
                }

                @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloader.MDLDownloadTask
                public int read(long j, int i2, byte[] bArr, int i3) {
                    return AVMDLDataLoader._dhRead(this.mMdlMgr, this.mDlHandler, j, i2, bArr, i3);
                }
            };
            AVMDLLog.d("MDLDownloader", "new MDLDownloadTask");
            AVMDLLog.d("MDLDownloader", "task != null");
            return mDLDownloadTask;
        }
    }

    public class MDLDownloaderCallback {
        public int onInfos(int i, int i2, long j, String str) {
            return 0;
        }

        public MDLDownloaderCallback() {
        }
    }

    public void doParseHosts(String[] strArr) {
        AVMDLDNSParser.getInstance().doParseHosts(strArr);
    }

    public synchronized void setTaskEventListener(AVMDLTaskEventListener aVMDLTaskEventListener) {
        this.mTaskListener = aVMDLTaskEventListener;
    }

    public static void initApplicationContext(Context context) {
        synchronized (AVMDLDataLoader.class) {
            if (mGlobalApplicationContext == null) {
                mGlobalApplicationContext = context;
            }
        }
    }

    private String encodeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "encur", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return null;
        }
    }

    private void initLogThread(final Handler.Callback callback) {
        if (this.mMsgThread == null) {
            TransmitThread transmitThread = new TransmitThread() { // from class: com.ss.mediakit.medialoader.AVMDLDataLoader.1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_ss_mediakit_medialoader_AVMDLDataLoader$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public void com_ss_mediakit_medialoader_AVMDLDataLoader$1_fork_by_async_run() {
                    if (Looper.myLooper() == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                    }
                    AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.this;
                    TransmitHandler transmitHandler = new TransmitHandler(callback);
                    QmiHandler.setName2(transmitHandler, "AVMDLDataLoader$1_com_ss_mediakit_medialoader_AVMDLDataLoader$1_fork_by_async_run");
                    aVMDLDataLoader.mLogHandler = transmitHandler;
                    Looper.loop();
                }
            };
            this.mMsgThread = transmitThread;
            ThreadMethodProxy.setName(transmitThread, "mdl_log_handler");
            ThreadMethodProxy.start(this.mMsgThread);
        }
    }

    public static /* synthetic */ String lambda$handleCopyMsg$0(AVMDLCopyOperation aVMDLCopyOperation) {
        return String.format(Locale.US, "have running playtask skip, %s", aVMDLCopyOperation.mFileKey);
    }

    public int asyncCopyOperation(AVMDLCopyOperation aVMDLCopyOperation) {
        Handler handler;
        if (this.mState == 1 && (handler = this.mLogHandler) != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = 23;
            messageObtainMessage.obj = aVMDLCopyOperation;
            messageObtainMessage.sendToTarget();
            return 0;
        }
        return -1;
    }

    public void setConfigure(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) {
        this.mWriteLock.lock();
        try {
            if (this.mState != 1) {
                this.mConfigure = aVMDLDataLoaderConfigure;
                aVMDLDataLoaderConfigure.ParseJsonConfig();
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setEventListener(LoaderListener loaderListener) {
        this.mWriteLock.lock();
        try {
            this.mEventListener = loaderListener;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setPluginLibraryLoader(IAVMDLLibraryLoader iAVMDLLibraryLoader) {
        this.mWriteLock.lock();
        try {
            this.mPluginLibraryLoader = iAVMDLLibraryLoader;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cancel(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cancel(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "can1", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void cleanCacheDir(long j) {
        if (this.mState != 1) {
            return;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _cleanCacheDir(j2, j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "cle1cadir", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void downloadResource(String str) {
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _downloadResource(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "dowres2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void forceRemoveFileCache(String str) {
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _forceRemoveCacheFile(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "forceRemoveFileCache", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public String getAuth(String str) {
        String str_getAuth = null;
        if (this.mState != 1 || !this.isSupportGetAuth) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                str_getAuth = _getAuth(this.mHandle, str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getAuth", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.isSupportGetAuth = false;
            }
            return str_getAuth;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getCDNLog(String str) {
        String str_getCDNLog = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                str_getCDNLog = _getCDNLog(this.mHandle, str);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gcdnl", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                AVMDLLog.d("AVMDLDataLoader", O.C("not support get cdnlog,", e.toString()));
            }
            return str_getCDNLog;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getCacheSize(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 103);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gcasi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long getDownloadCount(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 9217);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getDownloadCount", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringCacheInfo(String str) {
        String str_getStringValueByStr = null;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValueByStr = _getStringValueByStr(j, str, 101);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getStringCacheInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return str_getStringValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringValue(int i) {
        String str_getStringValue = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValue = _getStringValue(j, i);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gstrva", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return str_getStringValue;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public long quickQueryCacheSize(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 113);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "quickQueryCacheSize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void removeFileCache(String str) {
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _removeCacheFile(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "removeFileCache", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void resetPreloadTraceId(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _resetPreloadTraceId(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "res6pretra1id", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setListener(AVMDLDataLoaderListener aVMDLDataLoaderListener) {
        this.mWriteLock.lock();
        try {
            this.mVodListener = aVMDLDataLoaderListener;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void suspendDownload(String str) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _suspendedDownload(j, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "suspendDownload", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long tryQuickGetCacheSize(String str) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, 106);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "tryQuickGetCacheSize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void tryToClearCachesByUsedTime(long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            long j2 = this.mHandle;
            if (j2 != 0) {
                _clearCachesByUsedTime(j2, j);
            }
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "trtclecac2buse2ti", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    public AVMDLDataLoader(AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure) throws Exception {
        this.mState = -1;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWritedLock = reentrantReadWriteLock;
        this.mMsgThread = null;
        this.isSupportGetAuth = true;
        this.mStartCompleteListener = null;
        this.mWaitingCopyItem = new HashMap();
        this.mTaskListener = null;
        this.mMDLDownloaderMap = new HashMap();
        initNativeHandle();
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        if (this.mHandle != 0) {
            initLogThread(this);
            this.mConfigure = aVMDLDataLoaderConfigure;
            this.mState = 0;
            this.isSupportGetAuth = true;
            return;
        }
        throw new Exception("create native mdl fail");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized int init(boolean r9) {
        /*
            java.lang.String r8 = "other exception when loading avmdl library: "
            java.lang.String r7 = "Can't load avmdl library: "
            java.lang.Class<com.ss.mediakit.medialoader.AVMDLDataLoader> r6 = com.ss.mediakit.medialoader.AVMDLDataLoader.class
            monitor-enter(r6)
            boolean r0 = com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded     // Catch: java.lang.Throwable -> L6d
            r5 = 0
            if (r0 == 0) goto Le
            monitor-exit(r6)
            return r5
        Le:
            com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded = r9     // Catch: java.lang.Throwable -> L6d
            boolean r0 = com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L64
            X.C0HT0.LIZ()     // Catch: java.lang.Throwable -> L6d
            com.ss.mediakit.vcnlib.VcnlibloadWrapper.tryLoadVcnlib()     // Catch: java.lang.Throwable -> L6d
            loadAVMDLBaseLibrary()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = "avmdlv2"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L26 java.lang.UnsatisfiedLinkError -> L41
            r0 = 1
            com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded = r0     // Catch: java.lang.Throwable -> L26 java.lang.UnsatisfiedLinkError -> L41
            goto L5b
        L26:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.medialoader.AVMDLDataLoader"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L6d
            r0.append(r4)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6d
            com.ss.mediakit.medialoader.AVMDLDataLoader.mLoadFailMsg = r0     // Catch: java.lang.Throwable -> L6d
            goto L5b
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.medialoader.AVMDLDataLoader"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/UnsatisfiedLinkError"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L6d
            r0.append(r4)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6d
            com.ss.mediakit.medialoader.AVMDLDataLoader.mLoadFailMsg = r0     // Catch: java.lang.Throwable -> L6d
        L5b:
            com.ss.mediakit.vcnlib.VcnlibloadWrapper.tryLoadVcnverifylib()     // Catch: java.lang.Throwable -> L6d
            tryLoadTTNetLoaderPlugin()     // Catch: java.lang.Throwable -> L6d
            tryLoadByteMediaNetLoaderPlugin()     // Catch: java.lang.Throwable -> L6d
        L64:
            boolean r0 = com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L6b
            monitor-exit(r6)
            r0 = -1
            return r0
        L6b:
            monitor-exit(r6)
            return r5
        L6d:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.init(boolean):int");
    }

    public boolean com_ss_mediakit_medialoader_AVMDLDataLoader_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        if (i == 23) {
            AVMDLCopyOperation aVMDLCopyOperation = (AVMDLCopyOperation) message.obj;
            if (aVMDLCopyOperation != null) {
                copyInternal(aVMDLCopyOperation);
                return true;
            }
            return true;
        }
        if (i == 3 || i == 51) {
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = (AVMDLDataLoaderNotifyInfo) message.obj;
            if (this.mWaitingCopyItem.size() > 0 && aVMDLDataLoaderNotifyInfo != null) {
                handleCopyMsg(aVMDLDataLoaderNotifyInfo);
            }
        }
        if (i != 12 && i != 9) {
            if (i != 71 && i != 72 && i != 73 && i != 74) {
                return postMessage(this.mVodListener, message);
            }
            return postMessage(this.mEventListener, message);
        }
        return postMessage(this.mLiveListener, message);
    }

    public int onCellularAlwaysUp(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start on cellular netId: ");
        sb.append(j);
        AVMDLLog.d("AVMDLDataLoader", StringBuilderCache.release(sb));
        this.mWriteLock.lock();
        int i_onCellularAlwaysUp = -1;
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    i_onCellularAlwaysUp = _onCellularAlwaysUp(j2, j, Build.VERSION.SDK_INT);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "onCellularAlwaysUp", "java/lang/Exception", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "onCellularAlwaysUp", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
            this.mWriteLock.unlock();
            AVMDLLog.d("AVMDLDataLoader", "end on cellular netId: " + j + " ret: " + i_onCellularAlwaysUp);
            return i_onCellularAlwaysUp;
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    private void _copyInternal(AVMDLCopyOperation aVMDLCopyOperation) {
        long jCopyFile;
        if (TextUtils.isEmpty(aVMDLCopyOperation.mCustomDir)) {
            jCopyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mDestPath, aVMDLCopyOperation.mForceCopyUnfinished);
        } else {
            jCopyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mCustomDir, aVMDLCopyOperation.mDestPath);
        }
        AVMDLFileInfo cacheInfo = getCacheInfo(aVMDLCopyOperation.mFileKey);
        if (cacheInfo == null) {
            AVMDLCopyOperationListener aVMDLCopyOperationListener = aVMDLCopyOperation.mListener;
            if (aVMDLCopyOperationListener != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("copy failed. file info null ");
                sb.append(jCopyFile);
                aVMDLCopyOperationListener.onCopyComplete(false, -5, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        AVMDLCopyOperationListener aVMDLCopyOperationListener2 = aVMDLCopyOperation.mListener;
        if (aVMDLCopyOperationListener2 != null) {
            aVMDLCopyOperationListener2.onFileInfo(cacheInfo);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("copy file result: ");
        sb2.append(jCopyFile);
        AVMDLLog.d("AVMDLDataLoader", StringBuilderCache.release(sb2));
        AVMDLCopyOperationListener aVMDLCopyOperationListener3 = aVMDLCopyOperation.mListener;
        if (aVMDLCopyOperationListener3 != null) {
            if (jCopyFile != cacheInfo.mCacheSize && jCopyFile != cacheInfo.mContentLenght && jCopyFile != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("copy failed.copy error code ");
                sb3.append(jCopyFile);
                aVMDLCopyOperationListener3.onCopyComplete(false, -5, StringBuilderCache.release(sb3));
                return;
            }
            aVMDLCopyOperationListener3.onCopyComplete(true, 0, "copy success.");
        }
    }

    private void copyInternal(AVMDLCopyOperation aVMDLCopyOperation) {
        AVMDLCopyOperationListener aVMDLCopyOperationListener;
        if (aVMDLCopyOperation != null && !TextUtils.isEmpty(aVMDLCopyOperation.mFileKey) && !TextUtils.isEmpty(aVMDLCopyOperation.mDestPath)) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        int i_getIsFileCacheComplete = _getIsFileCacheComplete(j, aVMDLCopyOperation.mFileKey);
                        if (i_getIsFileCacheComplete == 1) {
                            _copyInternal(aVMDLCopyOperation);
                        } else if (i_getIsFileCacheComplete == -1) {
                            AVMDLCopyOperationListener aVMDLCopyOperationListener2 = aVMDLCopyOperation.mListener;
                            if (aVMDLCopyOperationListener2 != null) {
                                aVMDLCopyOperationListener2.onCopyComplete(false, -6, "cache file read writer failed.");
                            }
                        } else if (aVMDLCopyOperation.mForceCopyUnfinished) {
                            _copyInternal(aVMDLCopyOperation);
                        } else if (aVMDLCopyOperation.mWaitIfCaching) {
                            int i_haveRunningPlayTask = _haveRunningPlayTask(this.mHandle, aVMDLCopyOperation.mFileKey);
                            AVMDLLog.d("AVMDLDataLoader", "try download play " + aVMDLCopyOperation.mFileKey + " result: " + i_haveRunningPlayTask);
                            if (i_haveRunningPlayTask > 0) {
                                this.mWaitingCopyItem.put(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation);
                            } else {
                                AVMDLCopyOperationListener aVMDLCopyOperationListener3 = aVMDLCopyOperation.mListener;
                                if (aVMDLCopyOperationListener3 != null) {
                                    aVMDLCopyOperationListener3.onCopyComplete(false, -4, "file key not playing.");
                                }
                            }
                        } else {
                            AVMDLCopyOperationListener aVMDLCopyOperationListener4 = aVMDLCopyOperation.mListener;
                            if (aVMDLCopyOperationListener4 != null) {
                                aVMDLCopyOperationListener4.onCopyComplete(false, -3, "cache not finish.");
                            }
                        }
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "copint1", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    AVMDLCopyOperationListener aVMDLCopyOperationListener5 = aVMDLCopyOperation.mListener;
                    if (aVMDLCopyOperationListener5 != null) {
                        aVMDLCopyOperationListener5.onCopyComplete(false, -2, "medialoader not running");
                    }
                }
                return;
            } finally {
                this.mWriteLock.unlock();
            }
        }
        AVMDLLog.d("AVMDLDataLoader", "copy file invalid filekey or destpath is null");
        if (aVMDLCopyOperation != null && (aVMDLCopyOperationListener = aVMDLCopyOperation.mListener) != null) {
            aVMDLCopyOperationListener.onCopyComplete(false, -1, "invalid parameter");
        }
    }

    private void handleCopyMsg(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        if (aVMDLDataLoaderNotifyInfo != null && !TextUtils.isEmpty(aVMDLDataLoaderNotifyInfo.logInfo)) {
            int i = aVMDLDataLoaderNotifyInfo.what;
            if (i == 3 || i == 51) {
                String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length < 4) {
                    return;
                }
                long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
                long jLongValue2 = Long.valueOf(strArrSplit[1]).longValue();
                if (jLongValue2 <= 0 && aVMDLDataLoaderNotifyInfo.what != 4) {
                    return;
                }
                String str = strArrSplit[2];
                if (this.mWaitingCopyItem.containsKey(str)) {
                    final AVMDLCopyOperation aVMDLCopyOperation = this.mWaitingCopyItem.get(str);
                    if (jLongValue == jLongValue2) {
                        if (aVMDLCopyOperation != null && !TextUtils.isEmpty(aVMDLCopyOperation.mFileKey)) {
                            long jCopyFile = copyFile(aVMDLCopyOperation.mFileKey, aVMDLCopyOperation.mDestPath, aVMDLCopyOperation.mForceCopyUnfinished);
                            AVMDLCopyOperationListener aVMDLCopyOperationListener = aVMDLCopyOperation.mListener;
                            if (aVMDLCopyOperationListener != null) {
                                if (jCopyFile == 0) {
                                    aVMDLCopyOperationListener.onCopyComplete(true, 0, "copy success.");
                                    return;
                                } else {
                                    aVMDLCopyOperationListener.onCopyComplete(false, -5, "copy failed.");
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (aVMDLDataLoaderNotifyInfo.what == 51) {
                        if (_haveRunningPlayTask(this.mHandle, aVMDLCopyOperation.mFileKey) > 0) {
                            AVMDLLog.d("AVMDLDataLoader", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxF
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return AVMDLDataLoader.lambda$handleCopyMsg$0(aVMDLCopyOperation);
                                }
                            });
                            return;
                        }
                        AVMDLCopyOperationListener aVMDLCopyOperationListener2 = aVMDLCopyOperation.mListener;
                        if (aVMDLCopyOperationListener2 != null) {
                            aVMDLCopyOperationListener2.onCopyComplete(false, -3, "copy failed.");
                        }
                    }
                }
            }
        }
    }

    public static String queryComponentEncode(String str) {
        if (isSupportQueryEncode && !TextUtils.isEmpty(str)) {
            AVMDLLog.d("AVMDLDataLoader", "before encode, src: " + str);
            try {
                return _encodeUrl(str, 4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "queryComponentEncode", "java/lang/Exception", ProfileManager.VERSION);
                AVMDLLog.d("AVMDLDataLoader", "query ComponentEncode:err " + e.getMessage());
                AVMDLLog.d("AVMDLDataLoader", "query ComponentEncode:stacktrace " + e.getStackTrace());
                return null;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "queryComponentEncode", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                isSupportQueryEncode = false;
                AVMDLLog.d("AVMDLDataLoader", "query ComponentEncode:err " + e2.getMessage());
                AVMDLLog.d("AVMDLDataLoader", "query ComponentEncode:stacktrace " + e2.getStackTrace());
            }
        }
        return null;
    }

    public AVMDLFileInfo getCacheInfo(String str) {
        AVMDLFileInfo aVMDLFileInfo = null;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    String str_getStringValueByStr = _getStringValueByStr(j, str, 101);
                    if (TextUtils.isEmpty(str_getStringValueByStr)) {
                        return null;
                    }
                    String[] strArrSplit = str_getStringValueByStr.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length >= 3) {
                        AVMDLFileInfo aVMDLFileInfo2 = new AVMDLFileInfo();
                        try {
                            aVMDLFileInfo2.mFilePath = strArrSplit[2];
                            if (!TextUtils.isEmpty(strArrSplit[0])) {
                                aVMDLFileInfo2.mCacheSize = Long.valueOf(strArrSplit[0]).longValue();
                            }
                            if (!TextUtils.isEmpty(strArrSplit[1])) {
                                aVMDLFileInfo2.mContentLenght = Long.valueOf(strArrSplit[1]).longValue();
                            }
                            aVMDLFileInfo = aVMDLFileInfo2;
                        } catch (UnsatisfiedLinkError e) {
                            e = e;
                            aVMDLFileInfo = aVMDLFileInfo2;
                            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gcai", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return aVMDLFileInfo;
                        }
                    }
                }
            } finally {
                this.mReadLock.unlock();
            }
        } catch (UnsatisfiedLinkError e2) {
            e = e2;
        }
        return aVMDLFileInfo;
    }

    public long getLongValue(int i) {
        int i2;
        long j_getLongValue = -1;
        if (i != 7218 && i != 7390 && i != 9407 && i != 7402 && i != 7433) {
            if (this.mState != 1) {
                AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: -1");
                return -1L;
            }
            if (this.mConfigure == null) {
                AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: -998");
                return -998L;
            }
            this.mReadLock.lock();
            try {
                try {
                    switch (i) {
                        case 8100:
                            i2 = this.mConfigure.mLiveLoaderEnable;
                            j_getLongValue = i2;
                            break;
                        case 8101:
                            i2 = this.mConfigure.mLiveP2pAllow;
                            j_getLongValue = i2;
                            break;
                        case 8102:
                            i2 = this.mConfigure.mLiveEnableMdlProto;
                            j_getLongValue = i2;
                            break;
                        case 8103:
                            i2 = this.mConfigure.mLiveLoaderType;
                            j_getLongValue = i2;
                            break;
                        default:
                            long j = this.mHandle;
                            if (j != 0) {
                                j_getLongValue = _getLongValue(j, i);
                                break;
                            }
                            break;
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "glonva", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.mReadLock.unlock();
                AVMDLLog.d("ttmdljava", "getLongValue key: " + i + " result: " + j_getLongValue);
                return j_getLongValue;
            } catch (Throwable th) {
                this.mReadLock.unlock();
                throw th;
            }
        }
        long j2 = this.mHandle;
        if (j2 == 0) {
            return -1L;
        }
        return _getLongValue(j2, i);
    }

    public void onEventInfo(Object obj) {
        String strValueOf;
        if (this.mState == 1 && this.mLogHandler != null) {
            LoaderEventInfo loaderEventInfo = new LoaderEventInfo();
            loaderEventInfo.what = 74;
            try {
                HashMap map = (HashMap) obj;
                if (map.containsKey("what")) {
                    loaderEventInfo.what = ((Integer) map.get("what")).intValue();
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains What" + loaderEventInfo.what);
                }
                if (map.containsKey("taskType")) {
                    loaderEventInfo.taskType = ((Integer) map.get("taskType")).intValue();
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains taskType" + loaderEventInfo.taskType);
                }
                if (map.containsKey("off")) {
                    loaderEventInfo.off = ((Long) map.get("off")).longValue();
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains off" + loaderEventInfo.off);
                }
                if (map.containsKey("endOff")) {
                    loaderEventInfo.endOff = ((Long) map.get("endOff")).longValue();
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains endOff" + loaderEventInfo.endOff);
                }
                if (map.containsKey("fileHash")) {
                    loaderEventInfo.fileHash = String.valueOf(map.get("fileHash"));
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains fileHash" + loaderEventInfo.fileHash);
                }
                if (map.containsKey("bytesLoaded")) {
                    loaderEventInfo.bytesLoaded = ((Long) map.get("bytesLoaded")).longValue();
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains bytesLoaded" + loaderEventInfo.bytesLoaded);
                }
                if (!map.containsKey("headers")) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(map.get("headers"));
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] eventMap contains headers".concat(strValueOf));
                }
                if (strValueOf != "") {
                    for (String str : strValueOf.split("\r\n")) {
                        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                        loaderEventInfo.mHeaders.put(strArrSplit[0], strArrSplit[1]);
                    }
                } else {
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI] what" + loaderEventInfo.what);
                    AVMDLLog.d("AVMDLDataLoader", "[debugUI]no headers");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "onEventInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            Message messageObtainMessage = this.mLogHandler.obtainMessage();
            messageObtainMessage.what = loaderEventInfo.what;
            messageObtainMessage.obj = loaderEventInfo;
            messageObtainMessage.sendToTarget();
        }
    }

    private boolean postMessage(AVMDLDataLoaderListener aVMDLDataLoaderListener, Message message) {
        Object obj;
        AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo;
        if (message.what == 701) {
            AVMDLLog.d("ttmdljava", "receive hijack err: ");
            hijack();
            return true;
        }
        if (aVMDLDataLoaderListener != null && (obj = message.obj) != null && (aVMDLDataLoaderNotifyInfo = (AVMDLDataLoaderNotifyInfo) obj) != null) {
            aVMDLDataLoaderListener.onNotify(aVMDLDataLoaderNotifyInfo);
        }
        return true;
    }

    public void setListener(int i, AVMDLDataLoaderListener aVMDLDataLoaderListener) {
        this.mWriteLock.lock();
        if (i == 107) {
            try {
                this.mLiveListener = aVMDLDataLoaderListener;
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public static String makeTsFileKey(String str, String str2) {
        try {
            return _makeTsFileKey(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "makeTsFileKey", "java/lang/Exception", ProfileManager.VERSION);
            AVMDLLog.e("AVMDLDataLoader", O.C("makeTsFileKey failed, other reason:  ", e.getMessage()));
            return null;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "makeTsFileKey", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            AVMDLLog.e("AVMDLDataLoader", O.C("makeTsFileKey failed, native not support: ", e2.getMessage()));
            return null;
        }
    }

    private boolean postMessage(LoaderListener loaderListener, Message message) {
        Object obj;
        LoaderEventInfo loaderEventInfo;
        if (loaderListener != null && (obj = message.obj) != null && (loaderEventInfo = (LoaderEventInfo) obj) != null) {
            int i = message.what;
            if (i == 71) {
                loaderListener.onLoaderTaskStart(loaderEventInfo);
                AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventStart");
            } else {
                if (i == 72) {
                    loaderListener.onLoaderTaskCancel(loaderEventInfo);
                    AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventCancel");
                    return true;
                }
                if (i == 73) {
                    loaderListener.onLoaderTaskCompleted(loaderEventInfo);
                    AVMDLLog.d("ttmdljava", "receive eventLog KeyIsLoaderEventCompleted");
                    return true;
                }
                AVMDLLog.d("ttmdljava", "receive eventLog fail");
                return true;
            }
        }
        return true;
    }

    public void cleanSpecifiedCacheDir(String str, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _cleanSpecifiedCacheDir(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "cle1spe2cadir", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long getLongValueByStr(String str, int i) {
        long j_getLongValueByStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStr = _getLongValueByStr(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getLongValueByStr", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStr;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public String getStringValueByStr(String str, int i) {
        String str_getStringValueByStr = null;
        if (this.mState != 1) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValueByStr = _getStringValueByStr(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getStringValueByStr", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return str_getStringValueByStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void makeFileAutoDeleteFlag(String str, int i) {
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _makeFileAutoDeleteFlag(j, str, i);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "makeFileAutoDeleteFlag", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preConnectByHost(String str, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                _preConnectByHost(this.mHandle, str, i);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "preConnectByHost", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void preloadResource(String str, long j) {
        if (this.mState == 1 && !TextUtils.isEmpty(str) && j != 0) {
            this.mWriteLock.lock();
            try {
                try {
                    long j2 = this.mHandle;
                    if (j2 != 0) {
                        _preloadResource(j2, str, j);
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "preres2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void setBackUpIp(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            IPCache.getInstance().putBackUpIp(str, new AVMDLDNSInfo(11, str, str2, 0L, (String) null, -1));
        }
    }

    public void setIntValue(int i, int i2) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _setIntValue(j, i, i2);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "seint3va", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public void setStringValue(int i, String str) {
        if (TextUtils.isEmpty(str) || this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    _setStringValue(j, i, str);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "sestrva", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long tryToClearAndGetCachesByUsedTime(long j, boolean z) {
        long j_clearAndGetCachesByUsedTime = 0;
        int i = 1;
        if (this.mState != 1) {
            return 0L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    if (!z) {
                        i = 0;
                    }
                    j_clearAndGetCachesByUsedTime = _clearAndGetCachesByUsedTime(j2, j, i);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "trtcleandgcac2buse2ti", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
            return j_clearAndGetCachesByUsedTime;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    private String createFilePathBaseDir(String str, String str2) {
        String strRelease;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (str.charAt(str.length() - 1) == '/') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("/");
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (!TextUtils.isEmpty(strRelease)) {
                File file = new File(strRelease);
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            return strRelease;
        }
        return null;
    }

    public static void initByteMediaNetEnv(Context context, ClassLoader classLoader) {
        synchronized (AVMDLDataLoader.class) {
            if (mIsByteMediaNetInit.booleanValue()) {
                return;
            }
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.transport.ContextUtils");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("initApplicationContext", Context.class);
                    method.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{context});
                }
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.transport.JNIUtils");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null) {
                    Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("setClassLoader", ClassLoader.class);
                    method2.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{classLoader});
                }
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null) {
                    mIsByteMediaNetInit = Boolean.TRUE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.mediakit.medialoader.AVMDLDataLoader", "initByteMediaNetEnv", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void addDataSource(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AVMDLLog.d("AVMDLDataLoader", "addDataSource: id: " + i + ", queyr: " + str);
        this.mWriteLock.lock();
        try {
            _addDataSource(this.mHandle, i, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "addDataSource", "java/lang/Exception", ProfileManager.VERSION);
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "addDataSource", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
        this.mWriteLock.unlock();
    }

    public long getCacheSize(String str, String str2) {
        long j_getLongValueByStrStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStrStr = _getLongValueByStrStr(j, str, str2, 103);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gcasi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStrStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public MDLDownloader getDownloader(int i, MDLDownloaderCallback mDLDownloaderCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDownloader bid: ");
        sb.append(i);
        AVMDLLog.d("AVMDLDataLoader", StringBuilderCache.release(sb));
        if (this.mMDLDownloaderMap.containsKey(Integer.valueOf(i))) {
            AVMDLLog.d("AVMDLDataLoader", "mMDLDownloaderMap.get(bid) but no init");
            return this.mMDLDownloaderMap.get(Integer.valueOf(i));
        }
        MDLDownloader mDLDownloader = new MDLDownloader();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("InitDownloader downloader: ");
        sb2.append(mDLDownloader);
        AVMDLLog.d("AVMDLDataLoader", StringBuilderCache.release(sb2));
        mDLDownloader.Init(i, "", mDLDownloaderCallback);
        this.mMDLDownloaderMap.put(Integer.valueOf(i), mDLDownloader);
        return mDLDownloader;
    }

    public long getMissReason(String str, String str2) {
        long j_getLongValueByStrStr = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_getLongValueByStrStr = _getLongValueByStrStr(j, str, str2, 112);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gmis1rea3", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getLongValueByStrStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public String getStringCacheInfo(String str, String str2) {
        String str_getStringValueByStrStr = null;
        if (this.mState != 1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        this.mReadLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    str_getStringValueByStrStr = _getStringValueByStrStr(j, str, str2, 101);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "getStringCacheInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return str_getStringValueByStrStr;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void setLongValue(int i, long j) {
        if (i == 7432) {
            long j2 = this.mHandle;
            if (j2 != 0) {
                _setInt64Value(j2, i, j);
                return;
            }
            return;
        }
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j3 = this.mHandle;
                if (j3 != 0) {
                    _setInt64Value(j3, i, j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "selonva", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized int init(boolean r9, boolean r10) {
        /*
            java.lang.String r8 = "other exception when loading avmdl library: "
            java.lang.String r7 = "Can't load avmdl library: "
            java.lang.Class<com.ss.mediakit.medialoader.AVMDLDataLoader> r6 = com.ss.mediakit.medialoader.AVMDLDataLoader.class
            monitor-enter(r6)
            boolean r0 = com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded     // Catch: java.lang.Throwable -> L8e
            r5 = 0
            if (r0 == 0) goto Le
            monitor-exit(r6)
            return r5
        Le:
            com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded = r9     // Catch: java.lang.Throwable -> L8e
            boolean r0 = com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded     // Catch: java.lang.Throwable -> L8e
            if (r0 != 0) goto L85
            X.C0HT0.LIZ()     // Catch: java.lang.Throwable -> L8e
            com.ss.mediakit.vcnlib.VcnlibloadWrapper.tryLoadVcnlib()     // Catch: java.lang.Throwable -> L8e
            loadAVMDLBaseLibrary()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "avmdlv2"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L26 java.lang.UnsatisfiedLinkError -> L41
            r0 = 1
            com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded = r0     // Catch: java.lang.Throwable -> L26 java.lang.UnsatisfiedLinkError -> L41
            goto L5b
        L26:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.medialoader.AVMDLDataLoader"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8e
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L8e
            r0.append(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L8e
            com.ss.mediakit.medialoader.AVMDLDataLoader.mLoadFailMsg = r0     // Catch: java.lang.Throwable -> L8e
            goto L5b
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.medialoader.AVMDLDataLoader"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/UnsatisfiedLinkError"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8e
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L8e
            r0.append(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L8e
            com.ss.mediakit.medialoader.AVMDLDataLoader.mLoadFailMsg = r0     // Catch: java.lang.Throwable -> L8e
        L5b:
            com.ss.mediakit.vcnlib.VcnlibloadWrapper.tryLoadVcnverifylib()     // Catch: java.lang.Throwable -> L8e
            if (r10 == 0) goto L7f
            java.lang.String r0 = "avmdlp2pv2"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L66 java.lang.UnsatisfiedLinkError -> L73
            goto L7f
        L66:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.medialoader.AVMDLDataLoader"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8e
            goto L7f
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.mediakit.medialoader.AVMDLDataLoader"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/UnsatisfiedLinkError"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8e
        L7f:
            tryLoadTTNetLoaderPlugin()     // Catch: java.lang.Throwable -> L8e
            tryLoadByteMediaNetLoaderPlugin()     // Catch: java.lang.Throwable -> L8e
        L85:
            boolean r0 = com.ss.mediakit.medialoader.AVMDLDataLoader.mIsLibraryLoaded     // Catch: java.lang.Throwable -> L8e
            if (r0 != 0) goto L8c
            monitor-exit(r6)
            r0 = -1
            return r0
        L8c:
            monitor-exit(r6)
            return r5
        L8e:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.init(boolean, boolean):int");
    }

    public long copyFile(String str, String str2) {
        long j_copyFile = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_copyFile = _copyFile64(j, str, str2);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "copfi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                long j2 = this.mHandle;
                if (j2 != 0) {
                    try {
                        j_copyFile = _copyFile(j2, str, str2);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "copfi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_copyFile;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getInt64Value(int r4, long r5) {
        /*
            r3 = this;
            r0 = 8003(0x1f43, float:1.1215E-41)
            java.lang.String r2 = "ttmdljava"
            if (r4 == r0) goto L58
            r0 = 8004(0x1f44, float:1.1216E-41)
            if (r4 == r0) goto L58
            switch(r4) {
                case 11007: goto L53;
                case 11008: goto L4e;
                case 11009: goto L44;
                case 11010: goto L34;
                case 11011: goto L29;
                default: goto Ld;
            }
        Ld:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInt64Value code: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " defaultValue: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.mediakit.medialoader.AVMDLLog.d(r2, r0)
            return r5
        L29:
            android.content.Context r0 = getApplicationContext()
            boolean r0 = com.ss.mediakit.utils.AVMDLDeviceUtil.isOverHeat(r0)
            if (r0 == 0) goto L41
            goto L3e
        L34:
            android.content.Context r0 = getApplicationContext()
            boolean r0 = com.ss.mediakit.utils.AVMDLDeviceUtil.isPowerSaveMode(r0)
            if (r0 == 0) goto L41
        L3e:
            r5 = 1
            goto Ld
        L41:
            r5 = 0
            goto Ld
        L44:
            android.content.Context r0 = getApplicationContext()
            int r0 = com.ss.mediakit.utils.AVMDLDeviceUtil.getBatteryPercentage(r0)
            long r5 = (long) r0
            goto Ld
        L4e:
            long r5 = com.ss.mediakit.utils.AVMDLDeviceUtil.getTotalFreeStorageKB()
            goto Ld
        L53:
            long r5 = com.ss.mediakit.utils.AVMDLDeviceUtil.getTotalStorageSpaceKB()
            goto Ld
        L58:
            com.ss.mediakit.medialoader.AVMDLDataLoaderListener r0 = r3.mLiveListener
            if (r0 == 0) goto L61
            long r0 = r0.getInt64Value(r4, r5)
            return r0
        L61:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInt64Value mLiveListener is nullptr, code: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.mediakit.medialoader.AVMDLLog.e(r2, r0)
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.getInt64Value(int, long):long");
    }

    public void preloadResource(String str, int i) {
        if (this.mState == 1 && !TextUtils.isEmpty(str) && i != 0) {
            this.mWriteLock.lock();
            try {
                try {
                    long j = this.mHandle;
                    if (j != 0) {
                        _preloadResource(j, str, i);
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "preres2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public void onLogInfo(int i, int i2, String str) throws JSONException {
        onLogInfo(i, i2, -1, str);
    }

    public void onNotify(int i, long j, int i2) {
        if (this.mState == 1 && this.mHandler != null) {
            AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo = new AVMDLDataLoaderNotifyInfo();
            aVMDLDataLoaderNotifyInfo.what = i;
            aVMDLDataLoaderNotifyInfo.parameter = j;
            aVMDLDataLoaderNotifyInfo.code = i2;
            Message messageObtainMessage = this.mHandler.obtainMessage();
            messageObtainMessage.obj = aVMDLDataLoaderNotifyInfo;
            messageObtainMessage.what = i;
            messageObtainMessage.sendToTarget();
        }
    }

    public void setInt64ValueByStrKey(int i, String str, long j) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    _setInt64ValueByStrKey(j2, i, str, j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "setInt64ValueByStrKey", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    private double testFileIO(String str, int i, RandomAccessFile randomAccessFile) throws InterruptedException, IOException {
        if (TextUtils.isEmpty(str)) {
            return -1.0d;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        randomAccessFile.seek(i);
        byte[] bArr = new byte[4096];
        int i2 = 0;
        do {
            Thread.sleep(5);
            randomAccessFile.write(bArr, 0, 1024);
            i2++;
        } while (i2 < 200);
        long jCurrentTimeMillis2 = ((System.currentTimeMillis() - jCurrentTimeMillis) - 1000) + 0;
        if (jCurrentTimeMillis2 <= 0) {
            return -1.0d;
        }
        AVMDLLog.d("BENCHMARKIO", String.format(Locale.US, "size:%d costtime:%d", 819200, Long.valueOf(jCurrentTimeMillis2)));
        return 819200 / jCurrentTimeMillis2;
    }

    public long copyFile(String str, String str2, String str3) {
        long j_copyFileWithCustomDir = -1;
        if (this.mState != 1) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    j_copyFileWithCustomDir = _copyFileWithCustomDir64(j, str, str2, str3);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "copfi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                long j2 = this.mHandle;
                if (j2 != 0) {
                    try {
                        j_copyFileWithCustomDir = _copyFileWithCustomDir(j2, str, str2, str3);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "copfi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_copyFileWithCustomDir;
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public long getContinueCacheSize(String str, int i, long j) {
        long j_getContinueCacheSize = -1;
        if (this.mState != 1 || TextUtils.isEmpty(str)) {
            return -1L;
        }
        this.mReadLock.lock();
        try {
            try {
                long j2 = this.mHandle;
                if (j2 != 0) {
                    j_getContinueCacheSize = _getContinueCacheSize(j2, str, i, j);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "gcon20casi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return j_getContinueCacheSize;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void preloadResource(String str, long j, long j2) {
        if (this.mState == 1 && !TextUtils.isEmpty(str) && j2 != 0) {
            this.mWriteLock.lock();
            try {
                try {
                    long j3 = this.mHandle;
                    if (j3 != 0) {
                        _preloadResourceWithOffset(j3, str, j, j2);
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "preres2", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    public String getStringValueByStrkey(int i, long j, String str) {
        if (this.mState != 1) {
            return null;
        }
        if (i != 1503) {
            if (i != 1506 && i != 1509) {
                if (i != 3512) {
                    if (i != 11012) {
                        if ((i == 6401 || i == 6402) && this.mVodListener != null && !TextUtils.isEmpty(str)) {
                            String stringValue = this.mVodListener.getStringValue(i, j, str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("what:");
                            sb.append(i);
                            sb.append(", code:");
                            sb.append(j);
                            sb.append(", key3");
                            sb.append(str);
                            sb.append(", result:");
                            sb.append(stringValue);
                            AVMDLLog.d("ttmdljava", StringBuilderCache.release(sb));
                            return stringValue;
                        }
                    } else {
                        return AVMDLDeviceUtil.getDeviceModel();
                    }
                } else {
                    return getProxyUrl();
                }
            } else if (this.mVodListener != null && !TextUtils.isEmpty(str)) {
                return this.mVodListener.getStringValue(i, j, str);
            }
        } else if (this.mVodListener != null && !TextUtils.isEmpty(str)) {
            return this.mVodListener.getCheckSumInfo(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0069 A[Catch: all -> 0x0104, TryCatch #2 {, blocks: (B:4:0x0003, B:8:0x000a, B:12:0x0019, B:16:0x0024, B:20:0x002f, B:22:0x0043, B:24:0x004e, B:26:0x0057, B:29:0x0069, B:36:0x00b2, B:43:0x00d6, B:40:0x00be, B:42:0x00cb, B:46:0x00e3, B:48:0x00f0, B:33:0x0076, B:35:0x0095, B:28:0x005e, B:49:0x00fb, B:31:0x006d, B:38:0x00b7, B:44:0x00dc), top: B:59:0x0003, inners: #3, #4, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized int init(boolean r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.init(boolean, boolean, boolean):int");
    }

    public long copyFile(String str, String str2, boolean z) {
        long jCopyFile;
        int i;
        long j_copyFileWithForceFlag64;
        int i2;
        if (this.mState != 1) {
            return -1L;
        }
        this.mWriteLock.lock();
        try {
            try {
                long j = this.mHandle;
                if (j != 0) {
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    j_copyFileWithForceFlag64 = _copyFileWithForceFlag64(j, str, str2, i2);
                } else {
                    j_copyFileWithForceFlag64 = -1;
                }
                this.mWriteLock.unlock();
                return j_copyFileWithForceFlag64;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "copfi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                long j2 = this.mHandle;
                if (j2 != 0) {
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    try {
                        jCopyFile = _copyFileWithForceFlag(j2, str, str2, i);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.mediakit.medialoader.AVMDLDataLoader", "copfi", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        jCopyFile = -1;
                        if (!z) {
                            jCopyFile = copyFile(str, str2);
                        }
                    }
                } else {
                    jCopyFile = -1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.mWriteLock.unlock();
                return jCopyFile;
            }
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public void preloadGroupResource(String str, String str2, long j, long j2) {
        if (this.mState == 1 && !TextUtils.isEmpty(str2) && j2 != 0) {
            this.mWriteLock.lock();
            try {
                try {
                    long j3 = this.mHandle;
                    if (j3 != 0) {
                        _preloadGroupResource(j3, str, str2, j, j2);
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "preloadGroupResource", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                this.mWriteLock.unlock();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLogInfo(int r15, int r16, int r17, java.lang.String r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.medialoader.AVMDLDataLoader.onLogInfo(int, int, int, java.lang.String):void");
    }

    public void updateDNSInfo(String str, String str2, long j, String str3, int i) {
        if (this.mState != 1) {
            return;
        }
        this.mWriteLock.lock();
        try {
            try {
                _updateDNSInfo(this.mHandle, str, str2, j, str3, i);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "updateDNSInfo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.mWriteLock.unlock();
        }
    }

    public synchronized void onTaskEvent(int i, String str, int i2, int i3, String str2) {
        JSONObject jSONObject;
        if (this.mTaskListener == null) {
            return;
        }
        if (!AVMDLTaskEventID.taskTypeIsValid(i2)) {
            return;
        }
        if (!AVMDLTaskEventID.eventTypeIsValid(i3)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "onTaskEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.mTaskListener.onTaskEventNotify(i, str, i2, i3, jSONObject);
            return;
        }
        jSONObject = null;
        this.mTaskListener.onTaskEventNotify(i, str, i2, i3, jSONObject);
        return;
    }

    public int writeDataToFile(String str, long j, long j2, int i, byte[] bArr) {
        int i_writeDataToFile;
        if (this.mState != 1) {
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start write data to file filekey:");
        sb.append(str);
        sb.append(" off:");
        sb.append(j2);
        sb.append(" length:");
        sb.append(i);
        AVMDLLog.d("AVMDLDataLoader", StringBuilderCache.release(sb));
        this.mWriteLock.lock();
        try {
            try {
            } finally {
                this.mWriteLock.unlock();
            }
        } catch (Exception e) {
            e = e;
        } catch (UnsatisfiedLinkError e2) {
            e = e2;
        }
        try {
            i_writeDataToFile = _writeDataToFile(this.mHandle, str, j, j2, i, bArr);
        } catch (Exception e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "writeDataToFile", "java/lang/Exception", ProfileManager.VERSION);
            this.mWriteLock.unlock();
            i_writeDataToFile = -3;
            AVMDLLog.d("AVMDLDataLoader", "end write data to file filekey:" + str + " off:" + j2 + " length:" + i);
            return i_writeDataToFile;
        } catch (UnsatisfiedLinkError e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoader", "writeDataToFile", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            this.mWriteLock.unlock();
            i_writeDataToFile = -2;
            AVMDLLog.d("AVMDLDataLoader", "end write data to file filekey:" + str + " off:" + j2 + " length:" + i);
            return i_writeDataToFile;
        }
        AVMDLLog.d("AVMDLDataLoader", "end write data to file filekey:" + str + " off:" + j2 + " length:" + i);
        return i_writeDataToFile;
    }
}
