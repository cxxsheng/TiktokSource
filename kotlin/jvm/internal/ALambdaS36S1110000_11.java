package kotlin.jvm.internal;

import X.C0JRY;
import X.C1C5L;
import X.C471770IVg;
import X.C483410Iqm;
import X.C485420Iu1;
import X.C486970IwW;
import X.C487340Ix7;
import X.C487390IxC;
import X.C487430IxG;
import X.C487440IxH;
import X.RunnableC483510Iqw;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshStatus;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.AbsAwemeCloudRequester;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.Cloudcode2sessionModel;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.RefreshSidModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppParams;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.NoPreloadCreateEvent;
import com.tt.miniapp.jsworker.PathNonsupport;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.xplugin.XPluginDebugPermissionsRequester;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS36S1110000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(ShareRequester shareRequester, String str, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.s0 = str;
        this.z2 = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        if (!appConfig.LJFF(aLambdaS36S1110000_11.s0)) {
            AbsentValue<JsWorker> absentValue = ((TMARuntime) aLambdaS36S1110000_11.l1).mJsWorkerValue;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("path:");
            sb.append(aLambdaS36S1110000_11.s0);
            sb.append(" not support prelaunch");
            absentValue.setError(new PathNonsupport(StringBuilderCache.release(sb)));
        } else if (!aLambdaS36S1110000_11.z2 && WorkerPrefetchSetting.isNotCreateAtStartup() && !JsRuntimeCache.existWorker()) {
            ((TMARuntime) aLambdaS36S1110000_11.l1).mJsWorkerValue.setError(new NoPreloadCreateEvent("worker not create at preload"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (!aLambdaS36S1110000_11.z2 && (DebugUtil.debug() || ChannelUtil.isLocalTest())) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        Chain<Boolean> chainRequestDebugPermissions = new XPluginDebugPermissionsRequester().requestDebugPermissions(aLambdaS36S1110000_11.s0);
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11((Context) aLambdaS36S1110000_11.l1, 622);
        return chainRequestDebugPermissions.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.tmatest.TmaTestManager$useDebugPlugin$1$invoke$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).map(new ALambdaS948S0100000_11((Context) aLambdaS36S1110000_11.l1, 623));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) throws JSONException, ReqParamError {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C487390IxC c487390IxC = (C487390IxC) param.data;
        if (c487390IxC != null) {
            if (!aLambdaS36S1110000_11.z2 || AwemeCloudRequester.LIZLLL == AwemeCloudConstant$RefreshStatus.LoginFromInner) {
                LinkedBlockingQueue<C1C5L> linkedBlockingQueue = AwemeCloudRequester.LIZJ;
                AwemeCloudRequester.LIZLLL = AwemeCloudConstant$RefreshStatus.ReadyToSaveSid;
                String appIdParam = ((AwemeCloudRequester) aLambdaS36S1110000_11.l1).getAppIdParam();
                JSONObject jSONObject = new JSONObject();
                String str = aLambdaS36S1110000_11.s0;
                jSONObject.putOpt("sid", c487390IxC.LIZ.LIZ);
                jSONObject.putOpt("expiredTime", Long.valueOf(c487390IxC.LIZ.LIZIZ));
                jSONObject.putOpt("isAnonymous", Boolean.valueOf(StringsKt__StringsKt.isBlank(str)));
                InnerHostProcessBridge.saveSidJson(appIdParam, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                AwemeCloudConstant$ResultType awemeCloudConstant$ResultType = AwemeCloudConstant$ResultType.Success;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("sid", c487390IxC.LIZ.LIZ);
                C487430IxG.LIZ(awemeCloudConstant$ResultType, "cloudCode2Session success", null, jSONObject2, 4);
            }
        } else {
            AwemeCloudRequester.LJ((AwemeCloudRequester) aLambdaS36S1110000_11.l1, AwemeCloudConstant$ResultType.LoginFail, param.errInfo);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (AwemeCloudRequester.LIZLLL == AwemeCloudConstant$RefreshStatus.RefreshFromInner) {
            C487340Ix7 c487340Ix7 = (C487340Ix7) param.data;
            if (c487340Ix7 != null) {
                LinkedBlockingQueue<C1C5L> linkedBlockingQueue = AwemeCloudRequester.LIZJ;
                AwemeCloudRequester.LIZLLL = AwemeCloudConstant$RefreshStatus.ReadyToSaveSid;
                String str = aLambdaS36S1110000_11.s0;
                JSONObject jSONObject = new JSONObject();
                boolean z = aLambdaS36S1110000_11.z2;
                jSONObject.putOpt("sid", c487340Ix7.LIZ.LIZ);
                jSONObject.putOpt("expiredTime", Long.valueOf(c487340Ix7.LIZ.LIZIZ));
                jSONObject.putOpt("isAnonymous", Boolean.valueOf(z));
                InnerHostProcessBridge.saveSidJson(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                AwemeCloudConstant$ResultType awemeCloudConstant$ResultType = AwemeCloudConstant$ResultType.Success;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("sid", c487340Ix7.LIZ.LIZ);
                C487430IxG.LIZ(awemeCloudConstant$ResultType, "refresh success", null, jSONObject2, 4);
            } else {
                ErrorInfo errorInfo = param.errInfo;
                if (errorInfo.errCode != 13005) {
                    BdpLogger.i("AwemeCloudRequester", "server sid not exist");
                    UserInfoRequester userInfoRequester = new UserInfoRequester(((AwemeCloudRequester) aLambdaS36S1110000_11.l1).LIZ);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C486970IwW c486970IwW = new C486970IwW();
                    boolean z2 = aLambdaS36S1110000_11.z2;
                    AwemeCloudRequester awemeCloudRequester = (AwemeCloudRequester) aLambdaS36S1110000_11.l1;
                    if (!z2) {
                        c486970IwW.LIZ = ((HostInfoService) awemeCloudRequester.LIZ.getService(HostInfoService.class)).getHostAppUserInfo().getSessionId();
                    }
                    userInfoRequester.LJIIIIZZ(jCurrentTimeMillis, c486970IwW, false).map(new ALambdaS587S0200000_11((AwemeCloudRequester) aLambdaS36S1110000_11.l1, (AwemeCloudRequester) param, (NetResult<C487340Ix7>) 65)).start();
                } else {
                    AwemeCloudRequester.LJ((AwemeCloudRequester) aLambdaS36S1110000_11.l1, AwemeCloudConstant$ResultType.RefreshSidFail, errorInfo);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) throws JSONException, ReqParamError {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        Cloudcode2sessionModel cloudcode2sessionModel = (Cloudcode2sessionModel) param.data;
        if (cloudcode2sessionModel != null) {
            if (!aLambdaS36S1110000_11.z2 || com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZJ == com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshStatus.LoginFromInner) {
                com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZJ = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshStatus.ReadyToSaveSid;
                String appIdParam = ((com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS36S1110000_11.l1).getAppIdParam();
                JSONObject jSONObject = new JSONObject();
                String str = aLambdaS36S1110000_11.s0;
                jSONObject.putOpt("sid", cloudcode2sessionModel.data.sid);
                jSONObject.putOpt("expiredTime", Long.valueOf(cloudcode2sessionModel.data.expirein));
                jSONObject.putOpt("isAnonymous", Boolean.valueOf(StringsKt__StringsKt.isBlank(str)));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
                if (!TextUtils.isEmpty(appIdParam)) {
                    BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483510Iqw(appIdParam, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                }
                com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType awemeCloudConstant$ResultType = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.Success;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("sid", cloudcode2sessionModel.data.sid);
                C487440IxH.LIZ(awemeCloudConstant$ResultType, "cloudCode2Session success", null, jSONObject2, 4);
            }
        } else {
            com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester = (com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS36S1110000_11.l1;
            com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType awemeCloudConstant$ResultType2 = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.LoginFail;
            ErrorInfo errorInfo = param.errInfo;
            awemeCloudRequester.getClass();
            com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZIZ(awemeCloudConstant$ResultType2, errorInfo);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZJ == com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshStatus.RefreshFromInner) {
            RefreshSidModel refreshSidModel = (RefreshSidModel) param.data;
            if (refreshSidModel != null) {
                com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZJ = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshStatus.ReadyToSaveSid;
                String str = aLambdaS36S1110000_11.s0;
                JSONObject jSONObject = new JSONObject();
                boolean z = aLambdaS36S1110000_11.z2;
                jSONObject.putOpt("sid", refreshSidModel.data.sid);
                jSONObject.putOpt("expiredTime", Long.valueOf(refreshSidModel.data.expirein));
                jSONObject.putOpt("isAnonymous", Boolean.valueOf(z));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
                if (!TextUtils.isEmpty(str)) {
                    BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483510Iqw(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                }
                com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType awemeCloudConstant$ResultType = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.Success;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("sid", refreshSidModel.data.sid);
                C487440IxH.LIZ(awemeCloudConstant$ResultType, "refresh success", null, jSONObject2, 4);
            } else {
                ErrorInfo errorInfo = param.errInfo;
                if (errorInfo.errCode != 13005) {
                    BdpLogger.i("AwemeCloudRequester", "server sid not exist");
                    com.minigame.merge.miniapp.manager.UserInfoRequester userInfoRequester = new com.minigame.merge.miniapp.manager.UserInfoRequester(((AbsAwemeCloudRequester) ((com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS36S1110000_11.l1)).appContext);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LoginMiniAppParams loginMiniAppParams = new LoginMiniAppParams();
                    boolean z2 = aLambdaS36S1110000_11.z2;
                    com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester = (com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS36S1110000_11.l1;
                    if (!z2) {
                        loginMiniAppParams.headerXTmaHostSessionid = ((HostInfoService) ((AbsAwemeCloudRequester) awemeCloudRequester).appContext.getService(HostInfoService.class)).getHostAppUserInfo().getSessionId();
                    }
                    userInfoRequester.LIZLLL(jCurrentTimeMillis, loginMiniAppParams).map(new ALambdaS587S0200000_11((com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS36S1110000_11.l1, (com.minigame.merge.interactgame.cloud.AwemeCloudRequester) param, (NetResult<RefreshSidModel>) 154)).start();
                } else {
                    com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester2 = (com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS36S1110000_11.l1;
                    com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType awemeCloudConstant$ResultType2 = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.RefreshSidFail;
                    awemeCloudRequester2.getClass();
                    com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZIZ(awemeCloudConstant$ResultType2, errorInfo);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) {
        String extend;
        Object next;
        PathConfig pathConfig;
        Flow join = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        if (!aLambdaS36S1110000_11.z2 && (pathConfig = appConfig.getPathConfig(aLambdaS36S1110000_11.s0)) != null) {
            extend = pathConfig.getExtend();
        } else {
            extend = null;
        }
        if (extend != null && extend.length() != 0) {
            MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS36S1110000_11.l1;
            MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
            String pagePath = AppConfigParser.getPagePath(extend);
            Chain<AppConfig> chainLoadAppConfig = miniAppFileDao.loadAppConfig(pagePath);
            chainLoadAppConfig.trace("mini app source loadPathFrameJsList");
            return chainLoadAppConfig.join(new ALambdaS36S1110000_11(true, pagePath, miniAppFileDao, 0));
        }
        PluginManager.PluginEntry pluginEntryLJIILJJIL = ((MiniAppFileDao) aLambdaS36S1110000_11.l1).metaInfo.LJIILJJIL(aLambdaS36S1110000_11.s0);
        if (pluginEntryLJIILJJIL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pluginEntryLJIILJJIL.path);
            sb.append("-frame.js");
            C471770IVg[] c471770IVgArr = {new C471770IVg(true, StringBuilderCache.release(sb))};
            MiniAppSources miniAppSources2 = MiniAppSources.INSTANCE;
            String str = pluginEntryLJIILJJIL.id;
            PluginContext pluginContextLJIIIZ = ((MiniAppFileDao) aLambdaS36S1110000_11.l1).metaInfo.LJIIIZ();
            miniAppSources2.getClass();
            return MiniAppSources.LJ(str, pluginContextLJIIIZ, c471770IVgArr).map(new ALambdaS180S1200000_11(extend, pluginEntryLJIILJJIL, c471770IVgArr, 16));
        }
        String pluginName = PluginFileManager.getPluginName(aLambdaS36S1110000_11.s0);
        if (pluginName != null) {
            return PluginSources.loadFileDaoAndCached(((MiniAppFileDao) aLambdaS36S1110000_11.l1).LIZ, pluginName, TriggerType.normal).join(new ALambdaS142S1000000_11(aLambdaS36S1110000_11.s0, 8));
        }
        List<MiniAppPkgInfo> pkgList = ((MiniAppFileDao) aLambdaS36S1110000_11.l1).metaInfo.getPkgList();
        String str2 = aLambdaS36S1110000_11.s0;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : pkgList) {
            if (StringsKt__StringsJVMKt.startsWith$default(str2, ((MiniAppPkgInfo) obj3).root, false, 2, null)) {
                arrayList.add(obj3);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int length = ((MiniAppPkgInfo) next).root.length();
                do {
                    Object next2 = it.next();
                    int length2 = ((MiniAppPkgInfo) next2).root.length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        }
        miniAppPkgInfo = (MiniAppPkgInfo) next;
        if (miniAppPkgInfo == null) {
            for (MiniAppPkgInfo miniAppPkgInfo : ((MiniAppFileDao) aLambdaS36S1110000_11.l1).metaInfo.getPkgList()) {
                if (miniAppPkgInfo.isMain) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        String str3 = aLambdaS36S1110000_11.s0 + "-frame.js";
        PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS36S1110000_11.l1).getPkgReaderAndCached(miniAppPkgInfo);
        if (BdpTrace.ENABLE) {
            BdpTrace.appendTrace("read pageFrame:" + str3, null);
        }
        return pkgReaderAndCached.loadFileData(str3).map(new ALambdaS85S2100000_11(str3, aLambdaS36S1110000_11.s0, (MiniAppFileDao) aLambdaS36S1110000_11.l1, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS36S1110000_11 aLambdaS36S1110000_11, Object obj, Object obj2) {
        int iLIZIZ;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String appId = HostAppInfoUtil.getInstance().getAppId();
        String deviceId = HostAppInfoUtil.getInstance().getDeviceId();
        C483410Iqm.LIZ().getClass();
        String string = Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/new_user/check").buildUpon().appendQueryParameter(Constants.APP_ID, aLambdaS36S1110000_11.s0).appendQueryParameter("device_id", deviceId).appendQueryParameter("aid", appId).appendQueryParameter("check_and_set", String.valueOf(aLambdaS36S1110000_11.z2)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.appendQueryParam…      .build().toString()");
        BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        BdpNetResponse bdpNetResponse = companion.with(hostApplication).get(((ProtectNewUserForAd) aLambdaS36S1110000_11.l1).LIZ, string, BdpFromSource.merge, MapsKt__MapsKt.emptyMap(), 5000L);
        if (bdpNetResponse.isSuccessful()) {
            JSONObject jSONObjectOptJSONObject = new JSONObject(bdpNetResponse.stringBody()).optJSONObject("data");
            boolean zBooleanValue = false;
            if (jSONObjectOptJSONObject != null) {
                Boolean boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("new_user"));
                boolean z = aLambdaS36S1110000_11.z2;
                boolValueOf.booleanValue();
                if (!z) {
                    ProtectNewUserForAd protectNewUserForAd = (ProtectNewUserForAd) aLambdaS36S1110000_11.l1;
                    String str = aLambdaS36S1110000_11.s0;
                    if (boolValueOf.booleanValue()) {
                        protectNewUserForAd.getClass();
                        HostAppInfoUtil.getHostApplication();
                        iLIZIZ = C485420Iu1.LIZIZ(0, GameSettings.BDP_GAME_AD_CONFIG, GameSettings.BdpGameAdConfig.NEW_USER_PROTECT_TIME);
                    } else {
                        iLIZIZ = 0;
                    }
                    String str2 = protectNewUserForAd.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkOrSetOldUser appId:");
                    sb.append(str);
                    sb.append(" set protect time:");
                    sb.append(iLIZIZ);
                    sb.append(' ');
                    BdpLogger.d(str2, StringBuilderCache.release(sb));
                    C0JRY.LIZ().edit().putInt(ProtectNewUserForAd.LIZIZ(str), iLIZIZ).apply();
                    zBooleanValue = boolValueOf.booleanValue();
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x010b, code lost:
    
        if (r1.exists() != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS36S1110000_11 r11, java.lang.Object r12, java.lang.Object r13) throws com.bytedance.bdp.appbase.chain.Event, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S1110000_11.invoke$6(kotlin.jvm.internal.ALambdaS36S1110000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(boolean z, com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester, String str, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.l1 = awemeCloudRequester;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(boolean z, String str, Context context, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(boolean z, AwemeCloudRequester awemeCloudRequester, String str, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.l1 = awemeCloudRequester;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(boolean z, String str, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(String str, boolean z, ProtectNewUserForAd protectNewUserForAd, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = protectNewUserForAd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(String str, AwemeCloudRequester awemeCloudRequester, boolean z, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = awemeCloudRequester;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(String str, TMARuntime tMARuntime, boolean z, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = tMARuntime;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1110000_11(String str, com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester, boolean z, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = awemeCloudRequester;
        this.z2 = z;
    }
}
