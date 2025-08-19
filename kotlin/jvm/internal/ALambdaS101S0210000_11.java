package kotlin.jvm.internal;

import X.C0IZX;
import X.C0IZZ;
import X.C0J6U;
import X.C479230Ik2;
import X.C479260Ik5;
import X.C479900Il7;
import X.C479910Il8;
import X.C479920Il9;
import X.C479970IlE;
import X.C479980IlF;
import X.C479990IlG;
import X.C480980Imr;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.DiagnoseSettings;
import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.base.MiniGamePreloadAB;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.change.DdlTimeType;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.settings.data.MiniAppSettingsCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.tt.miniapp.view.webcore.NestWebView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS101S0210000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0210000_11(boolean z, Context context, TMGRuntime tMGRuntime, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.l0 = context;
        this.l1 = tMGRuntime;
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
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        ShareRequester shareRequester = (ShareRequester) aLambdaS101S0210000_11.l1;
        T t2 = ((Ref.ObjectRef) aLambdaS101S0210000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        Chain<NetResult<C479260Ik5>> chainLJFF = shareRequester.LJFF(new C479230Ik2((BdpMultipart) t2));
        final boolean z = aLambdaS101S0210000_11.z2;
        return chainLJFF.map(new Function2<Flow, NetResult<C479260Ik5>, NetResult<String>>() { // from class: com.bytedance.bdp.app.miniapp.se.share.ShareRequester$requestUploadImageFromUri$requestCn$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ NetResult<String> invoke(Flow flow, NetResult<C479260Ik5> netResult) {
                String str;
                Flow map = flow;
                NetResult<C479260Ik5> param = netResult;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(param, "param");
                C479260Ik5 c479260Ik5 = param.data;
                if (c479260Ik5 != null) {
                    if (z) {
                        str = c479260Ik5.LIZ.LIZIZ;
                    } else {
                        str = c479260Ik5.LIZ.LIZ;
                    }
                    return new NetResult<>(str, param.headers, param.errInfo);
                }
                return new NetResult<>(null, param.headers, param.errInfo);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) {
        PageRouteParams pageRouteParamsCreate;
        Flow map = (Flow) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) pair.getFirst();
        AppConfig appConfig = (AppConfig) pair.getSecond();
        String str = ((AppLaunchScheduler) aLambdaS101S0210000_11.l1).LJII((SchemaInfo) aLambdaS101S0210000_11.l0, appConfig).LIZIZ;
        if (aLambdaS101S0210000_11.z2) {
            PageRouteParams.Companion companion = PageRouteParams.Companion;
            RouteType.Launch launch = RouteType.Launch.INSTANCE;
            String str2 = ((AppLaunchScheduler) aLambdaS101S0210000_11.l1).LJFF;
            String lynxSchemaForTest = ((SchemaInfo) aLambdaS101S0210000_11.l0).getLynxSchemaForTest();
            Intrinsics.checkNotNull(lynxSchemaForTest);
            pageRouteParamsCreate = companion.create(launch, str, str2, lynxSchemaForTest);
        } else {
            pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.Launch.INSTANCE, str, ((AppLaunchScheduler) aLambdaS101S0210000_11.l1).LJFF, miniAppMetaInfo);
        }
        return TuplesKt.to(pageRouteParamsCreate, appConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C0J6U c0j6u = (C0J6U) param.data;
        if (c0j6u != null) {
            SimpleDataFetchListener simpleDataFetchListener = (SimpleDataFetchListener) aLambdaS101S0210000_11.l1;
            DataFetchResult.Companion companion = DataFetchResult.Companion;
            boolean z = aLambdaS101S0210000_11.z2;
            BdpUserInfo bdpUserInfo = (BdpUserInfo) aLambdaS101S0210000_11.l0;
            JSONObject jSONObject = c0j6u.LIZ;
            if (z && jSONObject != null) {
                jSONObject.put("userId", bdpUserInfo.userId);
                jSONObject.put("sessionId", bdpUserInfo.sessionId);
            }
            simpleDataFetchListener.onCompleted(companion.createOK(c0j6u));
        } else {
            ((SimpleDataFetchListener) aLambdaS101S0210000_11.l1).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        AccountService.ServerUserInfo serverUserInfo = (AccountService.ServerUserInfo) param.data;
        if (serverUserInfo != null) {
            SimpleDataFetchListener simpleDataFetchListener = (SimpleDataFetchListener) aLambdaS101S0210000_11.l1;
            DataFetchResult.Companion companion = DataFetchResult.Companion;
            boolean z = aLambdaS101S0210000_11.z2;
            BdpUserInfo bdpUserInfo = (BdpUserInfo) aLambdaS101S0210000_11.l0;
            JSONObject userInfo = serverUserInfo.getUserInfo();
            if (z && userInfo != null) {
                userInfo.put("userId", bdpUserInfo.userId);
                userInfo.put("sessionId", bdpUserInfo.sessionId);
            }
            simpleDataFetchListener.onCompleted(companion.createOK(serverUserInfo));
        } else {
            ((SimpleDataFetchListener) aLambdaS101S0210000_11.l1).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS101S0210000_11.z2 && MiniGamePreloadAB.LIZ()) {
            UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
            IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
            if (iBdpScGameService != null && iBdpScGameService.isPreloadUnityJsWrapper()) {
                ((BdpUnityGameSdkService) BdpManager.getInst().getService(BdpUnityGameSdkService.class)).preloadUnityJsCore((Context) aLambdaS101S0210000_11.l0, (TMGRuntime) aLambdaS101S0210000_11.l1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) {
        List<C479920Il9> list;
        boolean z;
        int iPostMain;
        C479910Il8 c479910Il8;
        Flow map = (Flow) obj;
        NetResult params = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(params, "params");
        C479900Il7 c479900Il7 = (C479900Il7) params.data;
        if (c479900Il7 != null && (c479910Il8 = c479900Il7.LIZ) != null) {
            list = c479910Il8.LIZ;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            BdpLogger.i("DebugSettingHelper", "request multi latest version success");
            iPostMain = BdpPool.postMain(new ALambdaS38S0310000_11((List) list, (List<C479920Il9>) aLambdaS101S0210000_11.l0, (DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS101S0210000_11.z2, (boolean) aLambdaS101S0210000_11.l1, (Context) 2));
        } else {
            BdpLogger.i("DebugSettingHelper", "request multi latest version fail");
            iPostMain = BdpPool.postMain(new ALambdaS78S0210000_11((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS101S0210000_11.l0, aLambdaS101S0210000_11.z2, (Context) aLambdaS101S0210000_11.l1, 4));
        }
        return Integer.valueOf(iPostMain);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) {
        List<C479980IlF> list;
        boolean z;
        int iPostMain;
        C479970IlE c479970IlE;
        Flow map = (Flow) obj;
        NetResult params = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(params, "params");
        C479990IlG c479990IlG = (C479990IlG) params.data;
        if (c479990IlG != null && (c479970IlE = c479990IlG.LIZ) != null) {
            list = c479970IlE.LIZ;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            BdpLogger.i("DebugSettingHelper", "request multi latest version success");
            iPostMain = BdpPool.postMain(new ALambdaS38S0310000_11((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS101S0210000_11.l0, (DebugSettingHelper.RequestMultiLatestVersionCallback) list, (List<C479980IlF>) aLambdaS101S0210000_11.z2, (boolean) aLambdaS101S0210000_11.l1, (Context) 3));
        } else {
            BdpLogger.i("DebugSettingHelper", "request multi latest version fail");
            iPostMain = BdpPool.postMain(new ALambdaS78S0210000_11((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS101S0210000_11.l0, aLambdaS101S0210000_11.z2, (Context) aLambdaS101S0210000_11.l1, 5));
        }
        return Integer.valueOf(iPostMain);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS101S0210000_11 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "permissionId"
            int r3 = r6.optInt(r0)
            java.lang.Object r0 = r4.l0
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            if (r0 != r3) goto L25
            java.lang.Object r0 = r4.l1
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            r0.put(r6)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            boolean r0 = r4.z2
            if (r0 != 0) goto L61
            java.util.List r1 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions.getRecordAccessPermissions()
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L3f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r1.next()
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = (com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission) r0
            int r0 = r0.getPermissionId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.add(r0)
            goto L3f
        L57:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L25
        L61:
            java.lang.Object r0 = r4.l1
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            r0.put(r6)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS101S0210000_11.invoke$9(kotlin.jvm.internal.ALambdaS101S0210000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        PageRouteParams pageRouteParamsCreate;
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
        if (miniAppMetaInfo.LJIIJJI()) {
            MiniAppMetaInfo miniAppMetaInfo2 = fileDao.metaInfo;
            String startPage = ((SchemaInfo) aLambdaS101S0210000_11.l0).getStartPage();
            if (startPage == null) {
                startPage = (String) miniAppMetaInfo2.LJJIJIIJIL.getValue();
            } else {
                miniAppMetaInfo2.getClass();
                if (!miniAppMetaInfo2.LJII().containsKey(AppConfigParser.getPagePath(startPage))) {
                    startPage = (String) miniAppMetaInfo2.LJJIJIIJIL.getValue();
                }
            }
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS101S0210000_11.l0;
            MiniAppMetaInfo meta = fileDao.metaInfo;
            MiniAppContext bdpAppContext = ((AppLaunchScheduler) aLambdaS101S0210000_11.l1).LIZ;
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
            Intrinsics.checkNotNullParameter(meta, "meta");
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            C0IZX c0izxLIZJ = C0IZZ.LIZJ(RenderType.ANNIE);
            if (c0izxLIZJ != null) {
                c0izxLIZJ.LIZJ(schemaInfo, meta, bdpAppContext);
            }
            AppConfig appConfig = fileDao.getAppConfig();
            if (appConfig == null) {
                appConfig = AppConfigParser.LJ(miniAppMetaInfo);
                fileDao.LIZIZ = appConfig;
            }
            if (aLambdaS101S0210000_11.z2) {
                PageRouteParams.Companion companion = PageRouteParams.Companion;
                RouteType.Launch launch = RouteType.Launch.INSTANCE;
                String str = ((AppLaunchScheduler) aLambdaS101S0210000_11.l1).LJFF;
                String lynxSchemaForTest = ((SchemaInfo) aLambdaS101S0210000_11.l0).getLynxSchemaForTest();
                Intrinsics.checkNotNull(lynxSchemaForTest);
                pageRouteParamsCreate = companion.create(launch, startPage, str, lynxSchemaForTest);
            } else {
                pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.Launch.INSTANCE, startPage, ((AppLaunchScheduler) aLambdaS101S0210000_11.l1).LJFF, miniAppMetaInfo);
            }
            return TuplesKt.to(pageRouteParamsCreate, appConfig);
        }
        BdpLogger.e("AbsLaunchScheduler", "meta render_type is not annie");
        throw new ErrorCodeEvent(ErrorCode.META.LYNX_META_RENDER_TYPE_ERROR, "schema is annie but meta is not", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) throws UnityWebGLErrorEvent {
        Object objRemove;
        Flow join = (Flow) obj;
        List<UnityWebGLResComm.DownloadFileTask> it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Object> upDownloadedFileWithLock = ((UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1).setUpDownloadedFileWithLock(it);
        String str = null;
        if (upDownloadedFileWithLock != null) {
            objRemove = upDownloadedFileWithLock.remove("result");
        } else {
            objRemove = null;
        }
        if (objRemove instanceof String) {
            str = (String) objRemove;
        }
        if (upDownloadedFileWithLock != null) {
            Map map = (Map) aLambdaS101S0210000_11.l0;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(upDownloadedFileWithLock.size()));
            Iterator<T> it2 = upDownloadedFileWithLock.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), map.put(entry.getKey(), entry.getValue()));
            }
        }
        if (TextUtils.isEmpty(str)) {
            if (!aLambdaS101S0210000_11.z2) {
                Context applicationContext = ((UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1).context.getApplicationContext();
                StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
                if (ZipUtils.unzipDefaultPkg(applicationContext, "sc-default-pkg-3001.zip", starkWebGLPaths.getJsCoreDir())) {
                    MiniGameLaunchViewService miniGameLaunchViewService = ((UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1).loadingView;
                    if (miniGameLaunchViewService != null) {
                        miniGameLaunchViewService.updateGameLoadProgress(WebGlGameLoadingState.UN_ZIP_SUCCESS.getProgress());
                    }
                    String strLIZIZ = C480980Imr.LIZIZ(starkWebGLPaths.getJsCoreDir(), "index.js");
                    StarkWebGLPackage starkWebGLPackage = ((UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1).webglPackage;
                    Intrinsics.checkNotNull(starkWebGLPackage);
                    starkWebGLPackage.setUsingPackageUrl(Boolean.FALSE);
                    ((UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1).setupWebGLEntryPath(strLIZIZ);
                    String str2 = UnityGameWebGLLauncher.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unZip cost use fallback jsCore: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    BdpLogger.i(str2, StringBuilderCache.release(sb));
                    return Chain.Companion.simple(it);
                }
                throw new UnityWebGLErrorEvent("WebGL：local package invalid", LaunchSchedulerListener.UCResult.WebGLRuntimeLibsInvalid);
            }
            String str3 = UnityGameWebGLLauncher.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unZip cost: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            BdpLogger.i(str3, StringBuilderCache.release(sb2));
            UnityGameWebGLLauncher unityGameWebGLLauncher = (UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1;
            if (unityGameWebGLLauncher.enablePreloadFence && !unityGameWebGLLauncher.isPreloadPkg()) {
                final String str4 = ((UnityGameWebGLLauncher) aLambdaS101S0210000_11.l1).appId;
                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Ic2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("notifyUnityGameAlreadyLoaded: ");
                            sb3.append(str4);
                            BdpLogger.i("HostProcessBridge", StringBuilderCache.release(sb3));
                            C485620IuL.LIZLLL().notifyUnityGameAlreadyLoaded(str4);
                        } catch (IpcException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.HostProcessBridge$18", "ru", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                            BdpLogger.e("HostProcessBridge", "notifyUnityGameAlreadyLoaded ipc fail", e);
                        }
                    }
                });
            }
            return Chain.Companion.simple(it);
        }
        String str5 = UnityGameWebGLLauncher.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unzip package error: ");
        sb3.append(str);
        BdpLogger.e(str5, StringBuilderCache.release(sb3));
        Intrinsics.checkNotNull(str);
        throw new UnityWebGLErrorEvent(str, LaunchSchedulerListener.UCResult.WebGLPackageUnzipFailed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS101S0210000_11 aLambdaS101S0210000_11, Object obj, Object obj2) throws JSONException {
        String str;
        boolean z;
        JSONObject settingsNonNull;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        JSONObject jSONObject = new JSONObject();
        NestWebView nestWebView = (NestWebView) aLambdaS101S0210000_11.l1;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS101S0210000_11.l0;
        boolean z2 = aLambdaS101S0210000_11.z2;
        jSONObject.put("whiteList", nestWebView.getApiWhiteList());
        jSONObject.put("whiteListFull", nestWebView.getApiWhiteListFull());
        jSONObject.put("breakingChangeConfig", nestWebView.getBreakingChangeConfig());
        jSONObject.put(DdlTimeType.versionCode, nestWebView.getVersionCode());
        jSONObject.put("currentTimeStamp", nestWebView.getLastMetaUpdateTimeStamp());
        jSONObject.put("registerTimeStamp", nestWebView.getRegisterTimeStamp());
        jSONObject.put("isTrial", nestWebView.isTrial());
        jSONObject.put("isTrialAvailable", nestWebView.isTrialAvailable());
        jSONObject.put("trialBlockList", nestWebView.getTrialBlockList());
        jSONObject.put("useWebVideo", nestWebView.isUseWebVideo());
        jSONObject.put("useWebLivePlayer", nestWebView.isUseWebLivePlayer());
        jSONObject.put("componentsRenderType", nestWebView.getComponentsRenderType());
        jSONObject.put("digType", ComponentConfig.Companion.getDigTypeByAppIdAndInitSandwich(miniAppFileDao.metaInfo.appId, nestWebView));
        jSONObject.put("isSandbox", nestWebView.isSandboxMode());
        jSONObject.put("trustLevel", nestWebView.getTrustLevel());
        jSONObject.put("bizCustomXconfig", miniAppFileDao.metaInfo.bizCustomXconfig().getJsonValue());
        jSONObject.put("extensionInfo", miniAppFileDao.metaInfo.LJJIJIL.getValue());
        jSONObject.put("useIndustrySDK", miniAppFileDao.metaInfo.dependIndustrySdk);
        if (!z2) {
            jSONObject.put("extConfig", nestWebView.getExtConfig());
            jSONObject.put("appStartTime", nestWebView.getAppStartTime());
            jSONObject.put("appId", nestWebView.getAppId());
            jSONObject.put("mpVersion", nestWebView.getMpVersion());
            jSONObject.put("mpName", nestWebView.getMpName());
            JSONObject jSONObject2 = new JSONObject();
            for (XPluginPkgInfo xPluginPkgInfo : miniAppFileDao.metaInfo.LJI()) {
                jSONObject2.put(xPluginPkgInfo.LIZ().id, xPluginPkgInfo.LIZ().version);
            }
            jSONObject.put("dependPlugins", jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        NestWebView nestWebView2 = (NestWebView) aLambdaS101S0210000_11.l1;
        boolean z3 = aLambdaS101S0210000_11.z2;
        if (nestWebView2.isRemoteDebug() || nestWebView2.isTestServerTask()) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("mode", "replay");
            jSONObject3.put("autoTestConfig", jSONObject4);
        }
        if (!z3) {
            jSONObject3.put("debug", nestWebView2.getDebug());
            if (JsEngine.type == JsEngine.Type.V8) {
                z = true;
            } else {
                z = false;
            }
            jSONObject3.put("isArrayBufferSupport", z);
            jSONObject3.put("trace", nestWebView2.getTrace());
            jSONObject3.put("audits", false);
            if (BdpEnvVarUtils.isInjectOpt()) {
                settingsNonNull = MiniAppSettingsCache.get().getTmaDynamicConfig();
                Intrinsics.checkNotNullExpressionValue(settingsNonNull, "{\n                      …                        }");
            } else {
                settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.TT_TMA_DYNAMIC_CONFIG});
            }
            jSONObject3.put("tmaDynamicConfig", settingsNonNull);
        }
        if (DiagnoseSettings.getEnable()) {
            jSONObject3.put("logDebugMode", DiagnoseSettings.logDebugMode(nestWebView2.getAppId()));
        }
        JSONObject jSONObject5 = new JSONObject();
        JSONObject dynamicResourcesAllocation = ((MiniAppFileDao) aLambdaS101S0210000_11.l0).metaInfo.getDynamicResourcesAllocation();
        if (dynamicResourcesAllocation != null) {
            JsonUtils.Companion.safePutObj(jSONObject5, "dynamicResourcesAllocation", dynamicResourcesAllocation);
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("appInfo", jSONObject);
        jSONObject6.put("sdkInfo", jSONObject3);
        jSONObject6.put("xPluginInfo", jSONObject5);
        if (aLambdaS101S0210000_11.z2) {
            str = "onIndustrySDKReady";
        } else {
            str = "onAppWebviewReady";
        }
        return ((NestWebView) aLambdaS101S0210000_11.l1).evalJavascript(str, "ttJSBridge.subscribeHandler('" + str + "', " + jSONObject6 + ");", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0210000_11(ShareRequester shareRequester, ShareRequester shareRequester2, Ref.ObjectRef<BdpMultipart> objectRef, boolean z) {
        super(2);
        this.$t = z ? 1 : 0;
        this.l1 = shareRequester;
        this.l0 = shareRequester2;
        this.z2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0210000_11(SimpleDataFetchListener simpleDataFetchListener, SimpleDataFetchListener<C0J6U> simpleDataFetchListener2, boolean z, BdpUserInfo bdpUserInfo) {
        super(2);
        this.$t = bdpUserInfo;
        this.l1 = simpleDataFetchListener;
        this.z2 = simpleDataFetchListener2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0210000_11(AppLaunchScheduler appLaunchScheduler, SchemaInfo schemaInfo, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = schemaInfo;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S0210000_11(UnityGameWebGLLauncher unityGameWebGLLauncher, UnityGameWebGLLauncher unityGameWebGLLauncher2, boolean z, Map<String, Object> map) {
        super(2);
        this.$t = map;
        this.l1 = unityGameWebGLLauncher;
        this.z2 = unityGameWebGLLauncher2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0210000_11(DebugSettingHelper.RequestMultiLatestVersionCallback requestMultiLatestVersionCallback, boolean z, Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = requestMultiLatestVersionCallback;
        this.z2 = z;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0210000_11(SchemaInfo schemaInfo, AppLaunchScheduler appLaunchScheduler, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = schemaInfo;
        this.l1 = appLaunchScheduler;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0210000_11(Integer num, JSONArray jSONArray, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = num;
        this.l1 = jSONArray;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0210000_11(boolean z, NestWebView nestWebView, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.l1 = nestWebView;
        this.l0 = miniAppFileDao;
    }
}
