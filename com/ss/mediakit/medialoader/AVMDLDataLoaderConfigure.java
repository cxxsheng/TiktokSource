package com.ss.mediakit.medialoader;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class AVMDLDataLoaderConfigure {
    public int mAccessCheckLevel;
    public int mAlogEnable;
    public String mAppInfo;
    public String mBusinessDirControlConfigStr;
    public int mByteMediaNetLoaderCronetBufSizeKB;
    public String mCacheDir;
    public String mCacheDirListsStr;
    public int mCheckCacheDir;
    public int mCheckContentTypeMethod;
    public int mCheckPreloadLevel;
    public int mCheckSumLevel;
    public int mCloseLocalServer;
    public int mCloseThreadPool;
    public long mConnectPoolStragetyValue;
    public int mControlCDNRangeType;
    public String mCustomUA;
    public int mDNSMainType;
    public int mDevDiskSizeMB;
    public int mDevMemorySizeMB;
    public int mDeviceScoreEx;
    public int mDisableRecentCache;
    public String mDmDomain;
    public String mDomains;
    public int mDownLogMaxSize;
    public String mDownloadDir;
    public String mDynamicPreconnectConfigStr;
    public int mEnableBenchMarkIOSpeed;
    public int mEnableCacheReqRange;
    public int mEnableCellularUp;
    public int mEnableCustomDirSearchAllPath;
    public int mEnableDownloaderLog;
    public int mEnableDynamicTimeout;
    public int mEnableEarlyData;
    public int mEnableEnginePortrait;
    public int mEnableEventInfo;
    public int mEnableExternDNS;
    public int mEnableFileCacheV2;
    public int mEnableFileMutexOptimize;
    public int mEnableFileRingBuffer;
    public int mEnableIOManager;
    public int mEnableIpBucket;
    public int mEnableLazyBufferpool;
    public int mEnableLoaderLogExtractUrls;
    public int mEnableLoaderPreempt;
    public int mEnableLoaderSeek;
    public int mEnableMaxCacheAgeForAllDir;
    public int mEnableMissReason;
    public int mEnableMultiDownloadPath;
    public int mEnableNetScheduler;
    public int mEnableNetworkChangeNotify;
    public int mEnableNewBufferpool;
    public int mEnableOkHttpLoader;
    public int mEnableOptimizeRange;
    public int mEnableP2PPreDown;
    public int mEnableP2pUpload;
    public int mEnablePcdnAuto;
    public int mEnablePlayInfoCache;
    public int mEnablePlayLog;
    public int mEnablePreconnect;
    public int mEnablePreloadReUse;
    public int mEnableReportTaskLog;
    public int mEnableSessionReuse;
    public int mEnableSocketReuse;
    public int mEnableSpeedEngine;
    public int mEnableSpeedPredict;
    public int mEnableSpeedReport;
    public int mEnableStorageModule;
    public int mEnableSyncDnsForPcdn;
    public int mEnableTTNetLoader;
    public int mEnableTTQuicHeLoader;
    public int mEnableTTQuicHeLoaderCheckWithNetworkType;
    public int mEnableThreadPoolCheckIdle;
    public int mEnableTraceIdPreloadLog;
    public int mEnableUseFileExtendLoaderBuffer;
    public int mEnableUseGroupId;
    public int mEnableUseOriginalUrl;
    public int mEnableWaitNetReachable;
    public int mEncryptVersion;
    public String mEnginePortraitStr;
    public int mErrorStateTrustTime;
    public String mFileKeyRule;
    public int mFileManagerInterval;
    public String mFileRingBufferOptStr;
    public int mFirstRangeLeftThreshold;
    public int mForbidByPassCookie;
    public String mForesightDomain;
    public int mGetCookieTokenLevel;
    public int mGlobalSpeedSampleInterval;
    public int mHlsTsFileKeyGenerateType;
    public int mIgnorePlayInfo;
    public int mIgnoreTextSpeedTest;
    public int mIsAllowTryTheLastUrl;
    public int mIsCloseFileCache;
    public String mKeyDomain;
    public String mKeyToken;
    public String mLiveContainerString;
    public int mLiveEnableMdlProto;
    public int mLiveLoaderEnable;
    public int mLiveMobileDownloadAllow;
    public int mLiveMobileUploadAllow;
    public int mLiveP2pAllow;
    public String mLoaderFactoryDir;
    public int mLoaderType;
    public int mMainToBackUpDelayedTime;
    public int mMaxAliveHostNum;
    public int mMaxCacheSize;
    public long mMaxCacheSize64;
    public int mMaxFileMemCacheNum;
    public int mMaxFileMemCacheSize;
    public int mMaxIpCountEachDomain;
    public int mMaxIpNum;
    public int mMaxLoaderLogNum;
    public int mMaxSocketReuseCount;
    public String mMdlExtensionOptsStr;
    public String mMdlTTQuicHeOptsStr;
    public int mMinAllowSpeed;
    public long mMonitorMinAllowLoadSize;
    public long mMonitorTimeInternal;
    public String mN80OptsStr;
    public String mNetCacheDir;
    public int mNetSChedulerBlockDurationMs;
    public int mNetSchedulerBlockAllNetErr;
    public int mNetSchedulerBlockErrCount;
    public int mNetSchedulerBlockHostIpErrCount;
    public String mNetSchedulerConfigStr;
    public int mNetUnreachableStopRetry;
    public int mNetUnreachableTimeout;
    public int mNewBufferPoolBlockSize;
    public int mNewBufferPoolGrowBlockCount;
    public int mNewBufferPoolResidentSize;
    public int mNextDownloadThreshold;
    public int mNonBlockRangeMaxSizeKB;
    public int mNonBlockRangeMode;
    public int mOnlyUseCdn;
    public int mOpenTimeOut;
    public String mP2PConfigStr;
    public String mP2PCostTag;
    public long mP2PStragetyLevel;
    public String mPrecisePreloadConfigStr;
    public String mProtectCacheDirsStr;
    public int mRWTimeOut;
    public int mSessionCacheInterval;
    public String mSettingsDomain;
    public int mSkipCDNBeforeExpiredSec;
    public int mSocketRecvBufferSize;
    public String mSocketTraingCenterConfigStr;
    public int mSpeedCoefficientValue;
    public String mSpeedEngineSetting;
    public int mSpeedSampleInterval;
    public int mStoIoWriteLimitKBTh1;
    public int mStoIoWriteLimitKBTh2;
    public int mStoMaxIdleTimeSec;
    public int mStoPlayDldWinSizeKBLS;
    public int mStoPlayDldWinSizeKBNM;
    public int mStoRingBufferSizeKB;
    public String mStoStrategyConfig;
    public int mTTNetLoaderCronetBufSizeKB;
    public String mTTquicheCacheDir;
    public String mTemporaryOptStr;
    public int mThreadPoolMinCount;
    public int mThreadPoolTTLSecond;
    public int mThreadStackSizeLevel;
    public int mTryCount;
    public int mUpdateCacheFileInternal;
    public int mUseNewSpeedTestForSingle;
    public String mVdpABTestId;
    public String mVdpExtGlobalInfo;
    public String mVdpGroupId;
    public int mMaxIPV6Num = UserPublishActiveness.INVALID_VALUE;
    public int mMaxIPV4Num = UserPublishActiveness.INVALID_VALUE;
    public int mP2PPreDownPeerCount = 5;
    public int mP2PFirstRangeLoaderType = 1;
    public int mPreloadInfoRecordMaxCnt = 20;
    public int mLoaderFactoryMaxCacheSize = 209715200;
    public int mLoaderFactoryMaxMemorySize = 5242880;
    public int mPreloadParallelNum = 1;
    public int mMaxCacheAge = 1209600;
    public int mPreloadStrategy = 1;
    public int mPreloadWaitListType = 1;
    public int mSocketIdleTimeOut = 120;
    public int mDNSBackType = 2;
    public int mTestSpeedTypeVersion = 1;
    public int mDefaultExpiredTime = 120;
    public int mAppID = -1;
    public int mSocketSendBufferKB = -1;
    public int mRingBufferSizeKB = -1;
    public int mFileExtendSizeKB = 8192;
    public int mLiveLoaderType = 10000;
    public int mLiveWatchDurationThreshold = 20000;
    public int mLiveCacheThresholdHttpToP2p = 3500;
    public int mLiveCacheThresholdP2pToHttp = 1000;
    public int mLiveMaxTrySwitchP2pTimes = 3;
    public int mLiveWaitP2pReadyThreshold = 60000;
    public int mLiveRecvDataTimeout = 5000;
    public int mPreconnectNum = 3;
    public int mMaxTlsVersion = 2;
    public int mXYLibValue = -1;
    public int mWriteFileNotifyIntervalMS = LivePhotoEditExperiments.DEFAULT;
    public int mSessionTimeout = 3600;
    public int mSocketInitialTimeout = 3;
    public int mEnableOwnVDPPreloadNotify = 1;
    public int mEnableByteMediaNetLoader = 0;

    public static AVMDLDataLoaderConfigure getDefaultonfigure() {
        return new AVMDLDataLoaderConfigure(314572800, 5, 5, 0, null);
    }

    public void ParseJsonConfig() {
        try {
            if (this.mLiveContainerString != null) {
                JSONObject jSONObject = new JSONObject(this.mLiveContainerString);
                if (!jSONObject.isNull("enable_mdl_proto")) {
                    this.mLiveEnableMdlProto = JSONObjectProtectorUtils.getInt(jSONObject, "enable_mdl_proto");
                    AVMDLLog.w("ttmn", "mdl live json enable_mdl_proto:" + this.mLiveEnableMdlProto);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.medialoader.AVMDLDataLoaderConfigure", "ParseJsonConfig", "java/lang/Exception", ProfileManager.VERSION);
            AVMDLLog.e("ttmn", "parse json config fail:" + e.toString());
        }
    }

    public void setProtectCacheDirs(String[] strArr) {
        if (strArr.length == 0) {
            return;
        }
        this.mProtectCacheDirsStr = null;
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                if (this.mProtectCacheDirsStr == null) {
                    this.mProtectCacheDirsStr = strArr[i];
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.mProtectCacheDirsStr);
                    sb.append("|");
                    sb.append(strArr[i]);
                    this.mProtectCacheDirsStr = StringBuilderCache.release(sb);
                }
            }
        }
        if (TextUtils.isEmpty(this.mProtectCacheDirsStr)) {
            AVMDLLog.e("AVMDLDataLoaderConfigure", "protect cache dir list str is null");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("protect cache dir list str is:");
        sb2.append(this.mProtectCacheDirsStr);
        AVMDLLog.d("AVMDLDataLoaderConfigure", StringBuilderCache.release(sb2));
    }

    public void setCacheInfoList(String[] strArr, long[] jArr) {
        if (strArr.length != 0 && jArr.length != 0 && strArr.length == jArr.length) {
            this.mCacheDirListsStr = null;
            for (int i = 0; i < strArr.length; i++) {
                if (!TextUtils.isEmpty(strArr[i])) {
                    if (this.mCacheDirListsStr == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strArr[i]);
                        sb.append("$");
                        sb.append(Long.toString(jArr[i]));
                        this.mCacheDirListsStr = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.mCacheDirListsStr);
                        sb2.append("|");
                        sb2.append(strArr[i]);
                        sb2.append("$");
                        sb2.append(Long.toString(jArr[i]));
                        this.mCacheDirListsStr = StringBuilderCache.release(sb2);
                    }
                }
            }
            if (TextUtils.isEmpty(this.mCacheDirListsStr)) {
                AVMDLLog.e("AVMDLDataLoaderConfigure", "cache dir list str is null");
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cache dir list str is:");
            sb3.append(this.mCacheDirListsStr);
            AVMDLLog.d("AVMDLDataLoaderConfigure", StringBuilderCache.release(sb3));
        }
    }

    public AVMDLDataLoaderConfigure(int i, int i2, int i3, int i4, String str) {
        this.mMaxCacheSize = i;
        this.mOpenTimeOut = i2;
        this.mRWTimeOut = i3;
        this.mTryCount = i4;
        this.mCacheDir = str;
    }
}
