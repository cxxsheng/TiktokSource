package com.ss.ttvideoengine;

import O.O;
import X.C0HKT;
import X.C0IMH;
import X.C0IMZ;
import X.C0IN3;
import X.C0INN;
import X.C0IOO;
import X.C0IOS;
import X.C0IOV;
import X.C0IQ1;
import X.C0IT3;
import X.C13R5;
import X.C13RB;
import X.C13RM;
import X.C13RY;
import X.C13RZ;
import X.C13SM;
import X.C1A9R;
import X.C1GP2;
import X.C1GP3;
import X.C20040413Mp;
import X.C20052813Rj;
import X.C20052913Rk;
import X.C21716319s6;
import X.C21717019sD;
import X.C21717719sK;
import X.C2178831A8w;
import X.C2178841A8x;
import X.C2181731AKa;
import X.C2370591HkE;
import X.C2371481Hlf;
import X.C2378241HwZ;
import X.C2378531Hx2;
import X.C2378541Hx3;
import X.C2378551Hx4;
import X.C2378561Hx5;
import X.C2378571Hx6;
import X.C2378591Hx8;
import X.C2378601Hx9;
import X.C2378621HxB;
import X.C2378631HxC;
import X.C434510Gu6;
import X.C437510Gyw;
import X.C445690HSy;
import X.C468760IJr;
import X.C468950IKk;
import X.C469540IMr;
import X.C469550IMs;
import X.C469810INs;
import X.C469890IOa;
import X.C470050IOq;
import X.C559601zz;
import X.InterfaceC445700HSz;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.cacheModule.CacheModule;
import com.bytedance.vcloud.cacheModule.PlayTaskKeyManager;
import com.bytedance.vcloud.cacheModule.PlaylistDownloader;
import com.bytedance.vcloud.cacheModule.PlaylistDownloaderManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoader;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderManager;
import com.bytedance.vcloud.vctrace.VCTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLDataLoaderListener;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.mediakit.medialoader.AVMDLStartCompleteListener;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.DataLoaderListener;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class DataLoaderHelper implements AVMDLDataLoaderListener, AVMDLStartCompleteListener, C0INN {
    public static final int LJJLIL = PlayerSettingCenter.getLimitProxyUrlLength();
    public final C2378571Hx6 LIZ;
    public C0IMH LIZIZ;
    public volatile int LIZJ;
    public final C2378551Hx4 LIZLLL;
    public final C2378551Hx4 LJ;
    public final C2378551Hx4 LJFF;
    public final C2378551Hx4 LJI;
    public final HashMap<String, ArrayList<WeakReference<TTVideoEngine>>> LJII;
    public final ReentrantLock LJIIIIZZ;
    public AVMDLDataLoader LJIIIZ;
    public AVMDLDataLoaderConfigure LJIIJ;
    public final C2371481Hlf LJIIJJI;
    public Context LJIIL;
    public ClassLoader LJIILIIL;
    public final C469540IMr LJIILJJIL;
    public String LJIILL;
    public C2378621HxB LJIILLIIL;
    public C1A9R LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public boolean LJIL;
    public int LJJ;
    public boolean LJJI;
    public final C20040413Mp LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public C0IOO LJJIIJ;
    public WeakReference<InterfaceC445700HSz> LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public boolean LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public boolean LJJIJIL;
    public int LJJIJL;
    public boolean LJJIJLIJ;
    public C469810INs LJJIL;
    public int LJJIZ;
    public int LJJJ;
    public int LJJJI;
    public int LJJJIL;
    public int LJJJJ;
    public int LJJJJI;
    public int LJJJJIZL;
    public int LJJJJJ;
    public int LJJJJJL;
    public boolean LJJJJL;
    public final C2378561Hx5 LJJJJLI;
    public int LJJJJLL;
    public int LJJJJZ;
    public int LJJJJZI;
    public int LJJJLIIL;
    public boolean LJJJLL;
    public int LJJJLZIJ;
    public int LJJJZ;
    public int LJJL;
    public int LJJLI;
    public final ArrayList<Integer> LJJLIIIIJ;
    public int LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public volatile boolean LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public final CountDownLatch LJJLIIIJL;
    public int LJJLIIIJLJLI;
    public final Object LJJLIIIJLLLLLLLZ;
    public final Map<String, C13SM> LJJLIIJ;

    /* loaded from: classes36.dex */
    public class DataLoaderCacheInfo {
        public long mCacheSizeFromZero;
        public String mLocalFilePath;
        public long mMediaSize;
    }

    /* loaded from: classes36.dex */
    public class DataLoaderTaskProgressInfo {
        public VideoInfo LIZ;
        public int LIZIZ;
        public long mCacheSizeFromZero;
        public String mKey;
        public String mLocalFilePath;
        public long mMediaSize;
        public Resolution mResolution = Resolution.Undefine;
        public String mVideoId;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final long getInt64Value(int i, long j) {
        return 0L;
    }

    public static DataLoaderHelper LJJJIL() {
        return C0IQ1.LIZ;
    }

    public final void LJJLIIIJLJLI(int i, int i2) {
        this.LJJIFFI.LIZJ(1);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("DataLoaderHelper", "setIntValue key = " + i + ", value = " + i2);
        }
        try {
            try {
                if (i == 1) {
                    this.LJIIJ.mMaxCacheSize = i2;
                } else if (i == 2) {
                    this.LJIIJ.mRWTimeOut = i2;
                } else if (i == 3) {
                    this.LJIIJ.mOpenTimeOut = i2;
                } else if (i == 4) {
                    this.LJIIJ.mTryCount = i2;
                } else if (i == 5) {
                    this.LJIIJ.mLoaderType = i2;
                } else if (i == 7) {
                    this.LJIIJ.mEnableExternDNS = i2;
                } else if (i == 8) {
                    this.LJIIJ.mEnableSocketReuse = i2;
                } else if (i == 9) {
                    this.LJIIJ.mSocketIdleTimeOut = i2;
                } else if (i == 55) {
                    this.LJIIJ.mMaxCacheAge = i2;
                } else if (i == 56) {
                    this.LJIIJ.mEnableMaxCacheAgeForAllDir = i2;
                } else if (i == 60) {
                    this.LJIIJ.mEnablePreloadReUse = i2;
                } else if (i == 61) {
                    this.LJJII = i2;
                } else if (i == 100) {
                    this.LJIIJ.mMaxTlsVersion = i2;
                } else if (i != 101) {
                    switch (i) {
                        case 11:
                            this.LJIIJ.mPreloadParallelNum = i2;
                            AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
                            if (aVMDLDataLoader != null) {
                                aVMDLDataLoader.setIntValue(102, i2);
                                break;
                            }
                            break;
                        case 12:
                            if (i2 >= 100) {
                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure = this.LJIIJ;
                                this.LJJJ = aVMDLDataLoaderConfigure.mPreloadStrategy;
                                aVMDLDataLoaderConfigure.mPreloadStrategy = 100;
                            } else {
                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure2 = this.LJIIJ;
                                this.LJJJ = aVMDLDataLoaderConfigure2.mPreloadStrategy;
                                aVMDLDataLoaderConfigure2.mPreloadStrategy = i2;
                            }
                            this.LJJIZ = i2;
                            if (i2 == 200) {
                                this.LJIIJ.mEnableIOManager = 1;
                                break;
                            }
                            break;
                        case 13:
                            this.LJIIJ.mCheckSumLevel = i2;
                            break;
                        case 14:
                            this.LJIIJ.mTestSpeedTypeVersion = i2;
                            break;
                        case 15:
                            this.LJIJ = i2;
                            break;
                        default:
                            if (i == 112) {
                                this.LJIIJ.mSpeedSampleInterval = i2;
                                break;
                            } else if (i != 113) {
                                switch (i) {
                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                            TTVideoEngineLog.i("DataLoaderHelper", "set write file notify intervalMS " + i2);
                                        }
                                        this.LJIIJ.mWriteFileNotifyIntervalMS = i2;
                                        break;
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 1155:
                                    case 9000:
                                    case 12002:
                                        break;
                                    case 21:
                                        this.LJIIJ.mEnableDownloaderLog = i2;
                                        break;
                                    case MotionEventCompat.AXIS_GAS /* 22 */:
                                        this.LJIIJ.mEnableTTNetLoader = i2;
                                        break;
                                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                        this.LJIIJ.mTTNetLoaderCronetBufSizeKB = i2;
                                        break;
                                    case 24:
                                        this.LJIIJ.mEnableTTQuicHeLoader = i2;
                                        break;
                                    case MotionEventCompat.AXIS_TILT /* 25 */:
                                        this.LJIIJ.mEnableTTQuicHeLoaderCheckWithNetworkType = i2;
                                        break;
                                    case 50:
                                        this.LJIIJ.mIsCloseFileCache = i2;
                                        break;
                                    case 80:
                                        this.LJIIJ.mPreloadWaitListType = i2;
                                        break;
                                    case 119:
                                        C21717019sD.LJFF().LJIIIIZZ(i2);
                                        break;
                                    case BuildConfig.VERSION_CODE /* 121 */:
                                        this.LJIIJ.mUseNewSpeedTestForSingle = i2;
                                        break;
                                    case 123:
                                        if (i2 > 0) {
                                            this.LJIIJ.mDeviceScoreEx = i2;
                                            break;
                                        }
                                        break;
                                    case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                                        this.LJIIJ.mEnableEventInfo = i2;
                                        break;
                                    case com.bytedance.sysoptimizer.fdleak.BuildConfig.VERSION_CODE /* 1115 */:
                                        this.LJIIJ.mMaxIPV6Num = i2;
                                        break;
                                    case 1116:
                                        this.LJIIJ.mMaxIPV4Num = i2;
                                        break;
                                    case 1117:
                                        this.LJIIJ.mForbidByPassCookie = i2;
                                        break;
                                    case 1118:
                                        this.LJIIJ.mEnableLazyBufferpool = i2;
                                        break;
                                    case 1119:
                                        this.LJIIJ.mSessionTimeout = i2;
                                        break;
                                    case 1120:
                                        this.LJIIJ.mEnableNewBufferpool = i2;
                                        break;
                                    case 1121:
                                        this.LJIIJ.mNewBufferPoolBlockSize = i2;
                                        break;
                                    case 1122:
                                        this.LJIIJ.mNewBufferPoolResidentSize = i2;
                                        break;
                                    case 1123:
                                        this.LJIIJ.mNewBufferPoolGrowBlockCount = i2;
                                        break;
                                    case 1124:
                                        this.LJIIJ.mEnablePlayInfoCache = i2;
                                        break;
                                    case 1125:
                                        this.LJIIJ.mControlCDNRangeType = i2;
                                        break;
                                    case 1126:
                                        this.LJIIJ.mEnableP2PPreDown = i2;
                                        break;
                                    case 1127:
                                        this.LJIIJ.mEnablePlayLog = i2;
                                        break;
                                    case 1128:
                                        this.LJIIJ.mEnableNetScheduler = i2;
                                        break;
                                    case 1129:
                                        this.LJIIJ.mNetSchedulerBlockAllNetErr = i2;
                                        break;
                                    case 1130:
                                        this.LJIIJ.mNetSchedulerBlockErrCount = i2;
                                        break;
                                    case 1131:
                                        this.LJIIJ.mNetSChedulerBlockDurationMs = i2;
                                        break;
                                    case 1132:
                                        this.LJIIJ.mFirstRangeLeftThreshold = i2;
                                        break;
                                    case 1133:
                                        this.LJIIJ.mIsAllowTryTheLastUrl = i2;
                                        break;
                                    case 1134:
                                        this.LJIIJ.mEnableCacheReqRange = i2;
                                        break;
                                    case 1135:
                                        this.LJIIJ.mEnableLoaderSeek = i2;
                                        break;
                                    case 1136:
                                        this.LJIIJ.mP2PPreDownPeerCount = i2;
                                        break;
                                    case 1137:
                                        this.LJIIJ.mEnableDynamicTimeout = i2;
                                        break;
                                    case 1138:
                                        this.LJIIJ.mSocketInitialTimeout = i2;
                                        break;
                                    case 1139:
                                        this.LJIIJ.mMaxSocketReuseCount = i2;
                                        break;
                                    case 1140:
                                        AVMDLDNSParser.setIntValue(10, i2);
                                        break;
                                    case 1141:
                                        AVMDLDNSParser.setIntValue(2, i2);
                                        break;
                                    case 1143:
                                        this.LJIIJ.mP2PFirstRangeLoaderType = i2;
                                        break;
                                    case 1145:
                                        this.LJIIJ.mMaxAliveHostNum = i2;
                                        break;
                                    case 1146:
                                        this.LJIIJ.mFileExtendSizeKB = i2;
                                        break;
                                    case 1147:
                                        this.LJIIJ.mMinAllowSpeed = i2;
                                        break;
                                    case 1148:
                                        this.LJIIJ.mNetSchedulerBlockHostIpErrCount = i2;
                                        break;
                                    case 1150:
                                        this.LJIIJ.mEnableIOManager = i2;
                                        break;
                                    case 1151:
                                        this.LJIIJ.mEnableOwnVDPPreloadNotify = i2;
                                        break;
                                    case 1154:
                                        this.LJJJI = i2;
                                        break;
                                    case 1156:
                                        if (i2 > 0) {
                                            this.LJJJJLI.LIZ = i2;
                                            break;
                                        }
                                        break;
                                    case 1157:
                                        if (i2 > 0) {
                                            this.LJJJJLI.LIZIZ = i2;
                                            break;
                                        }
                                        break;
                                    case 1158:
                                        this.LJIIJ.mMaxFileMemCacheSize = i2;
                                        break;
                                    case 1159:
                                        this.LJIIJ.mMaxFileMemCacheNum = i2;
                                        break;
                                    case 1160:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mEnableEarlyData = i2;
                                            break;
                                        }
                                        break;
                                    case 1161:
                                        if (i2 > 0) {
                                            this.LJIIJ.mSocketRecvBufferSize = i2;
                                            break;
                                        }
                                        break;
                                    case 1162:
                                        if (i2 > 0) {
                                            this.LJIIJ.mEnableSpeedPredict = i2;
                                            break;
                                        }
                                        break;
                                    case 1163:
                                        this.LJJJIL = i2;
                                        break;
                                    case 1164:
                                        this.LJIIJ.mEnableUseOriginalUrl = i2;
                                        break;
                                    case 1166:
                                        this.LJIIJ.mEnableLoaderLogExtractUrls = i2;
                                        break;
                                    case 1167:
                                        this.LJIIJ.mMaxLoaderLogNum = i2;
                                        break;
                                    case 1168:
                                        this.LJIIJ.mCheckContentTypeMethod = i2;
                                        break;
                                    case 1169:
                                        this.LJIIJ.mCloseThreadPool = i2;
                                        break;
                                    case 1170:
                                        this.LJJJJ = i2;
                                        break;
                                    case 1171:
                                        if (i2 > 0) {
                                            this.LJIIJ.mEnableSpeedEngine = i2;
                                            break;
                                        }
                                        break;
                                    case 1172:
                                        if (i2 > 0) {
                                            this.LJIIJ.mEnableSpeedReport = i2;
                                            break;
                                        }
                                        break;
                                    case 1501:
                                        this.LJIIJ.mEnableCellularUp = i2;
                                        break;
                                    case 1503:
                                        this.LJJJJJ = i2;
                                        break;
                                    case 1504:
                                        this.LJJJJJL = i2;
                                        break;
                                    case 1505:
                                        this.LJJJJI = i2;
                                        break;
                                    case 1513:
                                        this.LJJJJIZL = i2;
                                        break;
                                    case 1514:
                                        this.LJIIJ.mGetCookieTokenLevel = i2;
                                        break;
                                    case 1701:
                                        this.LJIIJ.mEnableByteMediaNetLoader = i2;
                                        break;
                                    case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                                        this.LJIIJ.mEnableStorageModule = i2;
                                        break;
                                    case 2001:
                                        this.LJIIJ.mStoPlayDldWinSizeKBNM = i2;
                                        break;
                                    case 2002:
                                        this.LJIIJ.mStoPlayDldWinSizeKBLS = i2;
                                        break;
                                    case 2003:
                                        this.LJIIJ.mStoRingBufferSizeKB = i2;
                                        break;
                                    case 2004:
                                        this.LJIIJ.mStoIoWriteLimitKBTh1 = i2;
                                        break;
                                    case 2005:
                                        this.LJIIJ.mStoIoWriteLimitKBTh2 = i2;
                                        break;
                                    case 2006:
                                        this.LJIIJ.mStoMaxIdleTimeSec = i2;
                                        break;
                                    case 2008:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mThreadStackSizeLevel = i2;
                                            break;
                                        }
                                        break;
                                    case 2009:
                                        if (i2 > 0) {
                                            this.LJIIJ.mThreadPoolMinCount = i2;
                                            break;
                                        }
                                        break;
                                    case 2010:
                                        if (i2 > 0) {
                                            this.LJIIJ.mEnableThreadPoolCheckIdle = i2;
                                            break;
                                        }
                                        break;
                                    case 2011:
                                        if (i2 > 0) {
                                            this.LJIIJ.mThreadPoolTTLSecond = i2;
                                            break;
                                        }
                                        break;
                                    case 2012:
                                        if (i2 > 0) {
                                            this.LJIIJ.mMaxIpNum = i2;
                                            break;
                                        }
                                        break;
                                    case 2013:
                                        this.LJIIJ.mNonBlockRangeMode = i2;
                                        break;
                                    case 2014:
                                        this.LJIIJ.mNonBlockRangeMaxSizeKB = i2;
                                        break;
                                    case 2015:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mNetUnreachableStopRetry = i2;
                                            break;
                                        }
                                        break;
                                    case 2016:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mEnableWaitNetReachable = i2;
                                            break;
                                        }
                                        break;
                                    case 2017:
                                        this.LJIIJ.mEnableFileMutexOptimize = i2;
                                        break;
                                    case 2018:
                                        if (i2 > 0) {
                                            this.LJIIJ.mSkipCDNBeforeExpiredSec = i2;
                                            break;
                                        }
                                        break;
                                    case 2019:
                                        if (i2 > 0) {
                                            this.LJIIJ.mNetUnreachableTimeout = i2;
                                            break;
                                        }
                                        break;
                                    case 2020:
                                    case 2021:
                                        if (i2 >= 1 && i2 <= 32) {
                                            if (!TextUtils.isEmpty(this.LJIIJ.mP2PCostTag)) {
                                                StringBuilder sb = new StringBuilder();
                                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure3 = this.LJIIJ;
                                                sb.append(aVMDLDataLoaderConfigure3.mP2PCostTag);
                                                sb.append(',');
                                                sb.append(Integer.toString(i2));
                                                aVMDLDataLoaderConfigure3.mP2PCostTag = sb.toString();
                                            } else {
                                                this.LJIIJ.mP2PCostTag = Integer.toString(i2);
                                            }
                                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                TTVideoEngineLog.d("DataLoaderHelper", "cur p2p cost tag is: " + this.LJIIJ.mP2PCostTag);
                                                break;
                                            }
                                        }
                                        break;
                                    case 2022:
                                        if (i2 > 0) {
                                            this.LJIIJ.mIgnoreTextSpeedTest = i2;
                                            break;
                                        }
                                        break;
                                    case 2023:
                                        if (i2 > 0) {
                                            this.LJIIJ.mEnableOptimizeRange = i2;
                                            break;
                                        }
                                        break;
                                    case 2024:
                                        if (i2 > 0) {
                                            this.LJIIJ.mDownLogMaxSize = i2;
                                            break;
                                        }
                                        break;
                                    case 2025:
                                        this.LJIIJ.mCheckCacheDir = i2;
                                        break;
                                    case 2026:
                                        this.LJIIJ.mEnableUseGroupId = i2;
                                        break;
                                    case 2027:
                                        this.LJIIJ.mDisableRecentCache = i2;
                                        break;
                                    case 2028:
                                        this.LJIIJ.mUpdateCacheFileInternal = i2;
                                        break;
                                    case 2031:
                                        this.LJIIJ.mEnableMissReason = i2;
                                        break;
                                    case 2032:
                                        this.LJIIJ.mPreloadInfoRecordMaxCnt = i2;
                                        break;
                                    case 2033:
                                        this.LJIIJ.mEnableTraceIdPreloadLog = i2;
                                        break;
                                    case 2034:
                                        this.LJIIJ.mSessionCacheInterval = i2;
                                        break;
                                    case 2035:
                                        this.LJIIJ.mFileManagerInterval = i2;
                                        break;
                                    case 2036:
                                        this.LJIIJ.mEnableEnginePortrait = i2;
                                        break;
                                    case 2037:
                                        this.LJJLIIIJLJLI = i2;
                                        break;
                                    case 2100:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mEnableP2pUpload = i2;
                                            break;
                                        }
                                        break;
                                    case 2102:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mDevDiskSizeMB = i2;
                                            break;
                                        }
                                        break;
                                    case 2104:
                                        if (i2 >= 0) {
                                            this.LJIIJ.mDevMemorySizeMB = i2;
                                            break;
                                        }
                                        break;
                                    case 9001:
                                        this.LJIIJ.mIgnorePlayInfo = i2;
                                        break;
                                    case 9008:
                                        this.LJJIJL = i2;
                                        break;
                                    case 9013:
                                        this.LJJJJLL = i2;
                                        break;
                                    case 9014:
                                        if (i2 == 1 || i2 == 0) {
                                            this.LJIIJ.mEnableMultiDownloadPath = i2;
                                            break;
                                        }
                                    case 9016:
                                        this.LJJJJZ = i2;
                                        break;
                                    case 9017:
                                        this.LJJJLZIJ = i2;
                                        break;
                                    case 9018:
                                        this.LJJJZ = i2;
                                        break;
                                    case 9019:
                                        this.LJJL = i2;
                                        break;
                                    case 9021:
                                        this.LJJJJZI = i2;
                                        break;
                                    case 9022:
                                        this.LJJLI = i2;
                                        break;
                                    case 9030:
                                        this.LJJJLIIL = i2;
                                        break;
                                    case 80001:
                                        AVMDLDNSParser.setIntValue(12, i2);
                                        break;
                                    case 80002:
                                        AVMDLDNSParser.setIntValue(11, i2);
                                        break;
                                    case 80005:
                                        AVMDLDNSParser.setIntValue(15, i2);
                                        break;
                                    case 80006:
                                        AVMDLDNSParser.setIntValue(16, i2);
                                        break;
                                    case 80007:
                                        AVMDLDNSParser.setIntValue(17, i2);
                                        break;
                                    case 80008:
                                        AVMDLDNSParser.setIntValue(18, i2);
                                        break;
                                    default:
                                        switch (i) {
                                            case 103:
                                                AVMDLDNSParser.setIntValue(4, i2);
                                                break;
                                            case 104:
                                                AVMDLDNSParser.setIntValue(5, i2);
                                                break;
                                            case 105:
                                                AVMDLDNSParser.setIntValue(6, i2);
                                                break;
                                            case 106:
                                                AVMDLDNSParser.setIntValue(7, i2);
                                                break;
                                            default:
                                                switch (i) {
                                                    case LivePhotoEditExperiments.DEFAULT /* 500 */:
                                                        this.LJIIJ.mLiveP2pAllow = i2;
                                                        break;
                                                    case 501:
                                                        this.LJIIJ.mLiveLoaderType = i2;
                                                        break;
                                                    case 502:
                                                        this.LJIIJ.mLiveLoaderEnable = i2;
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 505:
                                                                this.LJIIJ.mLiveWatchDurationThreshold = i2;
                                                                break;
                                                            case 506:
                                                                this.LJIIJ.mLiveCacheThresholdHttpToP2p = i2;
                                                                break;
                                                            case 507:
                                                                this.LJIIJ.mLiveCacheThresholdP2pToHttp = i2;
                                                                break;
                                                            case 508:
                                                                this.LJIIJ.mLiveMaxTrySwitchP2pTimes = i2;
                                                                break;
                                                            case 509:
                                                                this.LJIIJ.mLiveWaitP2pReadyThreshold = i2;
                                                                break;
                                                            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                                                                this.LJIIJ.mLiveMobileUploadAllow = i2;
                                                                break;
                                                            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                                                                this.LJIIJ.mLiveMobileDownloadAllow = i2;
                                                                break;
                                                            case 512:
                                                                this.LJIIJ.mAlogEnable = i2;
                                                                AVMDLDataLoader aVMDLDataLoader2 = this.LJIIIZ;
                                                                if (aVMDLDataLoader2 != null) {
                                                                    aVMDLDataLoader2.setIntValue(7225, i2);
                                                                    break;
                                                                }
                                                                break;
                                                            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                                                                this.LJIIJ.mLiveRecvDataTimeout = i2;
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 1000:
                                                                        if (this.LJJIII == 1) {
                                                                            LJJIJL();
                                                                            AVMDLDataLoader aVMDLDataLoader3 = this.LJIIIZ;
                                                                            if (aVMDLDataLoader3 != null) {
                                                                                aVMDLDataLoader3.setIntValue(7217, 1);
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 1001:
                                                                        this.LJIIJ.mEnablePreconnect = i2;
                                                                        break;
                                                                    case 1002:
                                                                        this.LJIIJ.mPreconnectNum = i2;
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case 1004:
                                                                                this.LJIL = i2 != 0;
                                                                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                                                    TTVideoEngineLog.i("DataLoaderHelper", "setIntValue: mInvalidMdlProcotol: " + this.LJIL);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 1005:
                                                                                this.LJJI = i2 == 1;
                                                                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                                                    TTVideoEngineLog.i("DataLoaderHelper", "config DATALOADER_KEY_SET_MDL_PROTOCOL_ENABLE: " + this.LJJI);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 1006:
                                                                                this.LJIIJ.mRingBufferSizeKB = i2;
                                                                                break;
                                                                            case 1007:
                                                                                this.LJIIJ.mEnableFileCacheV2 = i2;
                                                                                break;
                                                                            default:
                                                                                switch (i) {
                                                                                    case 1009:
                                                                                        this.LJIIJ.mEnableFileRingBuffer = i2;
                                                                                        break;
                                                                                    case 1010:
                                                                                        this.LJIIJ.mEnableUseFileExtendLoaderBuffer = i2;
                                                                                        break;
                                                                                    case 1011:
                                                                                        this.LJJIII = i2;
                                                                                        break;
                                                                                    case 1012:
                                                                                        this.LJJIJIIJIL = i2;
                                                                                        break;
                                                                                    case 1013:
                                                                                        this.LJJIJIL = i2 == 1;
                                                                                        break;
                                                                                    default:
                                                                                        switch (i) {
                                                                                            case 1100:
                                                                                                break;
                                                                                            case 1101:
                                                                                                this.LJIIJ.mEnableLoaderPreempt = i2;
                                                                                                break;
                                                                                            case 1102:
                                                                                                this.LJIIJ.mAccessCheckLevel = i2;
                                                                                                break;
                                                                                            case 1103:
                                                                                                this.LJIIJ.mNextDownloadThreshold = i2;
                                                                                                break;
                                                                                            case 1104:
                                                                                                AVMDLDataLoader aVMDLDataLoader4 = this.LJIIIZ;
                                                                                                if (aVMDLDataLoader4 != null) {
                                                                                                    aVMDLDataLoader4.setIntValue(7219, i2);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 1105:
                                                                                                this.LJIIJ.mSocketSendBufferKB = i2;
                                                                                                break;
                                                                                            default:
                                                                                                switch (i) {
                                                                                                    case 1108:
                                                                                                        this.LJIIJ.mEnableSyncDnsForPcdn = i2;
                                                                                                        break;
                                                                                                    case 1109:
                                                                                                        AVMDLDataLoader aVMDLDataLoader5 = this.LJIIIZ;
                                                                                                        if (aVMDLDataLoader5 != null) {
                                                                                                            aVMDLDataLoader5.setIntValue(7227, i2);
                                                                                                            break;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1110:
                                                                                                        this.LJIIJ.mXYLibValue = i2;
                                                                                                        break;
                                                                                                    case 1111:
                                                                                                        this.LJIIJ.mCheckPreloadLevel = i2;
                                                                                                        break;
                                                                                                    case 1112:
                                                                                                        this.LJJIIZI = i2;
                                                                                                        break;
                                                                                                    case 1113:
                                                                                                        this.LJJIJ = i2 != 0;
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (i) {
                                                                                                            case 30:
                                                                                                                this.LJIIJ.mEncryptVersion = i2;
                                                                                                                break;
                                                                                                            case 31:
                                                                                                                this.LJIIJ.mEnableOkHttpLoader = i2;
                                                                                                                break;
                                                                                                            case 32:
                                                                                                                this.LJJJJL = i2 > 0;
                                                                                                                break;
                                                                                                            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                                                                                this.LJIJI = i2 != 0;
                                                                                                                break;
                                                                                                            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                                                                                this.LJIIJ.mEnablePcdnAuto = i2;
                                                                                                                break;
                                                                                                            default:
                                                                                                                switch (i) {
                                                                                                                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                                                                                                        this.LJIIJ.mMaxIpCountEachDomain = i2;
                                                                                                                        break;
                                                                                                                    case 64:
                                                                                                                        this.LJIIJ.mEnableIpBucket = i2;
                                                                                                                        break;
                                                                                                                    case 65:
                                                                                                                        this.LJIIJ.mErrorStateTrustTime = i2;
                                                                                                                        break;
                                                                                                                    case 66:
                                                                                                                        this.LJIIJ.mOnlyUseCdn = i2;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        switch (i) {
                                                                                                                            case 90:
                                                                                                                                this.LJIIJ.mDNSMainType = i2;
                                                                                                                                AVMDLDNSParser.setIntValue(0, i2);
                                                                                                                                break;
                                                                                                                            case 91:
                                                                                                                                this.LJIIJ.mDNSBackType = i2;
                                                                                                                                AVMDLDNSParser.setIntValue(1, i2);
                                                                                                                                break;
                                                                                                                            case 92:
                                                                                                                                this.LJIIJ.mMainToBackUpDelayedTime = i2;
                                                                                                                                AVMDLDNSParser.setIntValue(3, i2);
                                                                                                                                break;
                                                                                                                            case 93:
                                                                                                                                this.LJIIJ.mEnableBenchMarkIOSpeed = i2;
                                                                                                                                break;
                                                                                                                            case 94:
                                                                                                                                this.LJIIJ.mSpeedCoefficientValue = i2;
                                                                                                                                break;
                                                                                                                        }
                                                                                                                }
                                                                                                        }
                                                                                                }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                            } else {
                                this.LJIIJ.mGlobalSpeedSampleInterval = i2;
                                AVMDLDataLoader aVMDLDataLoader6 = this.LJIIIZ;
                                if (aVMDLDataLoader6 != null) {
                                    aVMDLDataLoader6.setIntValue(7370, i2);
                                    break;
                                }
                            }
                            break;
                    }
                } else {
                    this.LJIIJ.mEnableSessionReuse = i2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "seint3va", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final void onNotify(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException {
        long j;
        int i;
        String str;
        PlaylistDownloader.DownloadLogInfo downloadLogInfo;
        boolean zOnDownloadStatusChanged;
        PlaylistLoaderManager playlistLoaderManager;
        String str2;
        int i2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (aVMDLDataLoaderNotifyInfo == null) {
            return;
        }
        JSONObject jSONObject3 = aVMDLDataLoaderNotifyInfo.jsonLog;
        if (jSONObject3 != null) {
            try {
                if (!jSONObject3.has("app_session_id")) {
                    aVMDLDataLoaderNotifyInfo.jsonLog.put("app_session_id", C2378241HwZ.LJLILLLLZI);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "ono", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        int i3 = aVMDLDataLoaderNotifyInfo.what;
        if (i3 == 10) {
            C1A9R c1a9r = this.LJIIZILJ;
            if (c1a9r != null) {
                c1a9r.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                return;
            }
            C2378571Hx6 c2378571Hx6 = this.LIZ;
            if (c2378571Hx6 != null) {
                c2378571Hx6.onLogInfo(4, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("live loader log msg: ");
                    sb.append(aVMDLDataLoaderNotifyInfo.logInfo);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 11) {
            C1A9R c1a9r2 = this.LJIIZILJ;
            if (c1a9r2 != null) {
                c1a9r2.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                return;
            }
            C2378571Hx6 c2378571Hx62 = this.LIZ;
            if (c2378571Hx62 == null) {
                return;
            }
            c2378571Hx62.onLogInfo(5, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("live loader log sample msg: ");
            sb2.append(aVMDLDataLoaderNotifyInfo.logInfo);
            TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb2));
            return;
        }
        if (i3 == 24) {
            if (this.LJJJJZ == 1) {
                C2371481Hlf c2371481Hlf = this.LJIIJJI;
                c2371481Hlf.getClass();
                if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onLoaderOpen : parameter = ");
                        sb3.append(aVMDLDataLoaderNotifyInfo.parameter);
                        sb3.append(", info.what");
                        sb3.append(aVMDLDataLoaderNotifyInfo.what);
                        sb3.append(" , log info: ");
                        sb3.append(aVMDLDataLoaderNotifyInfo.logInfo);
                        TTVideoEngineLog.d("DataLoaderHelperAdapter", StringBuilderCache.release(sb3));
                    }
                    long j2 = aVMDLDataLoaderNotifyInfo.parameter;
                    if (j2 != 2 || c2371481Hlf.LIZ == null) {
                        if (j2 == 1) {
                            PlayTaskKeyManager.getInstance().onPlayTaskOpen(aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0]);
                        }
                    } else if (c2371481Hlf.LIZ.onPreloadStatusChanged(aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0], PlaylistLoader.LoadStatus.Start, aVMDLDataLoaderNotifyInfo)) {
                        return;
                    }
                }
            }
            C2378571Hx6 c2378571Hx63 = this.LIZ;
            if (c2378571Hx63 == null) {
                return;
            }
            c2378571Hx63.onNotify(30, 0L, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
            return;
        }
        if (i3 != 50) {
            if (i3 == 60) {
                C2378571Hx6 c2378571Hx64 = this.LIZ;
                if (c2378571Hx64 != null) {
                    c2378571Hx64.onNotify(33, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            if (i3 == 70) {
                JSONObject jSONObject4 = aVMDLDataLoaderNotifyInfo.jsonLog;
                try {
                    C0IMZ c0imz = C0IMZ.LIZLLL;
                    long jLIZ = c0imz.LIZ();
                    if (jLIZ > 0) {
                        jSONObject4.put("_play_waste_data", jLIZ);
                    }
                    synchronized (c0imz) {
                        j = c0imz.LIZJ;
                        c0imz.LIZJ = 0L;
                    }
                    if (j > 0) {
                        jSONObject4.put("_play_consumed_data", j);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.dat2", "onh", "java/lang/Exception", ProfileManager.VERSION);
                }
                aVMDLDataLoaderNotifyInfo.jsonLog = jSONObject4;
                C1A9R c1a9r3 = this.LJIIZILJ;
                if (c1a9r3 != null) {
                    c1a9r3.onEvent(aVMDLDataLoaderNotifyInfo.logType, jSONObject4);
                    return;
                }
                C2378571Hx6 c2378571Hx65 = this.LIZ;
                if (c2378571Hx65 != null) {
                    c2378571Hx65.onLogInfo(3, aVMDLDataLoaderNotifyInfo.logType, jSONObject4);
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("heart beat msg: ");
                    sb4.append(aVMDLDataLoaderNotifyInfo.logInfo);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb4));
                    return;
                }
                return;
            }
            if (i3 == 700) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("KeyIsSpeedTestSampledByTime  mNeedSpeedTestByTimeInternal:");
                sb5.append(this.LJJIIZI);
                sb5.append(" code:");
                sb5.append(aVMDLDataLoaderNotifyInfo.code);
                TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb5));
                C0IMH c0imh = this.LIZIZ;
                if (c0imh != null) {
                    ((C2181731AKa) c0imh).LJ(aVMDLDataLoaderNotifyInfo.logInfo, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.logExtraJsonStr);
                }
                int i4 = this.LJJIIZI;
                if (i4 != 1) {
                    i = i4 != 2 ? -1 : 32;
                } else {
                    i = 2;
                }
                if (this.LIZ != null && i != -1) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("KeyIsSpeedTestSampledByTimenotify by");
                    sb6.append(i == 2 ? "general" : "timeinternal");
                    sb6.append("speed info code:");
                    sb6.append(aVMDLDataLoaderNotifyInfo.code);
                    sb6.append(" parameter:");
                    sb6.append(aVMDLDataLoaderNotifyInfo.parameter);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb6));
                    this.LIZ.onNotify(i, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            if (i3 == 702) {
                C0IMH c0imh2 = this.LIZIZ;
                if (c0imh2 != null) {
                    ((C2181731AKa) c0imh2).LIZLLL(aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                return;
            }
            if (i3 != 703) {
                String str3 = null;
                if (i3 == 901) {
                    TTVideoEngineLog.d("multinetwork", String.format("target network:%d current network:%d", Long.valueOf(aVMDLDataLoaderNotifyInfo.parameter), Long.valueOf(aVMDLDataLoaderNotifyInfo.code)));
                    int i5 = (int) aVMDLDataLoaderNotifyInfo.parameter;
                    if (i5 == 0) {
                        str = "default";
                    } else if (i5 != 1) {
                        str = i5 != 2 ? null : "wifi";
                    } else {
                        str = "cellular";
                    }
                    int i6 = (int) aVMDLDataLoaderNotifyInfo.code;
                    if (i6 == 0) {
                        str3 = "default";
                    } else if (i6 == 1) {
                        str3 = "cellular";
                    } else if (i6 == 2) {
                        str3 = "wifi";
                    }
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || this.LIZ == null) {
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("do callback target: ");
                    sb7.append(str);
                    sb7.append(" current: ");
                    sb7.append(str3);
                    TTVideoEngineLog.d("multinetwork", StringBuilderCache.release(sb7));
                    C2378571Hx6 c2378571Hx66 = this.LIZ;
                    c2378571Hx66.getClass();
                    DataLoaderListener.CC.$default$onMultiNetworkSwitch(c2378571Hx66, str, str3);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("end do callback target: ");
                    sb8.append(str);
                    sb8.append(" current: ");
                    sb8.append(str3);
                    TTVideoEngineLog.d("multinetwork", StringBuilderCache.release(sb8));
                    return;
                }
                if (i3 != 902) {
                    switch (i3) {
                        case 0:
                            C1A9R c1a9r4 = this.LJIIZILJ;
                            if (c1a9r4 != null) {
                                c1a9r4.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                return;
                            }
                            C2378571Hx6 c2378571Hx67 = this.LIZ;
                            if (c2378571Hx67 != null) {
                                c2378571Hx67.onLogInfo(0, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                return;
                            }
                            return;
                        case 1:
                            C1A9R c1a9r5 = this.LJIIZILJ;
                            if (c1a9r5 != null) {
                                c1a9r5.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                return;
                            }
                            C2378571Hx6 c2378571Hx68 = this.LIZ;
                            if (c2378571Hx68 != null) {
                                c2378571Hx68.onLogInfo(1, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                return;
                            }
                            return;
                        case 2:
                            C0IOS c0ios = C0IOV.LIZ;
                            c0ios.LJJIII.lock();
                            try {
                                TTVideoEngineLog.d("VCStrategy", "speed info update");
                                c0ios.LJJIFFI = true;
                                c0ios.LJJIII.unlock();
                                C2378571Hx6 c2378571Hx69 = this.LIZ;
                                if (c2378571Hx69 != null) {
                                    c2378571Hx69.onNotify(2, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                c0ios.LJJIII.unlock();
                                throw th;
                            }
                        case 3:
                        case 4:
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("onNotify end/progress, what:");
                            sb9.append(aVMDLDataLoaderNotifyInfo.what);
                            sb9.append(", log = ");
                            sb9.append(aVMDLDataLoaderNotifyInfo.logInfo);
                            sb9.append(", task type = ");
                            sb9.append(aVMDLDataLoaderNotifyInfo.parameter);
                            sb9.append(" code = ");
                            sb9.append((int) aVMDLDataLoaderNotifyInfo.code);
                            TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb9));
                            if (aVMDLDataLoaderNotifyInfo.logInfo == null) {
                                return;
                            }
                            long j3 = aVMDLDataLoaderNotifyInfo.parameter;
                            if (j3 == 3) {
                                if (this.LJJJJZ == 1) {
                                    int i7 = aVMDLDataLoaderNotifyInfo.what;
                                    if (i7 == 4) {
                                        zOnDownloadStatusChanged = this.LJIIJJI.LIZ(aVMDLDataLoaderNotifyInfo);
                                    } else if (i7 == 3) {
                                        C2371481Hlf c2371481Hlf2 = this.LJIIJJI;
                                        c2371481Hlf2.getClass();
                                        if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("onDownloadProgress, logInfo:");
                                                sb10.append(aVMDLDataLoaderNotifyInfo.logInfo);
                                                TTVideoEngineLog.d("DataLoaderHelperAdapter", StringBuilderCache.release(sb10));
                                            }
                                            if (c2371481Hlf2.LIZIZ != null && (downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo)) != null) {
                                                zOnDownloadStatusChanged = c2371481Hlf2.LIZIZ.onDownloadStatusChanged(downloadLogInfo.key, PlaylistDownloader.DownloadStatus.Progress, aVMDLDataLoaderNotifyInfo);
                                            }
                                        }
                                    }
                                    if (zOnDownloadStatusChanged) {
                                        return;
                                    }
                                }
                                C470050IOq c470050IOq = C470050IOq.LJIIIZ;
                                String str4 = aVMDLDataLoaderNotifyInfo.logInfo;
                                c470050IOq.getClass();
                                TextUtils.isEmpty(str4);
                                return;
                            }
                            LJIILJJIL(aVMDLDataLoaderNotifyInfo, j3 == 2);
                            return;
                        case 5:
                            C2378571Hx6 c2378571Hx610 = this.LIZ;
                            if (c2378571Hx610 == null) {
                                return;
                            }
                            c2378571Hx610.onNotify(20, aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.parameter, aVMDLDataLoaderNotifyInfo.logInfo);
                            return;
                        case 6:
                            try {
                                JSONObject jSONObject5 = aVMDLDataLoaderNotifyInfo.jsonLog;
                                if (jSONObject5 == null) {
                                    return;
                                }
                                try {
                                    String strOptString = jSONObject5.optString("url");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        String host = new URL(strOptString).getHost();
                                        if (!TextUtils.isEmpty(host)) {
                                            jSONObject5.put("host", host);
                                        }
                                    }
                                    C2378571Hx6 c2378571Hx611 = this.LIZ;
                                    if (c2378571Hx611 != null) {
                                        c2378571Hx611.onNotifyCDNLog(jSONObject5);
                                    }
                                    if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                        return;
                                    }
                                    StringBuilder sb11 = StringBuilderCache.get();
                                    sb11.append("receive log:");
                                    sb11.append(jSONObject5);
                                    TTVideoEngineLog.d("avmdlcdnlog", StringBuilderCache.release(sb11));
                                    return;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.tt.ut.dat23", "pr", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.tt.dat2", "ono", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                return;
                            }
                        case 7:
                            if (this.LJJJJZ != 1) {
                                return;
                            }
                            C2371481Hlf c2371481Hlf3 = this.LJIIJJI;
                            c2371481Hlf3.getClass();
                            if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    StringBuilder sb12 = StringBuilderCache.get();
                                    sb12.append("onLoaderCancel : parameter = ");
                                    sb12.append(aVMDLDataLoaderNotifyInfo.parameter);
                                    sb12.append(", info.what");
                                    sb12.append(aVMDLDataLoaderNotifyInfo.what);
                                    sb12.append(" , log info: ");
                                    sb12.append(aVMDLDataLoaderNotifyInfo.logInfo);
                                    TTVideoEngineLog.d("DataLoaderHelperAdapter", StringBuilderCache.release(sb12));
                                }
                                if (c2371481Hlf3.LIZ != null) {
                                    c2371481Hlf3.LIZ.onPreloadStatusChanged(aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0], PlaylistLoader.LoadStatus.Cancel, aVMDLDataLoaderNotifyInfo);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 8:
                            break;
                        default:
                            switch (i3) {
                                case 13:
                                    C2378571Hx6 c2378571Hx612 = this.LIZ;
                                    if (c2378571Hx612 == null || (jSONObject2 = aVMDLDataLoaderNotifyInfo.jsonLog) == null) {
                                        return;
                                    }
                                    c2378571Hx612.onLogInfo(0, aVMDLDataLoaderNotifyInfo.logType, jSONObject2);
                                    return;
                                case 14:
                                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append("MDL Alog: ");
                                        sb13.append(aVMDLDataLoaderNotifyInfo.logInfo);
                                        TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb13));
                                        return;
                                    }
                                    return;
                                case 15:
                                    C1A9R c1a9r6 = this.LJIIZILJ;
                                    if (c1a9r6 != null) {
                                        c1a9r6.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                        return;
                                    }
                                    C2378571Hx6 c2378571Hx613 = this.LIZ;
                                    if (c2378571Hx613 == null || (jSONObject = aVMDLDataLoaderNotifyInfo.jsonLog) == null) {
                                        return;
                                    }
                                    c2378571Hx613.onLogInfoToMonitor(6, aVMDLDataLoaderNotifyInfo.logType, jSONObject);
                                    return;
                                case 16:
                                    C2378571Hx6 c2378571Hx614 = this.LIZ;
                                    if (c2378571Hx614 != null) {
                                        c2378571Hx614.onLogInfo(0, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i3) {
                                        case 19:
                                            C1A9R c1a9r7 = this.LJIIZILJ;
                                            if (c1a9r7 != null) {
                                                c1a9r7.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                return;
                                            }
                                            C2378571Hx6 c2378571Hx615 = this.LIZ;
                                            if (c2378571Hx615 == null) {
                                                return;
                                            }
                                            c2378571Hx615.onLogInfo(7, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                            return;
                                        case 20:
                                            break;
                                        case 21:
                                            if (aVMDLDataLoaderNotifyInfo.logInfo == null) {
                                                return;
                                            }
                                            if (this.LJJJJZ == 1 && this.LJIIJJI.LIZ(aVMDLDataLoaderNotifyInfo)) {
                                                return;
                                            }
                                            C470050IOq c470050IOq2 = C470050IOq.LJIIIZ;
                                            String str5 = aVMDLDataLoaderNotifyInfo.logInfo;
                                            c470050IOq2.getClass();
                                            TextUtils.isEmpty(str5);
                                            return;
                                        case MotionEventCompat.AXIS_GAS /* 22 */:
                                            String str6 = aVMDLDataLoaderNotifyInfo.logInfo;
                                            if (str6 == null) {
                                                return;
                                            }
                                            C470050IOq.LJIIIZ.getClass();
                                            TextUtils.isEmpty(str6);
                                            return;
                                        default:
                                            switch (i3) {
                                                case 1000:
                                                case 1001:
                                                case 1002:
                                                case 1003:
                                                case 1005:
                                                    C1A9R c1a9r8 = this.LJIIZILJ;
                                                    if (c1a9r8 != null) {
                                                        c1a9r8.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                        return;
                                                    }
                                                    C2378571Hx6 c2378571Hx616 = this.LIZ;
                                                    if (c2378571Hx616 == null) {
                                                        return;
                                                    }
                                                    c2378571Hx616.onLogInfo(10, aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
                                                    return;
                                                case 1004:
                                                    C1A9R c1a9r9 = this.LJIIZILJ;
                                                    if (c1a9r9 == null) {
                                                        return;
                                                    }
                                                    c1a9r9.LIZ("videoplayer_mdl_sample", aVMDLDataLoaderNotifyInfo.jsonLog);
                                                    return;
                                                default:
                                                    if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                        return;
                                                    }
                                                    StringBuilder sb14 = StringBuilderCache.get();
                                                    sb14.append("NOT DEAL notify info what =  ");
                                                    sb14.append(aVMDLDataLoaderNotifyInfo.what);
                                                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb14));
                                                    return;
                                            }
                                    }
                            }
                    }
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("onNotify failed, what:");
                    sb15.append(aVMDLDataLoaderNotifyInfo.what);
                    sb15.append(", log = ");
                    sb15.append(aVMDLDataLoaderNotifyInfo.logInfo);
                    sb15.append(", task type = ");
                    sb15.append(aVMDLDataLoaderNotifyInfo.parameter);
                    sb15.append(" code = ");
                    sb15.append((int) aVMDLDataLoaderNotifyInfo.code);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb15));
                    if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                        if (aVMDLDataLoaderNotifyInfo.parameter == 3) {
                            if (this.LJJJJZ == 1) {
                                C2371481Hlf c2371481Hlf4 = this.LJIIJJI;
                                c2371481Hlf4.getClass();
                                if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                        StringBuilder sb16 = StringBuilderCache.get();
                                        sb16.append("onDownloadFail, logInfo:");
                                        sb16.append(aVMDLDataLoaderNotifyInfo.logInfo);
                                        TTVideoEngineLog.d("DataLoaderHelperAdapter", StringBuilderCache.release(sb16));
                                    }
                                    String str7 = aVMDLDataLoaderNotifyInfo.logInfo;
                                    PlaylistDownloaderManager playlistDownloaderManager = c2371481Hlf4.LIZIZ;
                                    if (playlistDownloaderManager != null && playlistDownloaderManager.onDownloadStatusChanged(str7, PlaylistDownloader.DownloadStatus.Error, aVMDLDataLoaderNotifyInfo)) {
                                        return;
                                    }
                                }
                            }
                            String str8 = aVMDLDataLoaderNotifyInfo.logInfo;
                            long j4 = aVMDLDataLoaderNotifyInfo.code;
                            C470050IOq c470050IOq3 = C470050IOq.LJIIIZ;
                            int i8 = (int) j4;
                            long j5 = aVMDLDataLoaderNotifyInfo.parameter;
                            if (i8 != -5000) {
                                if (i8 == -4000) {
                                    str2 = "request invalid.";
                                } else if (i8 == -2000) {
                                    str2 = "media data content length invalid";
                                } else if (i8 == -3001) {
                                    str2 = "server invalid. response status code >= 500";
                                    i2 = -9944;
                                } else if (i8 != -3000) {
                                    switch (i8) {
                                        case -1002:
                                            str2 = "Waiting for too many tasks, > 20";
                                            break;
                                        case -1001:
                                            str2 = "add the same key task.";
                                            break;
                                        case -1000:
                                            str2 = "create preload task fail.";
                                            break;
                                        default:
                                            str2 = "task fail. reply task error.";
                                            break;
                                    }
                                } else {
                                    i2 = !C437510Gyw.LIZIZ(this.LJIIL) ? -9960 : -9945;
                                    str2 = "url invalid. response status code >= 400";
                                }
                                i2 = i8;
                            } else {
                                str2 = "write file fail.";
                                i2 = -9948;
                            }
                            String str9 = j5 == 3 ? "kTTVideoErrorDomainDownload" : "kTTVideoErrorDomainDataLoaderPreload";
                            StringBuilder sb17 = StringBuilderCache.get();
                            sb17.append("key = ");
                            sb17.append(str8);
                            sb17.append(", reason = ");
                            sb17.append(str2);
                            new Error(str9, i2, i8, StringBuilderCache.release(sb17));
                            c470050IOq3.getClass();
                            TextUtils.isEmpty(str8);
                            return;
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb18 = StringBuilderCache.get();
                            sb18.append(" task fail log = ");
                            sb18.append(aVMDLDataLoaderNotifyInfo.logInfo);
                            sb18.append(", code = ");
                            sb18.append(aVMDLDataLoaderNotifyInfo.code);
                            sb18.append(", task type = ");
                            sb18.append(aVMDLDataLoaderNotifyInfo.parameter);
                            TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb18));
                        }
                        String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (strArrSplit.length < 1) {
                            return;
                        }
                        String str10 = strArrSplit[0];
                        if (this.LJJJJZ == 1) {
                            C2371481Hlf c2371481Hlf5 = this.LJIIJJI;
                            c2371481Hlf5.getClass();
                            if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    StringBuilder sb19 = StringBuilderCache.get();
                                    sb19.append("onLoaderFail : parameter = ");
                                    sb19.append(aVMDLDataLoaderNotifyInfo.parameter);
                                    sb19.append(", info.what");
                                    sb19.append(aVMDLDataLoaderNotifyInfo.what);
                                    sb19.append(" , log info: ");
                                    sb19.append(aVMDLDataLoaderNotifyInfo.logInfo);
                                    TTVideoEngineLog.d("DataLoaderHelperAdapter", StringBuilderCache.release(sb19));
                                }
                                String str11 = aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0];
                                if (aVMDLDataLoaderNotifyInfo.parameter == 2 && (playlistLoaderManager = c2371481Hlf5.LIZ) != null && playlistLoaderManager.onPreloadStatusChanged(str11, PlaylistLoader.LoadStatus.Error, aVMDLDataLoaderNotifyInfo)) {
                                    return;
                                }
                            }
                        }
                        C2378541Hx3 c2378541Hx3LIZLLL = this.LJFF.LIZLLL(str10);
                        if (c2378541Hx3LIZLLL == null) {
                            return;
                        }
                        C2378551Hx4 c2378551Hx4 = this.LJFF;
                        Error error = new Error("kTTVideoErrorDomainDataLoaderPreload", (int) aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.logInfo);
                        String str12 = TextUtils.isEmpty(c2378541Hx3LIZLLL.LIZ) ? str10 : c2378541Hx3LIZLLL.LIZ;
                        C1GP2 c1gp2 = C1GP3.LIZ;
                        DataLoaderTaskLoadProgress dataLoaderTaskLoadProgressLIZ = c1gp2.LIZ((int) aVMDLDataLoaderNotifyInfo.parameter, str12);
                        if (dataLoaderTaskLoadProgressLIZ == null) {
                            dataLoaderTaskLoadProgressLIZ = new DataLoaderTaskLoadProgress();
                        }
                        dataLoaderTaskLoadProgressLIZ.LIZ = c2378541Hx3LIZLLL.LIZ;
                        dataLoaderTaskLoadProgressLIZ.LIZIZ = (int) aVMDLDataLoaderNotifyInfo.parameter;
                        dataLoaderTaskLoadProgressLIZ.LIZIZ(c2378541Hx3LIZLLL);
                        C2378601Hx9 c2378601Hx9LIZ = dataLoaderTaskLoadProgressLIZ.LIZ(str10);
                        if (c2378601Hx9LIZ != null) {
                            c2378601Hx9LIZ.LJ = error;
                        }
                        C2378571Hx6 c2378571Hx617 = this.LIZ;
                        if (c2378571Hx617 != null) {
                            c2378571Hx617.onLoadProgress(dataLoaderTaskLoadProgressLIZ);
                        }
                        c1gp2.LIZIZ(str12, dataLoaderTaskLoadProgressLIZ.LIZIZ, dataLoaderTaskLoadProgressLIZ);
                        if (!dataLoaderTaskLoadProgressLIZ.isCacheEnd() && !dataLoaderTaskLoadProgressLIZ.isPreloadComplete()) {
                            return;
                        }
                        c2378551Hx4.LJFF(str10);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb20 = StringBuilderCache.get();
                            sb20.append("pop all task item. videoId = ");
                            sb20.append(c2378541Hx3LIZLLL.LIZ);
                            sb20.append(" key = ");
                            sb20.append(str10);
                            TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb20));
                        }
                        c1gp2.LIZJ(dataLoaderTaskLoadProgressLIZ.LIZIZ, str12);
                        if (this.LIZ != null) {
                            DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = new DataLoaderTaskProgressInfo();
                            dataLoaderTaskProgressInfo.LIZIZ = (int) aVMDLDataLoaderNotifyInfo.parameter;
                            dataLoaderTaskProgressInfo.mVideoId = c2378541Hx3LIZLLL.LIZ;
                            dataLoaderTaskProgressInfo.mKey = str10;
                            PreloaderURLItem preloaderURLItem = c2378541Hx3LIZLLL.LJIILLIIL;
                            if (preloaderURLItem != null && preloaderURLItem.getFilePath() != null) {
                                dataLoaderTaskProgressInfo.mLocalFilePath = c2378541Hx3LIZLLL.LJIILLIIL.getFilePath();
                                dataLoaderTaskProgressInfo.mKey = null;
                            }
                            this.LIZ.onTaskProgress(dataLoaderTaskProgressInfo);
                        }
                        if (c2378541Hx3LIZLLL.LIZLLL() == null || aVMDLDataLoaderNotifyInfo.parameter != 2) {
                            return;
                        }
                        PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                        preLoaderItemCallBackInfo.preloadError = error;
                        preLoaderItemCallBackInfo.loadProgress = dataLoaderTaskLoadProgressLIZ;
                        preLoaderItemCallBackInfo.preloadDataInfo = null;
                        c2378541Hx3LIZLLL.LIZLLL().preloadItemInfo(preLoaderItemCallBackInfo);
                        return;
                    }
                    return;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb21 = StringBuilderCache.get();
                    sb21.append("KeyIsFileDeleteSizeByUsedTime size: ");
                    sb21.append(aVMDLDataLoaderNotifyInfo.code);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb21));
                }
                C2378571Hx6 c2378571Hx618 = this.LIZ;
                if (c2378571Hx618 == null) {
                    return;
                }
                c2378571Hx618.onNotify(31, 0L, aVMDLDataLoaderNotifyInfo.code, null);
            }
        }
    }

    public final boolean LJJJJZ() {
        boolean z;
        this.LJJIFFI.LIZJ(0);
        try {
            if (this.LIZJ != 0) {
                z = false;
            } else {
                z = true;
            }
            return z;
        } finally {
            this.LJJIFFI.LJFF(0);
        }
    }

    public class DataLoaderTaskLoadProgress {
        public String LIZ;
        public int LIZIZ;
        public List<C2378601Hx9> LIZJ;
        public boolean LIZLLL;

        public long getTotalCacheSize() {
            long jLIZIZ = 0;
            if (this.LIZJ != null) {
                for (int i = 0; i < ((ArrayList) this.LIZJ).size(); i++) {
                    jLIZIZ += ((C2378601Hx9) ((ArrayList) this.LIZJ).get(i)).LIZIZ();
                }
            }
            return jLIZIZ;
        }

        public boolean isPreloadComplete() {
            if (this.LIZIZ != 2) {
                TTVideoEngineLog.d("DataLoaderHelper", "task is not a preload task");
                return false;
            }
            if (this.LIZJ != null) {
                for (int i = 0; i < ((ArrayList) this.LIZJ).size(); i++) {
                    C2378601Hx9 c2378601Hx9 = (C2378601Hx9) ((ArrayList) this.LIZJ).get(i);
                    if (c2378601Hx9 != null && !c2378601Hx9.LIZ()) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }

        public boolean isCacheEnd() {
            int i;
            boolean z = true;
            if (this.LIZJ != null) {
                i = 0;
                for (int i2 = 0; i2 < ((ArrayList) this.LIZJ).size(); i2++) {
                    C2378601Hx9 c2378601Hx9 = (C2378601Hx9) ((ArrayList) this.LIZJ).get(i2);
                    if (c2378601Hx9 != null && !c2378601Hx9.LIZ()) {
                        z = false;
                    } else {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (!this.LIZLLL) {
                if (z || (i >= 1 && this.LIZIZ == 1)) {
                    return true;
                }
                return false;
            }
            if (z || (i >= 2 && this.LIZIZ == 1)) {
                return true;
            }
            return false;
        }

        public final C2378601Hx9 LIZ(String str) {
            List<C2378601Hx9> list;
            if (!TextUtils.isEmpty(str) && (list = this.LIZJ) != null) {
                for (C2378601Hx9 c2378601Hx9 : list) {
                    if (c2378601Hx9.LIZ.equals(str)) {
                        return c2378601Hx9;
                    }
                }
                return null;
            }
            return null;
        }

        public final void LIZIZ(C2378541Hx3 c2378541Hx3) {
            this.LIZ = c2378541Hx3.LIZ;
            if (this.LIZJ == null) {
                this.LIZJ = new ArrayList();
            }
            Iterator it = ((CopyOnWriteArrayList) c2378541Hx3.LJIL).iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                C2378591Hx8 c2378591Hx8 = (C2378591Hx8) it.next();
                C2378601Hx9 c2378601Hx9LIZ = LIZ(c2378591Hx8.LIZ);
                if (c2378601Hx9LIZ == null) {
                    c2378601Hx9LIZ = new C2378601Hx9();
                    z = false;
                }
                c2378601Hx9LIZ.LIZ = c2378591Hx8.LIZ;
                c2378601Hx9LIZ.LIZIZ = c2378591Hx8.LJIIIZ;
                c2378601Hx9LIZ.LIZJ(c2378591Hx8.LJIIJ);
                c2378601Hx9LIZ.LIZJ = c2378591Hx8.LJIIIIZZ;
                VideoInfo videoInfo = c2378591Hx8.LIZLLL;
                if (videoInfo != null) {
                    if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        i2++;
                    } else if (c2378591Hx8.LIZLLL.getMediatype() == VideoRef.TYPE_AUDIO) {
                        i++;
                    }
                }
                if (!z) {
                    ((ArrayList) this.LIZJ).add(c2378601Hx9LIZ);
                }
            }
            if (i > 0 && i2 > 0) {
                this.LIZLLL = true;
            }
        }
    }

    public final void LJJIJL() {
        AVMDLDataLoader aVMDLDataLoader;
        this.LJJIFFI.LIZJ(1);
        try {
            aVMDLDataLoader = this.LJIIIZ;
        } finally {
            try {
            } finally {
            }
        }
        if (aVMDLDataLoader == null) {
            return;
        }
        aVMDLDataLoader.clearNetinfoCache();
    }

    public final boolean LJJJJLL() {
        AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure = this.LJIIJ;
        if (aVMDLDataLoaderConfigure == null || TextUtils.isEmpty(aVMDLDataLoaderConfigure.mPrecisePreloadConfigStr)) {
            return false;
        }
        try {
            if (JSONObjectProtectorUtils.getInt(new JSONObject(this.LJIIJ.mPrecisePreloadConfigStr), "enable") <= 0) {
                return false;
            }
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "ismdlpre10preena", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final void LJJLL() {
        this.LJJIFFI.LIZJ(2);
        try {
            if (this.LIZJ != 0) {
                TTVideoEngineLog.e("DataLoaderHelper", "DataLoader not start need start dataloader");
            } else {
                this.LJIIIZ.startPcdn();
            }
        } finally {
            this.LJJIFFI.LJFF(2);
        }
    }

    public final void LJJZZIII() {
        if (this.LIZJ != 0) {
            TTVideoEngineLog.d("DataLoaderHelper", "dataloader not started, not allow set play info");
            return;
        }
        if (this.LJJJJ <= 0) {
            return;
        }
        this.LJJIFFI.LIZJ(1);
        this.LJIIIZ.setIntValue(7410, C445690HSy.LJFF().LIZIZ);
        C0IT3.LIZ().getClass();
        this.LJIIIZ.setIntValue(7409, -1);
        this.LJJIFFI.LJFF(1);
    }

    public final void LJJIIZ() {
        TTVideoEngineLog.d("DataLoaderHelper", "start do cancel all wait reqs");
        if (this.LJIIIZ != null && this.LIZJ == 0) {
            this.LJJIFFI.LIZJ(1);
            try {
                this.LJIIIZ.cancelAllPreloadWaitReqs();
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        TTVideoEngineLog.e("DataLoaderHelper", "need start mdl first");
    }

    public final void LJJJJZI() {
        if (this.LJJJJZ == 1) {
            C2371481Hlf c2371481Hlf = this.LJIIJJI;
            c2371481Hlf.getClass();
            long longValue = AVMDLDataLoader.getInstance().getLongValue(7425);
            if (longValue != -1 && longValue != 0) {
                c2371481Hlf.LIZJ = true;
                CacheModule.setProxyUrlGenerator(longValue);
            } else {
                c2371481Hlf.LIZJ = false;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MediaDataLoader start complete , urlGeneratorMethod = ");
                sb.append(longValue);
                sb.append(" hlsProxyValid: ");
                sb.append(c2371481Hlf.LIZJ);
                TTVideoEngineLog.i("DataLoaderHelperAdapter", StringBuilderCache.release(sb));
            }
            this.LJJJLL = this.LJIIJJI.LIZJ;
        }
        this.LIZ.onNotify(11, 0L, 0L, "mdl start complete");
        this.LIZ.onStartComplete();
    }

    @Override // com.ss.mediakit.medialoader.AVMDLStartCompleteListener
    public final void onStartComplete() {
        this.LJJLIIIJJI = true;
        if (this.LJJLIIIJILLIZJL == IVideoEventLogger.MdlInitializeState.Initializing.ordinal()) {
            this.LJJLIIIJILLIZJL = IVideoEventLogger.MdlInitializeState.InitializeComplete.ordinal();
        }
        TTVideoEngineLog.d("DataLoaderHelper", "MediaDataLoader start complete");
        if (PlayerSettingCenter.isNotifyMDLStartCompleteFirst().booleanValue()) {
            LJJJJZI();
        }
        C21717019sD c21717019sD = C0IN3.LIZ;
        c21717019sD.LIZIZ();
        c21717019sD.LJI();
        int i = C445690HSy.LJFF().LIZ;
        this.LJJIIZ = i;
        AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
        if (aVMDLDataLoader != null) {
            aVMDLDataLoader.setIntValue(7219, i);
            if (!C0IOV.LIZ.LJIILJJIL() && TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("strategy center running failed, set mdl preload strategy back ");
                sb.append(this.LJJJ);
                TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
                this.LJIIIZ.setIntValue(1030, this.LJJJ);
            }
        }
        if (!PlayerSettingCenter.isNotifyMDLStartCompleteFirst().booleanValue()) {
            LJJJJZI();
        }
    }

    public DataLoaderHelper() {
        this.LIZ = new C2378571Hx6();
        this.LIZIZ = null;
        this.LIZJ = 1;
        this.LIZLLL = new C2378551Hx4();
        this.LJ = new C2378551Hx4();
        this.LJFF = new C2378551Hx4();
        this.LJI = new C2378551Hx4();
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new ReentrantLock();
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = new C2371481Hlf();
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = 0;
        this.LJIJI = false;
        this.LJIJJ = -1L;
        this.LJIJJLI = 0L;
        this.LJIL = true;
        this.LJJ = 0;
        this.LJJI = false;
        this.LJJII = 0;
        this.LJJIII = 0;
        this.LJJIIJ = null;
        this.LJJIIJZLJL = null;
        this.LJJIIZ = -1;
        this.LJJIIZI = 0;
        this.LJJIJ = false;
        this.LJJIJIIJI = 0;
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = false;
        this.LJJIJL = 0;
        this.LJJIJLIJ = false;
        this.LJJIL = null;
        this.LJJIZ = 0;
        this.LJJJ = 0;
        this.LJJJI = 0;
        this.LJJJIL = 0;
        this.LJJJJ = 0;
        this.LJJJJI = 0;
        this.LJJJJIZL = 0;
        this.LJJJJJ = 0;
        this.LJJJJJL = 0;
        this.LJJJJL = false;
        this.LJJJJLI = new C2378561Hx5();
        this.LJJJJLL = 0;
        this.LJJJJZ = 0;
        this.LJJJJZI = 0;
        this.LJJJLIIL = 0;
        this.LJJJLL = false;
        this.LJJJLZIJ = 0;
        this.LJJJZ = 0;
        this.LJJL = 0;
        this.LJJLI = 0;
        this.LJJLIIIIJ = new ArrayList<>();
        this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.None.ordinal();
        this.LJJLIIIJILLIZJL = IVideoEventLogger.MdlInitializeState.Default.ordinal();
        this.LJJLIIIJJI = false;
        this.LJJLIIIJJIZ = null;
        this.LJJLIIIJL = new CountDownLatch(0);
        this.LJJLIIIJLJLI = 0;
        this.LJJLIIIJLLLLLLLZ = new Object();
        this.LJJLIIJ = new HashMap();
        this.LJIILJJIL = C469540IMr.LIZIZ();
        this.LIZJ = 1;
        this.LJIIJ = AVMDLDataLoaderConfigure.getDefaultonfigure();
        new VCTrace();
        this.LJJIFFI = new C20040413Mp(EngineGlobalConfig.getInstance().LJIILL);
    }

    public final void LJJIIJZLJL() {
        PlaylistLoaderManager playlistLoaderManager;
        ArrayList arrayList = new ArrayList();
        if (this.LJ.LIZIZ() > 0) {
            while (true) {
                C2378541Hx3 c2378541Hx3LJ = this.LJ.LJ();
                if (c2378541Hx3LJ == null) {
                    break;
                }
                if (c2378541Hx3LJ.LJIIIIZZ >= 10000) {
                    arrayList.add(c2378541Hx3LJ);
                } else {
                    VideoInfoFetcher videoInfoFetcher = c2378541Hx3LJ.LJIIJ;
                    if (videoInfoFetcher != null) {
                        videoInfoFetcher.cancel();
                    }
                    LJIIJJI(c2378541Hx3LJ);
                }
            }
            for (int i = 0; i < arrayList.size(); i++) {
                this.LJ.LIZJ((C2378541Hx3) arrayList.get(i));
            }
            arrayList.clear();
        }
        if (this.LIZLLL.LIZIZ() > 0) {
            while (true) {
                C2378541Hx3 c2378541Hx3LJ2 = this.LIZLLL.LJ();
                if (c2378541Hx3LJ2 == null) {
                    break;
                }
                if (c2378541Hx3LJ2.LJIIIIZZ >= 10000) {
                    arrayList.add(c2378541Hx3LJ2);
                } else {
                    VideoInfoFetcher videoInfoFetcher2 = c2378541Hx3LJ2.LJIIJ;
                    if (videoInfoFetcher2 != null) {
                        videoInfoFetcher2.cancel();
                    }
                    LJIIJJI(c2378541Hx3LJ2);
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.LIZLLL.LIZJ((C2378541Hx3) arrayList.get(i2));
            }
            arrayList.clear();
        }
        if (this.LJFF.LIZIZ() > 0) {
            boolean z = false;
            while (true) {
                C2378541Hx3 c2378541Hx3LJ3 = this.LJFF.LJ();
                if (c2378541Hx3LJ3 == null) {
                    break;
                }
                if (c2378541Hx3LJ3.LJIIIIZZ >= 10000) {
                    arrayList.add(c2378541Hx3LJ3);
                } else {
                    LJIIJJI(c2378541Hx3LJ3);
                    z = true;
                }
            }
            if (z) {
                if (this.LJJJJZ == 1 && (playlistLoaderManager = this.LJIIJJI.LIZ) != null) {
                    playlistLoaderManager.cancelAll();
                }
                this.LJIIIZ.cancelAll();
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                this.LJFF.LIZJ((C2378541Hx3) arrayList.get(i3));
            }
            arrayList.clear();
        }
    }

    public final void LJIIZILJ() throws NumberFormatException, UnsupportedEncodingException {
        String strApiStringForFetchVideoModel;
        String strAuthStringForFetchVideoModel;
        C469550IMs c469550IMsLIZ;
        PreloaderVidItemListener preloaderVidItemListener;
        if (this.LJIIIZ == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "[preload] need load mdl first.");
            return;
        }
        C2378551Hx4 c2378551Hx4 = this.LIZLLL;
        c2378551Hx4.LIZ.lock();
        String str = null;
        if (c2378551Hx4.LIZIZ.size() == 0) {
            c2378551Hx4.LIZ.unlock();
            return;
        }
        final C2378541Hx3 c2378541Hx3 = c2378551Hx4.LIZIZ.get(r1.size() - 1);
        c2378551Hx4.LIZ.unlock();
        if (c2378541Hx3 != null && this.LJ.LIZJ(c2378541Hx3)) {
            this.LIZLLL.LJ();
            if (c2378541Hx3.LIZJ == null && c2378541Hx3.LJIILLIIL == null) {
                if (c2378541Hx3.LJIIL != null && ((CopyOnWriteArrayList) c2378541Hx3.LJIL).size() == 1) {
                    ((CopyOnWriteArrayList) c2378541Hx3.LJIL).remove(0);
                }
                HashMap map = new HashMap();
                PreloaderVidItem preloaderVidItem = c2378541Hx3.LJIIL;
                if (preloaderVidItem != null && preloaderVidItem.mCodecType.equals("bytevc2")) {
                    map.put("codec_type", "4");
                } else {
                    PreloaderVidItem preloaderVidItem2 = c2378541Hx3.LJIIL;
                    if (preloaderVidItem2 != null && preloaderVidItem2.mCodecType.equals("bytevc1")) {
                        map.put("codec_type", "3");
                    }
                }
                PreloaderVidItem preloaderVidItem3 = c2378541Hx3.LJIIL;
                if (preloaderVidItem3 != null && preloaderVidItem3.mDashEnable) {
                    map.put("format_type", "dash");
                }
                PreloaderVidItem preloaderVidItem4 = c2378541Hx3.LJIIL;
                if (preloaderVidItem4 != null && preloaderVidItem4.mHttpsEnable) {
                    map.put("ssl", ProfileManager.VERSION);
                }
                PreloaderVidItem preloaderVidItem5 = c2378541Hx3.LJIIL;
                if (preloaderVidItem5 != null && (preloaderVidItemListener = preloaderVidItem5.mListener) != null) {
                    strApiStringForFetchVideoModel = preloaderVidItemListener.apiString(map, c2378541Hx3.LIZ, preloaderVidItem5.mApiVersion);
                    PreloaderVidItem preloaderVidItem6 = c2378541Hx3.LJIIL;
                    strAuthStringForFetchVideoModel = preloaderVidItem6.mListener.authString(c2378541Hx3.LIZ, preloaderVidItem6.mApiVersion);
                    if (c2378541Hx3.LJIIL.mBoeEnable) {
                        strApiStringForFetchVideoModel = TTHelper.LIZJ(strApiStringForFetchVideoModel);
                    }
                    c2378541Hx3.LJIILIIL = strApiStringForFetchVideoModel;
                } else {
                    strApiStringForFetchVideoModel = null;
                    strAuthStringForFetchVideoModel = null;
                }
                if (this.LIZ != null && TextUtils.isEmpty(c2378541Hx3.LJIILIIL)) {
                    strApiStringForFetchVideoModel = this.LIZ.apiStringForFetchVideoModel(map, c2378541Hx3.LIZ, c2378541Hx3.LJIIIZ);
                    strAuthStringForFetchVideoModel = this.LIZ.authStringForFetchVideoModel(c2378541Hx3.LIZ, c2378541Hx3.LJIIIZ);
                    if (c2378541Hx3.LJIIL.mBoeEnable) {
                        strApiStringForFetchVideoModel = TTHelper.LIZJ(strApiStringForFetchVideoModel);
                    }
                    c2378541Hx3.LJIILIIL = C0HKT.LIZ(strApiStringForFetchVideoModel);
                }
                C0IT3.LIZ().getClass();
                String strLIZ = C0HKT.LIZ(strApiStringForFetchVideoModel);
                synchronized (PreloaderVidItem.class) {
                    c469550IMsLIZ = this.LJIILJJIL.LIZ(c2378541Hx3.LIZ, strLIZ);
                }
                if (c469550IMsLIZ != null && !c469550IMsLIZ.LIZJ) {
                    c2378541Hx3.LIZJ = c469550IMsLIZ.LIZ;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.i("DataLoaderHelper", String.format("[preload] get videoModel , videoId = %s", c2378541Hx3.LIZ));
                    }
                    LJIIIIZZ(c2378541Hx3);
                    return;
                }
                PreloaderVidItem preloaderVidItem7 = c2378541Hx3.LJIIL;
                if (preloaderVidItem7 == null) {
                    return;
                }
                VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(this.LJIIL, preloaderVidItem7.getNetClient());
                c2378541Hx3.LJIIJ = videoInfoFetcher;
                videoInfoFetcher.setListener(new VideoInfoFetcher.FetcherListener(c2378541Hx3) { // from class: X.1HxA
                    public final WeakReference<C2378541Hx3> LIZ;

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onLog(String str2) {
                    }

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onRetry(Error error) {
                    }

                    {
                        this.LIZ = new WeakReference<>(c2378541Hx3);
                    }

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onCompletion(VideoModel videoModel, Error error) throws NumberFormatException, UnsupportedEncodingException {
                        C2378541Hx3 c2378541Hx32 = this.LIZ.get();
                        if (c2378541Hx32 == null) {
                            return;
                        }
                        c2378541Hx32.LIZJ = videoModel;
                        c2378541Hx32.LIZLLL = error;
                        InterfaceC2371511Hli interfaceC2371511Hli = c2378541Hx32.LJIIJJI;
                        if (interfaceC2371511Hli != null) {
                            ((C2378581Hx7) interfaceC2371511Hli).LIZ(c2378541Hx32);
                        }
                    }

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onStatusException(int i, String str2) throws NumberFormatException, UnsupportedEncodingException {
                        C2378541Hx3 c2378541Hx32 = this.LIZ.get();
                        if (c2378541Hx32 == null) {
                            return;
                        }
                        if (i != 0 && i != 10) {
                            c2378541Hx32.LIZLLL = new Error("kTTVideoErrorDomainFetchingInfo", -7996);
                        }
                        InterfaceC2371511Hli interfaceC2371511Hli = c2378541Hx32.LJIIJJI;
                        if (interfaceC2371511Hli != null) {
                            ((C2378581Hx7) interfaceC2371511Hli).LIZ(c2378541Hx32);
                        }
                    }
                });
                c2378541Hx3.LJIIJ.setResolutionMap(c2378541Hx3.LJIIL.mResolutionMap);
                c2378541Hx3.LJIIJ.setVideoID(c2378541Hx3.LJIIL.mVideoId);
                c2378541Hx3.LJIIJ.setUseVideoModelCache(true);
                VideoInfoFetcher videoInfoFetcher2 = c2378541Hx3.LJIIJ;
                int i = c2378541Hx3.LJIIL.mApiVersion;
                if (i != 2 && i != 4) {
                    str = strAuthStringForFetchVideoModel;
                }
                videoInfoFetcher2.fetchInfo(strLIZ, str, i);
                return;
            }
            LJIIIIZZ(c2378541Hx3);
        }
    }

    public final void LJJIIJ() {
        PlaylistLoaderManager playlistLoaderManager;
        if (this.LJIIIZ != null && this.LIZJ == 0) {
            if (this.LJJJJI == 1) {
                C0IOS c0ios = C0IOV.LIZ;
                if (c0ios.LJIILJJIL()) {
                    c0ios.LJIIIZ().businessEvent(31205, 1);
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DataLoaderHelper", "[preload] cancelAllTasks.");
            }
            if (C0IQ1.LIZ.LJJJJ(2037) > 0) {
                if (this.LJJJJZ == 1 && (playlistLoaderManager = this.LJIIJJI.LIZ) != null) {
                    playlistLoaderManager.cancelAll();
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("DataLoaderHelper", "[originPreload] cancel all origin preload tasks.");
                }
                ArrayList arrayList = new ArrayList();
                if (this.LJ.LIZIZ() > 0) {
                    while (true) {
                        C2378541Hx3 c2378541Hx3LJ = this.LJ.LJ();
                        if (c2378541Hx3LJ == null) {
                            break;
                        }
                        if (c2378541Hx3LJ.LJIIIIZZ >= 10000) {
                            arrayList.add(c2378541Hx3LJ);
                        } else {
                            c2378541Hx3LJ.LIZJ();
                            LJIIJJI(c2378541Hx3LJ);
                        }
                    }
                    for (int i = 0; i < arrayList.size(); i++) {
                        this.LJ.LIZJ((C2378541Hx3) arrayList.get(i));
                    }
                    arrayList.clear();
                }
                C0IOV.LIZ.LJIIIZ().businessEvent(31231, "");
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.w("DataLoaderHelper", "[originPreload] remove all urlMedias.");
                }
                synchronized (this.LJJLIIIJLLLLLLLZ) {
                    Iterator it = ((HashMap) this.LJJLIIJ).entrySet().iterator();
                    while (it.hasNext()) {
                        String str = ((C13SM) ((Map.Entry) it.next()).getValue()).LJIIJJI;
                        if (!TextUtils.isEmpty(str) && str.equals("offline_active_mode")) {
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.d("DataLoaderHelper", "[originPreload] keep offline_active_mode.");
                            }
                        } else {
                            it.remove();
                        }
                    }
                }
                return;
            }
            this.LJJIFFI.LIZJ(1);
            try {
                LJJIIJZLJL();
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        TTVideoEngineLog.e("DataLoaderHelper", "need start mdl first");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZI() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJJZZI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJLI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJJJJLI():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.0IOO] */
    /* JADX WARN: Type inference failed for: r0v62, types: [X.0HRJ] */
    public final void LJJLJ() {
        boolean z;
        Throwable targetException;
        int i;
        this.LJJIFFI.LIZJ(2);
        try {
            if (this.LIZJ == 0) {
                TTVideoEngineLog.e("DataLoaderHelper", "DataLoader has started not need start");
                if (i > 0) {
                    return;
                } else {
                    return;
                }
            }
            this.LJJLIIIJILLIZJL = IVideoEventLogger.MdlInitializeState.Initializing.ordinal();
            if (LJJJJLI()) {
                this.LJ.LIZJ = 4L;
                this.LIZLLL.LIZJ = 20L;
                if (this.LJIIJ == null) {
                    this.LJIIJ = AVMDLDataLoaderConfigure.getDefaultonfigure();
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!TextUtils.isEmpty(C21717719sK.LIZJ)) {
                        jSONObject.put("app_channel", C21717719sK.LIZJ);
                    }
                    if (!TextUtils.isEmpty(C21717719sK.LIZIZ)) {
                        jSONObject.put("app_name", C21717719sK.LIZIZ);
                    }
                    if (!TextUtils.isEmpty(C21717719sK.LJ)) {
                        jSONObject.put("device_id", C21717719sK.LJ);
                    }
                    if (!TextUtils.isEmpty(C21717719sK.LIZLLL)) {
                        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, C21717719sK.LIZLLL);
                    }
                    int i2 = C21717719sK.LIZ;
                    if (i2 >= 0) {
                        jSONObject.put(Constants.APP_ID, i2);
                    }
                    if (jSONObject.has(Constants.APP_ID)) {
                        this.LJIIJ.mAppInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        this.LJIIJ.mAppID = C21717719sK.LIZ;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "st", "org/json/JSONException", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                }
                if (this.LJIIZILJ != null) {
                    this.LJIIJ.mEnableReportTaskLog = 1;
                }
                if (this.LJJIJIL) {
                    this.LJIIJ.mCloseLocalServer = 1;
                }
                this.LJIIIZ.setConfigure(this.LJIIJ);
                ScheduledExecutorService scheduledExecutorService = C2370591HkE.LIZLLL;
                final C2370591HkE c2370591HkE = C2178831A8w.LIZ;
                final AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
                c2370591HkE.LIZ = aVMDLDataLoader;
                Objects.requireNonNull(aVMDLDataLoader);
                aVMDLDataLoader.setDownloaderCallback(new AVMDLDataLoader.MDLDownloaderCallback(aVMDLDataLoader) { // from class: X.1HkP
                    @Override // com.ss.mediakit.medialoader.AVMDLDataLoader.MDLDownloaderCallback
                    public final int onInfos(int i3, int i4, long j, String str) {
                        if (i3 == -1 && i4 == 0) {
                            c2370591HkE.LIZJ = 1;
                            return 0;
                        }
                        return 0;
                    }
                });
                if (this.LJJJJZ == 1) {
                    C2371481Hlf c2371481Hlf = this.LJIIJJI;
                    String str = this.LJIIJ.mCacheDir;
                    c2371481Hlf.getClass();
                    C2371481Hlf.LIZJ(str);
                }
                if (this.LJIIIZ.start() >= 0) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.i("DataLoaderHelper", "[preload] preload strategy " + this.LJJIZ);
                    }
                    LJJZZI();
                    long longValue = this.LJIIIZ.getLongValue(7218);
                    this.LJIJJ = longValue;
                    if (longValue == -1) {
                        this.LJIL = true;
                    }
                    if (this.LJJIJIIJIL == 1 && this.LJJI && longValue > 0) {
                        try {
                            Class<?> clsLJIIJ = TTHelper.LJIIJ(CameraPositionSearchWaitTime.DEFAULT, "com.ss.ttm.player.TTPlayer");
                            Method declaredMethod = clsLJIIJ.getDeclaredMethod("registerNativeMdl", Long.TYPE);
                            declaredMethod.setAccessible(true);
                            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsLJIIJ, new Object[]{Long.valueOf(this.LJIJJ)})).intValue() == 0) {
                                TTVideoEngineLog.i("DataLoaderHelper", "firstNativeMDL effect");
                                if (PlayerSettingCenter.getUseTTVideoEngineV2()) {
                                    C468760IJr.Fg = true;
                                } else {
                                    TTVideoEngineImpl.kh = true;
                                }
                                this.LJIL = false;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.tt.dat2", "st", "java/lang/Throwable", ProfileManager.VERSION);
                            TTVideoEngineLog.e("DataLoaderHelper", th.toString());
                            if ((th instanceof InvocationTargetException) && (targetException = th.getTargetException()) != null) {
                                TTVideoEngineLog.e("DataLoaderHelper", targetException.toString());
                            }
                        }
                    }
                    if (this.LJIIIZ.getLongValue(9407) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LJJIJLIJ = z;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.i("DataLoaderHelper", "start: get mdlprotocolHandle: " + this.LJIJJ);
                    }
                    C2378621HxB c2378621HxB = this.LJIILLIIL;
                    final AVMDLDataLoader aVMDLDataLoader2 = this.LJIIIZ;
                    int i3 = this.LJJII;
                    if (c2378621HxB.LIZIZ == null && c2378621HxB.LIZ == null && i3 > 0) {
                        c2378621HxB.LIZIZ = new TransmitTimerTask(aVMDLDataLoader2) { // from class: X.0HRJ
                            public CallbackRunnable _d_p;
                            public final AVMDLDataLoader b;

                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                try {
                                    StackCarrier.replay(this);
                                    try {
                                        AVMDLDataLoader aVMDLDataLoader3 = this.b;
                                        if (aVMDLDataLoader3 != null) {
                                            aVMDLDataLoader3.onLogInfo(70, 0, aVMDLDataLoader3.getStringValue(1011));
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.tt.dat39", "com_ss_ttvideoengine_DataLoaderHelper$DataLoaderHeartBeat$MyHeartBeatTask_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                                        TTVideoEngineLog.d(e2);
                                    }
                                } finally {
                                    StackCarrier.restore(this);
                                }
                            }

                            {
                                this.b = aVMDLDataLoader2;
                            }
                        };
                        PthreadTimer pthreadTimer = new PthreadTimer("DataLoaderHelper$DataLoaderHeartBeat");
                        c2378621HxB.LIZ = pthreadTimer;
                        long j = i3;
                        pthreadTimer.schedule(c2378621HxB.LIZIZ, j, j);
                    }
                    this.LIZJ = 0;
                    if (this.LJJLIIIJJI && this.LJJLIIIJILLIZJL == IVideoEventLogger.MdlInitializeState.Initializing.ordinal()) {
                        this.LJJLIIIJILLIZJL = IVideoEventLogger.MdlInitializeState.InitializeComplete.ordinal();
                    }
                    this.LJJIIJ = new InterfaceC445700HSz() { // from class: X.0IOO
                        @Override // X.InterfaceC445700HSz
                        public final /* synthetic */ void LIZIZ(int i4, int i5) {
                        }

                        @Override // X.InterfaceC445700HSz
                        public final void LIZ(int i4, int i5, int i6) {
                            if (i4 != 0) {
                                return;
                            }
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("access changed, from: ");
                                sb.append(i5);
                                sb.append(" to: ");
                                sb.append(i6);
                                TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
                            }
                            DataLoaderHelper dataLoaderHelper = this.LIZ;
                            dataLoaderHelper.LJJIIZ = i6;
                            dataLoaderHelper.LJJLIIIJLJLI(1000, 1);
                            this.LIZ.LJJLIIIJLJLI(1104, i6);
                        }
                    };
                    this.LJJIIJZLJL = new WeakReference<>(this.LJJIIJ);
                    C445690HSy.LJFF().LJIIJ(this.LJJIIJZLJL);
                    int longValue2 = (int) this.LJIIIZ.getLongValue(7433);
                    this.LJIJJLI = MediaPlayerWrapper.getDemuxerFactory(longValue2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KeyIsGetDemuxerVersion: ");
                    sb.append(longValue2);
                    sb.append(", handle: ");
                    sb.append(this.LJIJJLI);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
                    if (this.LJIJJLI != 0) {
                        TTVideoEngineLog.d("DataLoaderHelper", "set KeyIsSetDemuxerHandle");
                        this.LJIIIZ.setLongValue(7432, this.LJIJJLI);
                    }
                    TTVideoEngineLog.d("DataLoaderHelper", "DataLoader start.");
                    this.LJJIFFI.LJFF(2);
                    if (EngineGlobalConfig.getInstance().LJIILLIIL > 0) {
                        this.LJJIFFI.LJI(1);
                        return;
                    }
                    return;
                }
                this.LJJLIIIJILLIZJL = IVideoEventLogger.MdlInitializeState.InitializeError.ordinal();
                this.LJJLIIIJJIZ = "start data loader fail";
                throw new Exception("start data loader fail");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initMdlFail:");
            sb2.append(AVMDLDataLoader.getLoadFailMsg());
            String strRelease = StringBuilderCache.release(sb2);
            this.LJJLIIIJILLIZJL = IVideoEventLogger.MdlInitializeState.InitializeError.ordinal();
            throw new Exception(strRelease);
        } finally {
            this.LJJIFFI.LJFF(2);
            if (EngineGlobalConfig.getInstance().LJIILLIIL > 0) {
                this.LJJIFFI.LJI(1);
            }
        }
    }

    public /* synthetic */ DataLoaderHelper(int i) {
        this();
    }

    public final synchronized void LJJLIIIJL(C2178841A8x c2178841A8x) {
        this.LJIIZILJ = c2178841A8x;
    }

    public static void LJIIJJI(C2378541Hx3 c2378541Hx3) {
        if (c2378541Hx3.LJIIZILJ) {
            return;
        }
        c2378541Hx3.LJIIZILJ = true;
        if (c2378541Hx3.LIZLLL() != null) {
            c2378541Hx3.LIZLLL().preloadItemInfo(new PreLoaderItemCallBackInfo(5));
        }
    }

    public final C13RY LJJII(String str) {
        DataLoaderCacheInfo dataLoaderCacheInfoLJJJ = LJJJ(str);
        if (dataLoaderCacheInfoLJJJ != null) {
            C13RY c13ry = new C13RY();
            c13ry.LIZIZ = dataLoaderCacheInfoLJJJ.mMediaSize;
            c13ry.LIZJ = dataLoaderCacheInfoLJJJ.mCacheSizeFromZero;
            c13ry.LIZ = dataLoaderCacheInfoLJJJ.mLocalFilePath;
            return c13ry;
        }
        return null;
    }

    public final void LJJLIL(String[] strArr) {
        TTVideoEngineLog.d("DataLoaderHelper", "set protect dirs avoid clear when use clear interface");
        this.LJJIFFI.LIZJ(2);
        try {
            this.LJIIJ.setProtectCacheDirs(strArr);
        } finally {
            this.LJJIFFI.LJFF(2);
        }
    }

    public static String LJIIJ(HashMap map) {
        if (map != null && map.size() >= 1) {
            StringBuilder sb = new StringBuilder();
            for (String str : map.keySet()) {
                sb.append(str);
                sb.append(": ");
                sb.append((String) map.get(str));
                sb.append("\r\n");
            }
            return sb.toString();
        }
        return null;
    }

    public final void LJI(C20052813Rj c20052813Rj) {
        C13R5 c13r5;
        C13RB c13rb = c20052813Rj.LJIIIIZZ;
        C2378531Hx2 c2378531Hx2 = null;
        if (c13rb != null) {
            c13r5 = new C13R5(c13rb);
        } else {
            c13r5 = null;
        }
        IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener = c20052813Rj.LJ;
        if (iPreLoaderItemCallBackListener != null) {
            c2378531Hx2 = new C2378531Hx2(this, iPreLoaderItemCallBackListener);
        }
        C0IOV.LIZ.LJIIIZ().addPriorityTask(c20052813Rj.LIZJ(), c13r5, c2378531Hx2);
    }

    public final void LJJ(PreloaderURLItem preloaderURLItem) {
        if (preloaderURLItem == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "[preload] url item invalid");
            return;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            LIZLLL(preloaderURLItem.getKey(), preloaderURLItem.getVideoId(), preloaderURLItem.getPreloadSize(), null, null, preloaderURLItem);
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final void LJJIJIIJI(int i) {
        this.LJJIFFI.LIZJ(1);
        if (this.LJIIJ.mLoaderType != i && i != 0) {
            try {
                try {
                    this.LJIIIZ.setIntValue(7227, i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "chloa1ty", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d("DataLoaderHelper", "set backup loader type failed");
                }
            } finally {
                this.LJJIFFI.LJFF(1);
            }
        }
    }

    public final String LJJJJI(String str) {
        String stringValueByStr = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
                if (aVMDLDataLoader != null) {
                    stringValueByStr = aVMDLDataLoader.getStringValueByStr(str, 1014);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "giodis3emphol1i", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
            return stringValueByStr;
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final long LJJJJIZL(int i) {
        this.LJJIFFI.LIZJ(1);
        long j = -1;
        try {
            if (i != 1003) {
                if (i != 1152) {
                    if (i != 1153) {
                        return -1L;
                    }
                    j = this.LJIIJ.mMonitorMinAllowLoadSize;
                } else {
                    j = this.LJIIJ.mMonitorTimeInternal;
                }
            } else if (this.LJJI) {
                j = this.LJIJJ;
            }
            return j;
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final String LJJJJJ(String str) {
        String stringValueByStr = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
                if (aVMDLDataLoader != null) {
                    stringValueByStr = aVMDLDataLoader.getStringValueByStr(str, 1010);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "gpll", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
            return stringValueByStr;
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final String LJJJJJL(String str) {
        String stringValueByStr = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            try {
                AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
                if (aVMDLDataLoader != null) {
                    stringValueByStr = aVMDLDataLoader.getStringValueByStr(str, 1012);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "gpretra1id", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
            return stringValueByStr;
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final void LJJLIIIJ(String str) {
        if (str != null) {
            if (this.LJJIL != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this);
                arrayList.add(str);
                this.LJJIL.LIZ(116, arrayList);
                return;
            }
            C0IOV.LIZ.LJIIIZ().removePriorityTask(str);
        }
    }

    public final void LJJLIIIJILLIZJL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "res6pretra1id", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
            if (this.LJIIIZ != null && this.LIZJ == 0) {
                this.LJIIIZ.resetPreloadTraceId(str);
            }
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final long LJJZ(String str) {
        long j = 0;
        if (this.LIZJ != 0) {
            return 0L;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            AVMDLDataLoader aVMDLDataLoader = this.LJIIIZ;
            if (aVMDLDataLoader != null) {
                long jTryQuickGetCacheSize = aVMDLDataLoader.tryQuickGetCacheSize(str);
                if (jTryQuickGetCacheSize > 0) {
                    j = jTryQuickGetCacheSize;
                }
            }
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final String getCheckSumInfo(String str) {
        String checkSumInfo = null;
        try {
            if (this.LIZ != null && !TextUtils.isEmpty(str)) {
                checkSumInfo = this.LIZ.getCheckSumInfo(str);
                return checkSumInfo;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "gchsumi", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
        }
        return checkSumInfo;
    }

    public static DataLoaderCacheInfo LJIILIIL(String str) {
        DataLoaderCacheInfo dataLoaderCacheInfo = null;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length >= 4) {
            dataLoaderCacheInfo = new DataLoaderCacheInfo();
            dataLoaderCacheInfo.mLocalFilePath = strArrSplit[3];
            if (!TextUtils.isEmpty(strArrSplit[0])) {
                dataLoaderCacheInfo.mCacheSizeFromZero = Long.valueOf(strArrSplit[0]).longValue();
            }
            if (!TextUtils.isEmpty(strArrSplit[1])) {
                dataLoaderCacheInfo.mMediaSize = Long.valueOf(strArrSplit[1]).longValue();
            }
        }
        return dataLoaderCacheInfo;
    }

    public static String LJJIJLIJ(C20052813Rj c20052813Rj) {
        String str = null;
        if (c20052813Rj == null || c20052813Rj.LJFF == null) {
            return null;
        }
        if (PlayerSettingCenter.getScMediaTransportOpt().booleanValue()) {
            if (c20052813Rj.LIZIZ()) {
                String strLIZJ = c20052813Rj.LIZJ();
                if (!TextUtils.isEmpty(strLIZJ)) {
                    str = strLIZJ;
                }
            }
            if (TextUtils.isEmpty(str)) {
                return c20052813Rj.LJFF.toMediaInfoJsonString();
            }
            return str;
        }
        String mediaInfoJsonString = c20052813Rj.LJFF.toMediaInfoJsonString();
        if (!c20052813Rj.LIZIZ()) {
            return mediaInfoJsonString;
        }
        String strLIZJ2 = c20052813Rj.LIZJ();
        if (TextUtils.isEmpty(strLIZJ2)) {
            return mediaInfoJsonString;
        }
        return strLIZJ2;
    }

    public final String LJIIIZ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("mdl://")) {
                return str;
            }
            int iIndexOf = str.indexOf("?");
            if (iIndexOf == -1) {
                return null;
            }
            String localAddr = this.LJIIIZ.getLocalAddr();
            if (TextUtils.isEmpty(localAddr)) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer("http://");
            stringBuffer.append(localAddr);
            stringBuffer.append(str.substring(iIndexOf));
            String string = stringBuffer.toString();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("DataLoaderHelper", O.C("_proxyUrl: ", string));
            }
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "get23", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("DataLoaderHelper", O.C("get proxy url failed: ", str));
            }
            return str;
        }
    }

    public final boolean LJIJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("mdl://") || lowerCase.startsWith("http://127.0.0.1") || lowerCase.startsWith("http://localhost") || lowerCase.startsWith("file://") || lowerCase.startsWith("/") || C434510Gu6.LIZIZ(str)) {
            return false;
        }
        if ((this.LJJIJL != 1 || (!this.LJJIJLIJ && (this.LJJJJZ != 1 || !this.LJJJLL))) && C434510Gu6.LIZ(str)) {
            return false;
        }
        return true;
    }

    public final void LJIL(C20052813Rj c20052813Rj) {
        IVideoModel iVideoModel;
        if (c20052813Rj != null && (iVideoModel = c20052813Rj.LJFF) != null && c20052813Rj.LJI != null) {
            if (TextUtils.isEmpty(iVideoModel.getVideoRefStr(2))) {
                TTVideoEngineLog.e("DataLoaderHelper", "[preload] videoId invalid.");
                if (c20052813Rj.LJ != null) {
                    PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                    preLoaderItemCallBackInfo.preloadError = new Error("kTTVideoErrorDomainDataLoaderPreload", -100001);
                    c20052813Rj.LJ.preloadItemInfo(preLoaderItemCallBackInfo);
                    return;
                }
                return;
            }
            String str = c20052813Rj.LIZLLL;
            if (this.LJJIL != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this);
                arrayList.add(c20052813Rj);
                arrayList.add(str);
                this.LJJIL.LIZ(111, arrayList);
                return;
            }
            LJFF(c20052813Rj, str);
            return;
        }
        TTVideoEngineLog.e("DataLoaderHelper", "[preload] addTask videoModel input invalid");
        if (c20052813Rj != null && c20052813Rj.LJ != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo2 = new PreLoaderItemCallBackInfo(3);
            preLoaderItemCallBackInfo2.preloadError = new Error("kTTVideoErrorDomainDataLoaderPreload", -100001);
            c20052813Rj.LJ.preloadItemInfo(preLoaderItemCallBackInfo2);
        }
    }

    public final void LJJIJIL(boolean z) {
        AVMDLDataLoader aVMDLDataLoader;
        PlaylistLoaderManager playlistLoaderManager;
        if (this.LIZJ != 0) {
            return;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            if (this.LJJJJZ == 1 && (playlistLoaderManager = this.LJIIJJI.LIZ) != null) {
                playlistLoaderManager.clearAllPlaylistCache();
            }
            aVMDLDataLoader = this.LJIIIZ;
        } finally {
            try {
            } finally {
            }
        }
        if (aVMDLDataLoader == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "mInnerDataLoader == null");
            return;
        }
        if (z) {
            aVMDLDataLoader.forceClearAllCaches();
        } else {
            aVMDLDataLoader.clearAllCaches();
        }
    }

    public final void LJJIZ(String str) {
        C2371481Hlf c2371481Hlf;
        PlaylistLoaderManager playlistLoaderManager;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            if (this.LJJJJZ == 1 && (playlistLoaderManager = (c2371481Hlf = this.LJIIJJI).LIZ) != null && playlistLoaderManager.isCacheKey(str)) {
                c2371481Hlf.LIZ.removeFileCache(str);
            } else if (this.LJIIIZ == null) {
                TTVideoEngineLog.e("DataLoaderHelper", "mInnerDataLoader == null");
            } else {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", O.C(" force remove mdl file. key ", str));
                }
                this.LJIIIZ.forceRemoveFileCache(str);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final DataLoaderCacheInfo LJJJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            if (this.LJIIIZ != null && this.LIZJ == 0) {
                return LJIILIIL(this.LJIIIZ.getStringCacheInfo(str));
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    public final long LJJJI(String str) {
        long cacheSize;
        AVMDLDataLoader aVMDLDataLoader;
        PlaylistLoaderManager playlistLoaderManager;
        long j = 0;
        if (this.LIZJ != 0) {
            return 0L;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            if (this.LJJJJZ == 1 && (playlistLoaderManager = this.LJIIJJI.LIZ) != null) {
                cacheSize = playlistLoaderManager.getCacheSize(str);
                if (cacheSize <= 0) {
                }
                return cacheSize;
            }
            cacheSize = 0;
            aVMDLDataLoader = this.LJIIIZ;
        } finally {
            try {
                return j;
            } finally {
            }
        }
        if (aVMDLDataLoader != null) {
            long cacheSize2 = aVMDLDataLoader.getCacheSize(str);
            if (cacheSize2 > 0) {
                j = cacheSize2;
            }
            return j;
        }
        return cacheSize;
    }

    public final String LJJJJL(int i) {
        String str;
        AVMDLDataLoader aVMDLDataLoader;
        this.LJJIFFI.LIZJ(1);
        try {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
            if (i != 0) {
                if (i != 6) {
                    if (i != 1509) {
                        if (i == 9010) {
                            str = this.LJIIJ.mSocketTraingCenterConfigStr;
                        }
                        this.LJJIFFI.LJFF(1);
                        return null;
                    }
                    str = this.LJIIJ.mCustomUA;
                } else {
                    if (this.LJIILL == null && (aVMDLDataLoader = this.LJIIIZ) != null) {
                        this.LJIILL = aVMDLDataLoader.getStringValue(11);
                    }
                    str = this.LJIILL;
                }
            } else {
                str = this.LJIIJ.mCacheDir;
            }
            return str;
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final C13SM LJJJLIIL(String str) {
        C13SM c13sm = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.LJJLIIIJLLLLLLLZ) {
            Map<String, C13SM> map = this.LJJLIIJ;
            if (map != null && !((HashMap) map).isEmpty() && ((HashMap) this.LJJLIIJ).containsKey(str) && (c13sm = (C13SM) ((HashMap) this.LJJLIIJ).get(str)) != null) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[originPreload] remove urlMedia, key:");
                    sb.append(c13sm.LIZ);
                    sb.append(", urlMedia:");
                    sb.append(c13sm);
                    TTVideoEngineLog.w("DataLoaderHelper", StringBuilderCache.release(sb));
                }
                ((HashMap) this.LJJLIIJ).remove(c13sm);
            }
        }
        return c13sm;
    }

    public final void LJJLIIIJJIZ(Context context) {
        final C21716319s6 c21716319s6;
        if (context == null) {
            TTVideoEngineLog.d("DataLoaderHelper", "set context null");
            return;
        }
        this.LJJIFFI.LIZJ(2);
        try {
            if (this.LJIIL == null) {
                C21717019sD c21717019sD = C0IN3.LIZ;
                c21717019sD.LJII(context);
                if (c21717019sD.LIZIZ != null && (c21716319s6 = c21717019sD.LIZ) != null) {
                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.19sA
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int a = 2;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if ((this.a & 8) > 0) {
                                c21716319s6.LIZ("common");
                            }
                            if ((this.a & 2) > 0) {
                                c21716319s6.LIZ("mdl");
                            }
                            if ((this.a & 1) > 0) {
                                c21716319s6.LIZ("vod");
                            }
                            if ((this.a & 4) > 0) {
                                c21716319s6.LIZ("upload");
                            }
                        }
                    }));
                }
            }
            this.LJIIL = context;
            this.LJJIFFI.LJFF(2);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set context end");
                sb.append(context);
                TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            this.LJJIFFI.LJFF(2);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJJJJ(int i) {
        int intValue;
        this.LJJIFFI.LIZJ(1);
        try {
            switch (i) {
                case 1:
                    intValue = this.LJIIJ.mMaxCacheSize;
                    break;
                case 7:
                    intValue = this.LJIIJ.mEnableExternDNS;
                    break;
                case 8:
                    intValue = this.LJIIJ.mEnableSocketReuse;
                    break;
                case 12:
                    intValue = this.LJJIZ;
                    break;
                case 90:
                    intValue = this.LJIIJ.mDNSMainType;
                    break;
                case 100:
                    intValue = this.LJIIJ.mMaxTlsVersion;
                    break;
                case 101:
                    intValue = this.LJIIJ.mEnableSessionReuse;
                    break;
                case 103:
                    intValue = AVMDLDNSParser.getIntValue(4);
                    break;
                case 105:
                    intValue = AVMDLDNSParser.getIntValue(6);
                    break;
                case 114:
                    intValue = 0;
                    return intValue;
                case 115:
                    intValue = this.LJJIJIIJI;
                    break;
                case 1001:
                    intValue = this.LJIIJ.mEnablePreconnect;
                    break;
                case 1008:
                    intValue = this.LJJIIZ;
                    break;
                case 1150:
                    intValue = this.LJIIJ.mEnableIOManager;
                    break;
                case 2037:
                    intValue = this.LJJLIIIJLJLI;
                    break;
                case 9009:
                    intValue = this.LJJIJLIJ;
                    break;
                case 9016:
                    intValue = this.LJJJJZ;
                    break;
                case 9018:
                    intValue = this.LJJJZ;
                    break;
                case 9019:
                    intValue = this.LJJL;
                    break;
                case 9021:
                    intValue = this.LJJJJZI;
                    break;
                default:
                    intValue = -1;
                    return intValue;
            }
            return intValue;
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final void LJ(C2378541Hx3 c2378541Hx3) {
        ArrayList<C2378541Hx3> arrayListLJIIIIZZ = this.LJI.LJIIIIZZ();
        for (int i = 0; i < arrayListLJIIIIZZ.size(); i++) {
            C2378541Hx3 c2378541Hx32 = arrayListLJIIIIZZ.get(i);
            if (!TextUtils.isEmpty(c2378541Hx32.LIZ) && !TextUtils.isEmpty(c2378541Hx3.LIZ) && c2378541Hx32.LIZ.equals(c2378541Hx3.LIZ)) {
                return;
            }
        }
        this.LJJIFFI.LIZJ(0);
        C2378561Hx5 c2378561Hx5 = this.LJJJJLI;
        String str = c2378541Hx3.LIZ;
        c2378561Hx5.LIZJ.lock();
        if (!c2378561Hx5.LIZLLL.containsKey(str)) {
            if (c2378561Hx5.LIZLLL.size() >= 2) {
                c2378561Hx5.LIZLLL.clear();
            }
            c2378561Hx5.LIZLLL.put(str, new C2378631HxC());
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key :");
            sb.append(str);
            sb.append(" cache end.");
            TTVideoEngineLog.d("PreloadUtil", StringBuilderCache.release(sb));
        }
        C2378631HxC c2378631HxC = c2378561Hx5.LIZLLL.get(str);
        if (c2378631HxC != null) {
            c2378631HxC.LIZLLL = true;
            if (!c2378631HxC.LJ) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cached video trigger preload ");
                    sb2.append(str);
                    sb2.append(" cache end ");
                    TTVideoEngineLog.d("PreloadUtil", StringBuilderCache.release(sb2));
                }
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                long j = c2378631HxC.LIZ;
                C2378571Hx6 c2378571Hx6 = dataLoaderHelper.LIZ;
                if (c2378571Hx6 != null) {
                    c2378571Hx6.onNotify(9, 0L, j, "");
                }
                c2378631HxC.LJ = true;
            }
        } else if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key :");
            sb3.append(str);
            sb3.append(" play info null");
            TTVideoEngineLog.d("PreloadUtil", StringBuilderCache.release(sb3));
        }
        c2378561Hx5.LIZJ.unlock();
        this.LJJIFFI.LJFF(0);
        String str2 = c2378541Hx3.LIZ;
        ArrayList arrayList = null;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.LJIIIIZZ.lock();
                ArrayList<WeakReference<TTVideoEngine>> arrayList2 = this.LJII.get(str2);
                if (arrayList2 != null) {
                    arrayList = new ArrayList();
                    arrayList.addAll(arrayList2);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("get engine ref,rawKey = ");
                        sb4.append(str2);
                        sb4.append(" engine ref count: ");
                        sb4.append(arrayList.size());
                        TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb4));
                    }
                }
                if (arrayList == null || arrayList.size() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Reference reference = (Reference) arrayList.get(i2);
                    if (reference.get() != null) {
                        ((TTVideoEngine) reference.get()).notifyCacheEnd();
                    }
                }
            } finally {
                this.LJIIIIZZ.unlock();
            }
        }
    }

    public final void LJJIIZI(String str) {
        C2378591Hx8 c2378591Hx8LJ;
        C2371481Hlf c2371481Hlf;
        PlaylistLoaderManager playlistLoaderManager;
        C2371481Hlf c2371481Hlf2;
        PlaylistLoaderManager playlistLoaderManager2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.LJIIIZ != null && this.LIZJ == 0) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DataLoaderHelper", "[preload] cancelTask, key:" + str);
            }
            if (C0IQ1.LIZ.LJJJJ(2037) > 0) {
                if (this.LJJJJZ == 1 && (playlistLoaderManager2 = (c2371481Hlf2 = this.LJIIJJI).LIZ) != null && playlistLoaderManager2.isCacheKey(str)) {
                    c2371481Hlf2.LIZ.cancel(str);
                    return;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[originPreload] cancel origin preload, fileKey:");
                    sb.append(str);
                    TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
                }
                C2378541Hx3 c2378541Hx3LJFF = this.LJ.LJFF(str);
                if (c2378541Hx3LJFF != null) {
                    c2378541Hx3LJFF.LIZJ();
                    LJIIJJI(c2378541Hx3LJFF);
                }
                C0IOV.LIZ.LJIIIZ().businessEvent(31229, str);
                LJJJLIIL(str);
                return;
            }
            this.LJJIFFI.LIZJ(1);
            try {
                C2378541Hx3 c2378541Hx3LJFF2 = this.LIZLLL.LJFF(str);
                if (c2378541Hx3LJFF2 != null) {
                    LJIIJJI(c2378541Hx3LJFF2);
                } else {
                    C2378541Hx3 c2378541Hx3LJFF3 = this.LJ.LJFF(str);
                    if (c2378541Hx3LJFF3 != null) {
                        c2378541Hx3LJFF3.LIZJ();
                        LJIIJJI(c2378541Hx3LJFF3);
                    } else {
                        C2378541Hx3 c2378541Hx3LJFF4 = this.LJFF.LJFF(str);
                        if (c2378541Hx3LJFF4 != null) {
                            if (this.LJJJJZ == 1 && (playlistLoaderManager = (c2371481Hlf = this.LJIIJJI).LIZ) != null && playlistLoaderManager.isCacheKey(str)) {
                                c2371481Hlf.LIZ.cancel(str);
                            } else {
                                this.LJIIIZ.cancel(str);
                            }
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.i("DataLoaderHelper", "[preload] cancel preload task in mdl . vid = " + c2378541Hx3LJFF4.LIZ + "key = " + str + ",trace size = " + ((CopyOnWriteArrayList) c2378541Hx3LJFF4.LJIL).size());
                            }
                            if (c2378541Hx3LJFF4.LJIILL != null && PlayerSettingCenter.getEnableFixDashPreloadCancel()) {
                                if (!TextUtils.isEmpty(str) && (c2378591Hx8LJ = c2378541Hx3LJFF4.LJ(str)) != null) {
                                    ((CopyOnWriteArrayList) c2378541Hx3LJFF4.LJIL).remove(c2378591Hx8LJ);
                                }
                                if (((CopyOnWriteArrayList) c2378541Hx3LJFF4.LJIL).isEmpty()) {
                                    LJIIJJI(c2378541Hx3LJFF4);
                                } else {
                                    this.LJFF.LIZJ(c2378541Hx3LJFF4);
                                }
                            } else {
                                LJIIJJI(c2378541Hx3LJFF4);
                            }
                        }
                    }
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", "[preload] cancel preload task. key = " + str);
                }
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        TTVideoEngineLog.e("DataLoaderHelper", "need start mdl first");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0186 A[LOOP:6: B:75:0x0186->B:77:0x018c, LOOP_START, PHI: r5
      0x0186: PHI (r5v1 int) = (r5v0 int), (r5v2 int) binds: [B:74:0x0184, B:77:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0198 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJJIJ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01db A[EDGE_INSN: B:128:0x01db->B:92:0x01db BREAK  A[LOOP:2: B:76:0x019e->B:129:0x019e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.ss.ttvideoengine.PreloaderVideoModelItem r23) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJJI(com.ss.ttvideoengine.PreloaderVideoModelItem):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04e2 A[PHI: r6 r9
      0x04e2: PHI (r6v17 long) = (r6v16 long), (r6v18 long) binds: [B:202:0x04df, B:186:0x0498] A[DONT_GENERATE, DONT_INLINE]
      0x04e2: PHI (r9v14 long) = (r9v13 long), (r9v15 long) binds: [B:202:0x04df, B:186:0x0498] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.C2378541Hx3 r45) throws java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJIIIIZZ(X.1Hx3):void");
    }

    public final void LJIJJ(C2378541Hx3 c2378541Hx3) {
        String str;
        C13SM c13sm;
        String strLIZ;
        PreloaderVideoModelItem preloaderVideoModelItem;
        Map<Integer, String> map;
        String strLJJZZI;
        JSONObject mediaInfoWithTargetVideoInfos;
        PreloaderVidItemListener preloaderVidItemListener;
        this.LJ.LJI(c2378541Hx3);
        String str2 = c2378541Hx3.LIZIZ;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[originPreload] addOriginPreloadTask2VC start, key=");
            sb.append(str2);
            sb.append(", videoId=");
            sb.append(c2378541Hx3.LIZ);
            sb.append(", preloadSize=");
            sb.append(c2378541Hx3.LJ);
            sb.append(", vidItem=");
            sb.append(c2378541Hx3.LJIIL);
            sb.append(", videoModelItem=");
            sb.append(c2378541Hx3.LJIILL);
            sb.append(", urlItem=");
            sb.append(c2378541Hx3.LJIILLIIL);
            TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (TextUtils.isEmpty(c2378541Hx3.LIZ)) {
            str = str2;
        } else {
            str = c2378541Hx3.LIZ;
        }
        String strLJII = TTHelper.LJII(str);
        if (TextUtils.isEmpty(strLJII)) {
            strLJII = str2;
        }
        IVideoModel iVideoModel = c2378541Hx3.LIZJ;
        C2378531Hx2 c2378531Hx2 = null;
        if (iVideoModel != null && (c2378541Hx3.LJIILL != null || c2378541Hx3.LJIIL != null)) {
            C20052813Rj c20052813Rj = new C20052813Rj(iVideoModel);
            c20052813Rj.LIZIZ = strLJII;
            c20052813Rj.LIZJ = c2378541Hx3.LJ;
            c20052813Rj.LJIIIZ = c2378541Hx3.LJIIIIZZ;
            String str3 = c2378541Hx3.LJIILJJIL;
            if (!TextUtils.isEmpty(str3)) {
                c20052813Rj.LJIJJ = str3;
            }
            String str4 = c2378541Hx3.LJIJ;
            if (!TextUtils.isEmpty(str4)) {
                c20052813Rj.LJIJ = str4;
            }
            String str5 = c2378541Hx3.LJIJI;
            if (!TextUtils.isEmpty(str5)) {
                c20052813Rj.LJIJI = str5;
            }
            c20052813Rj.LJ = c2378541Hx3.LIZLLL();
            c20052813Rj.LJI = c2378541Hx3.LJIIIZ;
            c20052813Rj.LJIILJJIL = c2378541Hx3.LJIJJ;
            c20052813Rj.LJII = c2378541Hx3.LJIJJLI;
            PreloaderVideoModelItem preloaderVideoModelItem2 = c2378541Hx3.LJIILL;
            if (preloaderVideoModelItem2 != null) {
                c20052813Rj.LJJ = preloaderVideoModelItem2.getStartTimestamp();
            }
            ArrayList arrayList = new ArrayList();
            PreloaderVidItem preloaderVidItem = c2378541Hx3.LJIIL;
            if ((preloaderVidItem == null || (map = preloaderVidItem.mParams) == null) && ((preloaderVideoModelItem = c2378541Hx3.LJIILL) == null || (map = preloaderVideoModelItem.mParams) == null)) {
                map = null;
            }
            if (c20052813Rj.LJFF.hasFormat(IVideoModel.Format.DASH)) {
                if (c20052813Rj.LJFF.getDynamicType().equals("segment_base")) {
                    VideoInfo videoInfo = c20052813Rj.LJFF.getVideoInfo(c20052813Rj.LJI, VideoRef.TYPE_VIDEO, map, true);
                    VideoInfo videoInfo2 = c20052813Rj.LJFF.getVideoInfo(c20052813Rj.LJI, VideoRef.TYPE_AUDIO, map, true);
                    if (videoInfo != null && videoInfo2 != null) {
                        if (c20052813Rj.LJII) {
                            String[] valueStrArr = videoInfo.getValueStrArr(16);
                            LIZJ(c20052813Rj.LJII, valueStrArr);
                            videoInfo.setValue(16, valueStrArr);
                            String[] valueStrArr2 = videoInfo2.getValueStrArr(16);
                            LIZJ(c20052813Rj.LJII, valueStrArr2);
                            videoInfo.setValue(16, valueStrArr2);
                        }
                        arrayList.add(videoInfo);
                        arrayList.add(videoInfo2);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String valueStr = videoInfo.getValueStr(15);
                            String valueStr2 = videoInfo2.getValueStr(15);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[originPreload] video model, dash vid:");
                            sb2.append(strLJII);
                            sb2.append(", videoKey:");
                            sb2.append(valueStr);
                            sb2.append(", audioKey:");
                            sb2.append(valueStr2);
                            TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb2));
                        }
                    }
                }
            } else {
                VideoInfo videoInfo3 = c20052813Rj.LJFF.getVideoInfo(c20052813Rj.LJI, map, true);
                if (videoInfo3 != null) {
                    if (c20052813Rj.LJII) {
                        String[] valueStrArr3 = videoInfo3.getValueStrArr(16);
                        LIZJ(c20052813Rj.LJII, valueStrArr3);
                        videoInfo3.setValue(16, valueStrArr3);
                    }
                    arrayList.add(videoInfo3);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String valueStr3 = videoInfo3.getValueStr(15);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[originPreload] video model, mp4 vid:");
                        sb3.append(strLJII);
                        sb3.append(", videoKey:");
                        sb3.append(valueStr3);
                        TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb3));
                    }
                }
            }
            PreloaderVidItem preloaderVidItem2 = c2378541Hx3.LJIIL;
            if (preloaderVidItem2 != null && preloaderVidItem2.getFilePathListener() != null) {
                C13RZ c13rz = (C13RZ) c2378541Hx3.LJIIL.getFilePathListener();
                strLJJZZI = c13rz.LIZIZ.LJJZZI(c13rz.LIZ.LIZ);
            } else {
                PreloaderVideoModelItem preloaderVideoModelItem3 = c2378541Hx3.LJIILL;
                if (preloaderVideoModelItem3 != null && preloaderVideoModelItem3.getFilePathListener() != null) {
                    C13RZ c13rz2 = (C13RZ) c2378541Hx3.LJIILL.getFilePathListener();
                    strLJJZZI = c13rz2.LIZIZ.LJJZZI(c13rz2.LIZ.LIZ);
                } else {
                    strLJJZZI = null;
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[originPreload] video model, filePath:");
                sb4.append(strLJJZZI);
                TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb4));
            }
            if (!TextUtils.isEmpty(strLJJZZI) && !TextUtils.isEmpty(strLJJZZI)) {
                c20052813Rj.LJIIJ = strLJJZZI;
            }
            IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener = c20052813Rj.LJ;
            if (iPreLoaderItemCallBackListener == null && this.LIZ == null) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("DataLoaderHelper", "[originPreload] video model media without task callback listener.");
                }
            } else {
                c2378531Hx2 = new C2378531Hx2(this, iPreLoaderItemCallBackListener, this.LIZ);
            }
            if (arrayList.isEmpty()) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", "[originPreload] invalid videoModel, targetVideoInfos size is 0");
                }
            } else {
                PreloaderVidItem preloaderVidItem3 = c2378541Hx3.LJIIL;
                if (preloaderVidItem3 != null && (preloaderVidItemListener = preloaderVidItem3.mListener) != null) {
                    preloaderVidItemListener.onUsingUrlInfos(arrayList);
                }
                if (c2378541Hx3.LIZLLL() != null) {
                    PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(1);
                    preLoaderItemCallBackInfo.usingUrlInfos = arrayList;
                    c2378541Hx3.LIZLLL().preloadItemInfo(preLoaderItemCallBackInfo);
                }
                IVideoModel iVideoModel2 = c20052813Rj.LJFF;
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                if (iVideoModel2 != null && (mediaInfoWithTargetVideoInfos = iVideoModel2.getMediaInfoWithTargetVideoInfos(arrayList)) != null) {
                    try {
                        c20052813Rj.LIZ(mediaInfoWithTargetVideoInfos);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfoWithTargetVideoInfos);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.tt.pre1.pre42", "tstr3iwselinf1", "java/lang/Throwable", ProfileManager.VERSION);
                        TTVideoEngineLog.d(th);
                    }
                }
            }
        } else {
            PreloaderURLItem preloaderURLItem = c2378541Hx3.LJIILLIIL;
            if (preloaderURLItem != null) {
                if (preloaderURLItem.getProvider() != null) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("DataLoaderHelper", "[originPreload] direct url, provider 1");
                    }
                    c13sm = new C13SM(str2, strLJII, c2378541Hx3.LJ, c2378541Hx3.LJIILLIIL.getProvider());
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[originPreload] add urlMedia, key:");
                        sb5.append(c13sm.LIZ);
                        sb5.append(",urlMedia:");
                        sb5.append(c13sm);
                        TTVideoEngineLog.w("DataLoaderHelper", StringBuilderCache.release(sb5));
                    }
                    synchronized (this.LJJLIIIJLLLLLLLZ) {
                        ((HashMap) this.LJJLIIJ).put(c13sm.LIZIZ, c13sm);
                    }
                } else if (c2378541Hx3.LJIILLIIL.getUrls() != null && c2378541Hx3.LJIILLIIL.getUrls().length > 0) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("DataLoaderHelper", "[originPreload] direct url, provider 0");
                    }
                    c13sm = new C13SM(str2, strLJII, c2378541Hx3.LJ, c2378541Hx3.LJIILLIIL.getUrls());
                } else {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.w("DataLoaderHelper", "[originPreload] direct url, provider and urls are null.");
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.w("DataLoaderHelper", "[originPreload] add urlMedia failed.");
                    }
                }
                c13sm.LJIIIZ = c2378541Hx3.LJIILLIIL.getPriorityLevel();
                c13sm.LJIIL = c2378541Hx3.LJIILLIIL.getGroupId();
                String tag = c2378541Hx3.LJIILLIIL.getTag();
                if (!TextUtils.isEmpty(tag)) {
                    c13sm.LJIIJ = tag;
                }
                String subTag = c2378541Hx3.LJIILLIIL.getSubTag();
                if (!TextUtils.isEmpty(subTag)) {
                    c13sm.LJIIJJI = subTag;
                }
                c13sm.LJIILIIL = c2378541Hx3.LJIILLIIL.getStartTimestamp();
                c13sm.LJ = c2378541Hx3.LJIILLIIL.getCallBackListener();
                String filePath = c2378541Hx3.LJIILLIIL.getFilePath();
                if (!TextUtils.isEmpty(filePath)) {
                    c13sm.LJIIIIZZ = filePath;
                }
                if (c2378541Hx3.LJIILLIIL.getPlayIndexGap() != -1) {
                    c13sm.LJIILJJIL = c2378541Hx3.LJIILLIIL.getPlayIndexGap();
                }
                HashMap<String, String> mapCustomHeaders = c2378541Hx3.LJIILLIIL.customHeaders();
                if (mapCustomHeaders != null && !mapCustomHeaders.isEmpty()) {
                    c13sm.LJII = mapCustomHeaders;
                }
                IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener2 = c13sm.LJ;
                if (iPreLoaderItemCallBackListener2 == null && this.LIZ == null) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("DataLoaderHelper", "[originPreload] url media without task callback listener.");
                    }
                } else {
                    c2378531Hx2 = new C2378531Hx2(this, iPreLoaderItemCallBackListener2, this.LIZ);
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                try {
                    HashMap map2 = new HashMap();
                    map2.put("format", "mp4");
                    map2.put("vid", c13sm.LIZIZ);
                    map2.put("duration", 0L);
                    ArrayList arrayList2 = new ArrayList();
                    HashMap map3 = new HashMap();
                    map3.put("media_type", UGCMonitor.TYPE_VIDEO);
                    map3.put("file_size", 0);
                    map3.put("file_id", "");
                    map3.put("file_hash", c13sm.LIZ);
                    map3.put("bitrate", 0);
                    map3.put("urls", c13sm.LJFF);
                    arrayList2.add(map3);
                    map2.put("infos", arrayList2);
                    map2.put("sc_priority", Integer.valueOf(c13sm.LJIIIZ));
                    String str6 = c13sm.LJIIIIZZ;
                    if (str6 != null) {
                        map2.put("sc_custom_path", str6);
                    }
                    long j = c13sm.LIZJ;
                    if (j > 0) {
                        map2.put("sc_preload_size", Long.valueOf(j));
                    }
                    int i = c13sm.LJIILJJIL;
                    if (i != -1) {
                        map2.put("sc_play_index_gap", Integer.valueOf(i));
                    }
                    if (!TextUtils.isEmpty(c13sm.LJIIJ)) {
                        map2.put("sc_tag", c13sm.LJIIJ);
                    }
                    if (!TextUtils.isEmpty(c13sm.LJIIJJI)) {
                        map2.put("sc_sub_tag", c13sm.LJIIJJI);
                    }
                    if (!TextUtils.isEmpty(c13sm.LJIIL)) {
                        map2.put("sc_gid", c13sm.LJIIL);
                    }
                    long j2 = c13sm.LJIILIIL;
                    if (j2 > 0) {
                        map2.put("timestamp", Long.valueOf(j2));
                    }
                    HashMap<String, String> map4 = c13sm.LJII;
                    if (map4 != null && (strLIZ = C13SM.LIZ(map4)) != null) {
                        map2.put("sc_custom_headers", strLIZ);
                    }
                    if (c13sm.LJI != null) {
                        map2.put("sc_is_provider", 1);
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.tt.pre1.pre117", "tstr3i", "java/lang/Throwable", ProfileManager.VERSION);
                    TTVideoEngineLog.d(th2);
                }
            } else if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.w("DataLoaderHelper", "[originPreload] videoModelItem and urlItem are null.");
            }
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[originPreload] add origin preload success, vid:");
                sb6.append(strLJII);
                sb6.append(", fileKey:");
                sb6.append(str2);
                sb6.append(", preloadSize:");
                sb6.append(c2378541Hx3.LJ);
                sb6.append(", vidItem=");
                sb6.append(c2378541Hx3.LJIIL);
                sb6.append(", videoModelItem:");
                sb6.append(c2378541Hx3.LJIILL);
                sb6.append(", urlItem:");
                sb6.append(c2378541Hx3.LJIILLIIL);
                TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb6));
            }
            C0IOV.LIZ.LJIIIZ().addMedia(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, c2378531Hx2, "engine_origin_preload_task", false, false);
            return;
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("[originPreload] add origin preload failed, vid:");
        sb7.append(strLJII);
        sb7.append(", fileKey:");
        sb7.append(str2);
        sb7.append(", preloadSize:");
        sb7.append(c2378541Hx3.LJ);
        sb7.append(", vidItem=");
        sb7.append(c2378541Hx3.LJIIL);
        sb7.append(", videoModelItem:");
        sb7.append(c2378541Hx3.LJIILL);
        sb7.append(", urlItem:");
        sb7.append(c2378541Hx3.LJIILLIIL);
        TTVideoEngineLog.w("DataLoaderHelper", StringBuilderCache.release(sb7));
    }

    public static String[] LIZJ(boolean z, String[] strArr) {
        if (!z) {
            return strArr;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                strArr[i] = TTHelper.LIZ(strArr[i]);
            }
        }
        return strArr;
    }

    public final void LJJLIIIJJI(String[] strArr, long[] jArr) {
        TTVideoEngineLog.d("DataLoaderHelper", "setcustom paths and maxcaches ");
        this.LJJIFFI.LIZJ(2);
        try {
            this.LJIIJ.setCacheInfoList(strArr, jArr);
        } finally {
            this.LJJIFFI.LJFF(2);
        }
    }

    @Override // X.C0INN
    public final void LIZ(Object obj, String str) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, obj);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "oporcha", "org/json/JSONException", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DataLoaderHelper", O.C("onPortraitChange enginePortait: ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            }
            this.LJIIIZ.setStringValue(7446, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final void LJJIJIIJIL(String str, int i) {
        AVMDLDataLoader aVMDLDataLoader;
        if (this.LIZJ != 0) {
            return;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            aVMDLDataLoader = this.LJIIIZ;
        } finally {
            try {
            } finally {
            }
        }
        if (aVMDLDataLoader == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "mInnerDataLoader == null");
        } else {
            aVMDLDataLoader.cleanSpecifiedCacheDir(str, i);
        }
    }

    public final void LJJLI(String str, int i) {
        if (this.LJJIL != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this);
            arrayList.add(str);
            arrayList.add(Integer.valueOf(i));
            this.LJJIL.LIZ(113, arrayList);
            return;
        }
        C0IOV.LIZ.LJIIIZ().removeAllMedia(str, i);
    }

    public final void LJJLIIIIJ(String str, String str2) {
        if (this.LJJIL != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this);
            arrayList.add(str);
            arrayList.add(str2);
            this.LJJIL.LIZ(112, arrayList);
            return;
        }
        C0IOV.LIZ.LJIIIZ().removeMedia(str, str2);
    }

    public final void LIZIZ(String str, TTVideoEngine tTVideoEngine) {
        if (!TextUtils.isEmpty(str) && tTVideoEngine != null) {
            try {
                this.LJIIIIZZ.lock();
                ArrayList<WeakReference<TTVideoEngine>> arrayList = this.LJII.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.LJII.put(str, arrayList);
                }
                C559601zz c559601zz = new C559601zz(tTVideoEngine);
                if (!arrayList.contains(c559601zz)) {
                    arrayList.add(c559601zz);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add engine ref,rawKey = ");
                        sb.append(str);
                        sb.append(" engine ref count: ");
                        sb.append(arrayList.size());
                        TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
                    }
                }
            } finally {
                this.LJIIIIZZ.unlock();
            }
        }
    }

    public final void LJFF(C20052813Rj c20052813Rj, String str) {
        C13R5 c13r5;
        IVideoModel iVideoModel;
        List<VideoInfo> videoInfoList;
        if (c20052813Rj != null) {
            C13RB c13rb = c20052813Rj.LJIIIIZZ;
            C2378531Hx2 c2378531Hx2 = null;
            if (c13rb != null) {
                c13r5 = new C13R5(c13rb);
            } else {
                c13r5 = null;
            }
            IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener = c20052813Rj.LJ;
            if (iPreLoaderItemCallBackListener != null) {
                c2378531Hx2 = new C2378531Hx2(this, iPreLoaderItemCallBackListener);
            }
            String strLJJIJLIJ = LJJIJLIJ(c20052813Rj);
            if (this.LJJJJIZL == 1 && (iVideoModel = c20052813Rj.LJFF) != null && (videoInfoList = iVideoModel.getVideoInfoList()) != null && !videoInfoList.isEmpty()) {
                Iterator<VideoInfo> it = videoInfoList.iterator();
                while (it.hasNext()) {
                    for (String str2 : it.next().getValueStrArr(16)) {
                        if (!LJIJI(str2)) {
                            return;
                        }
                    }
                }
            }
            C0IOV.LIZ.LJIIIZ().addMedia(strLJJIJLIJ, c13r5, c2378531Hx2, str, c20052813Rj.LJIL, false);
        }
    }

    public final void LJIJJLI(List<C20052913Rk> list, String str) {
        if (list == null) {
            return;
        }
        if (str == null) {
            str = C469890IOa.LIZ.LIZ;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[preload] add preload  mediaList ,size = ");
            sb.append(list.size());
            sb.append("sceneId = ");
            sb.append(str);
            TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
        }
        for (int i = 0; i < list.size(); i++) {
            C20052913Rk c20052913Rk = list.get(i);
            c20052913Rk.LIZLLL = str;
            if (!(c20052913Rk instanceof C13SM) && (c20052913Rk instanceof C20052813Rj)) {
                if (i == list.size() - 1) {
                    ((C20052813Rj) c20052913Rk).LJIL = true;
                }
                LJIL((C20052813Rj) c20052913Rk);
            }
        }
    }

    public final boolean LJJLJLI(String str, boolean z) {
        PlaylistDownloaderManager playlistDownloaderManager;
        boolean z2 = false;
        if (this.LIZJ != 0) {
            return false;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            if (this.LJIIIZ != null && !TextUtils.isEmpty(str)) {
                if (this.LJJJJZ != 1 || !z || (playlistDownloaderManager = this.LJIIJJI.LIZIZ) == null) {
                    this.LJIIIZ.downloadResource(str);
                } else {
                    playlistDownloaderManager.downloadSource(str);
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", O.C("[downloader] start download resource = ", str));
                }
                z2 = true;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.tt.dat2", "stdow", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
            } catch (Throwable unused) {
            }
        }
        this.LJJIFFI.LJFF(1);
        return z2;
    }

    public final void LJIILLIIL(String str, TTVideoEngine tTVideoEngine) {
        if (!TextUtils.isEmpty(str) && tTVideoEngine != null) {
            try {
                this.LJIIIIZZ.lock();
                ArrayList<WeakReference<TTVideoEngine>> arrayList = this.LJII.get(str);
                if (arrayList != null) {
                    arrayList.remove(new C559601zz(tTVideoEngine));
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove engine ref,rawKey = ");
                        sb.append(str);
                        sb.append(" engine ref count: ");
                        sb.append(arrayList.size());
                        TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
                    }
                    if (arrayList.size() == 0) {
                        this.LJII.remove(str);
                        C2378561Hx5 c2378561Hx5 = this.LJJJJLI;
                        if (c2378561Hx5.LIZ > 0 && c2378561Hx5.LIZIZ > 0) {
                            c2378561Hx5.LIZJ.lock();
                            if (c2378561Hx5.LIZLLL.containsKey(str)) {
                                c2378561Hx5.LIZLLL.remove(str);
                            }
                            c2378561Hx5.LIZJ.unlock();
                        }
                    }
                }
            } finally {
                this.LJIIIIZZ.unlock();
            }
        }
    }

    public final void LJL(long j, JSONObject jSONObject) {
        String next;
        if (jSONObject == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "ip direct info invalid");
            return;
        }
        long j2 = C437510Gyw.LIZ;
        if (j2 != -1 && 1000 * j < j2) {
            TTVideoEngineLog.e("DataLoaderHelper", "network did change, dnsinfo is invalid");
            return;
        }
        this.LJJIFFI.LIZJ(1);
        try {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                do {
                    next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    String strC = "";
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        new StringBuilder();
                        strC = O.C(strC, jSONArrayOptJSONArray.optString(i));
                        if (i < jSONArrayOptJSONArray.length() - 1) {
                            new StringBuilder();
                            strC = O.C(strC, Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    AVMDLDNSParser.updateDNSInfo(next, strC, j);
                    if (!itKeys.hasNext()) {
                        break;
                    }
                } while (!TextUtils.isEmpty(next));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "udni", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.e("DataLoaderHelper", e.toString());
            }
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6 A[PHI: r7
      0x00b6: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v7 java.lang.String) binds: [B:37:0x009a, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.ss.ttvideoengine.model.VideoInfo r9, X.C2378541Hx3 r10) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJIIL(com.ss.ttvideoengine.model.VideoInfo, X.1Hx3):void");
    }

    public final void LJIILJJIL(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo, boolean z) {
        C2378541Hx3 c2378541Hx3LIZLLL;
        C2378551Hx4 c2378551Hx4;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        String str2;
        if (aVMDLDataLoaderNotifyInfo != null && !TextUtils.isEmpty(aVMDLDataLoaderNotifyInfo.logInfo)) {
            String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length < 3) {
                return;
            }
            try {
                long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
                long jLongValue2 = Long.valueOf(strArrSplit[1]).longValue();
                long j = 0;
                if (jLongValue2 <= 0 && aVMDLDataLoaderNotifyInfo.what != 4) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.i("DataLoaderHelper", "[preload] mediaSize <= 0 return " + aVMDLDataLoaderNotifyInfo.logInfo);
                        return;
                    }
                    return;
                }
                String str3 = strArrSplit[2];
                String str4 = "";
                if (strArrSplit.length >= 4) {
                    str4 = strArrSplit[3];
                }
                if (this.LJJJJZ == 1 && this.LJIIJJI.LIZIZ(aVMDLDataLoaderNotifyInfo)) {
                    return;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", "_progressInfoString,what:" + aVMDLDataLoaderNotifyInfo.what + ",code:" + aVMDLDataLoaderNotifyInfo.code + ",param:" + aVMDLDataLoaderNotifyInfo.parameter + ",logInfo:" + aVMDLDataLoaderNotifyInfo.logInfo);
                }
                if (z) {
                    c2378541Hx3LIZLLL = this.LJFF.LIZLLL(str3);
                    if (c2378541Hx3LIZLLL == null) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("DataLoaderHelper", "[preload] preload temItem == null return " + aVMDLDataLoaderNotifyInfo.logInfo);
                        }
                        int i5 = aVMDLDataLoaderNotifyInfo.what;
                        if (i5 == 4) {
                            DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = new DataLoaderTaskProgressInfo();
                            dataLoaderTaskProgressInfo.mCacheSizeFromZero = jLongValue;
                            dataLoaderTaskProgressInfo.mMediaSize = jLongValue2;
                            dataLoaderTaskProgressInfo.mKey = str3;
                            dataLoaderTaskProgressInfo.LIZIZ = 2;
                            dataLoaderTaskProgressInfo.mLocalFilePath = str4;
                            C2378571Hx6 c2378571Hx6 = this.LIZ;
                            if (c2378571Hx6 != null) {
                                c2378571Hx6.onTaskProgress(dataLoaderTaskProgressInfo);
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    TTVideoEngineLog.i("DataLoaderHelper", " task progress. cache end. key = " + str3);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (this.LJJJLZIJ == 1 && i5 == 3) {
                            DataLoaderTaskLoadProgress dataLoaderTaskLoadProgress = new DataLoaderTaskLoadProgress();
                            dataLoaderTaskLoadProgress.LIZIZ = 2;
                            C2378541Hx3 c2378541Hx3 = new C2378541Hx3();
                            c2378541Hx3.LIZIZ(str3);
                            C2378591Hx8 c2378591Hx8LJ = c2378541Hx3.LJ(str3);
                            if (c2378591Hx8LJ != null) {
                                c2378591Hx8LJ.LJIIJ = jLongValue;
                                c2378591Hx8LJ.LJIIIIZZ = jLongValue;
                                c2378591Hx8LJ.LJIIIZ = jLongValue2;
                                c2378591Hx8LJ.LJIIJJI = str4;
                                c2378591Hx8LJ.LIZ = str3;
                                dataLoaderTaskLoadProgress.LIZIZ(c2378541Hx3);
                                C2378571Hx6 c2378571Hx62 = this.LIZ;
                                if (c2378571Hx62 != null) {
                                    c2378571Hx62.onLoadProgress(dataLoaderTaskLoadProgress);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    c2378551Hx4 = this.LJFF;
                } else {
                    c2378541Hx3LIZLLL = this.LJI.LIZLLL(str3);
                    if (c2378541Hx3LIZLLL == null) {
                        TTVideoEngineLog.i("DataLoaderHelper", "[preload] play temItem == null return " + aVMDLDataLoaderNotifyInfo.logInfo);
                        return;
                    }
                    c2378551Hx4 = this.LJI;
                }
                C2378591Hx8 c2378591Hx8LJ2 = c2378541Hx3LIZLLL.LJ(str3);
                if (c2378591Hx8LJ2 != null) {
                    c2378591Hx8LJ2.LJIIIZ = jLongValue2;
                    c2378591Hx8LJ2.LJIIJ = jLongValue;
                    c2378591Hx8LJ2.LJIIJJI = str4;
                    if (z && c2378591Hx8LJ2.LJIILIIL > 0 && !c2378591Hx8LJ2.LJIILJJIL) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("DataLoaderHelper", "[preload] preload footer" + c2378591Hx8LJ2.LJIILIIL);
                        }
                        long j2 = c2378591Hx8LJ2.LJIIIZ;
                        long j3 = c2378591Hx8LJ2.LJIIJ;
                        if (j2 != j3) {
                            long j4 = c2378591Hx8LJ2.LJIILIIL;
                            if (j2 > j4) {
                                j = j2 - j4;
                            }
                            if (j >= j3) {
                                j3 = j;
                            }
                            c2378591Hx8LJ2.LJIILJJIL = true;
                            c2378591Hx8LJ2.LJII = j3;
                            c2378591Hx8LJ2.LJIIIIZZ = j4;
                            LJIJ(c2378541Hx3LIZLLL, c2378591Hx8LJ2);
                            return;
                        }
                    }
                }
                if (TextUtils.isEmpty(c2378541Hx3LIZLLL.LIZ)) {
                    str = str3;
                } else {
                    str = c2378541Hx3LIZLLL.LIZ;
                }
                C1GP2 c1gp2 = C1GP3.LIZ;
                if (z) {
                    i = 2;
                } else {
                    i = 1;
                }
                DataLoaderTaskLoadProgress dataLoaderTaskLoadProgressLIZ = c1gp2.LIZ(i, str);
                if (dataLoaderTaskLoadProgressLIZ == null) {
                    dataLoaderTaskLoadProgressLIZ = new DataLoaderTaskLoadProgress();
                }
                dataLoaderTaskLoadProgressLIZ.LIZ = c2378541Hx3LIZLLL.LIZ;
                if (z) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                dataLoaderTaskLoadProgressLIZ.LIZIZ = i2;
                dataLoaderTaskLoadProgressLIZ.LIZIZ(c2378541Hx3LIZLLL);
                if (jLongValue2 == jLongValue && c2378591Hx8LJ2 != null && c2378591Hx8LJ2.LIZLLL != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = new StringBuilder("[preload] ");
                    if (c2378591Hx8LJ2.LIZLLL.getMediatype() == VideoRef.TYPE_AUDIO) {
                        str2 = "Audio";
                    } else {
                        str2 = "Video";
                    }
                    sb.append(str2);
                    sb.append(" cache complete key: ");
                    sb.append(str3);
                    TTVideoEngineLog.i("DataLoaderHelper", sb.toString());
                }
                C2378571Hx6 c2378571Hx63 = this.LIZ;
                if (c2378571Hx63 != null) {
                    c2378571Hx63.onLoadProgress(dataLoaderTaskLoadProgressLIZ);
                }
                if (z) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                c1gp2.LIZIZ(str, i3, dataLoaderTaskLoadProgressLIZ);
                if (dataLoaderTaskLoadProgressLIZ.isCacheEnd() || (z && dataLoaderTaskLoadProgressLIZ.isPreloadComplete())) {
                    c2378551Hx4.LJFF(str3);
                    if (z) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    c1gp2.LIZJ(i4, str);
                    if (!z) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("DataLoaderHelper", "[preload] notify vid cache end key: " + str);
                        }
                        LJ(c2378541Hx3LIZLLL);
                    }
                    DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo2 = new DataLoaderTaskProgressInfo();
                    dataLoaderTaskProgressInfo2.mCacheSizeFromZero = jLongValue;
                    dataLoaderTaskProgressInfo2.mMediaSize = jLongValue2;
                    dataLoaderTaskProgressInfo2.mKey = str3;
                    dataLoaderTaskProgressInfo2.mLocalFilePath = str4;
                    dataLoaderTaskProgressInfo2.mResolution = c2378591Hx8LJ2.LIZJ;
                    dataLoaderTaskProgressInfo2.LIZ = c2378591Hx8LJ2.LIZLLL;
                    dataLoaderTaskProgressInfo2.mVideoId = c2378541Hx3LIZLLL.LIZ;
                    dataLoaderTaskProgressInfo2.LIZIZ = dataLoaderTaskLoadProgressLIZ.LIZIZ;
                    if (c2378541Hx3LIZLLL.LIZLLL() != null && z) {
                        PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(2);
                        preLoaderItemCallBackInfo.preloadDataInfo = dataLoaderTaskProgressInfo2;
                        preLoaderItemCallBackInfo.loadProgress = dataLoaderTaskLoadProgressLIZ;
                        c2378541Hx3LIZLLL.LIZLLL().preloadItemInfo(preLoaderItemCallBackInfo);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("DataLoaderHelper", "[preload] notify end cache size = " + dataLoaderTaskLoadProgressLIZ.getTotalCacheSize());
                        }
                    }
                    C2378571Hx6 c2378571Hx64 = this.LIZ;
                    if (c2378571Hx64 != null) {
                        c2378571Hx64.onTaskProgress(dataLoaderTaskProgressInfo2);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("DataLoaderHelper", " task progress. cache end. key = " + str3 + ", rawKey = " + str);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "pro19", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(X.C2378541Hx3 r38, X.C2378591Hx8 r39) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJIJ(X.1Hx3, X.1Hx8):void");
    }

    public final void LJII(C20052813Rj c20052813Rj, String str, int i) {
        C13R5 c13r5;
        IVideoModel iVideoModel;
        List<VideoInfo> videoInfoList;
        C13RB c13rb = c20052813Rj.LJIIIIZZ;
        C2378531Hx2 c2378531Hx2 = null;
        if (c13rb != null) {
            c13r5 = new C13R5(c13rb);
        } else {
            c13r5 = null;
        }
        IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener = c20052813Rj.LJ;
        if (iPreLoaderItemCallBackListener != null) {
            c2378531Hx2 = new C2378531Hx2(this, iPreLoaderItemCallBackListener);
        }
        String strLJJIJLIJ = LJJIJLIJ(c20052813Rj);
        if (this.LJJJJIZL == 1 && (iVideoModel = c20052813Rj.LJFF) != null && (videoInfoList = iVideoModel.getVideoInfoList()) != null && !videoInfoList.isEmpty()) {
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (it.hasNext()) {
                for (String str2 : it.next().getValueStrArr(16)) {
                    if (!LJIJI(str2)) {
                        return;
                    }
                }
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[preload] insert preload  mediaList ,position = ");
            sb.append(i);
            sb.append("sceneId = ");
            sb.append(str);
            sb.append(", info = ");
            sb.append(strLJJIJLIJ);
            TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
        }
        C0IOV.LIZ.LJIIIZ().insertMedia(strLJJIJLIJ, c13r5, c2378531Hx2, str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C13RY LJJIII(java.lang.String r10, long r11, java.util.concurrent.TimeUnit r13) {
        /*
            r9 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "gcaibtiou"
            java.lang.String r5 = "c.s.tt.dat2"
            java.lang.String r3 = "DataLoaderHelper"
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r8 = 0
            if (r0 != 0) goto Lc7
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()     // Catch: java.lang.InterruptedException -> L8e
            if (r0 == 0) goto L28
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.InterruptedException -> L8e
            java.lang.String r0 = "****try get cacheinfo lock timeout"
            r1.append(r0)     // Catch: java.lang.InterruptedException -> L8e
            r1.append(r11)     // Catch: java.lang.InterruptedException -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.InterruptedException -> L8e
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)     // Catch: java.lang.InterruptedException -> L8e
        L28:
            X.13Mp r0 = r9.LJJIFFI     // Catch: java.lang.InterruptedException -> L8e
            boolean r0 = r0.LJ(r11, r13)     // Catch: java.lang.InterruptedException -> L8e
            if (r0 == 0) goto L74
            java.lang.String r0 = "####get cacheinfo lock suc"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)     // Catch: java.lang.InterruptedException -> L8e
            r2 = 1
            com.ss.mediakit.medialoader.AVMDLDataLoader r0 = r9.LJIIIZ     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L50
            int r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5b
            if (r0 != 0) goto L50
            com.ss.mediakit.medialoader.AVMDLDataLoader r0 = r9.LJIIIZ     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = r0.getStringCacheInfo(r10)     // Catch: java.lang.Throwable -> L5b
            com.ss.ttvideoengine.DataLoaderHelper$DataLoaderCacheInfo r4 = LJIILIIL(r0)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "get cacheinfo native end"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)     // Catch: java.lang.Throwable -> L4e
            goto L65
        L4e:
            r1 = move-exception
            goto L5d
        L50:
            java.lang.String r0 = "get cacheinfo fail mdl not start"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)     // Catch: java.lang.Throwable -> L5b
            X.13Mp r0 = r9.LJJIFFI     // Catch: java.lang.InterruptedException -> L8e
            r0.LJFF(r2)     // Catch: java.lang.InterruptedException -> L8e
            return r8
        L5b:
            r1 = move-exception
            r4 = r8
        L5d:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> L6b
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r1)     // Catch: java.lang.Throwable -> L6b
        L65:
            X.13Mp r0 = r9.LJJIFFI     // Catch: java.lang.InterruptedException -> L72
            r0.LJFF(r2)     // Catch: java.lang.InterruptedException -> L72
            goto Lae
        L6b:
            r1 = move-exception
            X.13Mp r0 = r9.LJJIFFI     // Catch: java.lang.InterruptedException -> L72
            r0.LJFF(r2)     // Catch: java.lang.InterruptedException -> L72
            throw r1     // Catch: java.lang.InterruptedException -> L72
        L72:
            r2 = move-exception
            goto L90
        L74:
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()     // Catch: java.lang.InterruptedException -> L8e
            if (r0 == 0) goto Lad
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.InterruptedException -> L8e
            java.lang.String r0 = "####not get cacheinfo lock timeout"
            r1.append(r0)     // Catch: java.lang.InterruptedException -> L8e
            r1.append(r11)     // Catch: java.lang.InterruptedException -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.InterruptedException -> L8e
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)     // Catch: java.lang.InterruptedException -> L8e
            goto Lad
        L8e:
            r2 = move-exception
            r4 = r8
        L90:
            java.lang.String r0 = "java/lang/InterruptedException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r6, r0, r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get cacheinfo interrupt exception:"
            r1.append(r0)
            java.lang.String r0 = r2.getLocalizedMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)
            goto Lae
        Lad:
            r4 = r8
        Lae:
            java.lang.String r0 = "get cacheinfo all end"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)
            if (r4 == 0) goto Lc7
            X.13RY r2 = new X.13RY
            r2.<init>()
            long r0 = r4.mMediaSize
            r2.LIZIZ = r0
            long r0 = r4.mCacheSizeFromZero
            r2.LIZJ = r0
            java.lang.String r0 = r4.mLocalFilePath
            r2.LIZ = r0
            return r2
        Lc7:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJJIII(java.lang.String, long, java.util.concurrent.TimeUnit):X.13RY");
    }

    public final void LJJLIIJ(int i, long j, String str) {
        if (this.LIZJ != 0) {
            TTVideoEngineLog.d("DataLoaderHelper", "dataloader not started, not allow set play info");
            return;
        }
        if (this.LJJJIL <= 0) {
            return;
        }
        this.LJJIFFI.LIZJ(1);
        C2378561Hx5 c2378561Hx5 = this.LJJJJLI;
        if (c2378561Hx5.LIZ > 0 && c2378561Hx5.LIZIZ > 0) {
            c2378561Hx5.LIZJ.lock();
            if (!c2378561Hx5.LIZLLL.containsKey(str)) {
                if (c2378561Hx5.LIZLLL.size() >= 2) {
                    c2378561Hx5.LIZLLL.clear();
                }
                c2378561Hx5.LIZLLL.put(str, new C2378631HxC());
            }
            C2378631HxC c2378631HxC = c2378561Hx5.LIZLLL.get(str);
            if (c2378631HxC == null) {
                c2378561Hx5.LIZJ.unlock();
            } else {
                if (i != 22) {
                    if (i != 23) {
                        if (i != 25) {
                            if (i == 27) {
                                c2378631HxC.LIZ = j;
                                c2378561Hx5.LIZIZ(str);
                            }
                        } else {
                            C2378561Hx5.LIZ("buffering", str);
                        }
                    } else {
                        c2378631HxC.LIZIZ = j;
                        c2378561Hx5.LIZIZ(str);
                    }
                } else {
                    c2378631HxC.LIZJ = j;
                }
                c2378561Hx5.LIZJ.unlock();
            }
        }
        this.LJJIFFI.LJFF(1);
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final String getStringValue(int i, long j, String str) {
        C2378541Hx3 c2378541Hx3LIZLLL;
        PreloaderURLItem preloaderURLItem;
        long j2;
        String str2 = str;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[preload] getStringValue, key = ");
            sb.append(str2);
            TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
        }
        String strLJJJLZIJ = null;
        if (i != 1506) {
            if (i != 1509) {
                if ((i == 6401 || i == 6402) && this.LIZ != null && !TextUtils.isEmpty(str2)) {
                    strLJJJLZIJ = this.LIZ.getBackupDomain(str2);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.i("DataLoaderHelper", String.format("[backupdomain] get backup domain, old:%s, new:%s", str2, strLJJJLZIJ));
                        return strLJJJLZIJ;
                    }
                }
            } else if (this.LIZ != null && !TextUtils.isEmpty(str2)) {
                HashMap<String, String> customHttpHeaders = this.LIZ.getCustomHttpHeaders(str2);
                if (customHttpHeaders == null || customHttpHeaders.size() == 0) {
                    return null;
                }
                StringBuilder sb2 = new StringBuilder();
                for (String str3 : customHttpHeaders.keySet()) {
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(customHttpHeaders.get(str3))) {
                        sb2.append(str3);
                        sb2.append(": ");
                        sb2.append(customHttpHeaders.get(str3));
                        sb2.append("\r\n");
                    }
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", String.format("[customheader] get custom header:%s url: %s", str2, sb2.toString()));
                }
                return sb2.toString();
            }
        } else {
            C2378551Hx4 c2378551Hx4 = this.LJFF;
            if (c2378551Hx4 != null) {
                c2378541Hx3LIZLLL = c2378551Hx4.LIZLLL(str2);
            } else {
                c2378541Hx3LIZLLL = null;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[preload] getStringValue, key = ");
                sb3.append(str2);
                TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb3));
            }
            if (c2378541Hx3LIZLLL != null && (preloaderURLItem = c2378541Hx3LIZLLL.LJIILLIIL) != null && preloaderURLItem.getProvider() != null) {
                String strLIZ = ((C13RM) c2378541Hx3LIZLLL.LJIILLIIL.getProvider()).LIZ();
                String[] strArrLIZJ = ((C13RM) c2378541Hx3LIZLLL.LJIILLIIL.getProvider()).LIZJ();
                long jLIZIZ = ((C13RM) c2378541Hx3LIZLLL.LJIILLIIL.getProvider()).LIZIZ();
                C13RM c13rm = (C13RM) c2378541Hx3LIZLLL.LJIILLIIL.getProvider();
                String strLJJZZI = c13rm.LJIIIZ.LJJZZI(c13rm.LJI.LIZ);
                C2378591Hx8 c2378591Hx8LJ = c2378541Hx3LIZLLL.LJ(str2);
                if (c2378591Hx8LJ != null) {
                    j2 = c2378591Hx8LJ.LJII;
                    if (!TextUtils.isEmpty(c2378541Hx3LIZLLL.LJIJ)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("tag=");
                        sb4.append(TTHelper.LJII(c2378541Hx3LIZLLL.LJIJ));
                        strLJJJLZIJ = StringBuilderCache.release(sb4);
                    }
                    if (!TextUtils.isEmpty(c2378541Hx3LIZLLL.LJIJI)) {
                        if (strLJJJLZIJ == null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("stag=");
                            sb5.append(TTHelper.LJII(c2378541Hx3LIZLLL.LJIJI));
                            strLJJJLZIJ = StringBuilderCache.release(sb5);
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strLJJJLZIJ);
                            sb6.append("&stag=");
                            sb6.append(TTHelper.LJII(c2378541Hx3LIZLLL.LJIJI));
                            strLJJJLZIJ = StringBuilderCache.release(sb6);
                        }
                    }
                } else {
                    j2 = 0;
                }
                strLJJJLZIJ = LJJJLZIJ(strLIZ, strLIZ, j2, jLIZIZ, strArrLIZJ, strLJJZZI, strLJJJLZIJ, false, null, -1);
                if (!TextUtils.isEmpty(strLIZ)) {
                    str2 = strLIZ;
                }
                if (c2378591Hx8LJ != null) {
                    c2378591Hx8LJ.LIZ = str2;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("DataLoaderHelper", String.format("[preload] get proxy url from url: %s", strLJJJLZIJ));
                    return strLJJJLZIJ;
                }
            }
        }
        return strLJJJLZIJ;
    }

    public final void LJJIFFI(String[] strArr, String str, long j, String str2) {
        if (strArr != null && strArr.length != 0) {
            this.LJJIFFI.LIZJ(1);
            try {
                String strLJIIZILJ = TTHelper.LJIIZILJ(this.LJIIL, str2);
                PreloaderURLItem preloaderURLItem = new PreloaderURLItem(str, j, strArr, str2);
                preloaderURLItem.setKey(strLJIIZILJ);
                LJJ(preloaderURLItem);
                return;
            } finally {
                this.LJJIFFI.LJFF(1);
            }
        }
        TTVideoEngineLog.e("DataLoaderHelper", "urls invalid.");
    }

    public static String LJJJZ(int i, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strLJII = TTHelper.LJII(str);
        if (TextUtils.isEmpty(strLJII)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        String strLJII2 = TTHelper.LJII(str2);
        if (!TextUtils.isEmpty(strLJII2)) {
            str = strLJII2;
        }
        StringBuffer stringBuffer = new StringBuffer("?rk=");
        stringBuffer.append(str);
        stringBuffer.append("&k=");
        stringBuffer.append(strLJII);
        stringBuffer.append("&pv=1");
        if (!TextUtils.isEmpty(str3)) {
            stringBuffer.append("&gid=");
            stringBuffer.append(str3);
        }
        if (i > 0) {
            stringBuffer.append("&l=");
            stringBuffer.append(i);
        }
        return stringBuffer.toString();
    }

    public final void LJJLIIIJLLLLLLLZ(int i, long j, String str, String str2) {
        int i2;
        if (this.LIZJ != 0) {
            TTVideoEngineLog.d("DataLoaderHelper", "dataloader not started, not allow set play info");
            return;
        }
        this.LJJIFFI.LIZJ(1);
        LJJLIIJ(i, j, str2);
        switch (i) {
            case MotionEventCompat.AXIS_GAS /* 22 */:
                i2 = 7210;
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                i2 = 7211;
                break;
            case 24:
                i2 = 7212;
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                i2 = 7213;
                break;
            case 26:
                i2 = 7214;
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                i2 = 7215;
                break;
            case 28:
                i2 = 7338;
                break;
            default:
                i2 = -1;
                break;
        }
        try {
            try {
                this.LJIIIZ.setInt64ValueByStrKey(i2, str, j);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "sepli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.LJJIFFI.LJFF(1);
        }
    }

    public final String LJJL(String str, String str2, String[] strArr, Resolution resolution, String str3, String str4) {
        return LJIILL(str, str2, 0L, strArr, resolution, str3, null, str4, null, false, false, null, -1);
    }

    public final String LJJIL(String str, String str2, String str3, int i, int i2, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length >= 1) {
            return LJJJLL(str, str2, 0L, 0L, strArr, str3, null, 0, null, false, null, i, "", -1, i2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r8, java.lang.String r9, long r10, com.ss.ttvideoengine.PreloaderVidItem r12, com.ss.ttvideoengine.PreloaderVideoModelItem r13, com.ss.ttvideoengine.PreloaderURLItem r14) throws java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LIZLLL(java.lang.String, java.lang.String, long, com.ss.ttvideoengine.PreloaderVidItem, com.ss.ttvideoengine.PreloaderVideoModelItem, com.ss.ttvideoengine.PreloaderURLItem):void");
    }

    public final String LJJJLZIJ(String str, String str2, long j, long j2, String[] strArr, String str3, String str4, boolean z, String str5, int i) {
        return LJJJLL(str, str2, j, j2, strArr, str3, str4, 0, null, z, str5, 0, "", -1, i);
    }

    public final String LJIILL(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, boolean z, boolean z2, String str6, int i) throws Throwable {
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        if (this.LIZJ != 0) {
            this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.StateError.ordinal();
            return null;
        }
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length >= 1) {
            String[] strArr2 = (String[]) strArr.clone();
            for (int i3 = 0; i3 < strArr2.length; i3++) {
                if (!LJIJI(strArr2[i3])) {
                    this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.ProxyNotSupport.ordinal();
                    TTVideoEngineLog.d("DataLoaderHelper", "not support");
                    return strArr2[i3];
                }
            }
            if (this.LJIIIZ == null) {
                TTVideoEngineLog.e("DataLoaderHelper", "start mdl first");
                this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.StateError.ordinal();
                return null;
            }
            if (this.LJJIJL == 1) {
                if (!z2 && !C434510Gu6.LIZ(strArr2[0])) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    z = true;
                }
            } else {
                z3 = false;
            }
            this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.StateError.ordinal();
            this.LJJIFFI.LIZJ(1);
            try {
                String localAddr = "";
                if (this.LJJIJIL) {
                    if (!this.LJIIIZ.isRunning()) {
                        TTVideoEngineLog.e("DataLoaderHelper", "dataloader is not running");
                        this.LJJIFFI.LJFF(1);
                        return null;
                    }
                } else {
                    localAddr = this.LJIIIZ.getLocalAddr();
                    if (TextUtils.isEmpty(localAddr)) {
                        TTVideoEngineLog.e("DataLoaderHelper", "local host error");
                        this.LJJIFFI.LJFF(1);
                        return null;
                    }
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("proxy url, mInvalidMdlProcotol: ");
                    sb.append(this.LJIL);
                    TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
                }
                boolean z6 = this.LJJI;
                if (!this.LJJIJIL && this.LJJJJL && !TTHelper.LJIILLIIL(strArr2)) {
                    TTVideoEngineLog.i("DataLoaderHelper", "url not transcode, not use native mdl");
                    z6 = false;
                }
                if (!z && !this.LJIL && z6) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (this.LJJIJIL && z4) {
                    TTVideoEngineLog.e("DataLoaderHelper", "use local server but local server closed");
                    this.LJJIFFI.LJFF(1);
                    return null;
                }
                try {
                    String strLJJJLZIJ = LJJJLZIJ(str, str2, 0L, j, strArr2, str4, str5, z3, str6, i);
                    if (TextUtils.isEmpty(strLJJJLZIJ)) {
                        this.LJJIFFI.LJFF(1);
                        return null;
                    }
                    i2 = 1;
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        int i4 = this.LJJ;
                        this.LJJ = i4 + 1;
                        if (this.LJJJJZ == 1 && z3) {
                            C2371481Hlf c2371481Hlf = this.LJIIJJI;
                            if (c2371481Hlf.LIZJ) {
                                int iLJJJJ = C0IQ1.LIZ.LJJJJ(9016);
                                String str7 = C468950IKk.LIZ;
                                if (iLJJJJ == 0) {
                                    TTVideoEngineLog.w(str7, "DATALOADER_KEY_ENABLE_HLS_PROXY not enabled");
                                } else if (CacheModule.getHlsProxyProtocol() == -1) {
                                    TTVideoEngineLog.w(str7, "get HlsProxyHandle: -1 ");
                                } else {
                                    z5 = true;
                                    if (z5 && c2371481Hlf.LIZ != null) {
                                        stringBuffer.append("hlsproxy://");
                                    }
                                }
                                z5 = false;
                                if (z5) {
                                    stringBuffer.append("hlsproxy://");
                                }
                            }
                        }
                        if (z4) {
                            stringBuffer.append("http://");
                            stringBuffer.append(localAddr);
                            stringBuffer.append("/");
                            stringBuffer.append(i4);
                        } else {
                            stringBuffer.append("mdl://");
                            stringBuffer.append("id");
                            stringBuffer.append(i4);
                            stringBuffer.append("/");
                        }
                        stringBuffer.append(strLJJJLZIJ);
                        new StringBuffer().append(strLJJJLZIJ);
                        String auth = this.LJIIIZ.getAuth(strLJJJLZIJ);
                        if (!TextUtils.isEmpty(auth)) {
                            stringBuffer.append("&ah=");
                            stringBuffer.append(auth);
                        }
                        String string = stringBuffer.toString();
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("_proxyUrl: ");
                            sb2.append(string);
                            TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb2));
                        }
                        this.LJJIFFI.LJFF(1);
                        C2378541Hx3 c2378541Hx3LJII = this.LJI.LJII(str2);
                        if (c2378541Hx3LJII == null) {
                            c2378541Hx3LJII = new C2378541Hx3();
                        }
                        C2378591Hx8 c2378591Hx8LIZIZ = c2378541Hx3LJII.LIZIZ(str);
                        if (c2378591Hx8LIZIZ != null) {
                            c2378591Hx8LIZIZ.LIZ = str;
                            c2378541Hx3LJII.LIZ = str2;
                            c2378591Hx8LIZIZ.LIZIZ = string;
                            c2378591Hx8LIZIZ.LIZJ = resolution;
                            c2378591Hx8LIZIZ.LIZLLL = videoInfo;
                            c2378591Hx8LIZIZ.LJ = strArr2;
                            c2378591Hx8LIZIZ.LJIIJJI = str4;
                            c2378591Hx8LIZIZ.LJFF = str5;
                            this.LJI.LIZJ(c2378541Hx3LJII);
                        }
                        this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.None.ordinal();
                        return string;
                    } catch (Throwable th) {
                        th = th;
                        this.LJJIFFI.LJFF(i2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i2 = 1;
                }
            } catch (Throwable th3) {
                th = th3;
                i2 = 1;
            }
        } else {
            this.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.ParamsWrong.ordinal();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJLL(java.lang.String r15, java.lang.String r16, long r17, long r19, java.lang.String[] r21, java.lang.String r22, java.lang.String r23, int r24, java.lang.String r25, boolean r26, java.lang.String r27, int r28, java.lang.String r29, int r30, int r31) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.DataLoaderHelper.LJJJLL(java.lang.String, java.lang.String, long, long, java.lang.String[], java.lang.String, java.lang.String, int, java.lang.String, boolean, java.lang.String, int, java.lang.String, int, int):java.lang.String");
    }
}
