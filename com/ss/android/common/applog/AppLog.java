package com.ss.android.common.applog;

import X.AbstractC20463614vX;
import X.AbstractC21653119hu;
import X.AbstractC453580Hjl;
import X.AnonymousClass1035;
import X.C01E1;
import X.C0H2B;
import X.C0H2H;
import X.C0H2L;
import X.C0H94;
import X.C0HN7;
import X.C0HTH;
import X.C0I8R;
import X.C0I8S;
import X.C0I94;
import X.C0I96;
import X.C0IB8;
import X.C0IC3;
import X.C0IC6;
import X.C0IC7;
import X.C0ID2;
import X.C1237220iBx;
import X.C1275380jBV;
import X.C1761190vp4;
import X.C19944712u2;
import X.C20469114wQ;
import X.C20469314wS;
import X.C20469414wT;
import X.C20469514wU;
import X.C20469614wV;
import X.C20469814wX;
import X.C209900kg;
import X.C21649619hL;
import X.C21649719hM;
import X.C21650419hT;
import X.C21650519hU;
import X.C21650819hX;
import X.C21650919hY;
import X.C21651119ha;
import X.C21651319hc;
import X.C21651719hg;
import X.C21651819hh;
import X.C21651919hi;
import X.C21652019hj;
import X.C21652119hk;
import X.C21653519hy;
import X.C21654119i4;
import X.C21654519i8;
import X.C21655119iE;
import X.C21655719iK;
import X.C21656219iP;
import X.C21657219iZ;
import X.C21657319ia;
import X.C21657419ib;
import X.C21657919ig;
import X.C21658819ip;
import X.C21659019ir;
import X.C21660219j3;
import X.C21667519kE;
import X.C21669919kc;
import X.C21674219lJ;
import X.C21674719lO;
import X.C21674819lP;
import X.C21686319nG;
import X.C436880Gxv;
import X.C442330HGa;
import X.C446830HXi;
import X.C454740Hld;
import X.C465930I8u;
import X.C466210I9w;
import X.C466250IAa;
import X.C466420IAr;
import X.C466620IBl;
import X.C466730IBw;
import X.C467250IDw;
import X.C769002sf;
import X.C823290WBg;
import X.C8316036p;
import X.InterfaceC1137080faR;
import X.InterfaceC1152100fyf;
import X.InterfaceC1258280ijv;
import X.InterfaceC1270690j3w;
import X.InterfaceC1756900vi9;
import X.InterfaceC21649519hK;
import X.InterfaceC21651419hd;
import X.InterfaceC21652219hl;
import X.InterfaceC21652419hn;
import X.InterfaceC21652519ho;
import X.InterfaceC21655219iF;
import X.InterfaceC21656119iO;
import X.InterfaceC21673219l9;
import X.InterfaceC21678919m4;
import X.InterfaceC453340HjN;
import X.InterfaceC465920I8t;
import X.InterfaceC466570IBg;
import X.InterfaceC467190IDq;
import X.RunnableC21655519iI;
import android.accounts.Account;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.applog.EventType;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.filter.NativeFilterJNI;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.applog.params.CommonParamsWrapper;
import com.bytedance.applog.priority.PriorityWrapper;
import com.bytedance.applog.util.BlockHelper;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.AppLogNetworkStatusMonitor;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.LogEvent;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.base.Oaid;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskOptAB;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AppLogInterceptorV1AB;
import com.ss.android.ugc.aweme.experiment.LogInterceptor;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.AppLogCustomHeaderLancet;
import com.ss.android.ugc.aweme.lancet.AppLogLancet;
import com.ss.android.ugc.aweme.legoImp.task.ApplogUserTask;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class AppLog {
    public static final String[] BASE_HEADER_KEYS;
    public static volatile int MAX_QUEUE_SIZE = 0;
    public static final String autoIncrementPrefix;
    public static final AtomicLong autoIncrementValue;
    public static volatile boolean ignorePullSettingsDidStatus = false;
    public static boolean lazyLoadEventSampling = false;
    public static volatile C0IC3 logCompressor = null;
    public static final C21655119iE logSessionHookNotifier;
    public static volatile boolean mCollectFreeSpace = false;
    public static volatile AnonymousClass1035 mFreeSpaceCollector = null;
    public static boolean mHasHandledCache = false;
    public static volatile long mLastGetAppConfigTime = 0;
    public static int mLaunchFrom = 0;
    public static PriorityWrapper priorityWrapper = null;
    public static volatile boolean pullSampleSettingsEnable = false;
    public static volatile boolean pullSettingsEnable = false;
    public static volatile String sAbSDKVersion = null;
    public static boolean sActiveOnce = false;
    public static boolean sAliyunPushInclude = false;
    public static boolean sAnonymous = false;
    public static AppContext sAppContext = null;
    public static int sAppCount = 0;
    public static InterfaceC21649519hK sAppLogApi = null;
    public static InterfaceC21673219l9 sBDInstallInitHook = null;
    public static volatile boolean sBatchEventFlushEnabled = false;
    public static long sBatchEventInterval = 0;
    public static volatile boolean sChildMode = false;
    public static volatile boolean sCommonParamsEnabled = false;
    public static volatile long sConfigStartTime = 0;
    public static WeakReference<InterfaceC21652219hl> sConfigUpdateListener = null;
    public static final Bundle sCustomBundle;
    public static volatile boolean sCustomHeaderControlled = false;
    public static InterfaceC21652519ho sCustomInfo = null;
    public static final SimpleDateFormat sDateFormat;
    public static volatile boolean sDurationByBootTimeEnabled = false;
    public static volatile boolean sEnableEventUserId = false;
    public static volatile boolean sEnableKeepUserId = false;
    public static volatile boolean sEnableListenNetChange = false;
    public static volatile AbstractC20463614vX sEventFilter = null;
    public static volatile int sEventFilterEnable = 0;
    public static volatile AbstractC20463614vX sEventFilterFromClient = null;
    public static volatile boolean sEventParamControlled = false;
    public static volatile C21654119i4 sEventSampling = null;
    public static long sFetchActiveTime = 0;
    public static boolean sForbidFlush = false;
    public static volatile GlobalEventCallback sGlobalEventCallback = null;
    public static volatile boolean sGroupPriorityEnable = false;
    public static volatile boolean sHasLoadDid = false;
    public static boolean sHasManualInvokeActiveUser = false;
    public static volatile JSONObject sHeaderCopy = null;
    public static boolean sHwPushInclude = false;
    public static volatile InterfaceC1270690j3w sIAbSdkVersion = null;
    public static volatile IBDAccountCallback sIBDAccountCallback = null;
    public static volatile InterfaceC21652419hn sIHeaderCustomTimelyCallback = null;
    public static volatile boolean sInitGuard = false;
    public static boolean sInitWithActivity = false;
    public static volatile AppLog sInstance = null;
    public static volatile boolean sInterceptAppLog = false;
    public static volatile boolean sInterceptLogSetting = false;
    public static final ThreadLocal<Boolean> sIsConfigThread;
    public static volatile boolean sIsFixSessionLost = false;
    public static boolean sIsNotRequestSender = false;
    public static String sLastCreateActivityName = null;
    public static String sLastCreateActivityNameAndTime = null;
    public static String sLastResumeActivityName = null;
    public static String sLastResumeActivityNameAndTime = null;
    public static final Object sLock;
    public static final Object sLogConfigLock;
    public static InterfaceC21651419hd sLogEncryptCfg = null;
    public static final ConcurrentHashMap<String, String> sLogHttpHeader;
    public static boolean sMiPushInclude = false;
    public static boolean sMyPushInclude = false;
    public static boolean sMzPushInclude = false;
    public static volatile boolean sNewMonitorEnabled = false;
    public static InterfaceC21649519hK sOldAppLogApi = null;
    public static volatile boolean sPendingActiveUser = false;
    public static int sRetryCount = -1;
    public static String sRomInfo = null;
    public static volatile boolean sServerFilterByNativeEnable = false;
    public static String sSessionKey = null;
    public static volatile boolean sStopped = false;
    public static volatile long sUidFromResp = 0;
    public static AtomicLong sUserId = null;
    public static volatile int sUserIsAuthFromResp = 0;
    public static volatile int sUserIsLoginFromResp = 0;
    public static volatile int sUserTypeFromResp = 0;
    public static String sUserUniqueId = null;
    public static long sWaitDid = -1;
    public static volatile String tempAbSDKVersion;
    public static C21659019ir urlConfig;
    public static boolean userLoadFilterOpt;
    public long mActivityBootTime;
    public C21651819hh mActivityRecord;
    public long mActivityTime;
    public volatile boolean mAllowOldImageSample;
    public String mAllowPushListJsonStr;
    public final HashSet<Integer> mAllowPushSet;
    public long mBatchEventInterval;
    public final ConcurrentHashMap<String, String> mBlockV1;
    public final ConcurrentHashMap<String, String> mBlockV3;
    public final Context mContext;
    public final ConcurrentHashMap<String, String> mEventTimely;
    public boolean mForbidReportPhoneDetailInfo;
    public final AtomicLong mGlobalEventIndexMatrix;
    public final AtomicLong mGlobalEventIndexMatrixV1;
    public long mGlobalEventIndexSavePoint;
    public boolean mHasSetup;
    public boolean mHasTryResendConfig;
    public boolean mHasUpdateConfig;
    public final JSONObject mHeader;
    public long mHeartbeatTime;
    public int mHttpMonitorPort;
    public AtomicInteger mImageFailureCount;
    public AtomicInteger mImageSuccessCount;
    public volatile boolean mInitOk;
    public int mLastConfigVersion;
    public volatile boolean mLoadingOnlineConfig;
    public final LinkedList<AbstractC21653119hu> mLogQueue;
    public volatile LogReaper mLogReaper;
    public volatile long mLogSettingInterval;
    public final AppLogNetworkStatusMonitor mNetWorkMonitor;
    public final LinkedList<C21650919hY> mQueue;
    public LinkedList<C21651319hc> mSamples;
    public int mSendLaunchTimely;
    public C21650819hX mSession;
    public long mSessionInterval;
    public boolean mSetupOk;
    public volatile long mStartWaitSendTimely;
    public final AtomicBoolean mStopFlag;
    public JSONObject mTimeSync;
    public volatile long mTryUpdateConfigTime;
    public volatile long mUpdateConfigTime;
    public int mVersionCode;
    public static volatile AtomicInteger sEventSamplingValue = new AtomicInteger(0);
    public static volatile boolean sAdjustTerminate = false;
    public static volatile boolean sIsTouristMode = false;
    public static volatile boolean sEnableEventInTouristMode = true;
    public static volatile long sLogExpireTime = 432000000;
    public static volatile int sLogRetryMaxCount = 10;
    public static int settingsThreadPriority = 0;
    public static volatile boolean sAbortPackMiscIfException = false;
    public static volatile boolean sExtendCursorWindowIfOverflow = false;
    public static volatile boolean sExtendCursorWindowIfQueryOverflow = false;
    public static volatile int sSwitchToBdtracker = -1;
    public static volatile boolean sUploadEventOnOldImpl = false;
    public static volatile boolean sUploadEventOnOldImplIgnoreOnEvent = false;
    public static volatile boolean sGroupPriorityAutoStartEnable = true;
    public static volatile boolean sEventForwardEnable = false;
    public static volatile RunnableC21655519iI forwardWorker = null;
    public static final C21651119ha pageHolder = new C21651119ha();

    public interface ConfigUpdateListenerEnhanced extends InterfaceC21652219hl {
        void handleConfigUpdate(JSONObject jSONObject);

        @Override // X.InterfaceC21652219hl
        /* synthetic */ void onConfigUpdate();

        @Override // X.InterfaceC21652219hl
        /* synthetic */ void onRemoteConfigUpdate(boolean z);
    }

    public static boolean checkValidInterval(long j) {
        return j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && j <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public static boolean getAdjustTerminate() {
        return com_ss_android_common_applog_AppLog_com_bytedance_alliance_lancet_AllianceTerminateEventReportLancet_getAdjustTerminate();
    }

    public static boolean getDebugNetError() {
        return false;
    }

    public static String getInstallId() {
        return com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_getInstallId();
    }

    public static void getSSIDs(Map map) {
        com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_getSSIDs(map);
    }

    public static String getServerDeviceId() {
        return com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_getServerDeviceId();
    }

    public static String getSessionKey() {
        return com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_getSessionKey();
    }

    public static String getUserId() {
        return com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_getUserId();
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent(context, str, str2, str3, j, j2, z, jSONObject);
    }

    public static void onNetConfigUpdate(JSONObject jSONObject, boolean z) {
    }

    public static void recordMiscLog(Context context, String str, JSONObject jSONObject) {
        com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_recordMiscLog(context, str, jSONObject);
    }

    public static void reportNetError(Throwable th, String str, String str2) {
    }

    public static void setCustomerHeader(Bundle bundle) {
        com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogCustomHeaderLancet_setCustomerHeader(bundle);
    }

    public void onEvent(String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) throws JSONException {
        com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_onEvent(this, str, str2, str3, j, j2, z, jSONObject);
    }

    public static boolean getAbortPackMiscIfException() {
        return sAbortPackMiscIfException;
    }

    public static InterfaceC21673219l9 getBDInstallInitHook() {
        return sBDInstallInitHook;
    }

    public static boolean getEnableEventUserId() {
        return sEnableEventUserId;
    }

    public static AbstractC20463614vX getEventFilter() {
        return sEventFilter;
    }

    public static AbstractC20463614vX getEventFilterFromClient() {
        return sEventFilterFromClient;
    }

    public static boolean getExtendCursorWindowIfOverflow() {
        return sExtendCursorWindowIfOverflow;
    }

    public static boolean getExtendCursorWindowIfQueryOverflow() {
        return sExtendCursorWindowIfQueryOverflow;
    }

    public static Map<String, String> getLogHttpHeader() {
        return sLogHttpHeader;
    }

    public static PriorityWrapper getPriorityWrapper() {
        return priorityWrapper;
    }

    public static int getRetryCount() {
        return sRetryCount;
    }

    public static String getRomInfo() {
        return sRomInfo;
    }

    public static long getWaitDid() {
        return sWaitDid;
    }

    public static boolean isEnableEventInTouristMode() {
        return sEnableEventInTouristMode;
    }

    public static boolean isEnableListenNetChange() {
        return sEnableListenNetChange;
    }

    public static boolean isFixSessionLost() {
        return sIsFixSessionLost;
    }

    public static boolean isTouristMode() {
        return sIsTouristMode;
    }

    public static void tryWaitDeviceInit() {
        DeviceRegisterManager.tryWaitDeviceIdInit();
    }

    public static String APPLOG_CONFIG_URL() {
        urlConfig.getClass();
        return "https://log.snssdk.com/service/2/log_settings/";
    }

    public static String APPLOG_CONFIG_URL_FALLBACK() {
        urlConfig.getClass();
        return "https://log.snssdk.com/service/2/log_settings/";
    }

    public static String USER_PROFILE_URL() {
        urlConfig.getClass();
        return "https://dpprofile.snssdk.com";
    }

    public static void addAppCount() {
        sAppLogApi.LJLLL();
    }

    public static String com_ss_android_common_applog_AppLog__getInstallId$___twin___() {
        return sAppLogApi.getInstallId();
    }

    public static String com_ss_android_common_applog_AppLog__getServerDeviceId$___twin___() {
        return sAppLogApi.getServerDeviceId();
    }

    public static String com_ss_android_common_applog_AppLog__getSessionKey$___twin___() {
        return sAppLogApi.getSessionKey();
    }

    public static String com_ss_android_common_applog_AppLog__getUserId$___twin___() {
        return sAppLogApi.getUserId();
    }

    public static String com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_getSessionKey() {
        ApplogUserTask.LIZ();
        return com_ss_android_common_applog_AppLog__getSessionKey$___twin___();
    }

    public static String com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_getUserId() {
        ApplogUserTask.LIZ();
        return com_ss_android_common_applog_AppLog__getUserId$___twin___();
    }

    public static void flush() {
        sAppLogApi.flush();
    }

    public static String getAbSDKVersion() {
        return sAppLogApi.LJLIIIL();
    }

    public static int getAppId() {
        return DeviceRegisterManager.getAppId();
    }

    public static String getAppVersionMinor() {
        return sAppLogApi.LJJLIIIJ();
    }

    public static String getClientId() {
        return sAppLogApi.LJLJI();
    }

    public static InterfaceC1152100fyf getCommonParams() {
        return sAppLogApi.getCommonParams();
    }

    public static String getCurrentSessionId() {
        return sAppLogApi.getCurrentSessionId();
    }

    public static String getCustomVersion() {
        return DeviceRegisterManager.getCustomVersion();
    }

    public static int getEgdiRetryInterval() {
        return DeviceRegisterManager.getEgdiRetryInterval();
    }

    public static int getEncodeType() {
        return sAppLogApi.LJJLIIIJJI();
    }

    public static int getEventSamplingValue() {
        return sEventSamplingValue.get();
    }

    public static JSONObject getHeaderCopy() {
        return sAppLogApi.LJJJJI();
    }

    public static int getHttpMonitorPort() {
        return sAppLogApi.LJIJ();
    }

    public static InterfaceC21652419hn getIHeaderCustomTimelyCallback() {
        return sAppLogApi.LJLJLJ();
    }

    public static long getLastActiveTime() {
        return sAppLogApi.LJJLJ();
    }

    public static C0IC3 getLogCompressor() {
        return sAppLogApi.LJIIZILJ();
    }

    public static String getLogReaperHeaderCopyString() {
        return sAppLogApi.LJJJJLL();
    }

    public static String getSubChannel() {
        return sAppLogApi.getSubChannel();
    }

    public static boolean getSwitchToBdtracker() {
        if (sSwitchToBdtracker > 0) {
            return true;
        }
        return false;
    }

    public static String getUserUniqueId() {
        return sAppLogApi.LJLJL();
    }

    public static void initGroupPriority() {
        sAppLogApi.LJJIIZ();
    }

    public static boolean isBatchEventFlushEnabled() {
        return sAppLogApi.LJJLIIJ();
    }

    public static boolean isEnableGetEgdi() {
        return DeviceRegisterManager.isEnableGetEgdi();
    }

    public static boolean isGroupPriorityEnable() {
        return sAppLogApi.LJJLJLI();
    }

    public static void onAppQuit() {
        sAppLogApi.onAppQuit();
    }

    public static void onImageSuccess() {
        sAppLogApi.LJJJLZIJ();
    }

    public static void onQuit() {
        sAppLogApi.LIZIZ();
    }

    public static void refreshCustomHeaderInMemory() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            appLog.removeNotAllowedCustomHeader();
        }
    }

    public JSONObject getTimeSync() {
        return sAppLogApi.LJLJJL();
    }

    public String getUserAgent() {
        return DeviceRegisterManager.getUserAgent(this.mContext);
    }

    public void incImageFailureCount() {
        this.mImageFailureCount.incrementAndGet();
    }

    public void incImageSuccessCount() {
        this.mImageSuccessCount.incrementAndGet();
    }

    public boolean isNewUserMode() {
        return DeviceRegisterManager.isNewUserMode(this.mContext);
    }

    public static String[] ACTIVE_USER_URL() {
        C21659019ir c21659019ir = urlConfig;
        if (c21659019ir != null) {
            return c21659019ir.LIZJ;
        }
        return new String[0];
    }

    public static String[] APPLOG_TIMELY_URL() {
        C21659019ir c21659019ir = urlConfig;
        if (c21659019ir != null) {
            return c21659019ir.LIZIZ;
        }
        return new String[0];
    }

    public static String[] APPLOG_URL() {
        C21659019ir c21659019ir = urlConfig;
        if (c21659019ir != null) {
            return c21659019ir.LIZ;
        }
        return new String[0];
    }

    public static void flushHistorySession() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            appLog.enqueue(new C21650919hY(ActionQueueType.FLUSH_HISTORY_SESSION));
        }
    }

    public static long genEventIndex() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            return appLog.mGlobalEventIndexMatrix.getAndIncrement();
        }
        return -1L;
    }

    public static String genSession() {
        return UUID.randomUUID().toString();
    }

    public static String getAllowPushListJsonStr() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            return appLog.mAllowPushListJsonStr;
        }
        return "";
    }

    public static boolean getEventV3Switch() {
        InterfaceC21651419hd interfaceC21651419hd = sLogEncryptCfg;
        if (interfaceC21651419hd != null) {
            interfaceC21651419hd.LIZIZ();
            return true;
        }
        return true;
    }

    public static boolean getLogEncryptSwitch() {
        InterfaceC21651419hd interfaceC21651419hd = sLogEncryptCfg;
        if (interfaceC21651419hd != null) {
            return interfaceC21651419hd.LIZ();
        }
        return true;
    }

    public static boolean getLogRecoverySwitch() {
        InterfaceC21651419hd interfaceC21651419hd = sLogEncryptCfg;
        if (interfaceC21651419hd != null) {
            return interfaceC21651419hd.LIZJ();
        }
        return true;
    }

    private void loadGlobalEventIndex() {
        this.mGlobalEventIndexMatrix.set(0L);
        this.mGlobalEventIndexMatrixV1.set(0L);
    }

    public static void onImageFailure() {
        sAppLogApi.LJJLIIIJLJLI();
    }

    public long doGetLastActivteTime() {
        if (this.mActivityRecord != null) {
            return System.currentTimeMillis();
        }
        return this.mActivityTime;
    }

    private void cleanHistorySession() {
        C21650819hX c21650819hX = this.mSession;
        if (c21650819hX != null) {
            C21651919hi c21651919hi = new C21651919hi();
            c21651919hi.LIZ = c21650819hX.LIZ;
            c21651919hi.LIZIZ = 1;
            enqueue(c21651919hi);
        }
    }

    public static String com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_getInstallId() {
        Application application;
        if (!AppLogLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("install_id", "");
        }
        return com_ss_android_common_applog_AppLog__getInstallId$___twin___();
    }

    public static String com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_getServerDeviceId() {
        Application application;
        if (!AppLogLancet.hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        return com_ss_android_common_applog_AppLog__getServerDeviceId$___twin___();
    }

    public static boolean isInForeground() {
        AppLog appLog = sInstance;
        if (appLog == null || Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() || appLog.mActivityRecord == null) {
            return false;
        }
        return true;
    }

    public static void resetEventIndex() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            appLog.mGlobalEventIndexMatrix.set(0L);
            appLog.mGlobalEventIndexMatrixV1.set(0L);
        }
    }

    public static void tryLoadEventSampling() {
        if (getEventSamplingValue() > 0 && sInstance != null && sEventSampling == null) {
            sEventSampling = C21657919ig.LIZJ(sInstance.mContext, null);
        }
    }

    public void notifyConfigUpdate() {
        InterfaceC21652219hl interfaceC21652219hl;
        WeakReference<InterfaceC21652219hl> weakReference = sConfigUpdateListener;
        if (weakReference != null && (interfaceC21652219hl = weakReference.get()) != null) {
            try {
                interfaceC21652219hl.onConfigUpdate();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "notifyConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void sendHeartbeat() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mHeartbeatTime > 60000) {
            this.mHeartbeatTime = jCurrentTimeMillis;
            synchronized (this.mLogQueue) {
                this.mLogQueue.notify();
            }
        }
    }

    public boolean trySetupLogReaper() {
        synchronized (this.mHeader) {
            if (this.mHasSetup) {
                return this.mSetupOk;
            }
            boolean z = setupLogReaper();
            this.mSetupOk = z;
            this.mHasSetup = true;
            return z;
        }
    }

    public static boolean com_ss_android_common_applog_AppLog_com_bytedance_alliance_lancet_AllianceTerminateEventReportLancet_getAdjustTerminate() {
        try {
            if (C446830HXi.LIZ()) {
                C0HTH.LIZ("TerminateEventReport", "[getAdjustTerminate]disableReportAppLogEvent,return true to handle terminate event by checkHistoryTerminate");
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_bytedance_alliance_lancet_AllianceTerminateEventReportLancet_getAdjustTerminate", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("TerminateEventReport", "getAdjustTerminate", th);
        }
        C0HTH.LIZ("TerminateEventReport", "[getAdjustTerminate]disableReportAppLogEvent is false,return Origin.call()");
        return sAdjustTerminate;
    }

    private void forceFlushEvent() {
        if (sForbidFlush) {
            return;
        }
        if (this.mSession != null) {
            C21652019hj c21652019hj = new C21652019hj();
            c21652019hj.LIZ = this.mSession;
            c21652019hj.LJ = true;
            enqueue(c21652019hj);
        }
        if (getPriorityWrapper() != null) {
            getPriorityWrapper().LIZJ();
        }
        if (forwardWorker != null) {
            RunnableC21655519iI runnableC21655519iI = forwardWorker;
            if (runnableC21655519iI.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(runnableC21655519iI);
            }
        }
    }

    public void checkSessionEnd() {
        C21650819hX c21650819hX = this.mSession;
        if (c21650819hX != null && !c21650819hX.LJII) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C21650819hX c21650819hX2 = this.mSession;
            if (!c21650819hX2.LJIIIZ && jCurrentTimeMillis - c21650819hX2.LJI >= this.mSessionInterval) {
                onSessionEnd();
                this.mSession = null;
                C21652019hj c21652019hj = new C21652019hj();
                c21652019hj.LIZ = c21650819hX2;
                enqueue(c21652019hj);
            }
        }
    }

    public synchronized void ensureHeaderCopy() {
        try {
            sHeaderCopy = new JSONObject(this.mHeader, C465930I8u.LIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "ensureHeaderCopy", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void stop() {
        this.mNetWorkMonitor.onDestroy();
        synchronized (this.mQueue) {
            this.mQueue.clear();
            this.mQueue.notify();
        }
        this.mStopFlag.set(true);
        synchronized (this.mLogQueue) {
            this.mLogQueue.clear();
            this.mLogQueue.notifyAll();
        }
        DBHelper.closeDB();
    }

    public void tryLoadLocalFilter() {
        AbstractC20463614vX abstractC20463614vXLIZLLL;
        if (userLoadFilterOpt && sEventFilterEnable > 0 && this.mLastConfigVersion == this.mVersionCode && sEventFilter == null) {
            if (sServerFilterByNativeEnable) {
                abstractC20463614vXLIZLLL = new C21660219j3(String.valueOf(getAppId()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext).getAbsolutePath(), C21655719iK.LJ(), null);
            } else {
                abstractC20463614vXLIZLLL = AbstractC20463614vX.LIZLLL(this.mContext);
            }
            sEventFilter = abstractC20463614vXLIZLLL;
        }
    }

    public C21651719hg buildSamplingUser() {
        String strValueOf = String.valueOf(getAppId());
        String serverDeviceId = getServerDeviceId();
        getUserUniqueId();
        C21651719hg c21651719hg = new C21651719hg(strValueOf, serverDeviceId);
        IBDAccountCallback iBDAccountCallback = sIBDAccountCallback;
        if (iBDAccountCallback != null) {
            Pair<Integer, Long> odinUserInfo = iBDAccountCallback.getOdinUserInfo();
            if (((Long) odinUserInfo.second).longValue() > 0) {
                c21651719hg.LIZJ = String.valueOf(odinUserInfo.second);
                c21651719hg.LIZLLL = String.valueOf(odinUserInfo.first);
            } else if (sUserIsLoginFromResp == 0) {
                c21651719hg.LIZJ = String.valueOf(sUidFromResp);
                c21651719hg.LIZLLL = String.valueOf(sUserTypeFromResp);
                return c21651719hg;
            }
            return c21651719hg;
        }
        c21651719hg.LIZJ = String.valueOf(sUserId.get());
        return c21651719hg;
    }

    public void removeNotAllowedCustomHeader() {
        try {
            JSONObject jSONObjectOptJSONObject = this.mHeader.optJSONObject("custom");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                ArrayList arrayList = new ArrayList();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!C436880Gxv.LIZ(next)) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONObjectOptJSONObject.remove((String) it.next());
                }
                this.mHeader.put("custom", jSONObjectOptJSONObject);
                if (this.mLogReaper != null) {
                    this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
                }
                ensureHeaderCopy();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "removeNotAllowedCustomHeader", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void initNewMonitor() {
        String str;
        if (sNewMonitorEnabled) {
            C20469614wV c20469614wV = new C20469614wV();
            c20469614wV.LIZ = String.valueOf(getAppId());
            c20469614wV.LIZIZ = DeviceRegisterManager.getChannel(this.mContext);
            c20469614wV.LJIIIZ = "2.14.0";
            c20469614wV.LJIIJ = C454740Hld.LIZLLL(this.mContext);
            boolean z = true;
            c20469614wV.LJIIJJI = !C21667519kE.LIZIZ();
            if (sEventFilterEnable <= 0) {
                z = false;
            }
            c20469614wV.LJIIIIZZ = z;
            AppContext appContext = sAppContext;
            if (appContext != null) {
                c20469614wV.LIZLLL = appContext.getAppName();
                c20469614wV.LIZJ = sAppContext.getVersion();
                c20469614wV.LJ = sAppContext.getUpdateVersionCode();
            }
            InterfaceC21651419hd interfaceC21651419hd = sLogEncryptCfg;
            if (interfaceC21651419hd != null) {
                c20469614wV.LJII = interfaceC21651419hd.LIZJ();
            }
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            C20469414wT c20469414wT = new C20469414wT();
            c20469414wT.LIZIZ = new C20469514wU(c20469614wV);
            c20469414wT.LIZJ = this.mBatchEventInterval;
            c20469414wT.LIZLLL = new C0HN7();
            C21659019ir c21659019ir = urlConfig;
            if (c21659019ir != null) {
                str = c21659019ir.LJFF;
            } else {
                str = null;
            }
            c20469414wT.LJ = str;
            c20469414wT.LIZ = this.mContext;
            c20469414wT.LJFF = C0H2L.LIZ();
            c20469114wQ.LJFF(new C20469314wS(c20469414wT));
            c20469114wQ.LJ(StatsCountKeys.PILED_UP_EVENT_COUNT, DBHelper.getInstance(this.mContext).getPiledUpEventCount());
            c20469114wQ.LJ(StatsCountKeys.PILED_UP_LAUNCH_COUNT, DBHelper.getInstance(this.mContext).getPiledUpLaunchCount());
            c20469114wQ.LJ(StatsCountKeys.PILED_UP_TERMINATE_COUNT, DBHelper.getInstance(this.mContext).getPiledUpTerminateCount());
            c20469114wQ.LJ(StatsCountKeys.PILED_UP_PACK_COUNT, DBHelper.getInstance(this.mContext).getPiledUpPackCount());
            c20469114wQ.LJ(StatsCountKeys.PILED_UP_DB_SIZE_KB, DBHelper.getInstance(this.mContext).getPiledUpDbSizeInKb());
            return;
        }
        C21657319ia.LIZ.LJFF(new C20469314wS(new C20469414wT()));
    }

    public void loadSSIDs() {
        try {
            AppContext appContext = sAppContext;
            if (appContext != null) {
                this.mVersionCode = appContext.getVersionCode();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0);
            int i = sharedPreferences.getInt("app_log_last_config_version", 0);
            this.mLastConfigVersion = i;
            if (i == this.mVersionCode) {
                long j = sharedPreferences.getLong("app_log_last_config_time", 0L);
                if (j <= jCurrentTimeMillis) {
                    jCurrentTimeMillis = j;
                }
                this.mUpdateConfigTime = jCurrentTimeMillis;
            }
            try {
                String string = sharedPreferences.getString("allow_push_list", null);
                this.mAllowPushListJsonStr = string;
                if (string != null) {
                    synchronized (sLock) {
                        parseIntSet(this.mAllowPushSet, new JSONArray(string));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "loadSSIDs", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.mAllowOldImageSample = sharedPreferences.getBoolean("allow_old_image_sample", false);
            try {
                String string2 = sharedPreferences.getString("real_time_events", null);
                if (!StringUtils.isEmpty(string2)) {
                    JSONArray jSONArray = new JSONArray(string2);
                    if (jSONArray.length() > 0) {
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String string3 = JSONArrayProtectorUtils.getString(jSONArray, i2);
                            if (!StringUtils.isEmpty(string3)) {
                                this.mEventTimely.put(string3, "timely");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "loadSSIDs", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog", "loadSSIDs", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void onSessionEnd() {
        C21650819hX c21650819hX = this.mSession;
        if (c21650819hX == null) {
            return;
        }
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        int i = 0;
        int andSet = this.mImageSuccessCount.getAndSet(0);
        int andSet2 = this.mImageFailureCount.getAndSet(0);
        if (c21650819hX.LIZ > 0) {
            if (andSet > 0 || andSet2 > 0) {
                LogEvent logEvent = new LogEvent();
                logEvent.category = "image";
                logEvent.tag = "stats";
                logEvent.value = andSet;
                logEvent.ext_value = andSet2;
                logEvent.timestamp = c21650819hX.LJI;
                logEvent.session_id = c21650819hX.LIZ;
                dBHelper.insertEvent(logEvent);
            }
            if (!this.mAllowOldImageSample) {
                this.mSamples.clear();
            }
            Iterator<C21651319hc> it = this.mSamples.iterator();
            while (it.hasNext()) {
                C21651319hc next = it.next();
                LogEvent logEvent2 = new LogEvent();
                logEvent2.category = "image";
                logEvent2.tag = "sample";
                logEvent2.label = next.LIZ;
                logEvent2.value = next.LIZIZ;
                logEvent2.ext_value = next.LIZJ;
                logEvent2.timestamp = next.LIZLLL;
                logEvent2.session_id = c21650819hX.LIZ;
                dBHelper.insertEvent(logEvent2);
                i++;
                if (i >= 5) {
                    break;
                }
            }
        }
        this.mSamples.clear();
    }

    static {
        C21649719hM c21649719hM = new C21649719hM();
        sOldAppLogApi = c21649719hM;
        sAppLogApi = c21649719hM;
        sMiPushInclude = true;
        sMyPushInclude = true;
        sHwPushInclude = true;
        sMzPushInclude = true;
        sAliyunPushInclude = true;
        sHasManualInvokeActiveUser = false;
        sNewMonitorEnabled = false;
        sCommonParamsEnabled = true;
        BASE_HEADER_KEYS = new String[]{"klink_egdi", "appkey", "openudid", "sdk_version", "package", "channel", "display_name", Constants.EXTRA_KEY_APP_VERSION, "version_code", "timezone", "access", "os", "os_version", "os_api", "device_model", "device_brand", "device_manufacturer", "device_category", "language", "resolution", "display_density", "density_dpi", "carrier", "mcc_mnc", "clientudid", "install_id", "device_id", "sig_hash", "aid", "push_sdk", "rom", "release_build", "update_version_code", "manifest_version_code", "app_version_minor", "cpu_abi", "app_track", "not_request_sender", "rom_version", "region", "tz_name", "tz_offset", "sim_region", "custom", "google_aid", "app_language", "app_region", "ab_sdk_version", "user_unique_id", "platform", "harmony_os_api", "harmony_os_version", "harmony_release_type", "cdid", "request_from"};
        MAX_QUEUE_SIZE = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        sDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        sLock = new Object();
        sStopped = false;
        sUserId = new AtomicLong();
        sUidFromResp = 0L;
        sUserTypeFromResp = 0;
        sUserIsLoginFromResp = 0;
        sUserIsAuthFromResp = 0;
        sSessionKey = "";
        logSessionHookNotifier = new C21655119iE();
        sRomInfo = null;
        sHeaderCopy = null;
        pullSettingsEnable = true;
        ignorePullSettingsDidStatus = false;
        pullSampleSettingsEnable = true;
        sInitWithActivity = false;
        sAppCount = 0;
        sLogHttpHeader = new ConcurrentHashMap<>();
        sCustomBundle = new Bundle();
        autoIncrementValue = new AtomicLong(0L);
        autoIncrementPrefix = UUID.randomUUID().toString();
        sLogConfigLock = new Object();
        sIsConfigThread = new ThreadLocal<>();
        sConfigUpdateListener = null;
        sHasLoadDid = false;
        sPendingActiveUser = false;
        sIsNotRequestSender = false;
        sFetchActiveTime = 0L;
        sBatchEventInterval = -1L;
        sInterceptLogSetting = false;
        sInterceptAppLog = false;
        sEnableEventUserId = false;
        sEnableKeepUserId = false;
    }

    public boolean setupLogReaper() throws Exception {
        AbstractC20463614vX abstractC20463614vXLIZLLL;
        boolean z;
        try {
            try {
                Context context = this.mContext;
                boolean z2 = this.mForbidReportPhoneDetailInfo;
                C0I94 c0i94 = new C0I94() { // from class: X.0IIO
                    @Override // X.C0I94
                    public void onDeviceRegisterEvent(String str, JSONObject jSONObject) {
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.common.applog.AppLog", "com.ss.android.common.applog.AppLog$6", "onDeviceRegisterEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    }
                };
                boolean z3 = sAnonymous;
                boolean z4 = sInitWithActivity;
                boolean z5 = sChildMode;
                if (!sHasManualInvokeActiveUser) {
                    z = true;
                } else {
                    z = false;
                }
                DeviceRegisterManager.setForbidReportPhoneDetailInfo(z2);
                DeviceRegisterManager.setILogDepend(c0i94);
                DeviceRegisterManager.setAnonymous(z3);
                DeviceRegisterManager.setInitWithActivity(z4);
                DeviceRegisterManager.init(context, z5, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "setupLogReaper", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (Logger.debug()) {
                    throw e;
                }
            }
            this.mInitOk = initHeader(this.mHeader, this.mContext);
            C21650819hX session = DBHelper.getInstance(this.mContext).getSession(0L);
            this.mSession = session;
            loadStats(session);
            initNewMonitor();
            notifyConfigUpdate();
            if (this.mSession != null && !C21654519i8.LIZ(null, 3)) {
                C21651919hi c21651919hi = new C21651919hi();
                c21651919hi.LIZ = this.mSession.LIZ;
                enqueue(c21651919hi);
            }
            try {
                Bundle bundle = new Bundle();
                Bundle bundle2 = sCustomBundle;
                synchronized (bundle2) {
                    bundle.putAll(bundle2);
                }
                if (bundle.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    for (String str : bundle.keySet()) {
                        if (C436880Gxv.LIZ(str)) {
                            jSONObject.put(str, bundle.get(str));
                        }
                    }
                    this.mHeader.put("custom", jSONObject);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "setupLogReaper", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            this.mLogReaper = new LogReaper(this.mContext, new C823290WBg(this.mHeader, C465930I8u.LIZ), this.mLogQueue, this.mStopFlag, this.mSession, this.mBlockV1, this.mBlockV3);
            this.mLogReaper.setBatchEventInterval(this.mBatchEventInterval);
            this.mLogReaper.F = this.mSendLaunchTimely;
            C21657219iZ.LIZ(this.mLogReaper);
            ThreadMethodProxy.start(this.mLogReaper);
            if (sEventFilterEnable > 0) {
                if (this.mLastConfigVersion == this.mVersionCode) {
                    if (!userLoadFilterOpt) {
                        if (sServerFilterByNativeEnable) {
                            abstractC20463614vXLIZLLL = new C21660219j3(String.valueOf(getAppId()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext).getAbsolutePath(), C21655719iK.LJ(), null);
                        } else {
                            abstractC20463614vXLIZLLL = AbstractC20463614vX.LIZLLL(this.mContext);
                        }
                        sEventFilter = abstractC20463614vXLIZLLL;
                    }
                } else {
                    this.mUpdateConfigTime = 0L;
                    if (sServerFilterByNativeEnable) {
                        C21660219j3 c21660219j3 = new C21660219j3(String.valueOf(getAppId()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext).getAbsolutePath(), C21655719iK.LJ(), null);
                        NativeFilterJNI.nativeClearCache(c21660219j3.LIZJ);
                        c21660219j3.LJFF = false;
                        sEventFilter = null;
                    } else {
                        sEventFilter = AbstractC20463614vX.LJ(this.mContext, null);
                    }
                }
            }
            if (!sEventForwardEnable) {
                return true;
            }
            forwardWorker = new RunnableC21655519iI(this.mContext, this.mLogReaper);
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog", "setupLogReaper", "java/lang/Exception", ProfileManager.VERSION);
            if (e2 instanceof SQLiteException) {
                C21657319ia.LIZ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            }
            C21655719iK.LIZIZ("failed to start LogReaper", e2);
            return false;
        }
    }

    public static void setAbortPackMiscIfException(boolean z) {
        sAbortPackMiscIfException = z;
    }

    public static void setActiveOnce(boolean z) {
        sActiveOnce = z;
    }

    public static void setAppId(int i) {
        DeviceRegisterManager.setAppId(i);
    }

    public static void setBDInstallInitHook(InterfaceC21673219l9 interfaceC21673219l9) {
        sBDInstallInitHook = interfaceC21673219l9;
    }

    public static void setBatchEventInterval(long j) {
        sBatchEventInterval = j;
    }

    public static void setCustomVersion(String str) {
        DeviceRegisterManager.setCustomVersion(str);
    }

    public static void setEnableIpv6(boolean z) {
        DeviceRegisterManager.setIsEnableIpv6(z);
    }

    public static void setEnableKeepUserId(boolean z) {
        sEnableKeepUserId = z;
    }

    public static void setEnableListenNetChange(boolean z) {
        sEnableListenNetChange = z;
    }

    public static void setExecutor(C21653519hy c21653519hy) {
        DeviceRegisterManager.setExecutor(c21653519hy);
    }

    public static void setExtendCursorWindowIfOverflow(boolean z) {
        sExtendCursorWindowIfOverflow = z;
    }

    public static void setExtendCursorWindowIfQueryOverflow(boolean z) {
        sExtendCursorWindowIfQueryOverflow = z;
    }

    public static void setFakePackage(String str) {
        DeviceRegisterManager.setFakePackage(str);
    }

    public static void setFixSessionLost(boolean z) {
        sIsFixSessionLost = z;
    }

    public static void setInterceptAppLog(boolean z) {
        sInterceptAppLog = z;
    }

    public static void setInterceptLogSetting(boolean z) {
        sInterceptLogSetting = z;
    }

    public static void setIsEnablePassFinger(boolean z) {
        DeviceRegisterManager.setIsEnablePassFinger(z);
    }

    public static void setIsNotRequestSender(boolean z) {
        sIsNotRequestSender = z;
    }

    public static void setNeedAntiCheating(boolean z) {
        DeviceRegisterManager.setAntiCheatingSwitch(z);
    }

    public static void setOpenBpea(boolean z) {
        DeviceRegisterManager.setOpenBpea(z);
    }

    public static void setParamsFilter(C0IC7 c0ic7) {
        NetUtil.setParamsFilter(c0ic7);
    }

    public static void setReleaseBuild(String str) {
        DeviceRegisterManager.setReleaseBuild(str);
    }

    public static void setSessionHook(InterfaceC21655219iF interfaceC21655219iF) {
        addSessionHook(interfaceC21655219iF);
    }

    public static void setUploadOldAndIgnoreEvent(boolean z) {
        sUploadEventOnOldImplIgnoreOnEvent = z;
    }

    public static void setWaitDid(long j) {
        sWaitDid = j;
    }

    public static void activeUser(Context context) {
        sAppLogApi.LJL(context);
    }

    public static void clearWhenSwitchChildMode(boolean z) {
        sAppLogApi.LJ(z);
    }

    public static void com_ss_android_common_applog_AppLog__getSSIDs$___twin___(Map<String, String> map) {
        sAppLogApi.LJJIJL(map);
    }

    public static void com_ss_android_common_applog_AppLog__setCustomerHeader$___twin___(Bundle bundle) {
        sAppLogApi.LJJLIIIJJIZ(bundle);
    }

    public static void com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_getSSIDs(Map map) {
        ApplogUserTask.LIZ();
        com_ss_android_common_applog_AppLog__getSSIDs$___twin___(map);
    }

    public static AppLog getInstance(Context context) {
        return sAppLogApi.LJIJJLI(context);
    }

    public static String getSigHash(Context context) {
        return sAppLogApi.LJLJJI(context);
    }

    public static String getVersion(Context context) {
        return sAppLogApi.LJJJJL(context);
    }

    public static boolean isBadDeviceId(String str) {
        return sAppLogApi.LJLIL(str);
    }

    private void notifySessionStart(long j) {
        logSessionHookNotifier.LIZIZ(j);
    }

    public static void registerAbSdkVersionCallback(InterfaceC1270690j3w interfaceC1270690j3w) {
        sAppLogApi.LJJJJZI(interfaceC1270690j3w);
    }

    public static void registerGlobalEventCallback(GlobalEventCallback globalEventCallback) {
        sAppLogApi.LJJL(globalEventCallback);
    }

    public static void registerHeaderCustomCallback(InterfaceC21652419hn interfaceC21652419hn) {
        sAppLogApi.registerHeaderCustomCallback(interfaceC21652419hn);
    }

    public static void registerLogRequestCallback(InterfaceC1756900vi9 interfaceC1756900vi9) {
        sAppLogApi.LJJJ(interfaceC1756900vi9);
    }

    public static void registerSessionHookNotifier(InterfaceC1137080faR interfaceC1137080faR) {
        sAppLogApi.LJJJJIZL(interfaceC1137080faR);
    }

    public static void setAbSDKVersion(String str) {
        tempAbSDKVersion = str;
        sAppLogApi.setAbSDKVersion(str);
    }

    public static void setAdjustTerminate(boolean z) {
        sAppLogApi.LJJIIJ(z);
    }

    public static void setAliYunHanlder(C0IC6 c0ic6) {
        sAppLogApi.LJLLLL(c0ic6);
    }

    public static void setAnonymous(boolean z) {
        sAppLogApi.setAnonymous(z);
    }

    public static void setAppTrack(JSONObject jSONObject) {
        sAppLogApi.LJII(jSONObject);
    }

    public static void setAppVersionMinor(String str) {
        sAppLogApi.LJJLIIIJL(str);
    }

    public static void setAutoStartGroupPriority(boolean z) {
        sAppLogApi.LJJIII(z);
    }

    public static void setBDAccountCallback(IBDAccountCallback iBDAccountCallback) {
        sAppLogApi.LJIJJ(iBDAccountCallback);
    }

    public static void setBatchEventFlushEnabled(boolean z) {
        sAppLogApi.LJJIJIL(z);
    }

    public static void setBusinessInitTimestamp(long j) {
        sAppLogApi.LJJJI(j);
    }

    public static void setCommonParamsEnabled(boolean z) {
        sAppLogApi.LJIIJJI(z);
    }

    public static void setConfigUpdateListener(InterfaceC21652219hl interfaceC21652219hl) {
        sAppLogApi.LJJJJJ(interfaceC21652219hl);
    }

    public static void setCustomHeaderControlEnabled(boolean z) {
        sAppLogApi.LJJ(z);
    }

    public static void setCustomInfo(InterfaceC21652519ho interfaceC21652519ho) {
        sAppLogApi.LJLL();
    }

    public static void setDBNamme(String str) {
        sAppLogApi.LJLI(str);
    }

    public static void setDefaultUserAgent(String str) {
        sAppLogApi.LJJJIL(str);
    }

    public static void setDeviceCategory(DeviceCategory deviceCategory) {
        sAppLogApi.LIZLLL(deviceCategory);
    }

    public static void setDisablePersonalization(int i) {
        sAppLogApi.LJIILL(i);
    }

    public static void setEnableEventInTouristMode(boolean z) {
        sAppLogApi.LJIIIZ(z);
    }

    public static void setEnableEventUserId(boolean z) {
        sAppLogApi.LJIILJJIL(z);
    }

    public static void setEncryptCountSPName(String str) {
        sAppLogApi.LJJLL(str);
    }

    public static void setEventForwardEnable(boolean z) {
        sAppLogApi.LJJLIIIIJ(z);
    }

    public static void setEventParamControlEnabled(boolean z) {
        sAppLogApi.LJIILLIIL(z);
    }

    public static void setEventSamplingEnable(boolean z) {
        sAppLogApi.LJJIIJZLJL(z);
    }

    public static void setGroupPriorityEnable(boolean z) {
        sAppLogApi.LJFF(z);
    }

    public static void setHttpMonitorPort(int i) {
        sAppLogApi.LJJIIZI(i);
    }

    public static void setLogRetryMaxCount(int i) {
        if (i > 10) {
            sLogRetryMaxCount = i;
        }
    }

    public static void setLogger(InterfaceC21656119iO interfaceC21656119iO) {
        sAppLogApi.LJJZZIII(interfaceC21656119iO);
    }

    public static void setMyPushIncludeValues(boolean z) {
        sAppLogApi.LJLJLLL(z);
    }

    public static void setNewMonitorEnabled(boolean z) {
        sAppLogApi.LJJIFFI(z);
    }

    public static void setNewMonitorInDebugMode(boolean z) {
        sAppLogApi.LJJIJIIJIL(z);
    }

    public static void setPageId(String str) {
        sAppLogApi.LJIIIIZZ(str);
    }

    public static void setPageInfoEnable(boolean z) {
        sAppLogApi.LJJJZ(z);
    }

    public static void setPageName(String str) {
        sAppLogApi.setPageName(str);
    }

    public static void setRetryCount(int i) {
        sRetryCount = i;
        DeviceRegisterManager.setRetryCount(i);
    }

    public static void setSPName(String str) {
        sAppLogApi.LJJJLIIL(str);
    }

    public static void setServerFilterByNative(boolean z) {
        sAppLogApi.LJIIL(z);
    }

    public static void setSessionKey(String str) {
        sAppLogApi.LJJJLL(str);
    }

    public static void setStartLogReaperDelay(long j) {
        sAppLogApi.LJIJI(j);
    }

    public static void setTeaEventSamplingEnable(boolean z) {
        sAppLogApi.LJJI(z);
    }

    public static void setTouristMode(boolean z) {
        sAppLogApi.LJJIJ(z);
    }

    public static void setUseGoogleAdId(boolean z) {
        sAppLogApi.LJLIIL(z);
    }

    public static void setUserId(long j) {
        sAppLogApi.setUserId(j);
    }

    public static void setUserUniqueId(String str) {
        sAppLogApi.LJJLI(str);
    }

    public static void userProfileCheck(InterfaceC1258280ijv interfaceC1258280ijv) {
        sAppLogApi.LJJLIIIJILLIZJL();
    }

    public void saveAppTrack(JSONObject jSONObject) {
        DeviceRegisterManager.saveAppTrack(this.mContext, jSONObject);
    }

    public void updateUserAgentString(String str) {
        DeviceRegisterManager.updateUserAgentString(this.mContext, str);
    }

    public static void addOaidObserver(InterfaceC467190IDq interfaceC467190IDq) {
        C0ID2 c0id2LIZIZ = C0ID2.LIZIZ();
        if (interfaceC467190IDq != null) {
            c0id2LIZIZ.LIZ.add(interfaceC467190IDq);
        } else {
            c0id2LIZIZ.getClass();
        }
    }

    public static void addSessionHook(InterfaceC21655219iF interfaceC21655219iF) {
        if (interfaceC21655219iF == null) {
            return;
        }
        sAppLogApi.LJJJJJL(interfaceC21655219iF);
    }

    public static String formatDate(long j) {
        return sDateFormat.format(new Date(j));
    }

    public static boolean isApiSuccess(JSONObject jSONObject) {
        return "success".equals(jSONObject.optString("message"));
    }

    public static boolean isHitStickySamplingDrop(String str) {
        return sAppLogApi.LJLJJLL(str);
    }

    public static void onActivityCreate(Context context) {
        sAppLogApi.LJJLIIIJLLLLLLLZ(context);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.LJJLIIIJLLLLLLLZ(context);
        }
    }

    public static void removeOaidObserver(InterfaceC467190IDq interfaceC467190IDq) {
        C0ID2 c0id2LIZIZ = C0ID2.LIZIZ();
        if (interfaceC467190IDq != null) {
            c0id2LIZIZ.LIZ.remove(interfaceC467190IDq);
        } else {
            c0id2LIZIZ.getClass();
        }
    }

    public static void removeSessionHook(InterfaceC21655219iF interfaceC21655219iF) {
        if (interfaceC21655219iF == null) {
            return;
        }
        sAppLogApi.LJLLILLLL(interfaceC21655219iF);
    }

    public static void setAppContext(AppContext appContext) {
        sAppLogApi.LJI(appContext);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.LJI(appContext);
        }
    }

    public static void setChannel(String str) {
        if (!sInitGuard) {
            DeviceRegisterManager.setChannel(str);
            return;
        }
        throw new IllegalStateException("please call before init");
    }

    public static void setChildModeBeforeInit(boolean z) {
        sAppLogApi.LJIIJ(z);
        DeviceRegisterManager.setChildModeBeforeInit(z);
    }

    public static void setConfigUpdateListener(ConfigUpdateListenerEnhanced configUpdateListenerEnhanced) {
        sAppLogApi.LJJZZI(configUpdateListenerEnhanced);
    }

    public static void setLogEncryptConfig(InterfaceC21651419hd interfaceC21651419hd) {
        sAppLogApi.LJJZ(interfaceC21651419hd);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.LJJZ(interfaceC21651419hd);
        }
    }

    public static void setLogExpireTime(long j) {
        if (j > 432000000) {
            sLogExpireTime = j;
        }
    }

    public static void setMacAddressApiCallback(InterfaceC465920I8t interfaceC465920I8t) {
        if (!sInitGuard) {
            DeviceRegisterManager.setMacAddressApiCallback(interfaceC465920I8t);
            return;
        }
        throw new IllegalStateException("please call before init");
    }

    public static void setPreInstallChannelCallback(C0I96 c0i96) {
        if (!sInitGuard) {
            DeviceRegisterManager.setPreInstallChannelCallback(c0i96);
            return;
        }
        throw new IllegalStateException("please call before init");
    }

    public static void setSensitiveApiCallback(InterfaceC453340HjN interfaceC453340HjN) {
        if (!sInitGuard) {
            DeviceRegisterManager.setSensitiveApiCallback(interfaceC453340HjN);
            return;
        }
        throw new IllegalStateException("please call before init");
    }

    public static void setSwitchToBdtracker(boolean z) {
        sSwitchToBdtracker = z ? 1 : 0;
        DeviceRegisterManager.setSwitchToBdtracker(z);
        if (z) {
            sAppLogApi = new C21658819ip();
        }
    }

    public void setAutoNewUserMode(boolean z) {
        C0IB8 c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class);
        if (c0ib8 != null) {
            c0ib8.LIZIZ();
        }
    }

    public static void com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogCustomHeaderLancet_setCustomerHeader(Bundle bundle) {
        if (((Boolean) C01E1.LIZ.getValue()).booleanValue()) {
            AppLogCustomHeaderLancet.checkCustomHeader(bundle);
        }
        com_ss_android_common_applog_AppLog__setCustomerHeader$___twin___(bundle);
    }

    public static int getAllowPushService(int i) {
        AppLog appLog = sInstance;
        synchronized (sLock) {
            if (appLog == null) {
                return 0;
            }
            if (!appLog.mAllowPushSet.contains(Integer.valueOf(i))) {
                return 0;
            }
            return 1;
        }
    }

    private void monitorActionQueueCacheDrop(C21650919hY c21650919hY) {
        if (c21650919hY != null) {
            int i = C21650419hT.LIZ[c21650919hY.LIZ.ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            C21657319ia.LIZ.LJ(StatsCountKeys.CACHE_DROP_EVENT_COUNT, 1);
        }
    }

    private void notifyOnEvent(LogEvent logEvent) {
        if (sGlobalEventCallback != null) {
            sGlobalEventCallback.onEvent(logEvent.category, logEvent.tag, logEvent.label, logEvent.value, logEvent.ext_value, logEvent.instant_only, logEvent.ext_json);
        }
    }

    private void notifyRemoteConfigUpdate(boolean z) {
        InterfaceC21652219hl interfaceC21652219hl;
        WeakReference<InterfaceC21652219hl> weakReference = sConfigUpdateListener;
        if (weakReference != null && (interfaceC21652219hl = weakReference.get()) != null) {
            try {
                interfaceC21652219hl.onRemoteConfigUpdate(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "notifyRemoteConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void onActivityCreate(String str) {
        sAppLogApi.onActivityCreate(str);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.onActivityCreate(str);
        }
    }

    public static void onPause(Context context) {
        sAppLogApi.LIZJ(context);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.LIZJ(context);
        }
    }

    public static void onResume(Context context) {
        sAppLogApi.LIZ(context);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.LIZ(context);
        }
    }

    public static String packJsonObject(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            return packString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        return null;
    }

    public static void saveDnsReportTime(long j) {
        AppLog appLog = sInstance;
        if (j > 0 && appLog != null) {
            C21650919hY c21650919hY = new C21650919hY(ActionQueueType.SAVE_DNS_REPORT);
            c21650919hY.LIZJ = j;
            appLog.enqueue(c21650919hY);
        }
    }

    public static void tryPutEventIndex(JSONObject jSONObject) throws JSONException {
        AppLog appLog = sInstance;
        if (appLog != null) {
            try {
                jSONObject.put("tea_event_index", appLog.mGlobalEventIndexMatrix.getAndIncrement());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "tryPutEventIndex", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private void updateAppLanguageAndRegion(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("app_language", null);
        String strOptString2 = jSONObject.optString("app_region", null);
        if (updateAppLanguage(strOptString) || updateAppRegion(strOptString2)) {
            DeviceRegisterManager.updateDeviceInfo();
        }
    }

    public void doSaveDnsReportTime(long j) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0).edit();
        editorEdit.putLong("dns_report_time", j);
        editorEdit.commit();
    }

    public void handleImageSample(C21651319hc c21651319hc) {
        if (this.mSamples.size() >= 5) {
            this.mSamples.removeFirst();
        }
        this.mSamples.add(c21651319hc);
    }

    public C0IB8 newUserMode(Context context) {
        C0IB8 c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class);
        if (c0ib8 != null) {
            return c0ib8.LJIJI();
        }
        return null;
    }

    private void handleCommonParams(LogEvent logEvent) {
        CommonParamsWrapper commonParamsWrapperLIZIZ;
        if (logEvent == null) {
            return;
        }
        C21649719hM c21649719hM = (C21649719hM) sOldAppLogApi;
        c21649719hM.getClass();
        if (sCommonParamsEnabled) {
            commonParamsWrapperLIZIZ = c21649719hM.LIZJ.LIZIZ(new Object[0]);
        } else {
            commonParamsWrapperLIZIZ = C21674219lJ.LIZ;
        }
        if (commonParamsWrapperLIZIZ instanceof C21674219lJ) {
            return;
        }
        String strHandleEvent = commonParamsWrapperLIZIZ.handleEvent(logEvent.tag, logEvent.ext_json);
        if (!TextUtils.isEmpty(strHandleEvent)) {
            logEvent.ext_json = strHandleEvent;
        }
    }

    private void handleConfigUpdate(JSONObject jSONObject) {
        WeakReference<InterfaceC21652219hl> weakReference = sConfigUpdateListener;
        if (weakReference != null) {
            InterfaceC21652219hl interfaceC21652219hl = weakReference.get();
            if (interfaceC21652219hl instanceof ConfigUpdateListenerEnhanced) {
                try {
                    ((ConfigUpdateListenerEnhanced) interfaceC21652219hl).handleConfigUpdate(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "handleConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    private void initDataFromSp(Context context) {
        loadSSIDs();
        loadGlobalEventIndex();
        boolean z = false;
        if (KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0).getInt("forbid_report_phone_detail_info", 0) > 0) {
            z = true;
        }
        this.mForbidReportPhoneDetailInfo = z;
        if (!lazyLoadEventSampling) {
            tryLoadEventSampling();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isValidUDID(java.lang.String r5) {
        /*
            r4 = 0
            if (r5 != 0) goto L4
            return r4
        L4:
            int r3 = r5.length()
            r0 = 13
            if (r3 < r0) goto L3a
            r0 = 160(0xa0, float:2.24E-43)
            if (r3 > r0) goto L3a
            r2 = 0
        L11:
            char r1 = r5.charAt(r2)
            r0 = 48
            if (r1 < r0) goto L2f
            r0 = 57
            if (r1 <= r0) goto L34
            r0 = 97
            if (r1 < r0) goto L26
            r0 = 102(0x66, float:1.43E-43)
            if (r1 <= r0) goto L34
            return r4
        L26:
            r0 = 65
            if (r1 < r0) goto L2f
            r0 = 70
            if (r1 <= r0) goto L34
            return r4
        L2f:
            r0 = 45
            if (r1 == r0) goto L34
            return r4
        L34:
            int r2 = r2 + 1
            if (r2 < r3) goto L11
            r0 = 1
            return r0
        L3a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.AppLog.isValidUDID(java.lang.String):boolean");
    }

    public static String packString(String str) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str)) {
            try {
                byte[] bytes = str.getBytes("UTF-8");
                int length = bytes.length;
                for (int i = 0; i < length; i++) {
                    bytes[i] = (byte) (bytes[i] ^ (-99));
                }
                return Base64.encodeToString(bytes, 10);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "packString", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static void setGoogleAId(String str) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        if (!StringUtils.isEmpty(str) && !str.equals(C466620IBl.LIZ)) {
            C466620IBl.LIZ = str;
        }
        AppLog appLog = sInstance;
        if (appLog != null) {
            C21650919hY c21650919hY = new C21650919hY(ActionQueueType.UPDATE_GOOGLE_AID);
            c21650919hY.LIZIZ = str;
            appLog.enqueue(c21650919hY);
        }
    }

    private void updateUserUniqueId(String str) throws JSONException {
        if (this.mLogReaper != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.mHeader.put("user_unique_id", str);
                } else {
                    this.mHeader.remove("user_unique_id");
                }
                this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "updateUserUniqueId", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void addCustomerHeader(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bundle);
            C21650919hY c21650919hY = new C21650919hY(ActionQueueType.CUSTOMER_HEADER_UPDATE);
            c21650919hY.LIZIZ = bundle2;
            enqueue(c21650919hY);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "addCustomerHeader", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void enqueue(C21650919hY c21650919hY) {
        if (c21650919hY == null) {
            return;
        }
        synchronized (this.mQueue) {
            if (sStopped) {
                return;
            }
            if (this.mQueue.size() >= MAX_QUEUE_SIZE) {
                C21650919hY c21650919hYPoll = this.mQueue.poll();
                monitorActionQueueCacheDrop(c21650919hYPoll);
                monitorActionQueue(c21650919hYPoll, MonitorState.f_overflow);
                C20469814wX.LIZJ.LIZ("action queue overflow");
            }
            this.mQueue.add(c21650919hY);
            this.mQueue.notify();
        }
    }

    public void onActivityResume(C21651819hh c21651819hh) {
        if (this.mInitOk && c21651819hh != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mActivityTime = jCurrentTimeMillis;
            this.mActivityBootTime = SystemClock.elapsedRealtime();
            this.mActivityRecord = c21651819hh;
            Logger.debug();
            C21650919hY c21650919hY = new C21650919hY(ActionQueueType.PAGE_START);
            c21650919hY.LIZJ = jCurrentTimeMillis;
            enqueue(c21650919hY);
        }
    }

    public HashSet<Integer> parseIntSet(JSONArray jSONArray) {
        HashSet<Integer> hashSet = new HashSet<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = JSONArrayProtectorUtils.getInt(jSONArray, i);
            if (i2 > 0) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        return hashSet;
    }

    public static void activeUserInvokeInternal(Context context) {
        if (!sHasLoadDid) {
            synchronized (AppLog.class) {
                if (!sHasLoadDid) {
                    sPendingActiveUser = true;
                    return;
                }
            }
        }
        sPendingActiveUser = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - sFetchActiveTime >= 900000 && NetworkUtils.isNetworkAvailable(context)) {
            sFetchActiveTime = jCurrentTimeMillis;
            C466420IAr.LIZ().LIZIZ.LJ = true ^ sHasManualInvokeActiveUser;
            C466250IAa.LIZIZ(context, ACTIVE_USER_URL(), sChildMode, sActiveOnce);
        }
    }

    public static void appendParamsToEvent(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        if (!jSONObject.has("ab_sdk_version")) {
            String abSDKVersion = getAbSDKVersion();
            if (!TextUtils.isEmpty(abSDKVersion)) {
                try {
                    jSONObject.put("ab_sdk_version", abSDKVersion);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "appendParamsToEvent", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        if (sUploadEventOnOldImpl) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(autoIncrementPrefix);
                sb.append("_");
                sb.append(autoIncrementValue.incrementAndGet());
                jSONObject.put("sync_event_id", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "appendParamsToEvent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void doClearWhenSwitchChildMode(boolean z) {
        boolean z2;
        DeviceRegisterManager.clearWhenSwitchChildMode(z);
        if (z) {
            this.mHeader.remove("openudid");
            this.mHeader.remove("google_aid");
            this.mHeader.remove("device_id");
            this.mHeader.remove("install_id");
        }
        updateHeader(this.mContext, z);
        DBHelper.getInstance(this.mContext).clearAllEvents();
        C21650819hX c21650819hX = this.mSession;
        if (c21650819hX != null) {
            z2 = c21650819hX.LJII;
        } else {
            z2 = true;
        }
        this.mSession = null;
        tryExtendSession(System.currentTimeMillis(), z2);
    }

    private void loadHarmonyInfo(JSONObject jSONObject) throws JSONException {
        String str;
        boolean zLJII = C442330HGa.LJII();
        if (zLJII) {
            str = "Harmony";
        } else {
            str = "Android";
        }
        try {
            jSONObject.put("platform", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "loadHarmonyInfo", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (!zLJII) {
            return;
        }
        try {
            jSONObject.put("harmony_os_api", C0H94.LIZ("hw_sc.build.os.apiversion"));
            jSONObject.put("harmony_os_version", C0H94.LIZ("hw_sc.build.platform.version"));
            jSONObject.put("harmony_release_type", C0H94.LIZ("hw_sc.build.os.releasetype"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "loadHarmonyInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private boolean updateAppLanguage(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (!str.equals(this.mHeader.optString("app_language", null))) {
                this.mHeader.put("app_language", str);
                if (this.mLogReaper != null) {
                    this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
                }
                KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0).edit().putString("app_language", str).commit();
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "updateAppLanguage", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }

    private boolean updateAppRegion(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (!str.equals(this.mHeader.optString("app_region", null))) {
                this.mHeader.put("app_region", str);
                if (this.mLogReaper != null) {
                    this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
                }
                KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0).edit().putString("app_region", str).commit();
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "updateAppRegion", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }

    private void updateCustomerHeader(Bundle bundle) {
        if (bundle != null && bundle.size() > 0 && this.mLogReaper != null) {
            try {
                JSONObject jSONObjectOptJSONObject = this.mHeader.optJSONObject("custom");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                for (String str : bundle.keySet()) {
                    if (C436880Gxv.LIZ(str)) {
                        jSONObjectOptJSONObject.put(str, bundle.get(str));
                    }
                }
                this.mHeader.put("custom", jSONObjectOptJSONObject);
                if (this.mLogReaper != null) {
                    this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
                }
                ensureHeaderCopy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "updateCustomerHeader", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void updateDid(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        boolean zIsBadDeviceId = isBadDeviceId(this.mHeader.optString("device_id", null));
        String strOptString = jSONObject.optString("device_id", null);
        String strOptString2 = jSONObject.optString("install_id", null);
        if (!StringUtils.isEmpty(strOptString)) {
            try {
                this.mHeader.put("device_id", strOptString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "updateDid", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!StringUtils.isEmpty(strOptString2)) {
            try {
                this.mHeader.put("install_id", strOptString2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog", "updateDid", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        if (this.mLogReaper != null) {
            try {
                this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.com.app1.AppLog", "updateDid", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        ensureHeaderCopy();
        tryUpdateConfig(true, true, zIsBadDeviceId);
    }

    private void updateGoogleAID(String str) {
        if (!StringUtils.isEmpty(str) && this.mLogReaper != null) {
            try {
                if (!str.equals(this.mHeader.optString("google_aid", null))) {
                    if (!sChildMode) {
                        this.mHeader.put("google_aid", str);
                        if (this.mLogReaper != null) {
                            this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
                        }
                    }
                    KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0).edit().putString("google_aid", str).commit();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "updateGoogleAID", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void enqueue(AbstractC21653119hu abstractC21653119hu) {
        if (abstractC21653119hu == null) {
            return;
        }
        this.mHeartbeatTime = System.currentTimeMillis();
        synchronized (this.mLogQueue) {
            if (this.mLogQueue.size() >= MAX_QUEUE_SIZE) {
                this.mLogQueue.poll();
            }
            this.mLogQueue.add(abstractC21653119hu);
            this.mLogQueue.notify();
        }
    }

    public void onActivityPause(C21651819hh c21651819hh) {
        long j;
        if (this.mInitOk && c21651819hh != null) {
            String str = c21651819hh.LIZIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C21651819hh c21651819hh2 = this.mActivityRecord;
            if (c21651819hh2 == null || c21651819hh2.LIZ != c21651819hh.LIZ) {
                this.mActivityTime = jCurrentTimeMillis - 1010;
                this.mActivityBootTime = jElapsedRealtime - 1010;
            }
            this.mActivityRecord = null;
            if (sDurationByBootTimeEnabled) {
                j = jElapsedRealtime - this.mActivityBootTime;
            } else {
                j = jCurrentTimeMillis - this.mActivityTime;
            }
            int i = (int) (j / 1000);
            if (i <= 0) {
                i = 1;
            }
            this.mActivityTime = jCurrentTimeMillis;
            this.mActivityBootTime = jElapsedRealtime;
            Logger.debug();
            C21652119hk c21652119hk = new C21652119hk();
            c21652119hk.LIZ = str;
            c21652119hk.LIZIZ = i;
            C21650919hY c21650919hY = new C21650919hY(ActionQueueType.PAGE_END);
            c21650919hY.LIZIZ = c21652119hk;
            c21650919hY.LIZJ = jCurrentTimeMillis;
            enqueue(c21650919hY);
        }
    }

    public AppLog(Context context) {
        this.mVersionCode = 1;
        this.mQueue = new LinkedList<>();
        this.mLogQueue = new LinkedList<>();
        this.mLogReaper = null;
        this.mActivityTime = 0L;
        this.mActivityBootTime = 0L;
        this.mSetupOk = false;
        this.mHasSetup = false;
        this.mHasTryResendConfig = false;
        this.mAllowPushSet = new HashSet<>();
        this.mAllowPushListJsonStr = "";
        this.mAllowOldImageSample = false;
        this.mStopFlag = new AtomicBoolean();
        this.mSessionInterval = 30000L;
        this.mBatchEventInterval = 60000L;
        this.mLogSettingInterval = 21600000L;
        this.mSendLaunchTimely = 1;
        this.mHttpMonitorPort = 0;
        this.mTimeSync = null;
        this.mImageSuccessCount = new AtomicInteger();
        this.mImageFailureCount = new AtomicInteger();
        this.mSamples = new LinkedList<>();
        this.mHeartbeatTime = System.currentTimeMillis();
        this.mUpdateConfigTime = 0L;
        this.mTryUpdateConfigTime = 0L;
        this.mLoadingOnlineConfig = false;
        this.mBlockV1 = new ConcurrentHashMap<>();
        this.mBlockV3 = new ConcurrentHashMap<>();
        this.mEventTimely = new ConcurrentHashMap<>();
        this.mGlobalEventIndexMatrix = new AtomicLong();
        this.mGlobalEventIndexMatrixV1 = new AtomicLong();
        DeviceRegisterManager.setSDKVersion("2.14.0");
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        DeviceRegisterManager.setContext(applicationContext);
        this.mHeader = new JSONObject();
        initDataFromSp(context);
        this.mInitOk = true;
        C21649619hL c21649619hL = new C21649619hL(this);
        C21657219iZ.LIZ(c21649619hL);
        ThreadMethodProxy.start(c21649619hL);
        this.mNetWorkMonitor = new AppLogNetworkStatusMonitor(applicationContext);
    }

    private boolean handleEventTimely(final LogEvent logEvent) {
        boolean z;
        ConcurrentHashMap<String, String> concurrentHashMap;
        C21674819lP c21674819lPLIZ;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C21657419ib.LJI && jCurrentTimeMillis - this.mStartWaitSendTimely < 900000) {
                z = true;
            } else {
                z = false;
            }
            if (logEvent != null && !logEvent.mHasTimelySend && !z && "event_v3".equalsIgnoreCase(logEvent.category) && (concurrentHashMap = this.mEventTimely) != null && concurrentHashMap.size() > 0 && !StringUtils.isEmpty(logEvent.tag) && this.mEventTimely.containsKey(logEvent.tag) && !StringUtils.isEmpty(logEvent.ext_json)) {
                JSONObject jSONObject = new JSONObject(logEvent.ext_json);
                if (jSONObject.optInt("_event_v3", 0) == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start to send realtime event: ");
                    sb.append(logEvent.tag);
                    C21655719iK.LIZLLL(StringBuilderCache.release(sb));
                    if (logEvent.event_stained > 0) {
                        C21657319ia.LIZ.LJIILLIIL(EventStage.HANDLE_REALTIME_START, logEvent.tag, String.valueOf(logEvent.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                    }
                    C21657319ia.LIZ.LJ(StatsCountKeys.REALTIME_EVENT_COUNT, 1);
                    if (!C21667519kE.LIZIZ()) {
                        final String strLIZ = C21650519hU.LIZ(logEvent);
                        C21667519kE.LIZJ("event_realtime_eid", new C0H2H() { // from class: X.18OK
                            @Override // X.C0H2H
                            public final Object fetch() throws JSONException {
                                JSONObject jSONObject2 = new JSONObject();
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(strLIZ);
                                try {
                                    jSONObject2.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                                    jSONObject2.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                                    return jSONObject2;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.com.uti.AppLogDevToolsUtils$3", "fet", "org/json/JSONException", ProfileManager.VERSION);
                                    return jSONObject2;
                                }
                            }
                        });
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.has("nt")) {
                        jSONObject3.put("nt", jSONObject.optInt("nt"));
                    }
                    long j = logEvent.user_id;
                    if (j > 0) {
                        jSONObject3.put("user_id", j);
                        jSONObject3.put("user_is_login", logEvent.user_is_login);
                        jSONObject3.put("user_type", logEvent.user_type);
                        jSONObject3.put("user_is_auth", logEvent.user_is_auth);
                    }
                    jSONObject.remove("nt");
                    jSONObject.remove("_event_v3");
                    jSONObject3.put("event", logEvent.tag);
                    jSONObject3.put("params", jSONObject);
                    jSONObject3.put("session_id", logEvent.session_id);
                    jSONObject3.put("local_time_ms", logEvent.timestamp);
                    jSONObject3.put("datetime", formatDate(logEvent.timestamp));
                    jSONObject3.put("monitor_id", String.valueOf(logEvent.monitor_id));
                    int i = logEvent.event_stained;
                    if (i > 0) {
                        jSONObject3.put("event_stained", i);
                    }
                    if (!TextUtils.isEmpty(logEvent.page_info) && (c21674819lPLIZ = C21674719lO.LIZ(logEvent.page_info)) != null) {
                        c21674819lPLIZ.LIZ(jSONObject3);
                    }
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject3);
                    jSONObject2.put("event_v3", jSONArray);
                    if (C21657419ib.LJI) {
                        JSONObject timeSync = getTimeSync();
                        if (timeSync != null) {
                            jSONObject2.put("time_sync", timeSync);
                        }
                    } else {
                        JSONObject jSONObject4 = this.mTimeSync;
                        if (jSONObject4 != null) {
                            jSONObject2.put("time_sync", jSONObject4);
                        }
                    }
                    jSONObject2.put("magic_tag", "ss_app_log");
                    Context context = this.mContext;
                    JSONObject jSONObject5 = this.mHeader;
                    String[] strArr = C465930I8u.LIZ;
                    String oaidId = Oaid.instance(context).getOaidId();
                    if (!TextUtils.isEmpty(oaidId)) {
                        try {
                            JSONObject jSONObject6 = new JSONObject(jSONObject5, C465930I8u.LIZ);
                            try {
                                jSONObject6.put("oaid", oaidId);
                                jSONObject5 = jSONObject6;
                            } catch (JSONException e) {
                                e = e;
                                jSONObject5 = jSONObject6;
                                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.ApplogHeaderUtils", "updateEventTimelyHeader", "org/json/JSONException", ProfileManager.VERSION);
                                jSONObject5.optString("device_id");
                                jSONObject2.put("header", jSONObject5);
                                jSONObject2.put("_gen_time", System.currentTimeMillis());
                                DBHelper.addPackOptions(jSONObject2);
                                final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                new ThreadPlus() { // from class: X.19hO
                                    public CallbackRunnable _d_p;

                                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                                    public final void run() {
                                        super.run();
                                        final boolean z2 = true;
                                        try {
                                            if (!this.c.sendTimelyEvent(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                                LogEvent logEvent2 = logEvent;
                                                if (logEvent2.event_stained > 0) {
                                                    C21657319ia.LIZ.LJIILLIIL(EventStage.REALTIME_SEND_FAILED, logEvent2.tag, String.valueOf(logEvent2.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                                                }
                                                C21657319ia.LIZ.LJ(StatsCountKeys.REPORT_REALTIME_EVENTS_FAILED_COUNT, 1);
                                                LogEvent logEvent3 = logEvent;
                                                if (!C21667519kE.LIZIZ()) {
                                                    final String strLIZ2 = C21650519hU.LIZ(logEvent3);
                                                    final boolean z3 = false;
                                                    C21667519kE.LIZJ("event_upload_eid", new C0H2H() { // from class: X.18OI
                                                        @Override // X.C0H2H
                                                        public final Object fetch() throws JSONException {
                                                            String str;
                                                            JSONObject jSONObject7 = new JSONObject();
                                                            JSONArray jSONArray2 = new JSONArray();
                                                            jSONArray2.put(strLIZ2);
                                                            try {
                                                                jSONObject7.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                                                                jSONObject7.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray2);
                                                                if (z3) {
                                                                    str = "success";
                                                                } else {
                                                                    str = "failed";
                                                                }
                                                                jSONObject7.put("$$UPLOAD_STATUS", str);
                                                                return jSONObject7;
                                                            } catch (JSONException e2) {
                                                                CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.AppLogDevToolsUtils$4", "fet", "org/json/JSONException", ProfileManager.VERSION);
                                                                return jSONObject7;
                                                            }
                                                        }
                                                    });
                                                }
                                                LogEvent logEvent4 = new LogEvent();
                                                LogEvent logEvent5 = logEvent;
                                                logEvent4.category = logEvent5.category;
                                                logEvent4.tag = logEvent5.tag;
                                                logEvent4.label = logEvent5.label;
                                                logEvent4.value = logEvent5.value;
                                                logEvent4.ext_value = logEvent5.ext_value;
                                                logEvent4.mHasTimelySend = true;
                                                logEvent4.user_id = logEvent5.user_id;
                                                logEvent4.user_is_login = logEvent5.user_is_login;
                                                logEvent4.user_type = logEvent5.user_type;
                                                logEvent4.user_is_auth = logEvent5.user_is_auth;
                                                logEvent4.ext_json = logEvent5.ext_json;
                                                logEvent4.instant_only = logEvent5.instant_only;
                                                logEvent4.timestamp = logEvent5.timestamp;
                                                logEvent4.monitor_id = logEvent5.monitor_id;
                                                logEvent4.event_stained = logEvent5.event_stained;
                                                if (C21657419ib.LJI) {
                                                    logEvent4.priority = logEvent.priority;
                                                }
                                                C21650219hR.LIZ(AppLog.sInstance, logEvent4, true);
                                                return;
                                            }
                                            C20469114wQ c20469114wQ = C21657319ia.LIZ;
                                            c20469114wQ.LJ(StatsCountKeys.REPORT_REALTIME_EVENTS_SUCCESS_COUNT, 1);
                                            c20469114wQ.LJ(StatsCountKeys.REPORT_SUCCESS_EVENT_COUNT, 1);
                                            LogEvent logEvent6 = logEvent;
                                            if (logEvent6.event_stained > 0) {
                                                c20469114wQ.LJIILLIIL(EventStage.REPORT_END, logEvent6.tag, String.valueOf(logEvent6.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                                            }
                                            LogEvent logEvent7 = logEvent;
                                            if (!C21667519kE.LIZIZ()) {
                                                final String strLIZ3 = C21650519hU.LIZ(logEvent7);
                                                C21667519kE.LIZJ("event_upload_eid", new C0H2H() { // from class: X.18OI
                                                    @Override // X.C0H2H
                                                    public final Object fetch() throws JSONException {
                                                        String str;
                                                        JSONObject jSONObject7 = new JSONObject();
                                                        JSONArray jSONArray2 = new JSONArray();
                                                        jSONArray2.put(strLIZ3);
                                                        try {
                                                            jSONObject7.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                                                            jSONObject7.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray2);
                                                            if (z2) {
                                                                str = "success";
                                                            } else {
                                                                str = "failed";
                                                            }
                                                            jSONObject7.put("$$UPLOAD_STATUS", str);
                                                            return jSONObject7;
                                                        } catch (JSONException e2) {
                                                            CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.AppLogDevToolsUtils$4", "fet", "org/json/JSONException", ProfileManager.VERSION);
                                                            return jSONObject7;
                                                        }
                                                    }
                                                });
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            LogEvent logEvent8 = logEvent;
                                            if (logEvent8.event_stained > 0) {
                                                C21657319ia.LIZ.LJIILLIIL(EventStage.REALTIME_CRASH_DROP, logEvent8.tag, String.valueOf(logEvent8.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                                            }
                                            C21657319ia.LIZ.LJIIJJI("sendTimelyEvent exception", th, true);
                                        }
                                    }
                                }.start();
                                return true;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                        }
                    }
                    jSONObject5.optString("device_id");
                    jSONObject2.put("header", jSONObject5);
                    jSONObject2.put("_gen_time", System.currentTimeMillis());
                    DBHelper.addPackOptions(jSONObject2);
                    final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    new ThreadPlus() { // from class: X.19hO
                        public CallbackRunnable _d_p;

                        @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                        public final void run() {
                            super.run();
                            final boolean z2 = true;
                            try {
                                if (!this.c.sendTimelyEvent(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)) {
                                    LogEvent logEvent2 = logEvent;
                                    if (logEvent2.event_stained > 0) {
                                        C21657319ia.LIZ.LJIILLIIL(EventStage.REALTIME_SEND_FAILED, logEvent2.tag, String.valueOf(logEvent2.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                                    }
                                    C21657319ia.LIZ.LJ(StatsCountKeys.REPORT_REALTIME_EVENTS_FAILED_COUNT, 1);
                                    LogEvent logEvent3 = logEvent;
                                    if (!C21667519kE.LIZIZ()) {
                                        final String strLIZ2 = C21650519hU.LIZ(logEvent3);
                                        final boolean z3 = false;
                                        C21667519kE.LIZJ("event_upload_eid", new C0H2H() { // from class: X.18OI
                                            @Override // X.C0H2H
                                            public final Object fetch() throws JSONException {
                                                String str;
                                                JSONObject jSONObject7 = new JSONObject();
                                                JSONArray jSONArray2 = new JSONArray();
                                                jSONArray2.put(strLIZ2);
                                                try {
                                                    jSONObject7.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                                                    jSONObject7.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray2);
                                                    if (z3) {
                                                        str = "success";
                                                    } else {
                                                        str = "failed";
                                                    }
                                                    jSONObject7.put("$$UPLOAD_STATUS", str);
                                                    return jSONObject7;
                                                } catch (JSONException e22) {
                                                    CatcherTrace.reportThrowable(e22, "c.s.a.com.uti.AppLogDevToolsUtils$4", "fet", "org/json/JSONException", ProfileManager.VERSION);
                                                    return jSONObject7;
                                                }
                                            }
                                        });
                                    }
                                    LogEvent logEvent4 = new LogEvent();
                                    LogEvent logEvent5 = logEvent;
                                    logEvent4.category = logEvent5.category;
                                    logEvent4.tag = logEvent5.tag;
                                    logEvent4.label = logEvent5.label;
                                    logEvent4.value = logEvent5.value;
                                    logEvent4.ext_value = logEvent5.ext_value;
                                    logEvent4.mHasTimelySend = true;
                                    logEvent4.user_id = logEvent5.user_id;
                                    logEvent4.user_is_login = logEvent5.user_is_login;
                                    logEvent4.user_type = logEvent5.user_type;
                                    logEvent4.user_is_auth = logEvent5.user_is_auth;
                                    logEvent4.ext_json = logEvent5.ext_json;
                                    logEvent4.instant_only = logEvent5.instant_only;
                                    logEvent4.timestamp = logEvent5.timestamp;
                                    logEvent4.monitor_id = logEvent5.monitor_id;
                                    logEvent4.event_stained = logEvent5.event_stained;
                                    if (C21657419ib.LJI) {
                                        logEvent4.priority = logEvent.priority;
                                    }
                                    C21650219hR.LIZ(AppLog.sInstance, logEvent4, true);
                                    return;
                                }
                                C20469114wQ c20469114wQ = C21657319ia.LIZ;
                                c20469114wQ.LJ(StatsCountKeys.REPORT_REALTIME_EVENTS_SUCCESS_COUNT, 1);
                                c20469114wQ.LJ(StatsCountKeys.REPORT_SUCCESS_EVENT_COUNT, 1);
                                LogEvent logEvent6 = logEvent;
                                if (logEvent6.event_stained > 0) {
                                    c20469114wQ.LJIILLIIL(EventStage.REPORT_END, logEvent6.tag, String.valueOf(logEvent6.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                                }
                                LogEvent logEvent7 = logEvent;
                                if (!C21667519kE.LIZIZ()) {
                                    final String strLIZ3 = C21650519hU.LIZ(logEvent7);
                                    C21667519kE.LIZJ("event_upload_eid", new C0H2H() { // from class: X.18OI
                                        @Override // X.C0H2H
                                        public final Object fetch() throws JSONException {
                                            String str;
                                            JSONObject jSONObject7 = new JSONObject();
                                            JSONArray jSONArray2 = new JSONArray();
                                            jSONArray2.put(strLIZ3);
                                            try {
                                                jSONObject7.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                                                jSONObject7.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray2);
                                                if (z2) {
                                                    str = "success";
                                                } else {
                                                    str = "failed";
                                                }
                                                jSONObject7.put("$$UPLOAD_STATUS", str);
                                                return jSONObject7;
                                            } catch (JSONException e22) {
                                                CatcherTrace.reportThrowable(e22, "c.s.a.com.uti.AppLogDevToolsUtils$4", "fet", "org/json/JSONException", ProfileManager.VERSION);
                                                return jSONObject7;
                                            }
                                        }
                                    });
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                LogEvent logEvent8 = logEvent;
                                if (logEvent8.event_stained > 0) {
                                    C21657319ia.LIZ.LJIILLIIL(EventStage.REALTIME_CRASH_DROP, logEvent8.tag, String.valueOf(logEvent8.monitor_id), logEvent.timestamp, StageEventType.V3_EVENT);
                                }
                                C21657319ia.LIZ.LJIIJJI("sendTimelyEvent exception", th, true);
                            }
                        }
                    }.start();
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "handleEventTimely", "java/lang/Throwable", ProfileManager.VERSION);
            C21657319ia.LIZ.LJIIJJI("handleEventTimely error", th, true);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Hjl, X.0vp5] */
    public void handleEvent(final LogEvent logEvent) {
        StageEventType stageEventType;
        StageEventType stageEventType2;
        int iLJI;
        StageEventType stageEventType3;
        StageEventType stageEventType4;
        StageEventType stageEventType5;
        EventType eventType;
        StageEventType stageEventType6;
        boolean zEqualsIgnoreCase = "event_v3".equalsIgnoreCase(logEvent.category);
        notifyOnEvent(logEvent);
        tryExtendSession(logEvent.timestamp, true);
        if (this.mSession == null) {
            C1761190vp4.LIZ(1, 4, null);
            if (logEvent.event_stained > 0) {
                C20469114wQ c20469114wQ = C21657319ia.LIZ;
                EventStage eventStage = EventStage.NO_SESSION_DROP;
                String str = logEvent.tag;
                String strValueOf = String.valueOf(logEvent.monitor_id);
                long j = logEvent.timestamp;
                if (zEqualsIgnoreCase) {
                    stageEventType6 = StageEventType.V3_EVENT;
                } else {
                    stageEventType6 = StageEventType.V1_EVENT;
                }
                c20469114wQ.LJIILLIIL(eventStage, str, strValueOf, j, stageEventType6);
                return;
            }
            return;
        }
        if ("event_v3".equalsIgnoreCase(logEvent.category)) {
            logEvent.teaEventIndex = this.mGlobalEventIndexMatrix.getAndIncrement();
        } else {
            logEvent.teaEventIndex = this.mGlobalEventIndexMatrixV1.getAndIncrement();
        }
        logEvent.session_id = this.mSession.LIZ;
        if (logEvent.event_stained > 0 && !C21657319ia.LIZ.LJII(logEvent.tag)) {
            logEvent.event_stained = 0;
        }
        final ?? r7 = new AbstractC453580Hjl<JSONObject>() { // from class: X.0vp5
            @Override // X.AbstractC453580Hjl
            public final JSONObject LIZIZ() {
                return logEvent.toJson();
            }
        };
        if (sEventForwardEnable && zEqualsIgnoreCase && forwardWorker != null) {
            forwardWorker.onEvent(logEvent.tag, r7);
        }
        PriorityWrapper priorityWrapper2 = priorityWrapper;
        if (priorityWrapper2 != null) {
            if (zEqualsIgnoreCase) {
                eventType = EventType.V3;
            } else {
                eventType = EventType.V1;
            }
            if (priorityWrapper2.LJFF(eventType.value(), logEvent.tag, new InterfaceC21678919m4<JSONObject>() { // from class: X.19hv
                /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, org.json.JSONObject] */
                @Override // X.InterfaceC21678919m4
                public final JSONObject load() {
                    return r7.LIZ();
                }
            })) {
                return;
            }
        }
        if (logEvent.event_stained > 0) {
            C20469114wQ c20469114wQ2 = C21657319ia.LIZ;
            EventStage eventStage2 = EventStage.HANDLE_REALTIME_START;
            String str2 = logEvent.tag;
            String strValueOf2 = String.valueOf(logEvent.monitor_id);
            long j2 = logEvent.timestamp;
            if (zEqualsIgnoreCase) {
                stageEventType5 = StageEventType.V3_EVENT;
            } else {
                stageEventType5 = StageEventType.V1_EVENT;
            }
            c20469114wQ2.LJIILLIIL(eventStage2, str2, strValueOf2, j2, stageEventType5);
        }
        if (handleEventTimely(logEvent)) {
            return;
        }
        if (logEvent.event_stained > 0) {
            C20469114wQ c20469114wQ3 = C21657319ia.LIZ;
            EventStage eventStage3 = EventStage.DB_INSERT_START;
            String str3 = logEvent.tag;
            String strValueOf3 = String.valueOf(logEvent.monitor_id);
            long j3 = logEvent.timestamp;
            if (zEqualsIgnoreCase) {
                stageEventType4 = StageEventType.V3_EVENT;
            } else {
                stageEventType4 = StageEventType.V1_EVENT;
            }
            c20469114wQ3.LJIILLIIL(eventStage3, str3, strValueOf3, j3, stageEventType4);
        }
        if (C21657419ib.LIZ && (iLJI = C21656219iP.LJI(logEvent.ext_json)) > 0) {
            C20469814wX c20469814wX = C20469814wX.LIZJ;
            if (zEqualsIgnoreCase) {
                stageEventType3 = StageEventType.V3_EVENT;
            } else {
                stageEventType3 = StageEventType.V1_EVENT;
            }
            c20469814wX.LJ(C21657419ib.LIZJ, stageEventType3, logEvent.tag, logEvent.ext_json);
            C21657319ia.LIZ.LJ(StatsCountKeys.PARAMS_CLEARED_BY_EVENT_SIZE_LIMIT, 1);
            logEvent.ext_json = C21656219iP.LJIIIIZZ(iLJI, zEqualsIgnoreCase);
        }
        long jInsertEvent = DBHelper.getInstance(this.mContext).insertEvent(logEvent);
        if (jInsertEvent > 0) {
            logEvent.id = jInsertEvent;
            final String str4 = logEvent.category;
            if ("event_v3".equalsIgnoreCase(str4)) {
                str4 = "EVENT_V3";
            }
            if (!C21667519kE.LIZIZ()) {
                final String strLIZ = C21650519hU.LIZ(logEvent);
                C21667519kE.LIZJ("event_save_db", new C0H2H() { // from class: X.19hP
                    @Override // X.C0H2H
                    public final Object fetch() throws JSONException {
                        JSONObject jSONObject;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                            jSONObject2.put("$$EVENT_TYPE", str4);
                            jSONObject2.put("$$EVENT_LOCAL_ID", strLIZ);
                            long j4 = logEvent.user_id;
                            if (j4 > 0) {
                                jSONObject2.put("user_id", j4);
                            }
                            int i = logEvent.user_is_login;
                            if (i > 0) {
                                jSONObject2.put("user_is_login", i);
                            }
                            int i2 = logEvent.user_type;
                            if (i2 > 0) {
                                jSONObject2.put("user_type", i2);
                            }
                            int i3 = logEvent.user_is_auth;
                            if (i3 > 0) {
                                jSONObject2.put("user_is_auth", i3);
                            }
                            long j5 = logEvent.uid;
                            if (j5 > 0) {
                                jSONObject2.put("uid", j5);
                            }
                            if (!TextUtils.isEmpty(AppLog.getUserUniqueId())) {
                                jSONObject2.put("user_unique_id", AppLog.getUserUniqueId());
                            }
                            jSONObject2.put("event", logEvent.tag);
                            if (!StringUtils.isEmpty(logEvent.ext_json)) {
                                try {
                                    jSONObject = new JSONObject(logEvent.ext_json);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.com.uti.AppLogDevToolsUtils$1", "fet", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            } else {
                                jSONObject = null;
                            }
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            jSONObject2.put("params", jSONObject);
                            jSONObject2.put("event_id", logEvent.id);
                            jSONObject2.put("tea_event_index", logEvent.teaEventIndex);
                            jSONObject2.put("local_time_ms", logEvent.timestamp);
                            jSONObject2.put("session_id", logEvent.session_id);
                            jSONObject2.put("datetime", AppLog.formatDate(logEvent.timestamp));
                            return jSONObject2;
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.AppLogDevToolsUtils$1", "fet", "org/json/JSONException", ProfileManager.VERSION);
                            return jSONObject2;
                        }
                    }
                });
            }
            sendHeartbeat();
            if (logEvent.event_stained > 0) {
                C20469114wQ c20469114wQ4 = C21657319ia.LIZ;
                EventStage eventStage4 = EventStage.DB_SAVE_END;
                String str5 = logEvent.tag;
                String strValueOf4 = String.valueOf(logEvent.monitor_id);
                long j4 = logEvent.timestamp;
                if (zEqualsIgnoreCase) {
                    stageEventType2 = StageEventType.V3_EVENT;
                } else {
                    stageEventType2 = StageEventType.V1_EVENT;
                }
                c20469114wQ4.LJIILLIIL(eventStage4, str5, strValueOf4, j4, stageEventType2);
                return;
            }
            return;
        }
        if (jInsertEvent >= 0 || logEvent.event_stained <= 0) {
            return;
        }
        C20469114wQ c20469114wQ5 = C21657319ia.LIZ;
        EventStage eventStage5 = EventStage.DB_SAVE_FAILED;
        String str6 = logEvent.tag;
        String strValueOf5 = String.valueOf(logEvent.monitor_id);
        long j5 = logEvent.timestamp;
        if (zEqualsIgnoreCase) {
            stageEventType = StageEventType.V3_EVENT;
        } else {
            stageEventType = StageEventType.V1_EVENT;
        }
        c20469114wQ5.LJIILLIIL(eventStage5, str6, strValueOf5, j5, stageEventType);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x011c, code lost:
    
        if (0 >= r1) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadStats(X.C21650819hX r18) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.AppLog.loadStats(X.19hX):void");
    }

    public void processItem(C21650919hY c21650919hY) throws JSONException {
        InterfaceC466570IBg interfaceC466570IBg;
        long jLongValue;
        if (sIsTouristMode && !sEnableEventInTouristMode) {
            ActionQueueType actionQueueType = ActionQueueType.PAGE_START;
            ActionQueueType actionQueueType2 = c21650919hY.LIZ;
            if (actionQueueType == actionQueueType2 || ActionQueueType.PAGE_END == actionQueueType2 || ActionQueueType.EVENT == actionQueueType2 || ActionQueueType.SAVE_MISC_LOG == actionQueueType2) {
                return;
            }
        }
        if (!this.mInitOk) {
            if (c21650919hY != null) {
                boolean z = c21650919hY.LIZIZ instanceof LogEvent;
                return;
            }
            return;
        }
        if (sStopped) {
            if (c21650919hY != null) {
                boolean z2 = c21650919hY.LIZIZ instanceof LogEvent;
                return;
            }
            return;
        }
        BlockHelper.tryBlock();
        final String str = "";
        boolean z3 = true;
        boolean zBooleanValue = false;
        switch (C21650419hT.LIZ[c21650919hY.LIZ.ordinal()]) {
            case 1:
                Object obj = c21650919hY.LIZIZ;
                if (obj instanceof LogEvent) {
                    handleEvent((LogEvent) obj);
                    break;
                }
                break;
            case 2:
                if (!StringUtils.isEmpty(c21650919hY.LIZLLL)) {
                    Object obj2 = c21650919hY.LIZIZ;
                    if (obj2 instanceof JSONObject) {
                        doRecordMiscLog(c21650919hY.LIZLLL, (JSONObject) obj2);
                        break;
                    }
                }
                break;
            case 3:
                tryExtendSession(c21650919hY.LIZJ, false);
                final long j = c21650919hY.LIZJ;
                C21650819hX c21650819hX = this.mSession;
                if (c21650819hX != null) {
                    str = c21650819hX.LIZIZ;
                }
                final C21669919kc c21669919kcLIZIZ = C21669919kc.LIZIZ(this.mContext);
                c21669919kcLIZIZ.getClass();
                C0H2B.LJI().LJ(new Runnable() { // from class: X.19kd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21669919kc c21669919kc = c21669919kcLIZIZ;
                        if (c21669919kc.LIZJ) {
                            c21669919kc.LIZJ = false;
                            C0H2B.LJI().removeCallbacks(c21669919kcLIZIZ.LJIIJ);
                            C0H2B.LJI().removeCallbacks(c21669919kcLIZIZ.LJIIIZ);
                            QmiHandler.removeMessages2(c21669919kcLIZIZ.LIZ(), 1);
                            c21669919kcLIZIZ.LJI.LIZ();
                            C21669919kc c21669919kc2 = c21669919kcLIZIZ;
                            if (c21669919kc2.LIZ) {
                                if (j - c21669919kc2.LIZLLL <= 30000) {
                                    ((ArrayList) c21669919kc2.LJII).clear();
                                    c21669919kcLIZIZ.LJ = null;
                                } else {
                                    if (c21669919kc2.LJ != null) {
                                        if (c21669919kc2.LIZIZ) {
                                            C21661019jB c21661019jB = c21669919kcLIZIZ.LJ;
                                            String str2 = str;
                                            c21661019jB.LJ = true;
                                            c21661019jB.LJFF = str2;
                                            c21661019jB.LJI = j;
                                        }
                                        C21669919kc c21669919kc3 = c21669919kcLIZIZ;
                                        c21669919kc3.LJI.LIZIZ(c21669919kc3.LJ);
                                        c21669919kcLIZIZ.LJ = null;
                                    }
                                    c21669919kcLIZIZ.LJIIJ.run();
                                }
                            }
                            C21669919kc c21669919kc4 = c21669919kcLIZIZ;
                            c21669919kc4.LIZ = false;
                            ((ArrayList) c21669919kc4.LJII).clear();
                            c21669919kc4.LJIIIIZZ = false;
                        }
                    }
                });
                sendHeartbeat();
                break;
            case 4:
                final long j2 = c21650919hY.LIZJ;
                C21650819hX c21650819hX2 = this.mSession;
                if (c21650819hX2 != null) {
                    str = c21650819hX2.LIZIZ;
                }
                final C21669919kc c21669919kcLIZIZ2 = C21669919kc.LIZIZ(this.mContext);
                c21669919kcLIZIZ2.getClass();
                C0H2B.LJI().LJ(new Runnable() { // from class: X.19kf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21669919kc c21669919kc = c21669919kcLIZIZ2;
                        if (!c21669919kc.LIZJ) {
                            c21669919kc.LIZ = false;
                            ((ArrayList) c21669919kc.LJII).clear();
                            c21669919kc.LJIIIIZZ = false;
                            C0H2B c0h2bLJI = C0H2B.LJI();
                            RunnableC21670519ki runnableC21670519ki = c21669919kcLIZIZ2.LJIIJ;
                            if (runnableC21670519ki != null) {
                                c0h2bLJI.removeCallbacks(runnableC21670519ki);
                                c0h2bLJI.LJII().postDelayed(runnableC21670519ki, 30010L);
                            } else {
                                c0h2bLJI.getClass();
                            }
                            C21669919kc c21669919kc2 = c21669919kcLIZIZ2;
                            c21669919kc2.LIZLLL = j2;
                            c21669919kc2.LIZJ = true;
                            if (c21669919kc2.LIZIZ) {
                                C21669919kc c21669919kc3 = c21669919kcLIZIZ2;
                                c21669919kc3.LIZ = true;
                                c21669919kc3.LJ = new C21661019jB(j2);
                                C21669919kc c21669919kc4 = c21669919kcLIZIZ2;
                                C21661019jB c21661019jB = c21669919kc4.LJ;
                                String str2 = str;
                                c21661019jB.LIZJ = true;
                                c21661019jB.LIZLLL = str2;
                                c21669919kc4.LIZJ(c21661019jB.LIZIZ);
                            }
                        }
                    }
                });
                Object obj3 = c21650919hY.LIZIZ;
                if (obj3 instanceof C21652119hk) {
                    handlePageEnd((C21652119hk) obj3, c21650919hY.LIZJ);
                }
                sendHeartbeat();
                break;
            case 5:
                Object obj4 = c21650919hY.LIZIZ;
                if (obj4 instanceof C21651319hc) {
                    handleImageSample((C21651319hc) obj4);
                    break;
                }
                break;
            case 7:
                if (c21650919hY.LIZIZ instanceof JSONObject) {
                    try {
                        zBooleanValue = Boolean.valueOf(c21650919hY.LIZLLL).booleanValue();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "processItem", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    handleConfigUpdate((JSONObject) c21650919hY.LIZIZ, zBooleanValue);
                }
                notifyRemoteConfigUpdate(true);
                break;
            case 8:
                Object obj5 = c21650919hY.LIZIZ;
                if (obj5 instanceof String) {
                    updateUserAgentString((String) obj5);
                    break;
                }
                break;
            case 10:
                long j3 = c21650919hY.LIZJ;
                if (j3 > 0) {
                    doSaveDnsReportTime(j3);
                    break;
                }
                break;
            case 11:
                Object obj6 = c21650919hY.LIZIZ;
                if (obj6 instanceof Bundle) {
                    updateCustomerHeader((Bundle) obj6);
                    break;
                }
                break;
            case 12:
                Object obj7 = c21650919hY.LIZIZ;
                if (obj7 instanceof JSONObject) {
                    updateDid((JSONObject) obj7);
                    break;
                }
                break;
            case 13:
                Object obj8 = c21650919hY.LIZIZ;
                if (obj8 instanceof String) {
                    updateGoogleAID((String) obj8);
                    break;
                }
                break;
            case 14:
                Object obj9 = c21650919hY.LIZIZ;
                if (obj9 instanceof JSONObject) {
                    updateAppLanguageAndRegion((JSONObject) obj9);
                    break;
                }
                break;
            case 15:
                if (c21650919hY.LIZJ <= 0) {
                    z3 = false;
                }
                doClearWhenSwitchChildMode(z3);
                CountDownLatch countDownLatch = c21650919hY.LJ;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 16:
                Object obj10 = c21650919hY.LIZIZ;
                if (obj10 instanceof Pair) {
                    interfaceC466570IBg = (InterfaceC466570IBg) ((Pair) obj10).first;
                    jLongValue = ((Long) ((Pair) obj10).second).longValue();
                } else {
                    interfaceC466570IBg = null;
                    jLongValue = 0;
                }
                if (c21650919hY.LIZJ <= 0) {
                    z3 = false;
                }
                doResetWhenSwitchChildMode(z3, jLongValue, interfaceC466570IBg);
                CountDownLatch countDownLatch2 = c21650919hY.LJ;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                    break;
                }
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                forceFlushEvent();
                break;
            case 18:
                updateUserUniqueId((String) c21650919hY.LIZIZ);
                break;
            case 19:
                cleanHistorySession();
                break;
            case 20:
                PriorityWrapper priorityWrapper2 = priorityWrapper;
                if (priorityWrapper2 != null) {
                    priorityWrapper2.LIZLLL();
                    break;
                }
                break;
        }
    }

    public boolean sendTimelyEvent(String str) {
        int responseCode;
        String strDoPost;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            if (APPLOG_TIMELY_URL() != null && APPLOG_TIMELY_URL().length != 0) {
                for (String str2 : APPLOG_TIMELY_URL()) {
                    String strLJ = C466730IBw.LJ(NetUtil.addCommonParams(str2, true), C466730IBw.LIZJ);
                    byte[] bArr = (byte[]) bytes.clone();
                    Map<String, String> logHttpHeader = getLogHttpHeader();
                    C21657319ia.LIZ.LJ(StatsCountKeys.REPORT_REQUEST_COUNT, 1);
                    if (this.mContext != null && getLogEncryptSwitch()) {
                        try {
                        } catch (RuntimeException e) {
                            e = e;
                        }
                        try {
                            strDoPost = NetUtil.sendEncryptLog(getLogCompressor(), strLJ, bArr, this.mContext, false, null, logHttpHeader, str, false, true);
                        } catch (RuntimeException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "sendTimelyEvent", "java/lang/RuntimeException", ProfileManager.VERSION);
                            C21657319ia.LIZ.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, 1);
                            strDoPost = NetUtil.doPost(strLJ, bytes, true, "application/octet-stream;tt-data=b", false, logHttpHeader, false, true);
                            if (strDoPost == null) {
                            }
                            C20469114wQ c20469114wQ = C21657319ia.LIZ;
                            c20469114wQ.LJ(StatsCountKeys.REPORT_REQUEST_FAILED_COUNT, 1);
                            c20469114wQ.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, 1);
                        }
                    } else {
                        strDoPost = NetUtil.doPost(strLJ, bytes, true, "application/octet-stream;tt-data=b", false, logHttpHeader, false, true);
                    }
                    if (strDoPost == null && strDoPost.length() != 0) {
                        JSONObject jSONObject = new JSONObject(strDoPost);
                        if ("ss_app_log".equals(jSONObject.optString("magic_tag")) && "success".equals(jSONObject.optString("message"))) {
                            return true;
                        }
                        C21657319ia.LIZ.LJ(StatsCountKeys.REPORT_REQUEST_FAILED_COUNT, 1);
                        return false;
                    }
                    C20469114wQ c20469114wQ2 = C21657319ia.LIZ;
                    c20469114wQ2.LJ(StatsCountKeys.REPORT_REQUEST_FAILED_COUNT, 1);
                    c20469114wQ2.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, 1);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "sendTimelyEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C20469114wQ c20469114wQ3 = C21657319ia.LIZ;
            c20469114wQ3.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, 1);
            if ((th instanceof CommonHttpException) && (responseCode = th.getResponseCode()) >= 500 && responseCode < 600) {
                this.mStartWaitSendTimely = System.currentTimeMillis();
            }
            c20469114wQ3.LJIIJJI("sendTimelyEvent exception", th, true);
        }
        return false;
    }

    public static void appendCommonParams(StringBuilder sb, boolean z) {
        NetUtil.appendCommonParams(sb, z);
    }

    public static void enableEarlyRegisterNewUserModeService(Context context, String str) {
        DeviceRegisterManager.enableEarlyRegisterNewUserModeService(context, str);
    }

    public static void setAccount(Context context, Account account) {
        DeviceRegisterManager.setAccount(context, account);
    }

    public static void setDeviceRegisterURL(String[] strArr, String[] strArr2) {
        DeviceRegisterManager.setDeviceRegisterURL(strArr, strArr2);
    }

    public void setNewUserMode(Context context, boolean z) {
        DeviceRegisterManager.setNewUserMode(context, z);
    }

    public static String addCommonParams(String str, boolean z) {
        return NetUtil.addCommonParams(str, z);
    }

    public static void addRegisterCustomHeader(Context context, JSONObject jSONObject) {
        sAppLogApi.LJIILIIL(context, jSONObject);
    }

    public static int checkHttpRequestException(Throwable th, String[] strArr) {
        return sAppLogApi.checkHttpRequestException(th, strArr);
    }

    public static boolean isHitStickySamplingDrop(String str, JSONObject jSONObject) {
        return sAppLogApi.LJJLIL(str, jSONObject);
    }

    public static void setAllowPushService(int i, int i2) {
        sAppLogApi.LJJJJ(i, i2);
    }

    public static void setAppLanguageAndRegion(String str, String str2) {
        sAppLogApi.LJIL(str, str2);
    }

    public static void setCollectFreeSpace(boolean z, AnonymousClass1035 anonymousClass1035) {
        sAppLogApi.LJJJJZ(z);
    }

    public static void setEventFilterByClient(List<String> list, boolean z) {
        sAppLogApi.LJJII(list, z);
    }

    public static void setEventFilterEnable(Context context, int i) {
        sAppLogApi.LJJIL(i);
    }

    public static void setEventForwardHttpHeader(String str, String str2) {
        sAppLogApi.LJJIJIIJI(str, str2);
    }

    public void tryUpdateConfig(boolean z, boolean z2) throws JSONException {
        tryUpdateConfig(z, false, z2);
    }

    public static void clearDidAndIid(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DeviceRegisterManager.clearDidAndIid(context, str);
    }

    public static void onEvent(Context context, String str) {
        GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, "event_v1", str, null, 0L, 0L, false, null);
    }

    public static void addLogHttpHeader(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            sLogHttpHeader.remove(str);
        } else {
            sLogHttpHeader.put(str, str2);
        }
    }

    public static AppLog getInstance(Context context, boolean z) {
        synchronized (sLock) {
            if (sStopped) {
                return null;
            }
            if (sInstance == null) {
                sInstance = new AppLog(context, z);
                Logger.debug();
            }
            return sInstance;
        }
    }

    private void monitorActionQueue(C21650919hY c21650919hY, MonitorState monitorState) {
        if (c21650919hY != null && C21650419hT.LIZ[c21650919hY.LIZ.ordinal()] == 1) {
            boolean z = c21650919hY.LIZIZ instanceof LogEvent;
        }
    }

    public void parseIntSet(HashSet<Integer> hashSet, JSONArray jSONArray) {
        if (hashSet != null && jSONArray != null) {
            hashSet.clear();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                int i2 = JSONArrayProtectorUtils.getInt(jSONArray, i);
                if (i2 > 0) {
                    hashSet.add(Integer.valueOf(i2));
                }
            }
        }
    }

    public static void setSwitchToBdtracker(boolean z, boolean z2) {
        sSwitchToBdtracker = z ? 1 : 0;
        DeviceRegisterManager.setSwitchToBdtracker(z, z2);
        if (z) {
            sAppLogApi = new C21658819ip();
            sUploadEventOnOldImpl = z2;
            if (sUploadEventOnOldImpl) {
                sOldAppLogApi.LJLI("old_applog_db");
                sOldAppLogApi.LJJJLIIL("old_applog_sp");
                sOldAppLogApi.LJJLL("old_applog_encrypt_sp");
                Bundle bundle = new Bundle();
                bundle.putBoolean("_debug_flag", true);
                sOldAppLogApi.LJJLIIIJJIZ(bundle);
            }
        }
    }

    private void updateHeader(Context context, boolean z) {
        C466210I9w.LJ(context, this.mHeader, z);
        if (this.mLogReaper != null) {
            try {
                this.mLogReaper.LJIIZILJ(new JSONObject(this.mHeader, C465930I8u.LIZ));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "uhea", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    private boolean initHeader(JSONObject jSONObject, Context context) throws JSONException {
        try {
            JSONArray jSONArray = new JSONArray();
            if (sMiPushInclude) {
                jSONArray.put(1);
            }
            if (sMyPushInclude) {
                jSONArray.put(2);
            }
            if (sHwPushInclude) {
                jSONArray.put(7);
            }
            if (sMzPushInclude) {
                jSONArray.put(8);
            }
            if (sAliyunPushInclude) {
                jSONArray.put(9);
            }
            jSONObject.put("push_sdk", jSONArray);
            String userUniqueId = getUserUniqueId();
            if (!TextUtils.isEmpty(userUniqueId)) {
                jSONObject.put("user_unique_id", userUniqueId);
            }
            loadHarmonyInfo(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "initHeader", "java/lang/Exception", ProfileManager.VERSION);
        }
        return DeviceRegisterManager.getOldHeader(context, jSONObject, sChildMode);
    }

    public static String[] fillKeyIvForEncryptResp(JSONObject jSONObject, boolean z) throws JSONException {
        boolean z2;
        String[] strArrLIZJ = null;
        try {
            if (z) {
                if (sEnableEventUserId) {
                    jSONObject.put("uid_enable", 1);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (getEventSamplingValue() > 0 && pullSampleSettingsEnable) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("options");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("capability", getEventSamplingValue());
                    C21654119i4 c21654119i4 = sEventSampling;
                    if (c21654119i4 != null) {
                        if (c21654119i4.LIZIZ == getEventSamplingValue()) {
                            jSONObject2.put("version", c21654119i4.LIZ);
                        }
                        jSONObject2.put("config_ids", c21654119i4.LIZLLL);
                    }
                    jSONObjectOptJSONObject.put("event_sampling", jSONObject2);
                    jSONObject.put("options", jSONObjectOptJSONObject);
                }
            } else if (sEventFilterEnable > 0) {
                jSONObject.put("event_filter", sEventFilterEnable);
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && getLogEncryptSwitch()) {
                strArrLIZJ = C0I8R.LIZJ();
                if (C0I8R.LJ(strArrLIZJ)) {
                    jSONObject.put("key", strArrLIZJ[0]);
                    jSONObject.put("iv", strArrLIZJ[1]);
                    return strArrLIZJ;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "fillKeyIvForEncryptResp", "org/json/JSONException", ProfileManager.VERSION);
        }
        return strArrLIZJ;
    }

    public void handlePageEnd(C21652119hk c21652119hk, long j) throws JSONException {
        C21650819hX c21650819hX = this.mSession;
        if (c21650819hX == null || c21650819hX.LJII) {
            return;
        }
        c21650819hX.LJIIIZ = false;
        c21650819hX.LJI = j;
        c21652119hk.LIZJ = c21650819hX.LIZ;
        DBHelper.getInstance(this.mContext).insertPage(c21652119hk, j);
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.mImageSuccessCount.get();
            int i2 = this.mImageFailureCount.get();
            jSONObject.put("session_id", this.mSession.LIZIZ);
            jSONObject.put("cnt_success", i);
            jSONObject.put("cnt_failure", i2);
            JSONArray jSONArray = new JSONArray();
            Iterator<C21651319hc> it = this.mSamples.iterator();
            while (it.hasNext()) {
                C21651319hc next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", next.LIZ);
                jSONObject2.put("networktype", next.LIZIZ);
                jSONObject2.put("time", next.LIZJ);
                jSONObject2.put("timestamp", next.LIZLLL);
                jSONArray.put(jSONObject2);
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("samples", jSONArray);
            }
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.mContext, C0I8S.LIZ, 0).edit();
            editorEdit.putString("stats_value", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            editorEdit.commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "handlePageEnd", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void tryExtendSession(long j, boolean z) {
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        C21650819hX c21650819hX = this.mSession;
        if (c21650819hX != null && (c21650819hX.LJIIIZ || j - c21650819hX.LJI < this.mSessionInterval)) {
            if (c21650819hX.LJII) {
                if (z) {
                    return;
                }
            } else {
                if (!z) {
                    c21650819hX.LJIIIZ = true;
                    c21650819hX.LJI = j;
                    return;
                }
                return;
            }
        }
        onSessionEnd();
        C21650819hX c21650819hX2 = this.mSession;
        C21650819hX c21650819hX3 = new C21650819hX();
        c21650819hX3.LIZIZ = genSession();
        c21650819hX3.LIZJ = j;
        resetEventIndex();
        c21650819hX3.LIZLLL = this.mGlobalEventIndexMatrix.getAndIncrement();
        c21650819hX3.LJI = c21650819hX3.LIZJ;
        c21650819hX3.LJ = C466210I9w.LIZJ;
        c21650819hX3.LJFF = C466210I9w.LJII();
        c21650819hX3.LJII = z;
        if (!z) {
            c21650819hX3.LJIIIZ = true;
        }
        long jInsertSession = dBHelper.insertSession(c21650819hX3);
        if (jInsertSession > 0) {
            c21650819hX3.LIZ = jInsertSession;
            this.mSession = c21650819hX3;
            notifySessionStart(jInsertSession);
        } else {
            this.mSession = null;
        }
        if (c21650819hX2 != null || this.mSession != null) {
            C21652019hj c21652019hj = new C21652019hj();
            c21652019hj.LIZ = c21650819hX2;
            if (mLaunchFrom <= 0) {
                mLaunchFrom = 6;
            }
            C21650819hX c21650819hX4 = this.mSession;
            if (c21650819hX4 != null && !c21650819hX4.LJII) {
                c21652019hj.LIZIZ = c21650819hX4;
            }
            enqueue(c21652019hj);
        }
    }

    public AppLog(Context context, boolean z) {
        this.mVersionCode = 1;
        this.mQueue = new LinkedList<>();
        this.mLogQueue = new LinkedList<>();
        this.mLogReaper = null;
        this.mActivityTime = 0L;
        this.mActivityBootTime = 0L;
        this.mSetupOk = false;
        this.mHasSetup = false;
        this.mHasTryResendConfig = false;
        this.mAllowPushSet = new HashSet<>();
        this.mAllowPushListJsonStr = "";
        this.mAllowOldImageSample = false;
        this.mStopFlag = new AtomicBoolean();
        this.mSessionInterval = 30000L;
        this.mBatchEventInterval = 60000L;
        this.mLogSettingInterval = 21600000L;
        this.mSendLaunchTimely = 1;
        this.mHttpMonitorPort = 0;
        this.mTimeSync = null;
        this.mImageSuccessCount = new AtomicInteger();
        this.mImageFailureCount = new AtomicInteger();
        this.mSamples = new LinkedList<>();
        this.mHeartbeatTime = System.currentTimeMillis();
        this.mUpdateConfigTime = 0L;
        this.mTryUpdateConfigTime = 0L;
        this.mLoadingOnlineConfig = false;
        this.mBlockV1 = new ConcurrentHashMap<>();
        this.mBlockV3 = new ConcurrentHashMap<>();
        this.mEventTimely = new ConcurrentHashMap<>();
        this.mGlobalEventIndexMatrix = new AtomicLong();
        this.mGlobalEventIndexMatrixV1 = new AtomicLong();
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mNetWorkMonitor = new AppLogNetworkStatusMonitor(applicationContext);
        this.mHeader = null;
    }

    public void doRecordMiscLog(final String str, final JSONObject jSONObject) throws JSONException {
        int iOptInt;
        long jOptLong;
        boolean z;
        long j;
        int iLJI;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("event_stained", 0);
        } else {
            iOptInt = 0;
        }
        if (jSONObject != null) {
            jOptLong = jSONObject.optLong("_applog_sdk_monitor_id");
        } else {
            jOptLong = 0;
        }
        try {
            C21650819hX c21650819hX = this.mSession;
            if (c21650819hX != null) {
                j = c21650819hX.LIZ;
            } else {
                j = 0;
            }
            z = this.mInitOk;
        } catch (Exception e) {
            e = e;
            z = true;
        }
        try {
            if (z && j > 0 && !StringUtils.isEmpty(str) && jSONObject != null) {
                if (jOptLong > 0) {
                    jSONObject.remove("_applog_sdk_monitor_id");
                    jSONObject.put("monitor_id", String.valueOf(jOptLong));
                }
                PriorityWrapper priorityWrapper2 = priorityWrapper;
                if (priorityWrapper2 != null && priorityWrapper2.LJFF(EventType.LogData.value(), str, new InterfaceC21678919m4<JSONObject>() { // from class: X.19i1
                    @Override // X.InterfaceC21678919m4
                    public final JSONObject load() throws JSONException {
                        JSONObject jSONObject2 = new JSONObject();
                        C0WNT.LIZIZ(jSONObject, jSONObject2);
                        if (!StringUtils.isEmpty(str)) {
                            try {
                                jSONObject2.put("log_type", str);
                                return jSONObject2;
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog$1", "lo", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        return jSONObject2;
                    }
                })) {
                    return;
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                if (C21657419ib.LIZ && (iLJI = C21656219iP.LJI(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) > 0) {
                    C20469814wX.LIZJ.LJ(C21657419ib.LIZJ, StageEventType.LOG_DATA, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C21657319ia.LIZ.LJ(StatsCountKeys.PARAMS_CLEARED_BY_EVENT_SIZE_LIMIT, 1);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = C21656219iP.LJIIIIZZ(iLJI, false);
                }
                long jInsertMiscLog = DBHelper.getInstance(this.mContext).insertMiscLog(j, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jOptLong, iOptInt);
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 50000) {
                    C1761190vp4.LIZ(5, 0, new Object[]{"misc", str, "", Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length())});
                }
                EventStage eventStage = EventStage.DB_SAVE_END;
                if (jInsertMiscLog < 0) {
                    C21657319ia.LIZ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                    eventStage = EventStage.DB_SAVE_FAILED;
                }
                if (iOptInt > 0) {
                    C21657319ia.LIZ.LJIILLIIL(eventStage, str, String.valueOf(jOptLong), 0L, StageEventType.LOG_DATA);
                }
                System.currentTimeMillis();
                return;
            }
            if (iOptInt > 0) {
                C21657319ia.LIZ.LJIILLIIL(EventStage.NOT_INIT_DROP, str, String.valueOf(jOptLong), 0L, StageEventType.LOG_DATA);
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "doRecordMiscLog", "java/lang/Exception", ProfileManager.VERSION);
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRecordMiscLog with type: ");
            sb.append(str);
            sb.append(" error");
            c20469114wQ.LJIIJJI(StringBuilderCache.release(sb), e, z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        r5 = com.ss.android.common.applog.NetUtil.sendEncryptLog(getLogCompressor(), r11, r12, r0.mContext, r14, r15, null, null, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        if (r14 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        r4 = com.bytedance.memoryx.StringBuilderCache.get();
        r4.append(r11);
        r4.append("&config_retry=b");
        r11 = com.bytedance.memoryx.StringBuilderCache.release(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b4, code lost:
    
        r5 = com.ss.android.common.applog.NetUtil.doPost(r11, r20, true, "application/octet-stream;tt-data=b", false, null, false, false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.common.applog.AppLog] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean doUpdateConfig(java.lang.String r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.AppLog.doUpdateConfig(java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x026c A[Catch: all -> 0x0272, TRY_LEAVE, TryCatch #0 {all -> 0x0272, blocks: (B:129:0x0234, B:131:0x0241, B:133:0x0247, B:135:0x024e, B:137:0x0258, B:138:0x025f, B:139:0x0262, B:140:0x026c), top: B:149:0x0234 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleConfigUpdate(org.json.JSONObject r16, boolean r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.AppLog.handleConfigUpdate(org.json.JSONObject, boolean):void");
    }

    public enum ActionQueueType {
        PAGE_START(0),
        PAGE_END(1),
        EVENT(2),
        IMAGE_SAMPLE(3),
        CONFIG_UPDATE(4),
        API_SAMPLE(5),
        UA_UPDATE(6),
        SAVE_ANR_TAG(7),
        SAVE_DNS_REPORT(8),
        SAVE_MISC_LOG(9),
        DEVICE_ID_UPDATE(10),
        CUSTOMER_HEADER_UPDATE(11),
        UPDATE_GOOGLE_AID(12),
        UPDATE_APP_LANGUAGE_REGION(13),
        CLEAR_WHEN_SWITCH_CHILD_MODE(14),
        RESET_WHEN_SWITCH_CHILD_MODE(15),
        FLUSH_EVENT(16),
        UPDATE_USER_UNIQUE_ID(17),
        FLUSH_HISTORY_SESSION(18),
        INIT_PRIORITY(19);

        public final int nativeInt;

        ActionQueueType(int i) {
            this.nativeInt = i;
        }
    }

    public static void com_ss_android_common_applog_AppLog__recordMiscLog$___twin___(Context context, String str, JSONObject jSONObject) {
        sAppLogApi.LJJIJLIJ(str, jSONObject);
    }

    public static Map<String, String> getDTrait(String str, DTraitRiskType dTraitRiskType, int i) {
        return DeviceRegisterManager.getDTrait(str, dTraitRiskType, i);
    }

    public static void onImageFailure(String str, int i, int i2) {
        sAppLogApi.LJJJJLI(str, i, i2);
    }

    public static void onImageSample(String str, int i, long j) {
        sAppLogApi.LJLILLLLZI(str, i, j);
    }

    public static void init(Context context, boolean z, C21659019ir c21659019ir) {
        sAppLogApi.LJLLI(context, z, c21659019ir);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.LJLLI(context, false, c21659019ir);
        }
    }

    public static void onPause(Context context, String str, int i) {
        sAppLogApi.onPause(context, str, i);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.onPause(context, str, i);
        }
    }

    public static void onResume(Context context, String str, int i) {
        sAppLogApi.onResume(context, str, i);
        if (sUploadEventOnOldImpl) {
            sOldAppLogApi.onResume(context, str, i);
        }
    }

    private void doResetWhenSwitchChildMode(boolean z, long j, InterfaceC466570IBg interfaceC466570IBg) {
        C466250IAa.LIZIZ(this.mContext, ACTIVE_USER_URL(), z, false);
        DeviceRegisterManager.resetDidWhenSwitchChildMode(z, j, interfaceC466570IBg);
        updateHeader(this.mContext, z);
    }

    public static void onEvent(Context context, String str, String str2) {
        GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, "event_v1", str, str2, 0L, 0L, false, null);
    }

    public static boolean optBoolean(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject != null && !jSONObject.isNull(str)) {
            int iOptInt = jSONObject.optInt(str, -1);
            if (iOptInt >= 1) {
                return true;
            }
            if (iOptInt == 0) {
                return false;
            }
            return jSONObject.optBoolean(str, z);
        }
        return z;
    }

    public void doOnImageSample(String str, int i, long j) {
        if (!this.mAllowOldImageSample) {
            return;
        }
        C21651319hc c21651319hc = new C21651319hc(str, i, j, System.currentTimeMillis());
        C21650919hY c21650919hY = new C21650919hY(ActionQueueType.IMAGE_SAMPLE);
        c21650919hY.LIZIZ = c21651319hc;
        enqueue(c21650919hY);
    }

    public static void com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_recordMiscLog(Context context, String str, JSONObject jSONObject) {
        if (ScrollBgTaskOptAB.LIZ() && C209900kg.LIZ && C21686319nG.LIZJ().LIZJ) {
            C21686319nG.LIZJ().LIZIZ(new AppLogLancet.WrappedMiscLogRunnable(context, str, jSONObject));
        } else {
            com_ss_android_common_applog_AppLog__recordMiscLog$___twin___(context, str, jSONObject);
        }
    }

    public boolean updateConfig(String str, boolean z, long j) {
        sIsConfigThread.set(Boolean.TRUE);
        boolean zDoUpdateConfig = doUpdateConfig(str, z);
        if (zDoUpdateConfig) {
            System.currentTimeMillis();
            if (sConfigStartTime > 0) {
                sConfigStartTime = 0L;
            }
        }
        Object obj = sLogConfigLock;
        synchronized (obj) {
            this.mLoadingOnlineConfig = false;
            try {
                obj.notifyAll();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "ucon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        sIsConfigThread.remove();
        if (!zDoUpdateConfig) {
            notifyRemoteConfigUpdate(false);
        }
        return zDoUpdateConfig;
    }

    public void tryUpdateConfig(boolean z, boolean z2, final boolean z3) throws JSONException {
        JSONObject jSONObject;
        long j;
        boolean z4 = false;
        if ((!pullSettingsEnable && (ignorePullSettingsDidStatus || !z3)) || this.mLoadingOnlineConfig || (jSONObject = this.mHeader) == null || isBadDeviceId(jSONObject.optString("device_id", null)) || StringUtils.isEmpty(this.mHeader.optString("install_id", null))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.mLogSettingInterval;
        if (this.mLastConfigVersion == this.mVersionCode) {
            z4 = true;
        }
        if (!sInitWithActivity && this.mActivityTime < 0) {
            if (z4) {
                j2 = 2 * this.mLogSettingInterval;
                j = 180000;
            }
            j = 60000;
        } else if (z4) {
            j = 180000;
        } else {
            j = 60000;
        }
        if (!z2) {
            if (jCurrentTimeMillis - this.mUpdateConfigTime < j2 || jCurrentTimeMillis - this.mTryUpdateConfigTime < j) {
                return;
            }
        } else if (this.mTryUpdateConfigTime > this.mUpdateConfigTime && jCurrentTimeMillis - this.mTryUpdateConfigTime < j) {
            return;
        }
        try {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (sConfigStartTime <= 0) {
                sConfigStartTime = jCurrentTimeMillis2;
            }
            if (sInterceptLogSetting) {
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(this.mContext)) {
                C21657319ia.LIZ.LJ(StatsCountKeys.NO_NETWORK_COUNT, 1);
                return;
            }
            this.mTryUpdateConfigTime = jCurrentTimeMillis;
            this.mLoadingOnlineConfig = true;
            JSONObject jSONObject2 = new JSONObject(this.mHeader, C465930I8u.LIZ);
            String strLJI = C466210I9w.LJI(this.mContext);
            if (!StringUtils.isEmpty(strLJI)) {
                jSONObject2.put("user_agent", strLJI);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (sEventParamControlled) {
                jSONObject3.put("params_block_enable", 1);
            }
            if (sCustomHeaderControlled) {
                jSONObject3.put("header_custom_allow_enable", 1);
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("magic_tag", "ss_app_log");
            jSONObject4.put("header", jSONObject2);
            jSONObject4.put("options", jSONObject3);
            jSONObject4.put("_gen_time", System.currentTimeMillis());
            boolean z5 = mCollectFreeSpace;
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
            if (z) {
                TransmitThread transmitThread = new TransmitThread() { // from class: X.0H1v
                    public CallbackRunnable _d_p;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            this.x.updateConfig(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, z3, jCurrentTimeMillis2);
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }
                };
                int i = settingsThreadPriority;
                if (i >= 1 && i <= 10) {
                    ThreadMethodProxy.setPriority(transmitThread, i);
                }
                ThreadMethodProxy.start(transmitThread);
                return;
            }
            updateConfig(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, z3, jCurrentTimeMillis2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "tryUpdateConfig", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void resetDidWhenSwitchChildMode(Context context, boolean z, long j, InterfaceC466570IBg interfaceC466570IBg) {
        sAppLogApi.LJLLJ(context, z, j, interfaceC466570IBg);
    }

    public static void setPushCustomValues(boolean z, boolean z2, boolean z3, boolean z4) {
        sAppLogApi.LJJIZ(z, z2, z3, z4);
    }

    public static void clearOrResetWhenSwitchChildMode(boolean z, ActionQueueType actionQueueType, long j, InterfaceC466570IBg interfaceC466570IBg) throws InterruptedException {
        long j2;
        sChildMode = z;
        AppLog appLog = sInstance;
        if (appLog != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C21650919hY c21650919hY = new C21650919hY(actionQueueType);
            if (z) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            c21650919hY.LIZJ = j2;
            c21650919hY.LIZIZ = new Pair(interfaceC466570IBg, Long.valueOf(j));
            c21650919hY.LJ = countDownLatch;
            appLog.enqueue(c21650919hY);
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "clearOrResetWhenSwitchChildMode", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, str, str2, str3, j, j2, false, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, str, str2, str3, j, j2, false, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z) {
        GlobalProxyLancet.com_bytedance_android_btm_aop_BtmEventLancet_onEvent_com_bytedance_android_atm_impl_hook_AtmAppLogLancet_onEvent(context, str, str2, str3, j, j2, z, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x025b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0299 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04bb A[Catch: Exception -> 0x04ec, TryCatch #6 {Exception -> 0x04ec, blocks: (B:244:0x04b1, B:246:0x04bb, B:248:0x04cb, B:249:0x04d2), top: B:281:0x04b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0328 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016b A[Catch: all -> 0x0223, TRY_ENTER, TryCatch #4 {all -> 0x0223, blocks: (B:72:0x0157, B:80:0x016b, B:82:0x016f, B:84:0x0177), top: B:278:0x00b2 }] */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x0312 -> B:296:0x0322). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_ss_android_common_applog_AppLog__onEvent$___twin___(java.lang.String r38, java.lang.String r39, java.lang.String r40, long r41, long r43, boolean r45, org.json.JSONObject r46) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.AppLog.com_ss_android_common_applog_AppLog__onEvent$___twin___(java.lang.String, java.lang.String, java.lang.String, long, long, boolean, org.json.JSONObject):void");
    }

    public static void com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_legoImp_task_ApplogUserTask_onEvent(AppLog appLog, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) throws JSONException {
        ApplogUserTask.LIZ();
        appLog.com_ss_android_common_applog_AppLog__onEvent$___twin___(str, str2, str3, j, j2, z, jSONObject);
    }

    public static void com_ss_android_common_applog_AppLog__onEvent$___twin___(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) throws JSONException {
        appendParamsToEvent(jSONObject);
        sAppLogApi.onEvent(context, str, str2, str3, j, j2, z, jSONObject);
        if (!sUploadEventOnOldImplIgnoreOnEvent && sUploadEventOnOldImpl) {
            sOldAppLogApi.onEvent(context, str, str2, str3, j, j2, z, jSONObject);
        }
    }

    public static void com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        IAwemeHotsoonService iAwemeHotsoonService;
        if (str2 != null && jSONObject != null) {
            AppLogLancet.iNetTransDetectService.LIZ(str2, jSONObject);
        }
        if ("event_v1".equalsIgnoreCase(str) && str2 != null) {
            if (AppLogLancet.V1_SET.contains(str2)) {
                return;
            }
            try {
                if (AppLogInterceptorV1AB.LIZ(str2)) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptor v1. Name：");
                sb.append(str2);
                Ensure.ensureNotReachHere(th, StringBuilderCache.release(sb));
            }
        }
        if ("event_v3".equalsIgnoreCase(str) && jSONObject != null && jSONObject.has("_staging_flag")) {
            jSONObject.remove("_staging_flag");
        }
        ServiceManager.get().getService(LocalTestApi.class);
        C19944712u2.onAppLogEvent(str2, jSONObject, str);
        try {
            SmartClientManager.INSTANCE.onAppLogEvent(str2, jSONObject);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Applog_onEvent_unexpected_error. Name：");
            sb2.append(str2);
            Ensure.ensureNotReachHere(th2, StringBuilderCache.release(sb2));
        }
        TimingManagerServiceImpl.LJI().LIZJ(str2, jSONObject);
        C769002sf.LIZIZ.onAppLogEvent(str2, jSONObject);
        try {
            SearchBcmServiceDelegate.LIZJ().LIZ(str2, jSONObject);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Applog_onEvent_unexpected_error. Name：");
            sb3.append(str2);
            Ensure.ensureNotReachHere(th3, StringBuilderCache.release(sb3));
        }
        if (AppContextManager.INSTANCE.isLegou()) {
            try {
                ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
                if (iLegouBizServiceLJJIJLIJ != null) {
                    iLegouBizServiceLJJIJLIJ.LJIIJJI(str2);
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("legou Applog_onEvent_unexpected_error. Name：");
                sb4.append(str2);
                Ensure.ensureNotReachHere(th4, StringBuilderCache.release(sb4));
            }
        }
        try {
            RouteMonitor.LJJJJLL().LJ(str2, jSONObject);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Applog_RouteMonitorgitp_onEventReport_unexpected_error. Name：");
            sb5.append(str2);
            Ensure.ensureNotReachHere(th5, StringBuilderCache.release(sb5));
        }
        if (AppContextManager.INSTANCE.isHotsoon() && (iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)) != null) {
            try {
                iAwemeHotsoonService.onAppEvent(str2, jSONObject);
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (AppContextManager.INSTANCE.isJingXuan()) {
            try {
                IAwemeJingxuanService iAwemeJingxuanService = (IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class);
                if (iAwemeJingxuanService != null) {
                    iAwemeJingxuanService.onEvent(str2, jSONObject);
                }
            } catch (Throwable th7) {
                CatcherTrace.reportThrowable(th7, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            C8316036p.LIZ.onEvent(str2, jSONObject);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("sequence_applog_onEvent_unexpected_error. Name：");
            sb6.append(str2);
            Ensure.ensureNotReachHere(th8, StringBuilderCache.release(sb6));
        }
        try {
            SecurityServiceImpl.LJIIIIZZ().LIZJ();
            C1237220iBx.LIZ.LIZJ(str2, jSONObject);
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (LogInterceptor.LIZ(str2, jSONObject) || AppLogLancet.shouldInterceptAndReport(str2, jSONObject) || MobClickHelper.needDropEventBySamplingAfter(str2)) {
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (btmSDK.delayEventHook() && btmSDK.onEventHook(context, str, str2, str3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z), jSONObject, true)) {
            return;
        }
        try {
            if (C1275380jBV.LIZ) {
                ((IMobVisualService) ServiceManager.get().getService(IMobVisualService.class)).copyExtJsonAndRemoveStackTrace(jSONObject);
            }
            com_ss_android_common_applog_AppLog__onEvent$___twin___(context, str, str2, str3, j, j2, z, jSONObject);
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Error", ProfileManager.VERSION);
            if (e instanceof StackOverflowError) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Applog_onEvent_unexpected_error. Name：");
                sb7.append(str2);
                Ensure.ensureNotReachHere(e, StringBuilderCache.release(sb7));
                return;
            }
            throw e;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog", "com_ss_android_common_applog_AppLog_com_ss_android_ugc_aweme_lancet_AppLogLancet_onEvent", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("Origin_onEvent_Exception. Name：");
            sb8.append(str2);
            Ensure.ensureNotReachHere(e2, StringBuilderCache.release(sb8));
        }
    }
}
