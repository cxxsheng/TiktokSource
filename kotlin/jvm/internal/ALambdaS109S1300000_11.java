package kotlin.jvm.internal;

import O.O;
import X.C0IZX;
import X.C0IZZ;
import X.C1516520pSR;
import X.C473130IaC;
import X.C477550IhK;
import X.C482860Ipt;
import X.C486640Ivz;
import X.InterfaceC471810IVk;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaLoader;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.BdpUnityGameSdkServiceImpl;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.lynx.jsbridge.JSModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.LynxContext;
import com.minigame.merge.miniapp.business.host.HostRelatedServiceImpl;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.jsbridge.DataBufferUtils;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.PdfEvalInfo;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.NonsupportEvent;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.notification.MiniAppNotificationManager;
import com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.preload.ChainPreloader;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.share.ScreenShotShareManager;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS109S1300000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(Application application, BaseBundleModel baseBundleModel, String str, PreloadEntryType preloadEntryType, int i) {
        super(2);
        this.$t = i;
        this.l2 = application;
        this.l1 = baseBundleModel;
        this.s0 = str;
        this.l3 = preloadEntryType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(Context context, SchemaInfo schemaInfo, TriggerType triggerType, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l2 = schemaInfo;
        this.l3 = triggerType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(SecurityCheckServiceImpl securityCheckServiceImpl, MiniAppContext miniAppContext, String str, AppbrandSinglePage appbrandSinglePage, int i) {
        super(2);
        this.$t = i;
        this.l3 = securityCheckServiceImpl;
        this.l1 = miniAppContext;
        this.s0 = str;
        this.l2 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(MiniAppFileDao miniAppFileDao, String str, JsWorker jsWorker, PreLaunchJsStatus preLaunchJsStatus, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.s0 = str;
        this.l3 = jsWorker;
        this.l2 = preLaunchJsStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S1300000_11(HostRelatedServiceImpl hostRelatedServiceImpl, HostRelatedServiceImpl hostRelatedServiceImpl2, Activity activity, String str, ExtendOperateListener<HostRelatedService.OpenUserProfileError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.l3 = hostRelatedServiceImpl;
        this.l1 = hostRelatedServiceImpl2;
        this.s0 = activity;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(AppbrandViewWindowBase appbrandViewWindowBase, BdpAppContext bdpAppContext, AppbrandSinglePage appbrandSinglePage, String str, int i) {
        super(2);
        this.$t = i;
        this.l3 = appbrandViewWindowBase;
        this.l1 = bdpAppContext;
        this.l2 = appbrandSinglePage;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(String str, BdpAppContext bdpAppContext, View view, BlankViewUtil.DetectResult detectResult, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = bdpAppContext;
        this.l3 = view;
        this.l2 = detectResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(String str, PreloadEntryType preloadEntryType, ExtraParams extraParams, Application application, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = preloadEntryType;
        this.l3 = extraParams;
        this.l1 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(String str, TMGRuntime tMGRuntime, BdpUnityGameSdkServiceImpl bdpUnityGameSdkServiceImpl, JsRuntime jsRuntime, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = tMGRuntime;
        this.l3 = bdpUnityGameSdkServiceImpl;
        this.l1 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S1300000_11(String str, String str2, JSONObject jSONObject, JsRuntime jsRuntime, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
        this.l3 = jSONObject;
        this.l2 = jsRuntime;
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
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws JSONException {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JsRuntime) aLambdaS109S1300000_11.l3).sendBufferDataToJsCore(DataBufferUtils.eventAndParamToByteArray(aLambdaS109S1300000_11.s0, (JSONObject) aLambdaS109S1300000_11.l1), null, (Function0) aLambdaS109S1300000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((SecurityCheckServiceImpl) aLambdaS109S1300000_11.l3).i.getWebviewUrl((MiniAppContext) aLambdaS109S1300000_11.l1, aLambdaS109S1300000_11.s0, (AppbrandSinglePage) aLambdaS109S1300000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS109S1300000_11.l3).sendCustomDialogEvent(2, aLambdaS109S1300000_11.s0, null);
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS109S1300000_11.l3).mobPopClickEvent((AppbrandSinglePage) aLambdaS109S1300000_11.l2, (CustomDialogBeforeUnloadConfig) aLambdaS109S1300000_11.l1, "cancel", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Rect rect = new Rect();
        ((AppbrandViewWindowBase) aLambdaS109S1300000_11.l3).getGlobalVisibleRect(rect);
        ScreenShotShareManager screenShotShareManager = ScreenShotShareManager.INSTANCE;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS109S1300000_11.l1;
        AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS109S1300000_11.l2;
        String data = aLambdaS109S1300000_11.s0;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return screenShotShareManager.generateScreenShotBitmap(bdpAppContext, appbrandSinglePage, data, rect);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS109S1300000_11.s0);
        sb.append(((AppbrandSinglePage) aLambdaS109S1300000_11.l3).getPageUrl());
        return ((FeatureCenterService) aLambdaS109S1300000_11.l2).getWebviewUrl((MiniAppContext) aLambdaS109S1300000_11.l1, StringBuilderCache.release(sb), (AppbrandSinglePage) aLambdaS109S1300000_11.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        return MiniAppMetaLoader.loadStartUpMeta((Context) aLambdaS109S1300000_11.l1, (SchemaInfo) aLambdaS109S1300000_11.l2, (TriggerType) aLambdaS109S1300000_11.l3).map(new ALambdaS180S1200000_11((Context) aLambdaS109S1300000_11.l1, (SchemaInfo) aLambdaS109S1300000_11.l2, aLambdaS109S1300000_11.s0, 12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        InterfaceC471810IVk interfaceC471810IVk = (InterfaceC471810IVk) aLambdaS109S1300000_11.l2;
        if (interfaceC471810IVk != null) {
            interfaceC471810IVk.onRefreshStart(aLambdaS109S1300000_11.s0);
        }
        return PluginMetaLoader.LIZ((Context) aLambdaS109S1300000_11.l1, aLambdaS109S1300000_11.s0, (TriggerType) aLambdaS109S1300000_11.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((JsRuntime) aLambdaS109S1300000_11.l3).exeJsFileIfNot(aLambdaS109S1300000_11.s0, (Long) aLambdaS109S1300000_11.l2, false, null).start();
        return Chain.Companion.create().waitIfAbsent(((JsRuntime.JsFileResult) aLambdaS109S1300000_11.l1).postResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (-1 == iIntValue) {
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS109S1300000_11.l2;
            MiniAppMetaInfo meta = ((MiniAppFileDao) aLambdaS109S1300000_11.l1).metaInfo;
            MiniAppContext bdpAppContext = ((AppLaunchScheduler) aLambdaS109S1300000_11.l3).LIZ;
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
            Intrinsics.checkNotNullParameter(meta, "meta");
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            C0IZX c0izxLIZJ = C0IZZ.LIZJ(RenderType.ANNIE);
            if (c0izxLIZJ != null) {
                c0izxLIZJ.LIZJ(schemaInfo, meta, bdpAppContext);
            }
            if (((Boolean) BdpAnnieConfig.LIZLLL.getValue()).booleanValue() || ((Boolean) BdpAnnieConfig.LJ.getValue()).booleanValue()) {
                String str = aLambdaS109S1300000_11.s0;
                MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS109S1300000_11.l1;
                AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS109S1300000_11.l3;
                C0IZZ.LIZIZ(str, miniAppFileDao, "", appLaunchScheduler.LIZ, appLaunchScheduler.LJFF);
            }
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws JSONException {
        DialogInterface dialogInterface = (DialogInterface) obj;
        CustomDialogContentData item = (CustomDialogContentData) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS109S1300000_11.l3).clearDialogBeforeUnloadConfig();
        AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl = (AlertBeforeUnloadConfigServiceImpl) aLambdaS109S1300000_11.l3;
        String str = aLambdaS109S1300000_11.s0;
        JSONObject jSONObject = new JSONObject();
        AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl2 = (AlertBeforeUnloadConfigServiceImpl) aLambdaS109S1300000_11.l3;
        try {
            jSONObject.putOpt("itemId", item.getId());
            jSONObject.putOpt("icon", item.getIcon());
            jSONObject.putOpt("desc", item.getDesc());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.AlertBeforeUnloadConfigServiceImpl$showCustomDialog$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(alertBeforeUnloadConfigServiceImpl2.TAG, "putOpt error", e);
        }
        alertBeforeUnloadConfigServiceImpl.sendCustomDialogEvent(5, str, jSONObject);
        AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl3 = (AlertBeforeUnloadConfigServiceImpl) aLambdaS109S1300000_11.l3;
        alertBeforeUnloadConfigServiceImpl3.mobPopClickEvent((AppbrandSinglePage) aLambdaS109S1300000_11.l2, (CustomDialogBeforeUnloadConfig) aLambdaS109S1300000_11.l1, "album", new ALambdaS484S0200000_11(alertBeforeUnloadConfigServiceImpl3, item, 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List<PkgFileData> list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(list, "list");
        ((WebJsFileResult) aLambdaS109S1300000_11.l2).fileLoadedTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            NestWebView nestWebView = (NestWebView) aLambdaS109S1300000_11.l3;
            nestWebView.logInfo(nestWebView.TAG, " triggerPathFrameReady not found path frame");
        }
        ArrayList<PkgFileData> arrayListFilterCpPageFrame = ((NestWebView) aLambdaS109S1300000_11.l3).filterCpPageFrame(AppConfigParser.getPagePath(aLambdaS109S1300000_11.s0), (MiniAppFileDao) aLambdaS109S1300000_11.l1, list);
        if (arrayListFilterCpPageFrame.isEmpty()) {
            ((WebJsFileResult) aLambdaS109S1300000_11.l2).runJsTimeMillis = System.currentTimeMillis();
            WebJsFileResult webJsFileResult = (WebJsFileResult) aLambdaS109S1300000_11.l2;
            long j = webJsFileResult.runJsTimeMillis;
            webJsFileResult.fileEvalTimeMillis = j;
            webJsFileResult.setFinishTimeMillis(j);
            ((WebJsFileResult) aLambdaS109S1300000_11.l2).finishResult.setValueIfAbsent(null);
            NestWebView nestWebView2 = (NestWebView) aLambdaS109S1300000_11.l3;
            nestWebView2.logInfo(nestWebView2.TAG, " triggerPathFrameReady eval list is empty");
        }
        ((NestWebView) aLambdaS109S1300000_11.l3).observerPathFrameFinish();
        return arrayListFilterCpPageFrame;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object obj3 = WebPageCache.mIdleWebLock;
        Application context = (Application) aLambdaS109S1300000_11.l2;
        BaseBundleModel baseBundleModel = (BaseBundleModel) aLambdaS109S1300000_11.l1;
        String str = aLambdaS109S1300000_11.s0;
        PreloadEntryType preloadEntryType = (PreloadEntryType) aLambdaS109S1300000_11.l3;
        synchronized (obj3) {
            NestWebView nestWebView = WebPageCache.mWebIdle;
            if (nestWebView != null) {
                if (!Intrinsics.areEqual(C473130IaC.LIZ(nestWebView.baseBundle), C473130IaC.LIZ(baseBundleModel))) {
                    WebPageCache.mWebIdle = null;
                }
            }
            Intrinsics.checkNotNullExpressionValue(context, "context");
            WebPageCache.mWebIdle = WebPageCache.createWebView(context, baseBundleModel, null, str, false, preloadEntryType);
            WebPageCache webPageCache = WebPageCache.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadIdleWeb (success) baseBundle=");
            sb.append(C473130IaC.LIZ(baseBundleModel));
            webPageCache.logInfo(StringBuilderCache.release(sb), WebPageCache.mWebIdle);
            if (nestWebView != null) {
                nestWebView.destroy();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
        AppContextManager.preloadContext(C482860Ipt.LIZ(), aLambdaS109S1300000_11.s0, ((PreloadEntryType) aLambdaS109S1300000_11.l2).name, (ExtraParams) aLambdaS109S1300000_11.l3);
        BdpPool.preStartPoolThreads();
        if (!SettingsDAO.getBoolean((Application) aLambdaS109S1300000_11.l1, true, Settings.BDP_THREAD_CONFIG, Settings.BdpThreadConfig.ENABLE_URGENT_INSERT)) {
            BdpPool.disableTriggerMainTask();
        }
        ChainPreloader.preload();
        BdpAppMonitor.setDeviceId(BdpAppInfoUtil.getInstance().getDeviceId(""));
        MiniAppNotificationManager.init((Application) aLambdaS109S1300000_11.l1);
        InnerHostProcessBridge.notifyMiniAppProcessUsed(ProcessUtils.getCurProcessName((Application) aLambdaS109S1300000_11.l1));
        ScreenShotShareManager.INSTANCE.init(aLambdaS109S1300000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) {
        LynxContext lynxContext;
        JSModule jSModule;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#sendMsgToLynxTmaCore ");
        sb.append(aLambdaS109S1300000_11.s0);
        BdpLogger.i("AnnieContainerContextService", StringBuilderCache.release(sb));
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushString(aLambdaS109S1300000_11.s0);
        JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ((JSONObject) aLambdaS109S1300000_11.l2);
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.pushMap(javaOnlyMapLIZIZ);
        javaOnlyArray.pushArray(javaOnlyArray2);
        AnnieXLynxView annieXLynxView = (AnnieXLynxView) aLambdaS109S1300000_11.l1;
        if (annieXLynxView == null || (lynxContext = annieXLynxView.getLynxContext()) == null) {
            lynxContext = ((AnnieContainerContextService) aLambdaS109S1300000_11.l3).getLynxContext();
        }
        if (((AnnieContainerContextService) aLambdaS109S1300000_11.l3).isLynxMergeRuntime()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendMsgToLynxTmaCore ");
            sb2.append(aLambdaS109S1300000_11.s0);
            sb2.append(" is invalid");
            BdpLogger.e("AnnieContainerContextService", StringBuilderCache.release(sb2));
        }
        if (lynxContext != null && (jSModule = lynxContext.getJSModule("BDLynxAPIModule")) != null) {
            jSModule.fire("emit", javaOnlyArray);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws Event {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = ((MiniAppFileDao) aLambdaS109S1300000_11.l1).getPkgInfoDependByPageUrl("");
        int length = pkgInfoDependByPageUrl.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            MiniAppPkgInfo miniAppPkgInfo = pkgInfoDependByPageUrl[i];
            if (miniAppPkgInfo.isMain) {
                PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS109S1300000_11.l1).getPkgReaderAndCached(miniAppPkgInfo);
                if (pkgReaderAndCached != null) {
                    final byte[] fileData = pkgReaderAndCached.getFileData(PreLaunchJsStatus.Companion.getPRE_LAUNCH_FILE_NAME());
                    if (fileData != null) {
                        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("appId", ((MiniAppFileDao) aLambdaS109S1300000_11.l1).metaInfo.appId));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().put(\"appId\"…etaInfo.appId).toString()");
                        final JsWorker jsWorker = (JsWorker) aLambdaS109S1300000_11.l3;
                        final PreLaunchJsStatus preLaunchJsStatus = (PreLaunchJsStatus) aLambdaS109S1300000_11.l2;
                        return jsWorker.exeInJsc("inject preLaunch js", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$injectPreLaunchJs$3$1$1
                            @Override // com.he.jsbinding.JsEngine.ScopeCallback
                            public final void run(JsScopedContext jsScopedContext) {
                                try {
                                    jsScopedContext.eval(O.C("if(typeof preLaunchApp == 'function'){preLaunchApp(", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ");}"), (String) null);
                                    jsScopedContext.popBoolean();
                                    jsScopedContext.eval(fileData, preLaunchJsStatus.fileName);
                                    jsScopedContext.pop();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.tt.m.jsw.JsWorker$injectPreLaunchJs$3$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    jsWorker.logError("JsWorker", O.C("#injectPreLaunchJs (inject prelaunch js error) filename=", preLaunchJsStatus.fileName), th);
                                    throw th;
                                }
                            }
                        }).map(AFLambdaS424S0000000_11.get$arr$(203));
                    }
                    String str = aLambdaS109S1300000_11.s0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#injectPreLaunchJs can not found prelaunch.js file filename:");
                    sb.append(str);
                    throw new NonsupportEvent(StringBuilderCache.release(sb));
                }
            } else {
                i++;
            }
        }
        throw new Event("#injectPreLaunchJs can not found main reader filename:" + aLambdaS109S1300000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws BlankViewUtil.StopEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            String str = aLambdaS109S1300000_11.s0;
            Bitmap bitmapTryShotView = null;
            if (Intrinsics.areEqual(str, "micro_app")) {
                PictureService pictureService = (PictureService) ((BdpAppContext) aLambdaS109S1300000_11.l1).getService(PictureService.class);
                View view = (View) aLambdaS109S1300000_11.l3;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.tt.miniapp.page.AppbrandSinglePage");
                bitmapTryShotView = pictureService.getPageSnapshot((AppbrandSinglePage) view, 360.0f);
            } else if (Intrinsics.areEqual(str, "sonic_game")) {
                bitmapTryShotView = ((PictureService) ((BdpAppContext) aLambdaS109S1300000_11.l1).getService(PictureService.class)).tryShotView(((BdpAppContext) aLambdaS109S1300000_11.l1).getCurrentActivity(), (View) aLambdaS109S1300000_11.l3, CollectionsKt__CollectionsKt.mutableListOf((View) aLambdaS109S1300000_11.l3), 480.0f);
            }
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setScreenshotDuration(SystemClock.elapsedRealtime() - jElapsedRealtime);
            if (bitmapTryShotView != null) {
                return bitmapTryShotView;
            }
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setErrMsg("view shot is null");
            throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2);
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.mon.WebViewBlankDetector$Companion$getScreenshot$1", "inv1", "java/lang/Error", ProfileManager.VERSION);
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setTr(e.getCause());
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setErrMsg(String.valueOf(e.getMessage()));
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setScreenshotDuration(SystemClock.elapsedRealtime() - jElapsedRealtime);
            throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.mon.WebViewBlankDetector$Companion$getScreenshot$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setTr(e2.getCause());
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setErrMsg(String.valueOf(e2.getMessage()));
            ((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2).setScreenshotDuration(SystemClock.elapsedRealtime() - jElapsedRealtime);
            throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS109S1300000_11.l2);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws FileNotFoundException {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        File file = new File(aLambdaS109S1300000_11.s0);
        if (file.exists() && file.isFile()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load unity game script state -->");
            sb.append(((TMGRuntime) aLambdaS109S1300000_11.l2).LJJIIJZLJL);
            BdpLogger.i(BdpUnityGameSdkServiceImpl.TAG, StringBuilderCache.release(sb));
            if (((TMGRuntime) aLambdaS109S1300000_11.l2).LJJIIJZLJL) {
                return ((BdpUnityGameSdkServiceImpl) aLambdaS109S1300000_11.l3).startWebGLGamePreloaded((JsRuntime) aLambdaS109S1300000_11.l1);
            }
            JsRuntime jsRuntime = (JsRuntime) aLambdaS109S1300000_11.l1;
            String string = file.toURI().toString();
            Intrinsics.checkNotNullExpressionValue(string, "srcFile.toURI().toString()");
            return jsRuntime.exeJsFileIfNot(string, 0L, false, null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadGameScript end because exeJsFileIfNot file not exist:");
        sb2.append(file.getAbsolutePath());
        BdpLogger.e(BdpUnityGameSdkServiceImpl.TAG, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("exeJsFileIfNot file:");
        sb3.append(file.getAbsolutePath());
        throw new FileNotFoundException(StringBuilderCache.release(sb3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws Event {
        LinkedHashSet<String> linkedHashSet;
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (JsRuntimeCache.INSTANCE.isSupportPdf((TMARuntime.JsRuntimeType) aLambdaS109S1300000_11.l2)) {
            PdfEvalInfo pdfEvalInfo = ((TMARuntime) aLambdaS109S1300000_11.l3).newPdfPkgInfo.get(((MiniAppFileDao) aLambdaS109S1300000_11.l1).cachePkgId);
            if (pdfEvalInfo != null) {
                linkedHashSet = pdfEvalInfo.paths;
            } else {
                linkedHashSet = null;
            }
            if (linkedHashSet != null && linkedHashSet.contains(aLambdaS109S1300000_11.s0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has preloaded key:");
                sb.append(((MiniAppFileDao) aLambdaS109S1300000_11.l1).cachePkgId);
                sb.append(" pagePath:");
                sb.append(aLambdaS109S1300000_11.s0);
                throw new Event(StringBuilderCache.release(sb));
            }
            map.put("_read_data_start_", Long.valueOf(System.currentTimeMillis()));
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            map.put(JsRuntimeCache.GRAPH, atomicBoolean);
            if (linkedHashSet != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.reversed(linkedHashSet));
                mutableList.add(0, aLambdaS109S1300000_11.s0);
                MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS109S1300000_11.l1;
                Iterator it2 = mutableList.iterator();
                while (it2.hasNext()) {
                    Iterator<T> it3 = JsRuntimeCache.getPdfJsList((String) it2.next(), miniAppFileDao, atomicBoolean).iterator();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        if (!hashSet.contains(pair.getFirst())) {
                            hashSet.add(pair.getFirst());
                            arrayList.add(pair);
                        }
                    }
                }
                return arrayList;
            }
            return JsRuntimeCache.getPdfJsList(aLambdaS109S1300000_11.s0, (MiniAppFileDao) aLambdaS109S1300000_11.l1, atomicBoolean);
        }
        TMARuntime tMARuntime = (TMARuntime) aLambdaS109S1300000_11.l3;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#preloadPdf (return: not support predefine) appId=");
        sb2.append(((MiniAppFileDao) aLambdaS109S1300000_11.l1).cachePkgId);
        tMARuntime.logError("JsRuntimeCache", StringBuilderCache.release(sb2));
        throw new Event("not support new predefine");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS109S1300000_11 aLambdaS109S1300000_11, Object obj, Object obj2) throws JSONException {
        boolean z;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        String str = (String) param.data;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ((MiniAppStatusService) ((HostRelatedServiceImpl) aLambdaS109S1300000_11.l3).getAppContext().getService(MiniAppStatusService.class)).setOpenedSchema(true);
            if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openProfile((Activity) aLambdaS109S1300000_11.l1, str, "", aLambdaS109S1300000_11.s0)) {
                ((ExtendOperateListener) aLambdaS109S1300000_11.l2).onCompleted(ExtendOperateResult.Companion.createOK());
            } else {
                BdpAppContext appContext = ((HostRelatedServiceImpl) aLambdaS109S1300000_11.l3).getAppContext();
                C477550IhK c477550IhK = new C477550IhK();
                ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 2004);
                JSONObject jSONObjectLIZ = c477550IhK.LIZ();
                C477550IhK c477550IhK2 = new C477550IhK();
                ((ArrayMap) c477550IhK2.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "not support openUserProfile");
                C486640Ivz.LIZ(appContext, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
                ((ExtendOperateListener) aLambdaS109S1300000_11.l2).onCompleted(ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            }
        } else {
            BdpAppContext appContext2 = ((HostRelatedServiceImpl) aLambdaS109S1300000_11.l3).getAppContext();
            C477550IhK c477550IhK3 = new C477550IhK();
            ((ArrayMap) c477550IhK3.LIZIZ).put("errCode", 2004);
            JSONObject jSONObjectLIZ2 = c477550IhK3.LIZ();
            C477550IhK c477550IhK4 = new C477550IhK();
            ((ArrayMap) c477550IhK4.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, param.errInfo.msg);
            C486640Ivz.LIZ(appContext2, null, "mp_start_error", jSONObjectLIZ2, null, c477550IhK4.LIZ());
            ErrorInfo errorInfo = param.errInfo;
            if (errorInfo.errCode == 11004) {
                ((ExtendOperateListener) aLambdaS109S1300000_11.l2).onCompleted(ExtendOperateResult.Companion.createCustomizeFail(HostRelatedService.OpenUserProfileError.BAD_OPEN_ID));
            } else {
                ((ExtendOperateListener) aLambdaS109S1300000_11.l2).onCompleted(NetResultHelper.convertExtendServerError(errorInfo));
            }
            AppBrandLogger.e(((HostRelatedServiceImpl) aLambdaS109S1300000_11.l3).openUserProfileTAG, "uid is ", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(JsRuntime jsRuntime, String str, Long l, JsRuntime.JsFileResult jsFileResult, int i) {
        super(2);
        this.$t = i;
        this.l3 = jsRuntime;
        this.s0 = str;
        this.l2 = l;
        this.l1 = jsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl, String str, AppbrandSinglePage appbrandSinglePage, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig, int i) {
        super(2);
        this.$t = i;
        this.l3 = alertBeforeUnloadConfigServiceImpl;
        this.s0 = str;
        this.l2 = appbrandSinglePage;
        this.l1 = customDialogBeforeUnloadConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(String str, AppbrandSinglePage appbrandSinglePage, FeatureCenterService featureCenterService, MiniAppContext miniAppContext, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l3 = appbrandSinglePage;
        this.l2 = featureCenterService;
        this.l1 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, String str, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l2 = webJsFileResult;
        this.l3 = nestWebView;
        this.s0 = str;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(TMARuntime.JsRuntimeType jsRuntimeType, TMARuntime tMARuntime, MiniAppFileDao miniAppFileDao, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = jsRuntimeType;
        this.l3 = tMARuntime;
        this.l1 = miniAppFileDao;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(InterfaceC471810IVk interfaceC471810IVk, String str, Context context, TriggerType triggerType, int i) {
        super(2);
        this.$t = i;
        this.l2 = interfaceC471810IVk;
        this.s0 = str;
        this.l1 = context;
        this.l3 = triggerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(String str, JSONObject jSONObject, AnnieXLynxView annieXLynxView, AnnieContainerContextService annieContainerContextService, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = jSONObject;
        this.l1 = annieXLynxView;
        this.l3 = annieContainerContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1300000_11(SchemaInfo schemaInfo, MiniAppFileDao miniAppFileDao, AppLaunchScheduler appLaunchScheduler, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = schemaInfo;
        this.l1 = miniAppFileDao;
        this.l3 = appLaunchScheduler;
        this.s0 = str;
    }
}
