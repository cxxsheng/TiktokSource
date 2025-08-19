package kotlin.jvm.internal;

import X.C473940IbV;
import X.C474470IcM;
import X.C474480IcN;
import X.C474490IcO;
import X.C474520IcR;
import android.content.Context;
import android.os.SystemClock;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService;
import com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.bytedance.bdp.app.miniapp.core.MiniAppStartUpManager;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.minigame.merge.miniapp.prefetch.PreTTRequestManager;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.SafeBundle;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.view.webcore.NestWebView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public class ALambdaS50S0310000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(FeatureCenterServiceImpl featureCenterServiceImpl, MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l2 = featureCenterServiceImpl;
        this.l0 = miniAppContext;
        this.l1 = appbrandSinglePage;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(PkgReader pkgReader, BdpAppContext bdpAppContext, SchemaInfo schemaInfo, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l1 = pkgReader;
        this.l0 = bdpAppContext;
        this.l2 = schemaInfo;
        this.z3 = z;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((FeatureCenterServiceImpl) aLambdaS50S0310000_11.l2).getScriptFeature((MiniAppContext) aLambdaS50S0310000_11.l0, (AppbrandSinglePage) aLambdaS50S0310000_11.l1, "document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0].innerHTML", new ValueCallback() { // from class: X.0Icz
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object html) {
                PuppetValue<String> puppetValue = puppetValueSuspendChain;
                Intrinsics.checkNotNullExpressionValue(html, "html");
                puppetValue.resume(html);
            }
        }, aLambdaS50S0310000_11.z3);
        return (String) puppetValueSuspendChain.suspend(3L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        List preloadPkgList = (List) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(preloadPkgList, "preloadPkgList");
        if (!aLambdaS50S0310000_11.z3 && !InteractionSdkKt.openGameUseInteractionSdk((SchemaInfo) aLambdaS50S0310000_11.l2)) {
            ArrayList arrayList = (ArrayList) aLambdaS50S0310000_11.l1;
            T t2 = ((Ref.ObjectRef) aLambdaS50S0310000_11.l0).element;
            Intrinsics.checkNotNull(t2);
            arrayList.addAll(CollectionsKt___CollectionsKt.subtract(((MiniAppFileDao) t2).metaInfo.getPkgList(), CollectionsKt___CollectionsKt.toSet(preloadPkgList)));
        }
        return preloadPkgList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            byte[] fileData = ((PkgReader) aLambdaS50S0310000_11.l1).getFileData("app-config.json");
            if (fileData != null) {
                PreTTRequestManager preTTRequestManager = PreTTRequestManager.LIZ;
                BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS50S0310000_11.l0;
                SchemaInfo schemaInfo = (SchemaInfo) aLambdaS50S0310000_11.l2;
                String str = new String(fileData, Charsets.UTF_8);
                boolean z = aLambdaS50S0310000_11.z3;
                preTTRequestManager.getClass();
                PreTTRequestManager.LJ(bdpAppContext, schemaInfo, str, z);
            }
            return Unit.INSTANCE;
        }
        throw exc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (aLambdaS50S0310000_11.z3) {
            return Chain.Companion.simple(null);
        }
        return ((NestWebView) aLambdaS50S0310000_11.l2).triggerPageFrameReady(((PageRouteParams) aLambdaS50S0310000_11.l1).getPath(), (MiniAppFileDao) aLambdaS50S0310000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) {
        String routeId;
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        if (aLambdaS50S0310000_11.z3) {
            Lazy lazy = MiniAppStartUpManager.LIZIZ;
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS50S0310000_11.l2;
            MiniAppLaunchConfig miniAppLaunchConfig = (MiniAppLaunchConfig) aLambdaS50S0310000_11.l0;
            LaunchInfo launchInfo = (LaunchInfo) aLambdaS50S0310000_11.l1;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#ipcLaunch appId=");
            sb.append(schemaInfo.getAppId());
            sb.append(" routeId=");
            BdpStartUpParam startUpParam = miniAppLaunchConfig.getStartUpParam();
            if (startUpParam != null) {
                routeId = startUpParam.getRouteId();
            } else {
                routeId = null;
            }
            sb.append(routeId);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("MiniAppStartUpManager", objArr);
            Chain<Object> chainCreate = Chain.Companion.create();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.priority(BdpTask.Priority.V_HIGH);
            builder.onOWN();
            chainCreate.postOnTask(builder);
            return chainCreate.map(new ALambdaS331S0300000_11(launchInfo, miniAppLaunchConfig, schemaInfo, 9));
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) throws MetaInvalidEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo metaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid((Context) aLambdaS50S0310000_11.l0, metaInfo);
        if (metaCheckMetaValid == null) {
            ?? miniAppFileDao = new MiniAppFileDao((Context) aLambdaS50S0310000_11.l0, metaInfo);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS50S0310000_11.l1;
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS50S0310000_11.l2;
            boolean z = aLambdaS50S0310000_11.z3;
            objectRef.element = miniAppFileDao;
            miniAppFileDao.schema = schemaInfo;
            if (z) {
                return miniAppFileDao.metaInfo.getPkgList();
            }
            String startPage = schemaInfo.getStartPage();
            if (startPage == null) {
                startPage = "";
            }
            return MiniAppSources.getPkgInfoDependByPageUrl(startPage, miniAppFileDao);
        }
        throw new MetaInvalidEvent(metaInfo, metaCheckMetaValid, "check meta is invalid", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        SafeBundle processExtra = MiniGameStartUpManager.INSTANCE.getProcessExtra();
        ((LaunchInfo) aLambdaS50S0310000_11.l1).getProcessMonitor().startMonitor(new ALambdaS895S0100000_11(processExtra, 40));
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS50S0310000_11.l0).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        safeBundleBuildIPCBundle.putBoolean("params_is_fold_devices", aLambdaS50S0310000_11.z3);
        safeBundleBuildIPCBundle.LIZLLL(processExtra);
        String result = ((MiniAppInnerIpcProvider) ((LaunchInfo) aLambdaS50S0310000_11.l1).getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).prepareLaunchPlugin((SchemaInfo) aLambdaS50S0310000_11.l2, safeBundleBuildIPCBundle, "launch");
        Intrinsics.checkNotNullExpressionValue(result, "result");
        if (StringsKt__StringsJVMKt.startsWith$default(result, "suc", false, 2, null)) {
            return Unit.INSTANCE;
        }
        throw new Event("preparePlugin failed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) {
        C474490IcO c474490IcO;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取imageX token: ");
        sb.append(netResult.errInfo.msg);
        BdpLogger.i("BdpImageXHelper", StringBuilderCache.release(sb));
        C474520IcR c474520IcR = (C474520IcR) netResult.data;
        if (c474520IcR != null && (c474490IcO = c474520IcR.LIZ) != null) {
            BdpLogger.i("BdpImageXHelper", "上传截图文件到imageX");
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("service_id", C473940IbV.LIZ((TTCode) aLambdaS50S0310000_11.l1, c474490IcO.LIZJ)), TuplesKt.to("access_key_id", C473940IbV.LIZ((TTCode) aLambdaS50S0310000_11.l1, c474490IcO.LIZ)), TuplesKt.to("session_token", C473940IbV.LIZ((TTCode) aLambdaS50S0310000_11.l1, c474490IcO.LIZLLL)), TuplesKt.to("secret_access_key", C473940IbV.LIZ((TTCode) aLambdaS50S0310000_11.l1, c474490IcO.LIZIZ)));
            BdpAppImageUploadService bdpAppImageUploadService = (BdpAppImageUploadService) BdpManager.getInst().getService(BdpAppImageUploadService.class);
            final File file = (File) aLambdaS50S0310000_11.l0;
            final boolean z = aLambdaS50S0310000_11.z3;
            final BdpHostImageXUploadListener bdpHostImageXUploadListener = (BdpHostImageXUploadListener) aLambdaS50S0310000_11.l2;
            bdpAppImageUploadService.uploadImageByImageX(mapMapOf, file, new BdpHostImageXUploadListener() { // from class: X.0H4v
                @Override // com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener
                public final void onResult(boolean z2, String str, String str2, Map<String, ? extends Object> map2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("截图上传结果: ");
                    sb2.append(z2);
                    sb2.append(" (");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(str2);
                    sb2.append(')');
                    BdpLogger.i("BdpImageXHelper", StringBuilderCache.release(sb2));
                    if (z && file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    bdpHostImageXUploadListener.onResult(z2, str, str2, map2);
                }
            });
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("imageX鉴权异常: ");
            sb2.append(netResult.errInfo);
            sb2.append('.');
            BdpLogger.e("BdpImageXHelper", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(pair, "pair");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) pair.getFirst();
        Object second = pair.getSecond();
        String str = "";
        if (((AppLaunchScheduler) aLambdaS50S0310000_11.l2).LJ() != null) {
            AbsPkgSource absPkgSource = (AbsPkgSource) aLambdaS50S0310000_11.l0;
            String strLJ = ((AppLaunchScheduler) aLambdaS50S0310000_11.l2).LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            absPkgSource.loadPluginFileDaoAndConfig(strLJ).map(new ALambdaS948S0100000_11((AppLaunchScheduler) aLambdaS50S0310000_11.l2, 77)).start();
        }
        if (!miniAppFileDao.metaInfo.LJIIJJI()) {
            if (!miniAppFileDao.metaInfo.LJII().isEmpty()) {
                Lazy lazy = BdpAnnieConfig.LIZ;
                if (BdpAnnieConfig.LIZ(((SchemaInfo) aLambdaS50S0310000_11.l1).getAppId())) {
                    ((JsRuntimeService) ((AppLaunchScheduler) aLambdaS50S0310000_11.l2).LIZ.getService(JsRuntimeService.class)).loadJsRuntime().start();
                    BdpTask.Builder builder = new BdpTask.Builder();
                    builder.nonCancel();
                    builder.priority(BdpTask.Priority.V_HIGH);
                    builder.trace("observerStartAppServiceFinish start");
                    builder.runnable(new ALambdaS842S0100000_11((AppLaunchScheduler) aLambdaS50S0310000_11.l2, 34));
                    builder.start();
                    ((JscCoreService) ((AppLaunchScheduler) aLambdaS50S0310000_11.l2).LIZ.getService(JscCoreService.class)).loadStartAppLaunchTask().map(AFLambdaS424S0000000_11.get$arr$(20)).start();
                }
            }
            String startPage = ((SchemaInfo) aLambdaS50S0310000_11.l1).getStartPage();
            if (startPage != null) {
                str = startPage;
            }
            if (miniAppFileDao.metaInfo.LJIIL(str) && !aLambdaS50S0310000_11.z3) {
                ((StopLossService) ((AppLaunchScheduler) aLambdaS50S0310000_11.l2).LIZ.getService(StopLossService.class)).waitIfNeedShowStopLossPage(str, true, StopLossService.TriggerType.COLD).join(new ALambdaS109S1300000_11((SchemaInfo) aLambdaS50S0310000_11.l1, miniAppFileDao, (AppLaunchScheduler) aLambdaS50S0310000_11.l2, str, 1)).start();
            }
            return TuplesKt.to(miniAppFileDao.metaInfo, second);
        }
        throw new ErrorCodeEvent(ErrorCode.META.WEB_META_RENDER_TYPE_ERROR, "schema is web but meta is not", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS50S0310000_11 aLambdaS50S0310000_11, Object obj, Object obj2) throws BlankViewUtil.StopEvent {
        C474480IcN c474480IcN;
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取imageX token: ");
        sb.append(netResult.errInfo.msg);
        BdpLogger.i("BlankUtil", StringBuilderCache.release(sb));
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        C474470IcM c474470IcM = (C474470IcM) netResult.data;
        if (c474470IcM != null && (c474480IcN = c474470IcM.LIZ) != null) {
            BdpLogger.i("BlankUtil", "上传截图文件到imageX");
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            BlankViewUtil blankViewUtil = BlankViewUtil.INSTANCE;
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("service_id", blankViewUtil.decrypt((TTCode) aLambdaS50S0310000_11.l2, c474480IcN.LIZJ)), TuplesKt.to("access_key_id", blankViewUtil.decrypt((TTCode) aLambdaS50S0310000_11.l2, c474480IcN.LIZ)), TuplesKt.to("session_token", blankViewUtil.decrypt((TTCode) aLambdaS50S0310000_11.l2, c474480IcN.LIZLLL)), TuplesKt.to("secret_access_key", blankViewUtil.decrypt((TTCode) aLambdaS50S0310000_11.l2, c474480IcN.LIZIZ)));
            BdpAppStrategyService bdpAppStrategyService = (BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class);
            final File file = (File) aLambdaS50S0310000_11.l1;
            final boolean z = aLambdaS50S0310000_11.z3;
            final BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) aLambdaS50S0310000_11.l0;
            bdpAppStrategyService.uploadImageByImageX(mapMapOf, file, new com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener() { // from class: com.tt.miniapp.util.BlankViewUtil$uploadScreenshot$1$1
                @Override // com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener
                public void onResult(boolean z2, String str, String str2, Map<String, ? extends Object> map2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("截图上传结果: ");
                    sb2.append(z2);
                    sb2.append(" (");
                    sb2.append(str);
                    sb2.append(", ");
                    sb2.append(str2);
                    sb2.append(')');
                    BdpLogger.i("BlankUtil", StringBuilderCache.release(sb2));
                    if (z && file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    if (!z2) {
                        BlankViewUtil.DetectResult detectResult2 = detectResult;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(detectResult2.getErrMsg());
                        sb3.append("imageX upload fail: ");
                        sb3.append(str2);
                        sb3.append('.');
                        detectResult2.setErrMsg(StringBuilderCache.release(sb3));
                    }
                    detectResult.setImageUri(str);
                    detectResult.setUploadDuration(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    puppetValueSuspendChain.resume(detectResult);
                }
            });
            return (BlankViewUtil.DetectResult) puppetValueSuspendChain.suspend();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("imageX鉴权异常: ");
        sb2.append(netResult.errInfo);
        sb2.append('.');
        String strRelease = StringBuilderCache.release(sb2);
        BdpLogger.e("BlankUtil", strRelease);
        BlankViewUtil.DetectResult detectResult2 = (BlankViewUtil.DetectResult) aLambdaS50S0310000_11.l0;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(detectResult2.getErrMsg());
        sb3.append(strRelease);
        detectResult2.setErrMsg(StringBuilderCache.release(sb3));
        throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS50S0310000_11.l0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(BlankViewUtil.DetectResult detectResult, TTCode tTCode, File file, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = detectResult;
        this.l2 = tTCode;
        this.l1 = file;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0310000_11(Context context, Context context2, Ref.ObjectRef<MiniAppFileDao> objectRef, SchemaInfo schemaInfo, boolean z) {
        super(2);
        this.$t = z ? 1 : 0;
        this.l0 = context;
        this.l1 = context2;
        this.l2 = objectRef;
        this.z3 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0310000_11(boolean z, boolean z2, SchemaInfo schemaInfo, ArrayList<MiniAppPkgInfo> arrayList, Ref.ObjectRef<MiniAppFileDao> objectRef) {
        super(2);
        this.$t = objectRef;
        this.z3 = z;
        this.l2 = z2;
        this.l1 = schemaInfo;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(boolean z, NestWebView nestWebView, PageRouteParams pageRouteParams, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.z3 = z;
        this.l2 = nestWebView;
        this.l1 = pageRouteParams;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(boolean z, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, LaunchInfo launchInfo, int i) {
        super(2);
        this.$t = i;
        this.z3 = z;
        this.l2 = schemaInfo;
        this.l0 = miniAppLaunchConfig;
        this.l1 = launchInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(TTCode tTCode, File file, boolean z, BdpHostImageXUploadListener bdpHostImageXUploadListener, int i) {
        super(2);
        this.$t = i;
        this.l1 = tTCode;
        this.l0 = file;
        this.z3 = z;
        this.l2 = bdpHostImageXUploadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(AppLaunchScheduler appLaunchScheduler, AbsPkgSource absPkgSource, SchemaInfo schemaInfo, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l2 = appLaunchScheduler;
        this.l0 = absPkgSource;
        this.l1 = schemaInfo;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0310000_11(LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig, boolean z, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = launchInfo;
        this.l0 = miniAppLaunchConfig;
        this.z3 = z;
        this.l2 = schemaInfo;
    }
}
