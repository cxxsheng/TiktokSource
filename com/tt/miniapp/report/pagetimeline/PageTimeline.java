package com.tt.miniapp.report.pagetimeline;

import X.C0IXX;
import X.C0IXY;
import X.C0IZT;
import X.C472230IXa;
import X.C472840IZj;
import X.C483300Iqb;
import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.basebundle.UnisusBaseBundleManagerImpl;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.CpuUsageUtil;
import com.bytedance.bdp.appbase.base.utils.MemoryUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.helper.BdpAppHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.StringUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import com.he.jsbinding.JsEngine;
import com.miniapp.net.WifiObject;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.MiniAppBaseInit;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.event.ApiInvokeDurMetric;
import com.tt.miniapp.jsbridge.JsFileExeTs;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.JscCreateInfo;
import com.tt.miniapp.jsbridge.JscLoadFileStatistics;
import com.tt.miniapp.jsbridge.PdfEvalInfo;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.kernel.SwitcherReporter;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchCache;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList;
import com.tt.miniapp.memory.RevisitHelper;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessCreateInfo;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.DoubleReadyType;
import com.tt.miniapp.report.pagetimeline.JsLoadStatus;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.ComponentTimelineCollector;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.video.prerender.TTVideoPrerenderHistory;
import com.tt.miniapp.video.report.NaVideoInfo;
import com.tt.miniapp.view.webcore.PublishDataCount;
import com.tt.miniapp.view.webcore.WebJsLoadedTimes;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS0S2300100_11;
import kotlin.jvm.internal.ALambdaS0S3210100_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS15S1200100_11;
import kotlin.jvm.internal.ALambdaS17S1500000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS1S2400100_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS2S1310100_11;
import kotlin.jvm.internal.ALambdaS2S2200100_11;
import kotlin.jvm.internal.ALambdaS33S1100100_11;
import kotlin.jvm.internal.ALambdaS37S2200000_11;
import kotlin.jvm.internal.ALambdaS3S1110100_11;
import kotlin.jvm.internal.ALambdaS56S0200100_11;
import kotlin.jvm.internal.ALambdaS73S0100100_11;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS9S1300100_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PageTimeline extends ContextService<BdpAppContext> {
    public static Integer mTeaFlushTaskId;
    public final int ROUTE_PATH_HISTORY_SIZE;
    public final Lazy adEventRate$delegate;
    public long appStartTime;
    public Long createLaunchRouteParamTime;
    public volatile RouteType curLaunchType;
    public final Lazy eventTaskProxy$delegate;
    public boolean firstCpRequest;
    public final HashSet<String> hasReportFirstReadXPlugin;
    public final HashSet<String> hasReportFirstServiceXPlugin;
    public boolean isMpResume;
    public long lastResumeTime;
    public final ILifecycleObserver mAppLifecycle;
    public Long mAppServiceReady;
    public String mColdLaunchRouteId;
    public final HashMap<CompTimelineType, ComponentTimelineCollector<? extends BaseCompTimelineCollectorDelegate>> mCompTimelineCollectors;
    public int mCurLaunchRouteCount;
    public String mCurLaunchRouteId;
    public String mCurRouteId;
    public final LinkedList<Pair<String, String>> mRoutePathList;
    public String mRoutingId;
    public JsLoadStatus mStartUpAppServiceStatus;
    public final BdpTask mTaskBuilder;
    public long mpStayDuration;
    public boolean prefetchFirstHit;
    public Long setUpFirstSingleTime;
    public final AppServiceInfo startAppServiceInfo;
    public final GroupConfig taskGroup;
    public static final Companion Companion = new Companion();
    public static final ConcurrentHashMap<String, RouteIdData> mPointsMap = new ConcurrentHashMap<>();
    public static final AtomicInteger startUpCount = new AtomicInteger(0);

    /* loaded from: classes43.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CompTimelineType.values().length];
            try {
                iArr[CompTimelineType.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CompTimelineType.INTERSTITIAL_AD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CompTimelineType.DRAW_STREAM_AD.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CompTimelineType.SPLASH_AD.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CompTimelineType.FLOW_AD.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CompTimelineType.PAYMENT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CompTimelineType.VIDEO.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.m.rep1.pag22.PageTimeline$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final boolean checkRouteIdAvailable(String str) {
        return Companion.checkRouteIdAvailable(str);
    }

    @JvmStatic
    public static final String createRouteId() {
        return Companion.createRouteId();
    }

    @JvmStatic
    public static final void nativeFailed(String str) {
        Companion.nativeFailed(str);
    }

    public static final class ADReportRate {
        public final boolean isRealTimeReport;
        public final boolean needUpload;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isRealTimeReport), Boolean.valueOf(this.needUpload)};
        }

        public final ADReportRate copy(boolean z, boolean z2) {
            return new ADReportRate(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ADReportRate) {
                return CheckNpe.checkEqual(((ADReportRate) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PageTimeline$ADReportRate:%s,%s", getObjects());
        }

        public final boolean getNeedUpload() {
            return this.needUpload;
        }

        public final boolean isRealTimeReport() {
            return this.isRealTimeReport;
        }

        public ADReportRate() {
            this(false, true);
        }

        public ADReportRate(boolean z, boolean z2) {
            this.isRealTimeReport = z;
            this.needUpload = z2;
        }
    }

    public static final class AppServiceInfo {
        public String path = "";
        public long mStartAppServicePostTs = -1;

        public final long getMStartAppServicePostTs() {
            return this.mStartAppServicePostTs;
        }

        public final String getPath() {
            return this.path;
        }

        public final void setMStartAppServicePostTs(long j) {
            this.mStartAppServicePostTs = j;
        }

        public final void setPath(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.path = str;
        }
    }

    public static final class WebRewriteApiRecord {
        public long endTs;
        public long startTs;
        public String url;

        public final long getEndTs() {
            return this.endTs;
        }

        public final long getStartTs() {
            return this.startTs;
        }

        public final String getUrl() {
            return this.url;
        }

        public final JSONObject toJSONObject$miniapp_basic_release() {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.Companion companion = JsonUtils.Companion;
            companion.safePutObj(jSONObject, "start_ts", Long.valueOf(this.startTs));
            companion.safePutObj(jSONObject, "end_ts", Long.valueOf(this.endTs));
            companion.safePutObj(jSONObject, "url", this.url);
            return jSONObject;
        }

        public final void setEndTs(long j) {
            this.endTs = j;
        }

        public final void setStartTs(long j) {
            this.startTs = j;
        }

        public final void setUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        public WebRewriteApiRecord(long j, long j2, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.startTs = j;
            this.endTs = j2;
            this.url = url;
        }
    }

    public final String getColdLaunchRouteId() {
        return this.mColdLaunchRouteId;
    }

    public final Long getCreateLaunchRouteParamTime() {
        return this.createLaunchRouteParamTime;
    }

    public final String getCurLaunchRouteId() {
        return this.mCurLaunchRouteId;
    }

    public final RouteType getCurLaunchType() {
        return this.curLaunchType;
    }

    public final Long getSetUpFirstSingleTime() {
        return this.setUpFirstSingleTime;
    }

    public final AppServiceInfo getStartAppServiceInfo() {
        return this.startAppServiceInfo;
    }

    public final void coldStartupLineUpEnd() {
        lineUpEnd(this.mColdLaunchRouteId);
    }

    public final void coldStartupLineUpStart() {
        lineUpStart(this.mColdLaunchRouteId);
    }

    public final void metaLoadBegin() {
        metaLoadBegin(this.mColdLaunchRouteId);
    }

    private final ADReportRate getAdEventRate() {
        return (ADReportRate) this.adEventRate$delegate.getValue();
    }

    private final BdpPoolUtils.BdpTaskQueueProxy getEventTaskProxy() {
        return (BdpPoolUtils.BdpTaskQueueProxy) this.eventTaskProxy$delegate.getValue();
    }

    public final String getCurRouteId() {
        String str = this.mRoutingId;
        if (str.length() <= 0) {
            return this.mCurRouteId;
        }
        return str;
    }

    public final long getMpStayDuration() {
        if (this.isMpResume) {
            return (this.mpStayDuration + System.currentTimeMillis()) - this.lastResumeTime;
        }
        return this.mpStayDuration;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getMPointsMap$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMTeaFlushTaskId$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getStartUpCount$annotations() {
        }

        @JvmStatic
        public final String createRouteId() {
            String strCreateRouteId = BdpAppHelper.createRouteId();
            Intrinsics.checkNotNullExpressionValue(strCreateRouteId, "createRouteId()");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createRouteId routeId=");
            sb.append(strCreateRouteId);
            BdpLogger.i("PageTimeLine", StringBuilderCache.release(sb));
            return strCreateRouteId;
        }

        @JvmStatic
        public final boolean checkRouteIdAvailable(String routeId) {
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            return !PageTimeline.mPointsMap.contains(routeId);
        }

        @JvmStatic
        public final void nativeFailed(String msg) {
            Object next;
            Intrinsics.checkNotNullParameter(msg, "msg");
            Iterator<T> it = AppContextManager.getAllAppContext().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (((BdpAppContext) next).getLifecycle().getCurrentState() != Lifecycle.State.RESUMED);
            BdpAppContext bdpAppContext = (BdpAppContext) next;
            if (bdpAppContext != null) {
                String curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
                if (curRouteId.length() <= 0) {
                    curRouteId = ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).getColdRouteId();
                }
                String str = "";
                if (curRouteId == null) {
                    curRouteId = "";
                }
                String appId = bdpAppContext.getAppInfo().getAppId();
                if (appId != null) {
                    str = appId;
                }
                PageTimeline pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class);
                C0IZT UNKNOWN = C0IZT.e;
                Intrinsics.checkNotNullExpressionValue(UNKNOWN, "UNKNOWN");
                pageTimeline.failedAndCollectEnd(curRouteId, str, new ErrorCodeEvent(UNKNOWN, msg, null, null));
            }
        }
    }

    public final void forceTeaFlush() {
        Integer num = mTeaFlushTaskId;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(this.taskGroup);
        builder.priority(BdpTask.Priority.V_LOW);
        builder.delayedMillis(2000L);
        builder.runnable(new ALambdaS842S0100000_11(this, 649));
        mTeaFlushTaskId = Integer.valueOf(builder.start());
    }

    public final JSONObject getNetworkQuality() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        jSONObject.put("connect_type_name", bdpBpeaDeviceInfoService.getNewNetType(application, "bpea-miniapp_timeline_getNetworkType"));
        jSONObject.put("wifi_strength", new WifiObject(BdpBaseApp.getApplication()).getSignalStrength());
        return jSONObject;
    }

    public final void bulletContainerShow() {
        RouteIdData routeIdData;
        String str = this.mCurRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#bulletContainerShow (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#bulletContainerShow routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 8));
    }

    public final void setCreateLaunchRouteParamTime(Long l) {
        this.createLaunchRouteParamTime = l;
    }

    public final void setCurLaunchType(RouteType routeType) {
        this.curLaunchType = routeType;
    }

    public final void setSetUpFirstSingleTime(Long l) {
        this.setUpFirstSingleTime = l;
    }

    public final void setStartUpAppServiceStatus(JsLoadStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.mStartUpAppServiceStatus = status;
    }

    private final void postEventTask(final Function0<Unit> function0) {
        getEventTaskProxy().offerTask(new Runnable(function0) { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline$sam$java_lang_Runnable$0
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 function;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.function = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.function.invoke();
            }
        });
    }

    public final void metaLoadEnd(MiniAppMetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        metaLoadEnd(this.mColdLaunchRouteId, metaInfo);
    }

    private final void releaseRouteId(String str) {
        BdpTask.Builder builderNewBuilder = this.mTaskBuilder.newBuilder();
        builderNewBuilder.priority(1);
        builderNewBuilder.delayedMillis(5000L);
        builderNewBuilder.runnable(new ALambdaS187S1100000_11(this, str, 36));
        builderNewBuilder.start();
    }

    public final Long getRouteStartTime(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        RouteIdData routeIdData = mPointsMap.get(routeId);
        if (routeIdData != null) {
            return Long.valueOf(routeIdData.routeStartTime);
        }
        return null;
    }

    public final RouteType getRouteType(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        RouteIdData routeIdData = mPointsMap.get(routeId);
        if (routeIdData != null) {
            return routeIdData.routeType;
        }
        return null;
    }

    public final void markEnterBackground(String str) {
        RouteIdData routeIdData = mPointsMap.get(str);
        if (routeIdData == null) {
            return;
        }
        routeIdData.hasEnterBackground = true;
        if (routeIdData.curInForeground) {
            routeIdData.curInForeground = false;
            routeIdData.lastChangeTimestamp = System.currentTimeMillis();
        }
        reportFirstExit(routeIdData);
    }

    public final void markEnterForeground(String str) {
        RouteIdData routeIdData = mPointsMap.get(str);
        if (routeIdData != null && !routeIdData.curInForeground) {
            routeIdData.curInForeground = true;
            routeIdData.lastChangeTimestamp = System.currentTimeMillis();
        }
    }

    private final RouteIdData getOrCreateRouteData(final String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            RouteIdData routeIdDataComputeIfAbsent = mPointsMap.computeIfAbsent(str, new Function() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.getOrCreateRouteData.1
                @Override // java.util.function.Function
                public final RouteIdData apply(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new RouteIdData(str);
                }
            });
            Intrinsics.checkNotNullExpressionValue(routeIdDataComputeIfAbsent, "routeId: String): RouteI…)\n            }\n        }");
            return routeIdDataComputeIfAbsent;
        }
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        RouteIdData routeIdData = concurrentHashMap.get(str);
        if (routeIdData != null) {
            return routeIdData;
        }
        RouteIdData routeIdData2 = new RouteIdData(str);
        RouteIdData routeIdDataPutIfAbsent = concurrentHashMap.putIfAbsent(str, routeIdData2);
        if (routeIdDataPutIfAbsent == null) {
            return routeIdData2;
        }
        return routeIdDataPutIfAbsent;
    }

    public final Boolean getRouteLCPState(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        RouteIdData routeIdData = mPointsMap.get(routeId);
        if (routeIdData == null) {
            return null;
        }
        if (!routeIdData.hasReportLcp && Intrinsics.areEqual(routeId, this.mCurLaunchRouteId)) {
            return Boolean.valueOf(routeIdData.hasReportLaunchLcp);
        }
        return Boolean.valueOf(routeIdData.hasReportLcp);
    }

    public final void reportCompInfos(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#reportCompInfos (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        postEventTask(new ALambdaS140S1200000_11(this, str, routeIdData, 26));
    }

    public final void startPerfWaterLevelTask(String str) {
        PerformanceEntity.MemoryInfo memoryInfo = MemoryUtil.getMemoryInfo(getAppContext().getApplicationContext());
        if (memoryInfo == null) {
            memoryInfo = new PerformanceEntity.MemoryInfo();
        }
        CpuUsageUtil.InstantCpuTimes instantCpuTimes = CpuUsageUtil.getInstantCpuTimes();
        BdpTask.Builder builderNewBuilder = this.mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new ALambdaS81S1300000_11(instantCpuTimes, memoryInfo, this, str, 12));
        builderNewBuilder.delayedMillis(300L);
        builderNewBuilder.start();
    }

    private final void doubleReadyTimeoutFlush(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#doubleReadyTimeoutFlush (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#doubleReadyTimeoutFlush routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(routeIdData.readyTimeoutGroup);
        builder.delayed(60L, TimeUnit.SECONDS);
        builder.runnable(new ALambdaS187S1100000_11(this, str, 34));
        builder.start();
    }

    private final void metaLoadBegin(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#metaLoadBegin (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#metaLoadBegin routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 14));
    }

    private final void pkgLoadBegin(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pkgLoadBegin (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pkgLoadBegin routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 15));
    }

    private final void reportFirstExit(RouteIdData routeIdData) {
        synchronized (routeIdData) {
            if (routeIdData.hasFirstExitReport) {
                return;
            }
            String str = routeIdData.routeId;
            ExitReasonEntity exitReason = ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).getExitReason();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ExitReason exitReason2 = exitReason.getExitReason();
            ExitReason exitReason3 = ExitReason.OTHERS;
            if (exitReason2 != exitReason3) {
                firstExit(exitReason.getExitReason().getValue(), jCurrentTimeMillis, str);
                return;
            }
            String topActivityName = ActivityUtil.getTopActivityName();
            if (topActivityName != null) {
                firstExit(topActivityName, jCurrentTimeMillis, str);
            } else if (ProcessUtil.isMainProcess(getAppContext().getApplicationContext())) {
                firstExit(exitReason3.getValue(), jCurrentTimeMillis, str);
            } else {
                BdpPool.execute(new ALambdaS33S1100100_11(this, jCurrentTimeMillis, str, 5));
            }
        }
    }

    public final void bulletContainerResult(JSONObject jSONObject) {
        String curRouteId;
        RouteIdData routeIdData;
        if (jSONObject == null || (curRouteId = jSONObject.optString("route_id", getCurRouteId())) == null) {
            curRouteId = getCurRouteId();
        }
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(curRouteId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#bulletContainerResult (failed: no routeId exist) routeId=");
            sb.append(curRouteId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#bulletContainerResult routeId=");
        sb2.append(curRouteId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS56S0200100_11(System.currentTimeMillis(), jSONObject, routeIdData, 1));
    }

    public final void containerCreateBegin(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#containerCreateBegin (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#containerCreateBegin routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 9));
    }

    public final void containerCreateEnd(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#containerCreateEnd (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#containerCreateEnd routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 10));
    }

    public final void createWebViewComponent(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createWebViewComponent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#createWebViewComponent routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 11));
    }

    public final String formatPrerenderVideoInfo(boolean z) throws JSONException {
        String uniqueId = getAppContext().getUniqueId();
        TTVideoPrerenderHistory tTVideoPrerenderHistory = TTVideoPrerenderHistory.INSTANCE;
        Vector<TTVideoPrerenderHistory.History> vector = tTVideoPrerenderHistory.read(uniqueId);
        if (z) {
            tTVideoPrerenderHistory.remove(uniqueId);
            tTVideoPrerenderHistory.stop(uniqueId);
        }
        if (vector != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<TTVideoPrerenderHistory.History> it = vector.iterator();
            while (it.hasNext()) {
                TTVideoPrerenderHistory.History next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prerender_id", next.getPrerenderId());
                jSONObject.put("src", next.getSrc());
                jSONObject.put("timestamp", next.getCreateTimeStamp());
                jSONObject.put("state", next.getState().name());
                jSONArray.put(jSONObject);
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
            return string;
        }
        return "[]";
    }

    public final void lcpTimeoutFlush(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#lcpTimeoutFlush (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#lcpTimeoutFlush routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(routeIdData.lcpTimeoutGroup);
        builder.delayed(15L, TimeUnit.SECONDS);
        builder.runnable(new ALambdaS187S1100000_11(this, str, 35));
        builder.start();
    }

    public final void lineUpEnd(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#lineUpEnd (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#lineUpEnd routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 12));
    }

    public final void lineUpStart(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#lineUpStart (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#lineUpStart routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS73S0100100_11(System.currentTimeMillis(), routeIdData, 13));
    }

    public final void pagePause(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pagePause (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        if (!routeIdData.isResume) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        routeIdData.isResume = false;
        int i = routeIdData.pauseCount + 1;
        routeIdData.pauseCount = i;
        routeIdData.stayDuration += jCurrentTimeMillis - routeIdData.lastResumeTime;
        if (i == 1) {
            routeIdData.firstPauseTime = jCurrentTimeMillis;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pagePause routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS15S1200100_11(jCurrentTimeMillis, routeIdData, this, routeId, 4));
    }

    public final void pageResume(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pageResume (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        if (routeIdData.isResume) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        routeIdData.isResume = true;
        routeIdData.lastResumeTime = jCurrentTimeMillis;
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pageResume routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
    }

    public final void prerenderVideoInfo(String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#prerenderVideoInfo (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        postEventTask(new ALambdaS56S0200100_11(System.currentTimeMillis(), this, routeIdData, 4));
    }

    public final void subPageRouteStart(PageRouteParams routeParams) {
        String str;
        Intrinsics.checkNotNullParameter(routeParams, "routeParams");
        String str2 = routeParams.routeId;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            getAppContext().getLog().e("PageTimeLine", "#subPageRouteStart schemaInfo is empty.");
            return;
        }
        collectEnd(getCurRouteId(), CollectEndType.Route.INSTANCE, routeParams.routeType.name);
        long jCurrentTimeMillis = System.currentTimeMillis();
        getOrCreateRouteData(str2).appId = schemeInfo.getAppId();
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#subPageRouteStart routeId=");
        sb.append(str2);
        log.i("PageTimeLine", StringBuilderCache.release(sb));
        routeStart(str2, jCurrentTimeMillis, schemeInfo, routeParams.routeType, "subpage", routeParams);
        if (ProcessUtil.isMainProcess(getAppContext().getApplicationContext())) {
            str = "host";
        } else {
            str = "child_shared";
        }
        routeEnv(str2, routeParams.routeType, str, "subpage_route", null);
    }

    public final void xPluginLoadResult(String str) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#xPluginLoadResult (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#xPluginLoadResult routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        applyFirstDependXPluginReportInfo(routeIdData);
        if (!routeIdData.needReportXPluginFirstLoadInfo) {
            return;
        }
        routeIdData.needReportXPluginFirstLoadInfo = false;
        postEventTask(new ALambdaS73S0100100_11(jCurrentTimeMillis, routeIdData, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageTimeline(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.firstCpRequest = true;
        this.prefetchFirstHit = true;
        this.mColdLaunchRouteId = "";
        this.mCurLaunchRouteId = "";
        this.mRoutePathList = new LinkedList<>();
        this.mStartUpAppServiceStatus = JsLoadStatus.NotLoad.INSTANCE;
        this.ROUTE_PATH_HISTORY_SIZE = 20;
        this.hasReportFirstReadXPlugin = new HashSet<>();
        this.hasReportFirstServiceXPlugin = new HashSet<>();
        this.mCurRouteId = "";
        this.mRoutingId = "";
        this.mCompTimelineCollectors = new HashMap<>();
        this.adEventRate$delegate = LazyKt__LazyJVMKt.lazy((PageTimeline$adEventRate$2) new Function0<ADReportRate>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline$adEventRate$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PageTimeline.ADReportRate invoke() {
                JSONObject settingJson;
                boolean zOptBoolean;
                double dNextDouble;
                BdpBaseHostSettingsService bdpBaseHostSettingsService = (BdpBaseHostSettingsService) BdpManager.getInst().getService(BdpBaseHostSettingsService.class);
                if (bdpBaseHostSettingsService != null) {
                    settingJson = bdpBaseHostSettingsService.getSettingJson("bdp_ad_report_rate");
                } else {
                    settingJson = null;
                }
                boolean z = false;
                if (settingJson != null) {
                    zOptBoolean = settingJson.optBoolean("isRealTimeReport", false);
                } else {
                    zOptBoolean = false;
                }
                double dOptDouble = 1.0d;
                if (settingJson != null) {
                    dOptDouble = settingJson.optDouble("sampleRate", 1.0d);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    dNextDouble = SecureRandom.getInstanceStrong().nextDouble();
                } else {
                    dNextDouble = new SecureRandom().nextDouble();
                }
                if (dNextDouble <= dOptDouble) {
                    z = true;
                }
                return new PageTimeline.ADReportRate(zOptBoolean, z);
            }
        });
        ILifecycleObserver iLifecycleObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline$mAppLifecycle$1
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_RESUME) {
                    PageTimeline pageTimeline = this.this$0;
                    pageTimeline.markEnterForeground(pageTimeline.getCurRouteId());
                    PageTimeline pageTimeline2 = this.this$0;
                    pageTimeline2.isMpResume = true;
                    pageTimeline2.lastResumeTime = System.currentTimeMillis();
                    return;
                }
                if (event != Lifecycle.Event.ON_STOP) {
                    return;
                }
                PageTimeline pageTimeline3 = this.this$0;
                pageTimeline3.markEnterBackground(pageTimeline3.getCurRouteId());
                PageTimeline pageTimeline4 = this.this$0;
                pageTimeline4.isMpResume = false;
                pageTimeline4.mpStayDuration += System.currentTimeMillis() - this.this$0.lastResumeTime;
            }
        };
        this.mAppLifecycle = iLifecycleObserver;
        appContext.addLifeObserver(iLifecycleObserver);
        GroupConfig groupConfigProduceGroup = BdpTask.Companion.produceGroup(1);
        this.taskGroup = groupConfigProduceGroup;
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(groupConfigProduceGroup);
        builder.taskType(BdpTask.TaskType.CPU);
        builder.nonCancel();
        builder.priority(BdpTask.Priority.LOW);
        builder.runnable(AFLambdaS307S0000000_11.get$arr$(607));
        this.mTaskBuilder = builder.build();
        this.eventTaskProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 648));
        this.startAppServiceInfo = new AppServiceInfo();
    }

    public final void firstVideoInfo(final NaVideoInfo videoInfo) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        final String str = videoInfo.routeId;
        Intrinsics.checkNotNullExpressionValue(str, "videoInfo.routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#firstVideoInfo (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        if (routeIdData.firstVideoId.length() > 0 && !Intrinsics.areEqual(routeIdData.firstVideoId, videoInfo.videoId)) {
            return;
        }
        String str2 = videoInfo.videoId;
        Intrinsics.checkNotNullExpressionValue(str2, "videoInfo.videoId");
        routeIdData.firstVideoId = str2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#firstVideoInfo routeId=");
        sb2.append(str);
        sb2.append(" videoInfo:");
        sb2.append(videoInfo);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.firstVideoInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                String strOptString;
                int length = routeIdData.data.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = routeIdData.data.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("name");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "na_video_info")) {
                        routeIdData.data.remove(i);
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_video_info");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("first_play_ts", videoInfo.firstPlayTs.get());
                jSONObject2.put("first_frame_ts", videoInfo.firstFrameTs.get());
                jSONObject2.put("initial_start_ts", videoInfo.initialStartTs.get());
                jSONObject2.put("src_change_ts", videoInfo.srcChangeTs.get());
                jSONObject2.put("has_poster", videoInfo.hasPoster);
                jSONObject2.put("poster_show_ts", videoInfo.posterShowTs.get());
                jSONObject2.put("poster_source_type", videoInfo.posterSourceType);
                jSONObject2.put("auto_play", videoInfo.autoPlay);
                jSONObject2.put("use_prerender", videoInfo.usePrerender);
                jSONObject2.put("prerender_status", videoInfo.prerenderStatus);
                jSONObject2.put("use_precreate_surface", videoInfo.usePreCreateSurface);
                jSONObject2.put("reused_video_across_pages", videoInfo.reusedVideoAcrossPages);
                jSONObject2.put("src", videoInfo.src);
                jSONObject2.put("prerender_info", this.formatPrerenderVideoInfo(false));
                Integer num = videoInfo.errCode;
                if (num != null) {
                    jSONObject2.put("err_code", num.intValue());
                }
                String str3 = videoInfo.errType;
                if (str3 != null) {
                    jSONObject2.put("err_type", str3);
                }
                String str4 = videoInfo.errMsg;
                if (str4 != null) {
                    jSONObject2.put("err_msg", str4);
                }
                routeIdData.data.put(jSONObject);
                if (videoInfo.firstPlayTs.get() > 0) {
                    this.flushEvent(str, 500L, false);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void applyFirstDependXPluginReportInfo(com.tt.miniapp.report.pagetimeline.RouteIdData r14) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.report.pagetimeline.PageTimeline.applyFirstDependXPluginReportInfo(com.tt.miniapp.report.pagetimeline.RouteIdData):void");
    }

    public final JSONObject checkNotTransferComponents(JSONObject jSONObject) throws JSONException {
        long jOptLong;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("transferAB", PluginManager.getLibraAbEnable());
        jSONObject3.put("check_base_bundle_version", PluginManager.getCheckBaseBundleVersion());
        JSONObject libra = PluginManager.getLibra();
        if (libra != null) {
            jOptLong = libra.optLong("min_basebundle_version_v2", 2L);
        } else {
            jOptLong = 1;
        }
        jSONObject3.put("min_basebundle_version_v2", jOptLong);
        MiniAppCloudSync.INSTANCE.getClass();
        jSONObject3.put("cloud_time", MiniAppCloudSync.LIZJ());
        if (jSONObject.length() == 0) {
            return jSONObject3;
        }
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "dependComponents.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString == null || strOptString.length() == 0) {
                hashSet.add(next);
            }
        }
        if (hashSet.isEmpty()) {
            return jSONObject3;
        }
        JSONObject libra2 = PluginManager.getLibra();
        if (libra2 == null || (jSONObject2 = libra2.optJSONObject("industry_sdk_plugin_map")) == null) {
            jSONObject2 = new JSONObject();
        }
        if (PluginManager.getLibraAbEnable()) {
            HashSet hashSet2 = new HashSet();
            Iterator<String> itKeys2 = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "libraPluginMap.keys()");
            while (itKeys2.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(itKeys2.next());
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("components")) != null) {
                    int length = jSONArrayOptJSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        hashSet2.add(jSONArrayOptJSONArray2.optString(i));
                    }
                }
            }
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bdp_industry_sdk/");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                if (hashSet.contains(strRelease)) {
                    jSONObject3.put("component_in_libra", strRelease);
                    jSONObject3.put("libra_industry_sdk_plugin_map", jSONObject2);
                    jSONObject3.put("cloud_industry_sdk_plugin_map", PluginManager.getCloudIndustrySdkPluginMap());
                    jSONObject3.put("merge_plugin_map", com.bytedance.unisus.uniservice.plugin.PluginManager.dumpCloudConfig());
                    return jSONObject3;
                }
            }
        }
        if (PluginManager.getCloudIndustrySdkPluginMap() == null) {
            jSONObject3.put("cloud_plugin_sdk_is_null", true);
            return jSONObject3;
        }
        JSONObject cloudIndustrySdkPluginMap = PluginManager.getCloudIndustrySdkPluginMap();
        if (cloudIndustrySdkPluginMap == null) {
            cloudIndustrySdkPluginMap = new JSONObject();
        }
        HashSet hashSet3 = new HashSet();
        Iterator<String> itKeys3 = cloudIndustrySdkPluginMap.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys3, "cloudPluginMap.keys()");
        while (itKeys3.hasNext()) {
            JSONObject jSONObjectOptJSONObject2 = cloudIndustrySdkPluginMap.optJSONObject(itKeys3.next());
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("components")) != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    hashSet3.add(jSONArrayOptJSONArray.optString(i2));
                }
            }
        }
        Iterator it2 = hashSet3.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bdp_industry_sdk/");
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (hashSet.contains(strRelease2)) {
                jSONObject3.put("component_in_cloud", strRelease2);
                jSONObject3.put("libra_industry_sdk_plugin_map", jSONObject2);
                jSONObject3.put("cloud_industry_sdk_plugin_map", PluginManager.getCloudIndustrySdkPluginMap());
                jSONObject3.put("merge_plugin_map", com.bytedance.unisus.uniservice.plugin.PluginManager.dumpCloudConfig());
                return jSONObject3;
            }
        }
        jSONObject3.put("cloud_industry_sdk_plugin_map", PluginManager.getCloudIndustrySdkPluginMap());
        jSONObject3.put("merge_plugin_map", com.bytedance.unisus.uniservice.plugin.PluginManager.dumpCloudConfig());
        jSONObject3.put("component_is_not_transfer", true);
        return jSONObject3;
    }

    public final void sendAppRoute(final RouteData data) {
        final RouteIdData routeIdData;
        C0IXY startPageVerifyResult;
        final C0IXX c0ixx;
        Intrinsics.checkNotNullParameter(data, "data");
        final String str = data.routeId;
        if (!Intrinsics.areEqual(str, this.mCurRouteId)) {
            String str2 = this.mCurRouteId;
            collectEnd(str2, CollectEndType.Route.INSTANCE, data.routeType);
            postEventTask(new ALambdaS187S1100000_11(this, str2, 38));
            reportCompInfos(str2);
        }
        final String pagePath = AppConfigParser.getPagePath(data.pageUrl);
        this.mRoutePathList.add(TuplesKt.to(str, pagePath));
        if (this.mRoutePathList.size() > this.ROUTE_PATH_HISTORY_SIZE) {
            this.mRoutePathList.pollFirst();
        }
        if (this.mCurRouteId.length() > 0) {
            routeToPage(this.mCurRouteId, str, pagePath);
        }
        this.mCurRouteId = str;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#sendAppRoute (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            if (routeIdData.hasFirstSendRoute) {
                return;
            }
            routeIdData.hasFirstSendRoute = true;
            RouteType routeType = routeIdData.routeType;
            RouteType.WarmBoot warmBoot = RouteType.WarmBoot.INSTANCE;
            if (Intrinsics.areEqual(routeType, warmBoot)) {
                this.mCurLaunchRouteId = str;
                this.mCurLaunchRouteCount = 0;
                routeIdData.enableReportLaunchFp.set(true);
                routeIdData.enableReportLaunchLcp = true;
            }
            routeIdData.launchRouteId = this.mCurLaunchRouteId;
            int i = this.mCurLaunchRouteCount + 1;
            this.mCurLaunchRouteCount = i;
            routeIdData.launchRouteCount = i;
            routeIdData.routePath = pagePath;
            routeIdData.renderType = data.renderType;
            if ((!Intrinsics.areEqual(routeIdData.routeType, RouteType.ColdBoot.INSTANCE) && !Intrinsics.areEqual(routeIdData.routeType, warmBoot)) || (startPageVerifyResult = ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).getStartPageVerifyResult()) == null || (c0ixx = startPageVerifyResult.LIZJ) == null) {
                c0ixx = C472230IXa.LIZIZ;
            }
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#sendAppRoute routeId=");
            sb2.append(str);
            log2.i("PageTimeLine", StringBuilderCache.release(sb2));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final LinkedList linkedList = new LinkedList(this.mRoutePathList);
            linkedList.pollLast();
            postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.sendAppRoute.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    String extend;
                    String reportName;
                    PathConfig pathConfig;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "na_send_route");
                    jSONObject.put("timestamp", jCurrentTimeMillis);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("common", jSONObject2);
                    jSONObject2.put("na_page_path", pagePath);
                    AppConfig appConfigCache = ((AbsPkgSource) this.getAppContext().getService(AbsPkgSource.class)).getAppConfigCache(pagePath);
                    String str3 = "";
                    if (appConfigCache == null || (pathConfig = appConfigCache.getPathConfig(pagePath)) == null || (extend = pathConfig.getExtend()) == null) {
                        extend = "";
                    }
                    jSONObject2.put("na_page_extend_path", extend);
                    jSONObject2.put("na_page_url", data.pageUrl);
                    RenderType renderType = routeIdData.renderType;
                    if (renderType != null && (reportName = renderType.getReportName()) != null) {
                        str3 = reportName;
                    }
                    jSONObject2.put("na_render_type", str3);
                    if (!linkedList.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<Pair<String, String>> it = linkedList.iterator();
                        while (it.hasNext()) {
                            Pair<String, String> next = it.next();
                            jSONArray.put(next.getFirst());
                            jSONArray2.put(next.getSecond());
                        }
                        jSONObject2.put("na_route_id_list", jSONArray);
                        jSONObject2.put("na_page_path_list", jSONArray2);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject.put("params", jSONObject3);
                    jSONObject3.put("start_path_changed", c0ixx.LIZ);
                    routeIdData.data.put(jSONObject);
                    this.reportSendRouteToIDETrace(str, jSONObject);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void codePkgLoadEvent(MiniAppFileDao fileDao, String startPage) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        pkgLoadEvent(this.mColdLaunchRouteId, fileDao, startPage);
    }

    public final void onLynxRuntimeReady(String routeId, long j) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (Intrinsics.areEqual(routeId, this.mColdLaunchRouteId)) {
            appServiceReady(j, null, null);
        }
    }

    public final void loadFailed(String routeId, ErrorCodeEvent errorCodeEvent) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
        String loadFailedTypeName = errorCodeEvent.getLoadFailedTypeName();
        String strValueOf = String.valueOf(errorCodeEvent.errorCode.getLoadErrorCode());
        String subCode = errorCodeEvent.getSubCode();
        String desc = errorCodeEvent.errorCode.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc, "errorCodeEvent.errorCode.desc");
        loadFailed(routeId, loadFailedTypeName, strValueOf, subCode, desc, errorCodeEvent.getDetailMsg(), errorCodeEvent.getExtraInfo());
    }

    public final void processWebRewriteApiRecords(JSONObject jSONObject, List<WebRewriteApiRecord> list) {
        if (list.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JsonUtils.Companion.safePutObj(jSONObject, "na_web_rewrite_api", jSONArray);
        Iterator<WebRewriteApiRecord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJSONObject$miniapp_basic_release());
        }
        list.clear();
    }

    public final void reportSendRouteToIDETrace(final String str, final JSONObject jSONObject) {
        if (((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).isJsEnableTrace()) {
            ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).addPoint("na_send_route", new Callable() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.reportSendRouteToIDETrace.1
                @Override // java.util.concurrent.Callable
                public final JSONObject call() {
                    return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).put("routeId", str);
                }
            });
            ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).flush("page_timeline_send_route");
        }
    }

    public final void willRestart(String str, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#willRestart routeId=");
        sb.append(str);
        sb.append(" reason: ");
        sb.append(reason);
        BdpLogger.i("PageTimeLine", StringBuilderCache.release(sb));
        if (str == null) {
            str = getCurRouteId();
        }
        restartPageEvent(str, reason);
    }

    private final void metaLoadEnd(String str, MiniAppMetaInfo miniAppMetaInfo) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#metaLoadEnd (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#metaLoadEnd routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS56S0200100_11(System.currentTimeMillis(), miniAppMetaInfo, routeIdData, 3));
    }

    private final void restartPageEvent(String str, String str2) {
        RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#restartPageEvent (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#restartPageEvent routeId=");
        sb2.append(str);
        sb2.append(" reason:");
        sb2.append(str2);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS37S2200000_11(str2, routeIdData, this, str, 1));
    }

    public final void appConfigReady(final long j, final String entryPage) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(entryPage, "entryPage");
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#appConfigReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#appConfigReady routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.appConfigReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                boolean zBooleanValue;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_app_config_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                jSONObject2.put("entry_page_path", entryPage);
                jSONObject2.put("pad_adapter_enable", WindowAdapterUtil.isLargeScreenAndABOpen());
                AppConfig orNull = ((AbsPkgSource) this.getAppContext().getService(AbsPkgSource.class)).loadAppConfig("").getOrNull();
                if (orNull != null) {
                    zBooleanValue = ((Boolean) orNull.LJIJJ.getValue()).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                jSONObject2.put("resizable", zBooleanValue);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void codeCacheResultEvent(String routeId, HashMap<String, JSONObject> res) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(res, "res");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#codeCacheResultEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#codeCacheResultEvent routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (res.isEmpty()) {
            return;
        }
        postEventTask(new ALambdaS9S1300100_11(jCurrentTimeMillis, (long) res, (HashMap<String, JSONObject>) routeIdData, (RouteIdData) this, (PageTimeline) routeId, (String) 10));
    }

    public final void diagnosePointEvent(String routeId, JSONObject point) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(point, "point");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#diagnoseEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        postEventTask(new ALambdaS81S1300000_11(routeIdData, point, this, routeId, 10));
    }

    public final void fcp(final String routeId, final long j) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#fcp (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#fcp routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final boolean z = routeIdData.isCollectEnd;
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.fcp.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_fcp");
                jSONObject.put("timestamp", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                RouteIdData routeIdData2 = routeIdData;
                boolean z2 = false;
                if (!routeIdData2.curInForeground) {
                    long j2 = routeIdData2.lastChangeTimestamp;
                    if (1 <= j2 && j2 < j) {
                        z2 = true;
                    }
                }
                jSONObject2.put("in_background", z2);
                jSONObject2.put("has_background", routeIdData.hasEnterBackground);
                routeIdData.data.put(jSONObject);
                if (z) {
                    this.flushEvent(routeId, 500L, false);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void feRouteEvent(String routeId, JSONArray points) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(points, "points");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feRouteEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#feRouteEvent routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS81S1300000_11(points, routeIdData, this, routeId, 11));
    }

    public final void feedbackEvent(String routeId, JSONObject data) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(data, "data");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#feedbackEvent routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        postEventTask(new ALambdaS9S1300100_11(System.currentTimeMillis(), data, routeIdData, this, routeId, 12));
    }

    public final void firstPopup(String popupType, String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#firstPopup (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#firstPopup routeId=");
        sb2.append(routeId);
        sb2.append(" popupType=");
        sb2.append(popupType);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        synchronized (routeIdData) {
            if (routeIdData.hasFirstPopupReport) {
                return;
            }
            routeIdData.hasFirstPopupReport = true;
            postEventTask(new ALambdaS2S2200100_11(System.currentTimeMillis(), popupType, routeIdData, this, routeId, 6));
        }
    }

    public final void fmp(long j, Map<String, ? extends Object> map) {
        RouteIdData routeIdData;
        String curRouteId = getCurRouteId();
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(curRouteId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#fmp (failed: no routeId exist) routeId=");
            sb.append(curRouteId);
            sb.append(" ts=");
            sb.append(j);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#fmp ts=");
        sb2.append(j);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS56S0200100_11(j, (long) routeIdData, (RouteIdData) map, (Map<String, ? extends Object>) 2));
    }

    public final void pageContainerEvent(String routeId, Function0<? extends JSONArray> getRecords) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(getRecords, "getRecords");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pageContainerEvent routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        postEventTask(new ALambdaS9S1300100_11(routeIdData, (RouteIdData) System.currentTimeMillis(), (long) getRecords, (Function0<? extends JSONArray>) this, (PageTimeline) routeId, (String) 14));
    }

    public final void pageShieldEvent(String routeId, String shieldType) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(shieldType, "shieldType");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pageShieldEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pageShieldEvent routeId=");
        sb2.append(routeId);
        sb2.append(" shieldType=");
        sb2.append(shieldType);
        BdpLogger.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS2S2200100_11(System.currentTimeMillis(), shieldType, routeIdData, this, routeId, 7));
    }

    public final void prefetchFirstHit(String url, boolean z) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!this.prefetchFirstHit) {
            return;
        }
        String curRouteId = getCurRouteId();
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(curRouteId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#prefetchFirstHit (failed: no routeId exist) routeId=");
            sb.append(curRouteId);
            sb.append(" url=");
            sb.append(url);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#prefetchFirstHit url=");
        sb2.append(url);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        this.prefetchFirstHit = false;
        postEventTask(new ALambdaS3S1110100_11(System.currentTimeMillis(), url, z, routeIdData, 1));
    }

    public final void runtimePerfEvent(String routeId, String reason) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        PerfCollector perfCollector = (PerfCollector) getAppContext().getService(PerfCollector.class);
        if (!perfCollector.enableReport(routeId)) {
            return;
        }
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#runtimePerfEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#runtimePerfEvent routeId=");
        sb2.append(routeId);
        sb2.append(" reason: ");
        sb2.append(reason);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS0S2300100_11(System.currentTimeMillis(), perfCollector, routeId, reason, routeIdData, this, 3));
    }

    public final void webViewTimelineEvent(String routeId, JSONObject data) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(data, "data");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#webViewTimelineEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#webViewTimelineEvent routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS9S1300100_11(System.currentTimeMillis(), routeIdData, this, routeId, data, 15));
    }

    private final void launchFp(RouteIdData routeIdData, long j) {
        RouteIdData routeIdData2;
        String str = routeIdData.launchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData2 = concurrentHashMap.get(str);
        }
        if (routeIdData2 == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#launchFp (failed: no routeId exist) launchRouteId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        if (!routeIdData2.isLaunchRoute()) {
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#launchFp launchRouteId=");
            sb2.append(str);
            sb2.append(" notLaunchRoute");
            log2.i("PageTimeLine", StringBuilderCache.release(sb2));
            return;
        }
        if (!routeIdData2.enableReportLaunchFp.compareAndSet(true, false)) {
            return;
        }
        BdpAppContextLogger log3 = getAppContext().getLog();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#launchFp launchRouteId=[");
        sb3.append(str);
        sb3.append("] srcRouteId[");
        sb3.append(routeIdData.routeId);
        sb3.append("] ts[");
        sb3.append(j);
        sb3.append(']');
        log3.i("PageTimeLine", StringBuilderCache.release(sb3));
        postEventTask(new ALambdaS9S1300100_11(j, routeIdData, routeIdData2, this, str, 13));
    }

    public final void collectCompInfo(BaseCompTimelineEvent event, boolean z) {
        ComponentTimelineCollector<? extends BaseCompTimelineCollectorDelegate> componentTimelineCollector;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getAdEventRate().getNeedUpload()) {
            return;
        }
        synchronized (this.mCompTimelineCollectors) {
            HashMap<CompTimelineType, ComponentTimelineCollector<? extends BaseCompTimelineCollectorDelegate>> map = this.mCompTimelineCollectors;
            CompTimelineType type = event.getType();
            ComponentTimelineCollector<? extends BaseCompTimelineCollectorDelegate> componentTimelineCollector2 = map.get(type);
            if (componentTimelineCollector2 == null) {
                switch (WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()]) {
                    case 1:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(597));
                        break;
                    case 2:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(598));
                        break;
                    case 3:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(599));
                        break;
                    case 4:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(600));
                        break;
                    case 5:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(601));
                        break;
                    case 6:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(602));
                        break;
                    case 7:
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(603));
                        break;
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("collectCompInfo: event type not match event type = ");
                        sb.append(event.getType());
                        BdpLogger.e("PageTimeLine", StringBuilderCache.release(sb));
                        componentTimelineCollector2 = new ComponentTimelineCollector<>(AFLambdaS307S0000000_11.get$arr$(604));
                        break;
                }
                map.put(type, componentTimelineCollector2);
            }
            componentTimelineCollector = componentTimelineCollector2;
        }
        boolean zCollectInfo = componentTimelineCollector.collectInfo(event);
        if (z || (getAdEventRate().isRealTimeReport() && zCollectInfo)) {
            reportCompInfos(event.getRouteId());
        }
    }

    public final void createNativeComponentEvent(String routeId, String componentsName) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(componentsName, "componentsName");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createComponentEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        HashSet<String> nativeComponentList = routeIdData.getNativeComponentList();
        if (!nativeComponentList.contains(componentsName)) {
            Lazy lazy = TTWebViewConfig.LIZ;
            if (!((Set) TTWebViewConfig.LJIIL.getValue()).contains(componentsName)) {
                nativeComponentList.add(componentsName);
                BdpAppContextLogger log2 = getAppContext().getLog();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#createComponentEvent routeId=");
                sb2.append(routeId);
                sb2.append(", ");
                sb2.append(componentsName);
                sb2.append(", current: ");
                sb2.append(nativeComponentList);
                log2.i("PageTimeLine", StringBuilderCache.release(sb2));
                postEventTask(new ALambdaS81S1300000_11((HashSet) nativeComponentList, (HashSet<String>) routeIdData, (RouteIdData) this, (PageTimeline) routeId, (String) 9));
            }
        }
    }

    public final void setRenderViewReady(String routeId, boolean z) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#setRenderViewReady (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(routeId, this.mColdLaunchRouteId)) {
            synchronized (this) {
                routeIdData.renderViewReadyTimestamp = Long.valueOf(jCurrentTimeMillis);
                Long l = this.mAppServiceReady;
                if (l != null) {
                    long jLongValue = l.longValue();
                    doubleReady(routeId, DoubleReadyType.Page.INSTANCE, jCurrentTimeMillis - jLongValue);
                    return;
                }
                return;
            }
        }
        if (z) {
            routeIdData.renderViewReadyTimestamp = Long.valueOf(jCurrentTimeMillis);
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).loadStartAppServiceTask().map(new ALambdaS230S1100000_11(this, routeId, 112)).start();
        }
    }

    public final void flushEvent(String str, long j, boolean z) {
        BdpTask.Builder builderNewBuilder = this.mTaskBuilder.newBuilder();
        builderNewBuilder.priority(BdpTask.Priority.V_LOW);
        builderNewBuilder.delayedMillis(j);
        builderNewBuilder.runnable(new ALambdaS3S1110100_11(this, str, j, z, 0));
        builderNewBuilder.start();
    }

    public final void reportToIDETrace(String str, Callable<JSONArray> callable, boolean z) throws Exception {
        if (((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).isJsEnableTrace()) {
            MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class);
            JSONArray jSONArrayCall = callable.call();
            Intrinsics.checkNotNullExpressionValue(jSONArrayCall, "call.call()");
            mpTimeLineReporterService.addPageTimelinePoints(str, jSONArrayCall);
            if (z) {
                ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).flush("page_timeline_flush_event");
            }
        }
    }

    private final void routeToPage(final String str, final String str2, final String str3) {
        final RouteIdData routeIdData;
        if (str.length() != 0 && !Intrinsics.areEqual(str, str2)) {
            ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
            synchronized (concurrentHashMap) {
                routeIdData = concurrentHashMap.get(str);
            }
            if (routeIdData == null) {
                BdpAppContextLogger log = getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#routeToPage (failed: no routeId exist) routeId=");
                sb.append(str);
                log.i("PageTimeLine", StringBuilderCache.release(sb));
                return;
            }
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#routeToPage routeId=");
            sb2.append(str);
            sb2.append(" targetRouteId=");
            sb2.append(str2);
            log2.i("PageTimeLine", StringBuilderCache.release(sb2));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.routeToPage.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    if (routeIdData.routeToPageMap.containsValue(str3)) {
                        BdpAppContextLogger log3 = this.getAppContext().getLog();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#routeToPage already existed targetRouteId=");
                        sb3.append(str2);
                        log3.i("PageTimeLine", StringBuilderCache.release(sb3));
                    } else {
                        routeIdData.routeToPageMap.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", "na_route_to_page");
                        jSONObject.put("timestamp", jCurrentTimeMillis);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject.put("common", jSONObject2);
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (Map.Entry<String, String> entry : routeIdData.routeToPageMap.entrySet()) {
                            jSONArray.put(entry.getKey());
                            jSONArray2.put(entry.getValue());
                        }
                        jSONObject2.put("na_route_to_id_list", jSONArray);
                        jSONObject2.put("na_route_to_path_list", jSONArray2);
                        routeIdData.data.put(jSONObject);
                        this.flushEvent(str, 500L, false);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void blankDetection(String routeId, long j, BlankViewUtil.DetectResult result) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(result, "result");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#blankDetection (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#blankDetection routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS9S1300100_11(j, result, routeIdData, this, routeId, 9));
    }

    public final void collectEndOfNotReady(String routeId, String appId, String subReason) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        RouteIdData orCreateRouteData = getOrCreateRouteData(routeId);
        orCreateRouteData.appId = appId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(this.mCurRouteId);
        }
        if (Intrinsics.areEqual(routeId, this.mRoutingId)) {
            this.mRoutingId = "";
        }
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#collectEndOfNotReady routeId=");
        sb.append(routeId);
        sb.append(" reason=");
        sb.append(subReason);
        log.i("PageTimeLine", StringBuilderCache.release(sb));
        postEventTask(new ALambdaS0S2300100_11(System.currentTimeMillis(), subReason, routeIdData, this, orCreateRouteData, routeId, 2));
    }

    public final void failedAndCollectEnd(String routeId, String appId, ErrorCodeEvent errorCodeEvent) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
        RouteIdData orCreateRouteData = getOrCreateRouteData(routeId);
        orCreateRouteData.appId = appId;
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#failedAndCollectEnd routeId=");
        sb.append(routeId);
        log.i("PageTimeLine", StringBuilderCache.release(sb));
        loadFailed(routeId, errorCodeEvent);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(routeId, this.mRoutingId)) {
            this.mRoutingId = "";
        }
        postEventTask(new ALambdaS9S1300100_11(jCurrentTimeMillis, errorCodeEvent, this, orCreateRouteData, routeId, 11));
    }

    public final void firstExit(String reason, long j, String routeId) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#firstExit (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        prerenderVideoInfo(routeId);
        synchronized (routeIdData) {
            if (routeIdData.hasFirstExitReport) {
                return;
            }
            routeIdData.hasFirstExitReport = true;
            routeIdData.firstExistTime = j;
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#firstExit routeId=");
            sb2.append(routeId);
            sb2.append(" reason=");
            sb2.append(reason);
            log2.i("PageTimeLine", StringBuilderCache.release(sb2));
            postEventTask(new ALambdaS33S1100100_11(j, reason, routeIdData, 3));
        }
    }

    public final void firstRequestResult(final String url, final long j, final BdpNetworkMetric metric) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (!this.firstCpRequest) {
            return;
        }
        String curRouteId = getCurRouteId();
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(curRouteId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#firstRequestResult (failed: no routeId exist) routeId=");
            sb.append(curRouteId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#firstRequestResult routeId=");
        sb2.append(curRouteId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        this.firstCpRequest = false;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.firstRequestResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_first_request_result");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("url", url);
                String str = "unknown";
                try {
                    String host = Uri.parse(url).getHost();
                    if (host != null) {
                        str = host;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pag22.PageTimeline$firstRequestResult$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                jSONObject2.put("host", str);
                jSONObject2.put("duration", j);
                jSONObject2.put("dns", metric.dnsDuration);
                jSONObject2.put("ssl", metric.sslDuration);
                jSONObject2.put("connect", metric.connectDuration);
                jSONObject2.put("wait", metric.waitDuration);
                jSONObject2.put("send", metric.sendDuration);
                jSONObject2.put("receive", metric.receiveDuration);
                jSONObject2.put("reuse_connect", metric.socketReused);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void fp(String routeId, long j, Map<String, ? extends Object> map) {
        RouteIdData routeIdData;
        boolean z;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#fp (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#fp routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        if (!Intrinsics.areEqual(routeIdData.routeType, RouteType.ColdBoot.INSTANCE) && !Intrinsics.areEqual(routeIdData.routeType, RouteType.History.INSTANCE)) {
            z = false;
        } else {
            z = true;
        }
        postEventTask(new ALambdaS2S1310100_11(j, (long) routeIdData, (RouteIdData) z, (boolean) this, (PageTimeline) map, (Map<String, ? extends Object>) routeId, (String) 0));
        launchFp(routeIdData, j);
    }

    public final void lynxPageResult(String routeId, String str, String pageUrl) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#LynxPageResult (failed: no routeId exist) routeId=");
            sb.append(routeId);
            sb.append(" pageUrl=");
            sb.append(pageUrl);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#LynxPageResult routeId=");
        sb2.append(routeId);
        sb2.append(" pageUrl=");
        sb2.append(pageUrl);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS33S1100100_11(System.currentTimeMillis(), str, routeIdData, 4));
    }

    public final void pageDestroy(String routeId, PublishDataCount publishDataCount, boolean z) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        collectEnd(routeId, CollectEndType.Destroy.INSTANCE, "destroy");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pageDestroy (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        pagePause(routeId);
        routeIdData.hasDestroyed = true;
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pageDestroy routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        postEventTask(new ALambdaS2S1310100_11(System.currentTimeMillis(), this, routeIdData, z, publishDataCount, routeId, 1));
    }

    public final void pageSkeletonReady(String routeId, final long j, final String msg) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pageSkeletonReady (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pageSkeletonReady routeId=");
        sb2.append(routeId);
        sb2.append(" duration=");
        sb2.append(j);
        sb2.append(" msg=");
        sb2.append(msg);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.pageSkeletonReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_page_skeleton_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                jSONObject2.put("error_msg", msg);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void pkgHeadLoadEnd(String str, final String str2, final String str3) {
        final RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pkgHeadLoadEnd (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pkgHeadLoadEnd routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.pkgHeadLoadEnd.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_pkg_load_end");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("common", jSONObject2);
                jSONObject2.put("na_main_pkg_source", str2);
                jSONObject2.put("na_sub_pkg_source", str3);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void putTopLaunchApiList$miniapp_basic_release(JSONObject params, String name, List<ApiInvokeDurMetric.ApiInvokeResult> topList) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(topList, "topList");
        if (!topList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (ApiInvokeDurMetric.ApiInvokeResult apiInvokeResult : topList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", apiInvokeResult.getMethod());
                jSONObject.put("ts", apiInvokeResult.getBeginTs());
                jSONObject.put("times", apiInvokeResult.getTimes());
                jSONObject.put("dur", apiInvokeResult.getDur());
                jSONObject.put("dur_sum", apiInvokeResult.getDurSum());
                jSONObject.put("block_dur_sum", apiInvokeResult.getBlockDurSum());
                jSONObject.put("block_times", apiInvokeResult.getBlockTimes());
                jSONArray.put(jSONObject);
            }
            params.put(name, jSONArray);
        }
    }

    public final void splashAdResult(final long j, final long j2, final String str) {
        final RouteIdData routeIdData;
        String curRouteId = getCurRouteId();
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(curRouteId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#splashAdResult (failed: no routeId exist) routeId=");
            sb.append(curRouteId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#splashAdResult routeId=");
        sb2.append(curRouteId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.splashAdResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_splash_ad_result");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                long j3 = j;
                if (j3 > 0) {
                    jSONObject2.put("ad_request_ts", j3);
                }
                long j4 = j2;
                if (j4 > 0) {
                    jSONObject2.put("ad_show_ts", j4);
                }
                String str2 = str;
                if (str2 != null) {
                    jSONObject2.put("err_msg", str2);
                }
                jSONObject.put("params", jSONObject2);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    private final void doubleReady(String str, final DoubleReadyType doubleReadyType, final long j) {
        final RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#doubleReady (failed: no routeId exist) routeId=");
            sb.append(str);
            sb.append(" type=");
            sb.append(doubleReadyType);
            sb.append(" interval=");
            sb.append(j);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#doubleReady routeId=");
        sb2.append(str);
        sb2.append(" type=");
        sb2.append(doubleReadyType);
        sb2.append(" interval=");
        sb2.append(j);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        BdpPool.cancelGroup(routeIdData.readyTimeoutGroup);
        lcpTimeoutFlush(str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.doubleReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_double_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("ready_reason", doubleReadyType.name);
                jSONObject2.put("interval_duration", j);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("common", jSONObject3);
                RevisitHelper.processRevisit(this.getAppContext(), jSONObject3, jCurrentTimeMillis);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void addWebRewriteApiRecord(String str, boolean z, String str2) {
        RouteIdData routeIdData;
        Object next;
        String strSubstring = str2;
        if (str != null && strSubstring != null) {
            ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
            synchronized (concurrentHashMap) {
                routeIdData = concurrentHashMap.get(str);
            }
            if (routeIdData == null) {
                BdpAppContextLogger log = getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#addWebRewriteApiRecord (failed: no routeId exist) routeId=");
                sb.append(str);
                log.i("PageTimeLine", StringBuilderCache.release(sb));
                return;
            }
            synchronized (routeIdData) {
                if (routeIdData.isCollectEnd) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<WebRewriteApiRecord> webRewriteApiRecords = routeIdData.getWebRewriteApiRecords();
                if (webRewriteApiRecords == null) {
                    webRewriteApiRecords = new CopyOnWriteArrayList<>();
                    routeIdData.setWebRewriteApiRecords(webRewriteApiRecords);
                } else if (webRewriteApiRecords.size() >= 5) {
                    return;
                }
                if (strSubstring.length() > 500) {
                    strSubstring = strSubstring.substring(0, LivePhotoEditExperiments.DEFAULT);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                Iterator<T> it = webRewriteApiRecords.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((WebRewriteApiRecord) next).getUrl(), strSubstring)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                WebRewriteApiRecord webRewriteApiRecord = (WebRewriteApiRecord) next;
                if (webRewriteApiRecord == null) {
                    webRewriteApiRecord = new WebRewriteApiRecord(0L, 0L, strSubstring);
                    webRewriteApiRecords.add(webRewriteApiRecord);
                }
                if (z) {
                    webRewriteApiRecord.setEndTs(jCurrentTimeMillis);
                } else {
                    webRewriteApiRecord.setStartTs(jCurrentTimeMillis);
                }
            }
        }
    }

    public final void appServiceReady(final long j, final JsFileExeTs jsFileExeTs, final JsFileExeTs jsFileExeTs2) {
        final RouteIdData routeIdData;
        long jLongValue;
        String str = this.mColdLaunchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#appServiceReady (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#appServiceReady routeId=");
        sb2.append(str);
        sb2.append(" dur=");
        sb2.append(j);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.appServiceReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_app_service_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                JsFileExeTs jsFileExeTs3 = jsFileExeTs;
                if (jsFileExeTs3 != null) {
                    jSONObject2.put("env_duration", jsFileExeTs3.finishTs - jsFileExeTs3.startTs);
                    jSONObject2.put("env_start_ts", jsFileExeTs.startTs);
                    jSONObject2.put("env_post_ts", jsFileExeTs.postTs);
                    jSONObject2.put("env_run_ts", jsFileExeTs.runTs);
                    jSONObject2.put("env_finish_ts", jsFileExeTs.finishTs);
                }
                JsFileExeTs jsFileExeTs4 = jsFileExeTs2;
                if (jsFileExeTs4 != null && jsFileExeTs4.finishTs > 0) {
                    long j2 = jsFileExeTs4.startTs;
                    if (j2 > 0) {
                        jSONObject2.put("industry_start_ts", j2);
                        jSONObject2.put("industry_post_ts", jsFileExeTs2.postTs);
                        jSONObject2.put("industry_run_ts", jsFileExeTs2.runTs);
                        jSONObject2.put("industry_finish_ts", jsFileExeTs2.finishTs);
                    }
                }
                jSONObject2.put("app_service_post_end_ts", this.getStartAppServiceInfo().getMStartAppServicePostTs());
                jSONObject2.put("app_service_path", this.getStartAppServiceInfo().getPath());
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
        synchronized (this) {
            if (this.mAppServiceReady != null) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.mAppServiceReady = Long.valueOf(jCurrentTimeMillis2);
            Long l = routeIdData.renderViewReadyTimestamp;
            if (l != null) {
                jLongValue = jCurrentTimeMillis2 - l.longValue();
            } else {
                jLongValue = -1;
            }
            if (jLongValue >= 0) {
                doubleReady(str, DoubleReadyType.Jsc.INSTANCE, jLongValue);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.tt.miniapp.report.pagetimeline.RouteIdData] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.tt.miniapp.report.pagetimeline.RouteIdData] */
    public final void collectEnd(final String routeId, final CollectEndType reason, final String subReason) {
        final RouteIdData routeIdData;
        RouteIdData routeIdData2;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == 0) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#collectEnd (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        synchronized (routeIdData) {
            if (routeIdData.isCollectEnd) {
                return;
            }
            routeIdData.isCollectEnd = true;
            if (Intrinsics.areEqual(routeId, this.mRoutingId)) {
                this.mRoutingId = "";
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = routeIdData;
            if (Intrinsics.areEqual(reason, CollectEndType.NotReady.INSTANCE) || Intrinsics.areEqual(reason, CollectEndType.NoRoute.INSTANCE)) {
                routeIdData.enableReportLaunchFp.set(false);
                routeIdData.enableReportLaunchLcp = false;
                synchronized (concurrentHashMap) {
                    routeIdData2 = concurrentHashMap.get(this.mCurRouteId);
                }
                objectRef.element = routeIdData2;
            }
            getAppContext().getLog().i("PageTimeLine", "#collectEnd routeId=" + routeId + " reason=(" + reason + ")(" + subReason + ')');
            BdpPool.cancelGroup(routeIdData.readyTimeoutGroup);
            BdpPool.cancelGroup(routeIdData.lcpTimeoutGroup);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Chain<JsRuntime> chainLoadJsRuntime = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime();
            chainLoadJsRuntime.postOnTask(this.mTaskBuilder.newBuilder());
            chainLoadJsRuntime.certain(new Function3<Flow, JsRuntime, Throwable, Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.collectEnd.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, JsRuntime jsRuntime, Throwable th) throws JSONException {
                    int hitCount;
                    JscLoadFileStatistics jscLoadFileStatistics;
                    RenderType renderType;
                    Flow certain = flow;
                    JsRuntime jsRuntime2 = jsRuntime;
                    Intrinsics.checkNotNullParameter(certain, "$this$certain");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", "na_collect_end");
                    jSONObject.put("timestamp", jCurrentTimeMillis);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("params", jSONObject2);
                    jSONObject2.put(MiPushCommandMessage.KEY_REASON, reason.name);
                    jSONObject2.put("sub_reason", subReason);
                    Ref.ObjectRef<RouteIdData> objectRef2 = objectRef;
                    RouteIdData routeIdData3 = objectRef2.element;
                    if (routeIdData3 != null && (renderType = routeIdData3.renderType) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject.put("common", jSONObject3);
                        jSONObject3.put("na_render_type", renderType.getReportName());
                        jSONObject3.put("na_page_path", objectRef2.element.routePath);
                    }
                    if (jsRuntime2 != null && (jscLoadFileStatistics = jsRuntime2.fileStatistics) != null) {
                        jscLoadFileStatistics.calcToParams(jSONObject2);
                    }
                    List<PrefetchRuleList> prefetchRuleLists = PrefetchCache.runtime.getPrefetchRuleLists(routeIdData.appId);
                    int usableCount = 0;
                    if (prefetchRuleLists != null) {
                        synchronized (prefetchRuleLists) {
                            Iterator<T> it = prefetchRuleLists.iterator();
                            hitCount = 0;
                            while (it.hasNext()) {
                                hitCount += ((PrefetchRuleList) it.next()).getHitCount();
                            }
                        }
                    } else {
                        hitCount = 0;
                    }
                    List<PrefetchRuleList> prefetchRuleLists2 = PrefetchCache.runtime.getPrefetchRuleLists(routeIdData.appId);
                    if (prefetchRuleLists2 != null) {
                        synchronized (prefetchRuleLists2) {
                            Iterator<T> it2 = prefetchRuleLists2.iterator();
                            while (it2.hasNext()) {
                                usableCount += ((PrefetchRuleList) it2.next()).getUsableCount();
                            }
                        }
                    }
                    jSONObject2.put("prefetch_hit_count", hitCount);
                    jSONObject2.put("prefetch_cache_count", usableCount);
                    Long delayTaskTriggerTs = ((LaunchTaskOptService) this.getAppContext().getService(LaunchTaskOptService.class)).getDelayTaskTriggerTs();
                    if (delayTaskTriggerTs != null) {
                        jSONObject2.put("delay_task_trigger_ts", delayTaskTriggerTs.longValue());
                    }
                    jSONObject2.put("network_quality_info", this.getNetworkQuality());
                    routeIdData.data.put(jSONObject);
                    List<WebRewriteApiRecord> webRewriteApiRecords = routeIdData.getWebRewriteApiRecords();
                    if (webRewriteApiRecords != null) {
                        this.processWebRewriteApiRecords(jSONObject2, webRewriteApiRecords);
                    }
                    this.xPluginLoadResult(routeId);
                    this.reportCompInfos(routeId);
                    this.flushEvent(routeId, 500L, false);
                    return Unit.INSTANCE;
                }
            }).start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.bytedance.bdp.app.miniapp.pkg.base.PkgReader] */
    public final void pkgLoadEvent(String routeId, MiniAppFileDao fileDao, String startPage) {
        boolean z;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        if (fileDao.metaInfo.LJIIJJI()) {
            return;
        }
        pkgLoadBegin(routeId);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LiveAudienceAvatarConfig.DEFAULT;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "none";
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = fileDao.getPkgInfoDependByPageUrl(startPage);
        boolean z2 = false;
        boolean zExists = fileDao.getPkgFile(pkgInfoDependByPageUrl[0]).exists();
        if (fileDao.getCachedPkgReader(pkgInfoDependByPageUrl[0].root) != null) {
            z = true;
        } else {
            z = false;
        }
        if (zExists) {
            if (z) {
                objectRef.element = "memory";
            } else {
                objectRef.element = "local";
            }
        } else {
            objectRef.element = LiveAudienceAvatarConfig.DEFAULT;
        }
        PkgReader pkgReaderAndCached = fileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl[0]);
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        if (pkgInfoDependByPageUrl.length > 1) {
            boolean zExists2 = fileDao.getPkgFile(pkgInfoDependByPageUrl[1]).exists();
            if (fileDao.getCachedPkgReader(pkgInfoDependByPageUrl[1].root) != null) {
                z2 = true;
            }
            if (zExists2) {
                if (z2) {
                    objectRef2.element = "memory";
                } else {
                    objectRef2.element = "local";
                }
            } else {
                objectRef2.element = LiveAudienceAvatarConfig.DEFAULT;
            }
            objectRef3.element = fileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl[1]);
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.tryCatch();
        builder.runnable(new ALambdaS17S1500000_11(pkgReaderAndCached, (PkgReader) objectRef3, (Ref.ObjectRef<PkgReader>) this, (PageTimeline) routeId, (String) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) 2));
        builder.start();
    }

    public final void hotReloadStartEvent(String routeId, boolean z, String deleteReason, String str) {
        RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(deleteReason, "deleteReason");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#hotReloadStart routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        postEventTask(new ALambdaS0S3210100_11(System.currentTimeMillis(), z, str, deleteReason, routeIdData, this, routeId, 1));
    }

    private final void launchLcp(RouteIdData routeIdData, long j, String str, JSONObject jSONObject) {
        RouteIdData routeIdData2;
        String str2 = routeIdData.launchRouteId;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData2 = concurrentHashMap.get(str2);
        }
        if (routeIdData2 == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#launchLcp (failed: no routeId exist) launchRouteId=");
            sb.append(str2);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        if (!routeIdData2.isLaunchRoute()) {
            BdpAppContextLogger log2 = getAppContext().getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#launchLcp launchRouteId=");
            sb2.append(str2);
            sb2.append(" notLaunchRoute");
            log2.i("PageTimeLine", StringBuilderCache.release(sb2));
            return;
        }
        synchronized (routeIdData2) {
            if (!routeIdData2.enableReportLaunchLcp) {
                return;
            }
            routeIdData2.enableReportLaunchLcp = false;
            BdpAppContextLogger log3 = getAppContext().getLog();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#launchLcp launchRouteId=[");
            sb3.append(str2);
            sb3.append("] srcRouteId[");
            sb3.append(routeIdData.routeId);
            sb3.append("] ts[");
            sb3.append(j);
            sb3.append("] scene[");
            sb3.append(str);
            sb3.append("] params:[");
            sb3.append(jSONObject);
            sb3.append(']');
            log3.i("PageTimeLine", StringBuilderCache.release(sb3));
            postEventTask(new ALambdaS1S2400100_11(j, routeIdData, str, jSONObject, this, routeIdData2, str2, 1));
        }
    }

    public final void lcp(final String routeId, final long j, final String triggerScene, final JSONObject jSONObject) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        BdpTask.Builder builderNewBuilder = this.mTaskBuilder.newBuilder();
        BdpTask.Priority priority = BdpTask.Priority.V_LOW;
        builderNewBuilder.priority(priority);
        builderNewBuilder.delayedMillis(500L);
        builderNewBuilder.runnable(AFLambdaS307S0000000_11.get$arr$(605));
        builderNewBuilder.start();
        BdpTask.Builder builderNewBuilder2 = this.mTaskBuilder.newBuilder();
        builderNewBuilder2.priority(priority);
        builderNewBuilder2.delayedMillis(1000L);
        builderNewBuilder2.runnable(AFLambdaS307S0000000_11.get$arr$(606));
        builderNewBuilder2.start();
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#lcp (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#lcp routeId=");
        sb2.append(routeId);
        sb2.append(" ts[");
        sb2.append(j);
        sb2.append("] scene[");
        sb2.append(triggerScene);
        sb2.append("] params:[");
        sb2.append(jSONObject);
        sb2.append(']');
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final boolean z = routeIdData.isCollectEnd;
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.lcp.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject2;
                String strOptString;
                JSONObject lcpImagePrefetchStatus;
                Iterator<String> itKeys;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", "na_lcp");
                jSONObject3.put("timestamp", j);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject3.put("params", jSONObject4);
                RouteIdData routeIdData2 = routeIdData;
                boolean z2 = false;
                if (!routeIdData2.curInForeground) {
                    long j2 = routeIdData2.lastChangeTimestamp;
                    if (1 <= j2 && j2 < j) {
                        z2 = true;
                    }
                }
                jSONObject4.put("in_background", z2);
                jSONObject4.put("has_background", routeIdData.hasEnterBackground);
                jSONObject4.put("trigger_scene", triggerScene);
                JSONObject jSONObject5 = jSONObject;
                if (jSONObject5 != null && (itKeys = jSONObject5.keys()) != null) {
                    JSONObject jSONObject6 = jSONObject;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (Intrinsics.areEqual(next, "duration") && (jSONObject6.opt(next) instanceof Number)) {
                            Object objOpt = jSONObject6.opt(next);
                            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.Number");
                            jSONObject4.put(next, ((Number) objOpt).intValue());
                        } else {
                            jSONObject4.put(next, jSONObject6.opt(next));
                        }
                    }
                }
                JSONObject jSONObject7 = jSONObject;
                if (((jSONObject7 != null && (strOptString = jSONObject7.optString("image_url", null)) != null) || ((jSONObject2 = jSONObject) != null && (strOptString = jSONObject2.optString("video_poster", null)) != null)) && (lcpImagePrefetchStatus = WebImageCachePool.getLcpImagePrefetchStatus(this.getAppContext(), strOptString)) != null) {
                    Iterator<String> itKeys2 = lcpImagePrefetchStatus.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "status.keys()");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        jSONObject4.put(next2, lcpImagePrefetchStatus.opt(next2));
                    }
                }
                routeIdData.data.put(jSONObject3);
                routeIdData.hasReportLcp = true;
                if (z) {
                    this.flushEvent(routeId, 500L, false);
                }
                this.xPluginLoadResult(routeId);
                return Unit.INSTANCE;
            }
        });
        collectEnd(routeId, CollectEndType.Lcp.INSTANCE, "lcp success");
        launchLcp(routeIdData, j, triggerScene, jSONObject);
    }

    public final void startUpRouteEnv(RouteType routeType, LaunchData launchData, SchemaInfo schemaInfo, String startLaunchFrom) {
        String str;
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startLaunchFrom, "startLaunchFrom");
        String str2 = launchData.routeId;
        RouteIdData orCreateRouteData = getOrCreateRouteData(str2);
        orCreateRouteData.appId = schemaInfo.getAppId();
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#startUpRouteEnv routeId=");
        sb.append(str2);
        sb.append(" routeType:");
        sb.append(routeType);
        log.i("PageTimeLine", StringBuilderCache.release(sb));
        this.appStartTime = launchData.getStartTimestamp();
        orCreateRouteData.routeStartTime = launchData.getStartTimestamp();
        RouteType.History history = RouteType.History.INSTANCE;
        if (Intrinsics.areEqual(routeType, history) || Intrinsics.areEqual(routeType, RouteType.ColdBoot.INSTANCE)) {
            this.mCurLaunchRouteId = str2;
            this.mCurLaunchRouteCount = 0;
            orCreateRouteData.enableReportLaunchFp.set(true);
            orCreateRouteData.enableReportLaunchLcp = true;
            this.mCurRouteId = str2;
            this.mColdLaunchRouteId = str2;
        }
        if (Intrinsics.areEqual(routeType, history) || ((Intrinsics.areEqual(routeType, RouteType.WarmBoot.INSTANCE) && launchData.getMoveToFront()) || (Intrinsics.areEqual(routeType, RouteType.ColdBoot.INSTANCE) && launchData.getRestartWithExistActivity()))) {
            if (Intrinsics.areEqual(routeType, RouteType.ColdBoot.INSTANCE) && launchData.getRestartWithExistActivity()) {
                str = "restart";
            } else {
                str = "resume";
            }
            routeStart(str2, launchData.getStartTimestamp(), schemaInfo, routeType, str, null);
        }
        this.curLaunchType = routeType;
        routeEnv(str2, routeType, launchData.getStartMode(), startLaunchFrom, launchData);
        if (!C483300Iqb.b.isTTWebView()) {
            BdpPool.postLogic(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.startUpRouteEnv.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SwitcherReporter.INSTANCE.reportTTWebNotReady(PageTimeline.this.getAppContext());
                }
            });
        }
    }

    private final void routeEnv(final String str, final RouteType routeType, final String str2, final String str3, final LaunchData launchData) {
        final RouteIdData routeIdData;
        final int iIncrementAndGet;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#routeEnv (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#routeEnv routeId=");
        sb2.append(str);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        this.mRoutingId = str;
        routeIdData.routeType = routeType;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        RouteType.History history = RouteType.History.INSTANCE;
        if (!Intrinsics.areEqual(routeType, history) && !Intrinsics.areEqual(routeType, RouteType.ColdBoot.INSTANCE)) {
            iIncrementAndGet = startUpCount.get();
        } else {
            iIncrementAndGet = startUpCount.incrementAndGet();
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis() - getAppContext().getCreateTime();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.routeEnv.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                String updateVersionStr;
                MiniAppLaunchConfig miniAppLaunchConfig;
                long jMax;
                Object objValueOf;
                String str4;
                IBaseBundleVersionInfo versionInfo;
                IBaseBundleVersionInfo versionInfo2;
                UnisusBaseBundleBizPair[] bizVersionList;
                IBaseBundleVersionInfo versionInfo3;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_route_env");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("common", jSONObject2);
                jSONObject2.put("na_route_type", routeType.name);
                BaseBundleModel baseBundle = ((JsRuntimeService) this.getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
                Object objValueOf2 = "null";
                if (baseBundle == null || (versionInfo3 = baseBundle.getBaseBundleModel().getVersionInfo()) == null || (updateVersionStr = versionInfo3.getUpdateVersionStr()) == null) {
                    updateVersionStr = "null";
                }
                jSONObject2.put("na_lib_version", updateVersionStr);
                if (baseBundle != null && (bizVersionList = baseBundle.getBizVersionList()) != null) {
                    for (UnisusBaseBundleBizPair unisusBaseBundleBizPair : bizVersionList) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("na_");
                        String str5 = unisusBaseBundleBizPair.type;
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        String lowerCase = str5.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        sb3.append(lowerCase);
                        sb3.append("_version");
                        jSONObject2.put(StringBuilderCache.release(sb3), unisusBaseBundleBizPair.versionStr);
                    }
                }
                jSONObject2.put("na_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
                jSONObject2.put("na_tt_webview_version", C483300Iqb.b.getLoadSoVersionCode());
                jSONObject2.put("na_plugin_version", ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion());
                jSONObject2.put("na_context_unique_id", this.getAppContext().getUniqueId());
                jSONObject2.put("na_cold_boot_count", iIncrementAndGet);
                LaunchData launchData2 = launchData;
                if (launchData2 == null || (miniAppLaunchConfig = MiniAppLaunchConfig.convert(launchData2.bundleData)) == null) {
                    miniAppLaunchConfig = ((MiniAppStatusService) this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                }
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "launchData?.let { MiniAp…java).miniAppLaunchConfig");
                jSONObject2.put("na_screen_split_rate", Float.valueOf(miniAppLaunchConfig.getContainerViewInitHeightRate()));
                jSONObject2.put("na_start_mode", str2);
                MiniAppSettingsHelper.getSettings();
                jSONObject2.put("na_settings_time", MiniAppSettingsHelper.getSettingTime());
                if (ProcessUtil.isMainProcess(this.getAppContext().getApplicationContext())) {
                    jMax = -1;
                } else {
                    jMax = Math.max(0L, jElapsedRealtime - ThreadMonitor.processStartUpTimeMs);
                }
                jSONObject2.put("na_process_active_duration", jMax);
                jSONObject2.put("na_is_host_login", ((HostInfoService) this.getAppContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin());
                IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
                Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
                jSONObject2.put("na_network_type", ((BdpBpeaDeviceInfoService) service).getNewNetType(this.getAppContext().getApplicationContext(), "bpea-miniapp_mpNetMonitor_getNetworkType"));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("params", jSONObject3);
                jSONObject3.put("use_v2", UnisusBaseBundleManagerImpl.LIZIZ);
                jSONObject3.put("use_v2_preset", UnisusBaseBundleManagerImpl.LIZJ);
                jSONObject3.put("context_create_duration", jCurrentTimeMillis2);
                jSONObject3.put("start_launch_from", str3);
                MiniAppCloudSync miniAppCloudSync = MiniAppCloudSync.INSTANCE;
                miniAppCloudSync.getClass();
                jSONObject3.put("na_cloud_time", MiniAppCloudSync.LIZJ());
                jSONObject3.put("na_cloud_version", miniAppCloudSync.getCloudConfigVersion());
                if (Intrinsics.areEqual(routeType, RouteType.ColdBoot.INSTANCE)) {
                    jSONObject3.put("cloud_version", miniAppCloudSync.getCloudConfigVersion());
                    MiniAppBaseInit miniAppBaseInit = MiniAppBaseInit.INSTANCE;
                    jSONObject3.put("receive_bundle_update_time", miniAppBaseInit.getReceiveBundleUpdateTime());
                    jSONObject3.put("receive_bundle_update_version", miniAppBaseInit.getReceiveBundleUpdateVersion());
                    if (baseBundle == null || (versionInfo2 = baseBundle.getBaseBundleModel().getVersionInfo()) == null) {
                        objValueOf = "null";
                    } else {
                        objValueOf = Long.valueOf(versionInfo2.getDownloadStartTime());
                    }
                    jSONObject3.put("bundle_download_start_time", objValueOf);
                    if (baseBundle != null && (versionInfo = baseBundle.getBaseBundleModel().getVersionInfo()) != null) {
                        objValueOf2 = Long.valueOf(versionInfo.getDownloadFinishTime());
                    }
                    jSONObject3.put("bundle_download_end_time", objValueOf2);
                    MiniAppBaseBundleManager.INSTANCE.getClass();
                    UnisusBaseBundleBizPair[] configVersion = MiniAppBaseBundleManager.LJFF().getConfigVersion();
                    Intrinsics.checkNotNullExpressionValue(configVersion, "impl.getConfigVersion()");
                    for (UnisusBaseBundleBizPair unisusBaseBundleBizPair2 : configVersion) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(unisusBaseBundleBizPair2.type);
                        sb4.append("_lib_config_version");
                        jSONObject3.put(StringBuilderCache.release(sb4), unisusBaseBundleBizPair2.versionStr);
                    }
                    MiniAppBaseBundleManager.INSTANCE.getClass();
                    UnisusBaseBundleBizPair[] localExistVersion = MiniAppBaseBundleManager.LJFF().getLocalExistVersion();
                    Intrinsics.checkNotNullExpressionValue(localExistVersion, "impl.getLocalExistVersion()");
                    for (UnisusBaseBundleBizPair unisusBaseBundleBizPair3 : localExistVersion) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(unisusBaseBundleBizPair3.type);
                        sb5.append("_lib_local_version");
                        jSONObject3.put(StringBuilderCache.release(sb5), unisusBaseBundleBizPair3.versionStr);
                    }
                    MiniAppBaseInit miniAppBaseInit2 = MiniAppBaseInit.INSTANCE;
                    jSONObject2.put("na_sdk_init_start", miniAppBaseInit2.getInitStartTimestamp());
                    jSONObject2.put("na_sdk_init_finish", miniAppBaseInit2.getInitFinishTimestamp());
                    PreloadEntryType baseInitType = MiniAppBaseInit.getBaseInitType();
                    if (baseInitType == null || (str4 = baseInitType.name) == null) {
                        str4 = "unknown";
                    }
                    jSONObject2.put("na_base_init_entry_from", str4);
                    if (ProcessUtils.isMiniAppProcess()) {
                        ProcessCreateInfo processCreateInfo = MiniAppLaunchInfoPool.getProcessCreateInfo();
                        int iMyPid = Process.myPid();
                        if (processCreateInfo != null && iMyPid == processCreateInfo.childId) {
                            jSONObject2.put("na_process_create_ts", processCreateInfo.startTs);
                            jSONObject2.put("na_process_create_times", processCreateInfo.childCount);
                            jSONObject2.put("na_process_id", iMyPid);
                        }
                    }
                }
                routeIdData.data.put(jSONObject);
                final LaunchData launchData3 = launchData;
                if (launchData3 != null) {
                    this.reportToIDETrace(str, new Callable() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.routeEnv.1.2
                        @Override // java.util.concurrent.Callable
                        public final JSONArray call() throws JSONException {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("name", "na_route_start");
                            jSONObject4.put("timestamp", launchData3.getStartTimestamp());
                            return new JSONArray().put(jSONObject4);
                        }
                    }, false);
                }
                this.flushEvent(str, 500L, false);
                return Unit.INSTANCE;
            }
        });
        if (!Intrinsics.areEqual(routeType, history) && !Intrinsics.areEqual(routeType, RouteType.ColdBoot.INSTANCE)) {
            MiniAppFileDao miniAppFileDaoCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getMiniAppFileDaoCache();
            if (miniAppFileDaoCache != null) {
                metaLoadBegin(str);
                metaLoadEnd(str, miniAppFileDaoCache.metaInfo);
            }
        } else {
            doubleReadyTimeoutFlush(str);
        }
        BdpTask.Builder builderNewBuilder = this.mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new ALambdaS187S1100000_11(this, str, 37));
        builderNewBuilder.delayedMillis(5000L);
        builderNewBuilder.start();
    }

    private final void routeStart(String str, final long j, final SchemaInfo schemaInfo, final RouteType routeType, final String str2, final PageRouteParams pageRouteParams) {
        final RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#routeStart (failed: no routeId exist) routeId=");
            sb.append(str);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        this.mRoutingId = str;
        routeIdData.routeStartTime = j;
        if (pageRouteParams != null) {
            routeIdData.renderType = pageRouteParams.renderType;
        }
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.routeStart.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                Object objOpt;
                Object objOpt2;
                Object objOpt3;
                List<String> exposeVidListByIpc;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_route_start");
                jSONObject.put("timestamp", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("common", jSONObject2);
                jSONObject2.put("na_mp_id", schemaInfo.getAppId());
                jSONObject2.put("na_route_type", routeType.name);
                String startPage = schemaInfo.getStartPage();
                if (startPage == null) {
                    startPage = "";
                }
                jSONObject2.put("na_schema_start_page", startPage);
                jSONObject2.put("na_scene", schemaInfo.getScene());
                jSONObject2.put("na_launch_from", schemaInfo.getLaunchFrom());
                jSONObject2.put("na_location", schemaInfo.getLocation());
                JSONObject bdpLog = schemaInfo.getBdpLog();
                if (bdpLog != null) {
                    objOpt = bdpLog.opt("entrance_form");
                } else {
                    objOpt = null;
                }
                jSONObject2.put("na_entrance_from", objOpt);
                JSONObject bdpLog2 = schemaInfo.getBdpLog();
                if (bdpLog2 != null) {
                    objOpt2 = bdpLog2.opt("enter_from_merge");
                } else {
                    objOpt2 = null;
                }
                jSONObject2.put("na_enter_from_merge", objOpt2);
                JSONObject bdpLog3 = schemaInfo.getBdpLog();
                if (bdpLog3 != null) {
                    objOpt3 = bdpLog3.opt("enter_position");
                } else {
                    objOpt3 = null;
                }
                jSONObject2.put("na_enter_position", objOpt3);
                jSONObject2.put("na_mp_type", schemaInfo.getMpType());
                jSONObject2.put("na_mp_version_type", schemaInfo.getVersionType().name());
                jSONObject2.put("na_bdp_log", String.valueOf(schemaInfo.getBdpLog()));
                jSONObject2.put("na_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
                if (ProcessUtil.isMainProcess(this.getAppContext().getApplicationContext())) {
                    exposeVidListByIpc = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids();
                } else {
                    exposeVidListByIpc = HostProcessBridge.getExposeVidListByIpc();
                }
                jSONObject2.put("vid", StringUtils.append(exposeVidListByIpc, Constants.ACCEPT_TIME_SEPARATOR_SP));
                PageRouteParams pageRouteParams2 = pageRouteParams;
                if (pageRouteParams2 != null) {
                    jSONObject2.put("na_page_path", pageRouteParams2.getPath());
                    jSONObject2.put("na_page_url", pageRouteParams2.url);
                    jSONObject2.put("na_render_type", pageRouteParams2.renderType.getReportName());
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("params", jSONObject3);
                jSONObject3.put("start_from", str2);
                jSONObject3.put("is_restart", String.valueOf(StringsKt__StringsJVMKt.equals$default(schemaInfo.getCustomField("bdp_launch_type"), "restart", false, 2, null)));
                String shellTechType = schemaInfo.getShellTechType();
                if (shellTechType != null && shellTechType.length() != 0) {
                    jSONObject3.put("shelled_tech_type", schemaInfo.getShellTechType());
                }
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void jscReady(String routeId, final JscCreateInfo jscCreateInfo, final PdfEvalInfo pdfEvalInfo, final boolean z, final boolean z2, final boolean z3) {
        final RouteIdData routeIdData;
        final long jMax;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(jscCreateInfo, "jscCreateInfo");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#jscReady (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        if (jscCreateInfo.getJsCoreStartTs() != -1 && jscCreateInfo.getJsCoreEndTs() != -1) {
            jMax = Math.max(-1L, jscCreateInfo.getJsCoreEndTs() - jscCreateInfo.getJsCoreStartTs());
        } else {
            jMax = -1;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#jscReady routeId=");
        sb2.append(routeId);
        sb2.append(" jscDur=");
        sb2.append(jMax);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.jscReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                String str;
                boolean z4;
                MiniAppMetaInfo miniAppMetaInfo;
                BaseBundleModel baseBundleModel;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_jsc_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("v8_version", JsEngine.getVersion());
                jSONObject.put("params", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("common", jSONObject3);
                jSONObject2.put("jsc_duration", jMax);
                if (z3) {
                    long jMax2 = -1;
                    if (jscCreateInfo.getJsCoreStartTs() != -1 && jscCreateInfo.getLynxRuntimeCreateTs() != -1) {
                        jMax2 = Math.max(-1L, jscCreateInfo.getJsCoreStartTs() - jscCreateInfo.getLynxRuntimeCreateTs());
                    }
                    jSONObject2.put("lynx_prepare_dur", jMax2);
                }
                PdfEvalInfo pdfEvalInfo2 = pdfEvalInfo;
                if (pdfEvalInfo2 != null) {
                    jSONObject2.put("is_predefine_graph", pdfEvalInfo2.hasGraph);
                    jSONObject2.put("predefine_read_data_dur", pdfEvalInfo.readPdfDataDur);
                    jSONObject2.put("predefine_eval_duration", pdfEvalInfo.evalDur);
                    jSONObject2.put("predefine_count", pdfEvalInfo.fileCount);
                    jSONObject2.put("predefine_count_total", pdfEvalInfo.fileTotalCount);
                    jSONObject2.put("predefine_size", pdfEvalInfo.fileSize);
                    jSONObject2.put("predefine_start_ts", pdfEvalInfo.startTs);
                    jSONObject2.put("predefine_end_ts", pdfEvalInfo.endTs);
                }
                jSONObject2.put("is_preload_industry_sdk", z2);
                jSONObject2.put("create_type", jscCreateInfo.getCreateType());
                jSONObject2.put("pre_Jsc_start_time", jscCreateInfo.getPreJsCoreStartTs());
                jSONObject2.put("pre_Jsc_end_time", jscCreateInfo.getPreJsCoreEndTs());
                jSONObject2.put("is_lynx_merge_runtime", z3);
                PreloadEntryType entryType = jscCreateInfo.getEntryType();
                if (entryType == null || (str = entryType.name) == null) {
                    str = "unknown";
                }
                jSONObject3.put("na_jsc_entry_from", str);
                jSONObject3.put("na_jsc_preload_start", jscCreateInfo.getJsCoreStartTs());
                jSONObject3.put("na_jsc_preload_end", jscCreateInfo.getJsCoreEndTs());
                jSONObject3.put("na_is_preload_jsc", z);
                PdfEvalInfo pdfEvalInfo3 = pdfEvalInfo;
                int i = 1;
                int i2 = 0;
                if (pdfEvalInfo3 != null && jCurrentTimeMillis - pdfEvalInfo3.endTs > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObject3.put("na_is_predefine_jsc", z4);
                MiniAppFileDao miniAppFileDaoCache = ((AbsPkgSource) this.getAppContext().getService(AbsPkgSource.class)).getMiniAppFileDaoCache();
                IBaseBundleVersionInfo versionInfo = null;
                if (miniAppFileDaoCache != null) {
                    miniAppMetaInfo = miniAppFileDaoCache.metaInfo;
                } else {
                    miniAppMetaInfo = null;
                }
                JsRuntime jsRuntime = ((JsRuntimeService) this.getAppContext().getService(JsRuntimeService.class)).getJsRuntime();
                if (jsRuntime != null && (baseBundleModel = jsRuntime.baseBundle) != null) {
                    versionInfo = baseBundleModel.getBaseBundleModel().getVersionInfo();
                }
                int i3 = -1;
                if (versionInfo != null) {
                    Lazy lazy = IndustrySDKLazyLoadAB.LIZ;
                    if (IndustrySDKLazyLoadAB.LIZLLL.getValue() == null) {
                        i2 = -1;
                    } else if (((Boolean) IndustrySDKLazyLoadAB.LJ.getValue()).booleanValue()) {
                        if (!IndustrySDKLazyLoadAB.LIZIZ(miniAppMetaInfo, versionInfo)) {
                            i = 2;
                        }
                        i2 = i;
                    }
                    i3 = i2;
                }
                jSONObject2.put("industry_service_demand_load", i3);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public final void workerEvalResult(String routeId, final long j, final long j2, final boolean z, final long j3, final long j4, final String resultMsg) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#workerEvalResult (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#workerEvalResult routeId=");
        sb2.append(routeId);
        sb2.append(" injectDuration=");
        sb2.append(j2);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.workerEvalResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_worker_eval_result");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("worker_ready_ts", j);
                jSONObject2.put("wait_inject_duration", j2);
                jSONObject2.put("is_preload_worker_prelaunch", z);
                jSONObject2.put("base_bundle_duration", j3);
                jSONObject2.put("handle_duration", j4);
                jSONObject2.put("result_msg", resultMsg);
                routeIdData.data.put(jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    private final void loadFailed(String str, final String str2, final String str3, final String str4, final String str5, final String str6, final JSONObject jSONObject) {
        final RouteIdData routeIdData;
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(str);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadFailed (failed: no routeId exist) routeId=");
            sb.append(str);
            sb.append(" type=");
            sb.append(str2);
            sb.append(" msg=");
            sb.append(str6);
            log.e("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#loadFailed routeId=");
        sb2.append(str);
        sb2.append(" type=");
        sb2.append(str2);
        sb2.append(" msg=");
        sb2.append(str6);
        log2.e("PageTimeLine", StringBuilderCache.release(sb2));
        synchronized (routeIdData) {
            if (routeIdData.isLoadFailed) {
                return;
            }
            routeIdData.isLoadFailed = true;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.loadFailed.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", "na_load_failed");
                    jSONObject2.put("timestamp", jCurrentTimeMillis);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject2.put("params", jSONObject3);
                    jSONObject3.put("error_code", str3);
                    jSONObject3.put("sub_error_code", str4);
                    jSONObject3.put("error_msg", str5);
                    jSONObject3.put("detail_msg", str6);
                    JSONObject jSONObject4 = jSONObject;
                    if (jSONObject4 != null) {
                        jSONObject3.put("extra_info", jSONObject4);
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject2.put("common", jSONObject5);
                    jSONObject5.put("na_failed_type", str2);
                    jSONObject5.put("na_diagnose_type", "failed");
                    routeIdData.data.put(jSONObject2);
                    return Unit.INSTANCE;
                }
            });
            collectEnd(str, CollectEndType.Error.INSTANCE, str2);
        }
    }

    public final void hotReloadResultEvent(final String routeId, final String resultType, final String msg, final C472840IZj c472840IZj, final long j, final int i, final boolean z, final int i2, final int i3) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#hotReloadStart routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.hotReloadResultEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                int i4;
                String string;
                String str;
                Set<String> set;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_hot_reload_result");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", resultType);
                jSONObject2.put("msg", msg);
                C472840IZj c472840IZj2 = c472840IZj;
                if (c472840IZj2 != null) {
                    i4 = c472840IZj2.LIZLLL;
                } else {
                    i4 = -1;
                }
                jSONObject2.put("dependence", i4);
                C472840IZj c472840IZj3 = c472840IZj;
                Boolean boolValueOf = null;
                if (c472840IZj3 != null && (set = c472840IZj3.LJI) != null) {
                    string = set.toString();
                } else {
                    string = null;
                }
                jSONObject2.put("components", string);
                C472840IZj c472840IZj4 = c472840IZj;
                if (c472840IZj4 != null) {
                    str = c472840IZj4.LJII;
                } else {
                    str = null;
                }
                jSONObject2.put("key_component", str);
                C472840IZj c472840IZj5 = c472840IZj;
                if (c472840IZj5 != null) {
                    boolValueOf = Boolean.valueOf(c472840IZj5.LIZIZ);
                }
                jSONObject2.put("isSync", boolValueOf);
                if (!Intrinsics.areEqual(resultType, "early_finish")) {
                    jSONObject2.put("duration", j);
                    jSONObject2.put("nth_try", i);
                    jSONObject2.put("ever_stopped", z);
                    jSONObject2.put("download_percent", i2);
                    jSONObject2.put("pull_settings_duration", i3);
                }
                jSONObject.put("params", jSONObject2);
                routeIdData.data.put(jSONObject);
                this.flushEvent(routeId, 500L, false);
                return Unit.INSTANCE;
            }
        });
    }

    public final void createLynxViewEvent(final String routeId, final long j, final long j2, final boolean z, final String lynxUrl, final String str, final String jsRuntimeFrom, final long j3, final String annieTmaVersion) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(jsRuntimeFrom, "jsRuntimeFrom");
        Intrinsics.checkNotNullParameter(annieTmaVersion, "annieTmaVersion");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createLynxViewEvent (failed: no routeId exist) routeId=");
            sb.append(routeId);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#createLynxViewEvent routeId=");
        sb2.append(routeId);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.createLynxViewEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_create_lynx_view");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("create_start", j);
                jSONObject2.put("create_end", j2);
                jSONObject2.put("use_preload_model", z);
                jSONObject2.put("lynx_schema", lynxUrl);
                jSONObject2.put("err_msg", str);
                jSONObject2.put("annie_jssdk_version", annieTmaVersion);
                jSONObject2.put("js_runtime_from", jsRuntimeFrom);
                jSONObject2.put("create_bg_runtime", j3);
                jSONObject2.put("use_bg_runtime", !Intrinsics.areEqual(jsRuntimeFrom, ""));
                routeIdData.data.put(jSONObject);
                this.flushEvent(routeId, 500L, false);
                return Unit.INSTANCE;
            }
        });
    }

    public final void pageResult(String routeId, final WebJsLoadedTimes webLoadedTimes, final boolean z, final boolean z2, final boolean z3, final PreloadEntryType entryType, final ConcurrentHashMap<String, Long> loadScriptJsMap, final Set<String> loadJsFileSet, final String pageUrl, final boolean z4, final Set<String> preloadXPlugin) {
        final RouteIdData routeIdData;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(webLoadedTimes, "webLoadedTimes");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(loadScriptJsMap, "loadScriptJsMap");
        Intrinsics.checkNotNullParameter(loadJsFileSet, "loadJsFileSet");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(preloadXPlugin, "preloadXPlugin");
        ConcurrentHashMap<String, RouteIdData> concurrentHashMap = mPointsMap;
        synchronized (concurrentHashMap) {
            routeIdData = concurrentHashMap.get(routeId);
        }
        if (routeIdData == null) {
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pageResult (failed: no routeId exist) routeId=");
            sb.append(routeId);
            sb.append(" pageUrl=");
            sb.append(pageUrl);
            log.i("PageTimeLine", StringBuilderCache.release(sb));
            return;
        }
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#pageResult routeId=");
        sb2.append(routeId);
        sb2.append(" pageUrl=");
        sb2.append(pageUrl);
        log2.i("PageTimeLine", StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        postEventTask(new Function0<Unit>() { // from class: com.tt.miniapp.report.pagetimeline.PageTimeline.pageResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x023b  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x02b7  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x02f6  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x030f  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0328  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0341  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x035a  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x03a5  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x03e2  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1041
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.report.pagetimeline.PageTimeline.C2436981.invoke():java.lang.Object");
            }
        });
    }
}
