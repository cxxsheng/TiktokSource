package kotlin.jvm.internal;

import X.C0JDC;
import X.C471900IVt;
import X.C472830IZi;
import X.C472840IZj;
import X.InterfaceC471810IVk;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogBeforeUnloadConfig;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.UniApp;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.webview.WebComponent;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsBridge;
import com.tt.miniapp.jsbridge.V8Env;
import com.tt.miniapp.jsbridge.V8Serializer;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProvider;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebJsFileType;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS48S1400000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(Context context, InterfaceC471810IVk interfaceC471810IVk, String str, SchemaInfo schemaInfo, TriggerType triggerType, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l2 = interfaceC471810IVk;
        this.s0 = str;
        this.l3 = schemaInfo;
        this.l4 = triggerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S1400000_11(AppbrandSinglePage appbrandSinglePage, AppbrandSinglePage appbrandSinglePage2, FeatureCenterServiceImpl featureCenterServiceImpl, String str, Ref.ObjectRef<String> objectRef, MiniAppContext miniAppContext) {
        super(2);
        this.$t = miniAppContext;
        this.l2 = appbrandSinglePage;
        this.l4 = appbrandSinglePage2;
        this.s0 = featureCenterServiceImpl;
        this.l3 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(NestWebView nestWebView, String str, BdpAppContext bdpAppContext, Ref.LongRef longRef, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l4 = nestWebView;
        this.s0 = str;
        this.l1 = bdpAppContext;
        this.l3 = longRef;
        this.l2 = miniAppFileDao;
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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((SubscribeFeedServiceImpl) aLambdaS48S1400000_11.l4).showSubscribeFeedDialog((Activity) aLambdaS48S1400000_11.l1, (C0JDC) aLambdaS48S1400000_11.l2, aLambdaS48S1400000_11.s0, (SubscribeFeedModel) aLambdaS48S1400000_11.l3, (SubscribeFeedTemplateModel) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).init((Application) aLambdaS48S1400000_11.l1);
        MiniAppPreload.preloadApplySettings();
        return Boolean.valueOf(MiniAppPreload.preloadChildProcess(null, (SchemaInfo) aLambdaS48S1400000_11.l4, (PreloadEntryType) aLambdaS48S1400000_11.l2, (ExtraParams) aLambdaS48S1400000_11.l3, aLambdaS48S1400000_11.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS48S1400000_11.l4).sendCustomDialogEvent(3, aLambdaS48S1400000_11.s0, null);
        ((Function0) aLambdaS48S1400000_11.l2).invoke();
        ((AlertBeforeUnloadConfigServiceImpl) aLambdaS48S1400000_11.l4).mobPopClickEvent((AppbrandSinglePage) aLambdaS48S1400000_11.l3, (CustomDialogBeforeUnloadConfig) aLambdaS48S1400000_11.l1, "back", null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        NativeNestWebView nativeNestWebView;
        NestWebView webView;
        WebComponent webComponent;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BaseRenderView renderView = ((AppbrandSinglePage) aLambdaS48S1400000_11.l2).getRenderView();
        T url = 0;
        url = 0;
        if ((renderView instanceof NativeNestWebView) && (nativeNestWebView = (NativeNestWebView) renderView) != null && (webView = nativeNestWebView.getWebView()) != null) {
            MiniAppContext miniAppContext = (MiniAppContext) aLambdaS48S1400000_11.l1;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS48S1400000_11.l3;
            List<BaseAppComponent> componentsByName = ((NativeComponentService) miniAppContext.getService(NativeComponentService.class)).getComponentsByName(webView.webviewId, "webHtml");
            if (!componentsByName.isEmpty()) {
                Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) componentsByName);
                if ((objLast instanceof WebComponent) && (webComponent = (WebComponent) objLast) != null) {
                    url = webComponent.getUrl();
                }
                objectRef.element = url;
            }
        }
        ((FeatureCenterServiceImpl) aLambdaS48S1400000_11.l4).d.put(aLambdaS48S1400000_11.s0, ((Ref.ObjectRef) aLambdaS48S1400000_11.l3).element);
        return (String) ((Ref.ObjectRef) aLambdaS48S1400000_11.l3).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th != null) {
            return Chain.Companion.simple(th);
        }
        PreLaunchJsStatus preLaunchJsStatus = ((JsWorker) aLambdaS48S1400000_11.l4).getPreLaunchJsStatus(aLambdaS48S1400000_11.s0);
        if (preLaunchJsStatus == null) {
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#handlePrefetch cacheStatus can not be null filename:");
            sb.append(aLambdaS48S1400000_11.s0);
            return companion.simple(new Event(StringBuilderCache.release(sb)));
        }
        ((JsWorker) aLambdaS48S1400000_11.l4).registerJsBridge(((BdpAppContext) aLambdaS48S1400000_11.l1).getUniqueId(), (JsBridge) aLambdaS48S1400000_11.l2);
        final JsWorker jsWorker = (JsWorker) aLambdaS48S1400000_11.l4;
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS48S1400000_11.l1;
        final String[] strArr = (String[]) aLambdaS48S1400000_11.l3;
        return jsWorker.exeInJsc("handlePrefetch", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$handlePrefetch$1$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) throws JSONException, ErrorCodeEvent {
                try {
                    JSONObject jSONObjectRuntimeEnv = V8Env.INSTANCE.runtimeEnv(bdpAppContext, null);
                    JSONObject jSONObjectOptJSONObject = jSONObjectRuntimeEnv.optJSONObject("sdkInfo");
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put("isArrayBufferSupport", false);
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectRuntimeEnv.optJSONObject("appInfo");
                    if (jSONObjectOptJSONObject2 != null) {
                        BdpAppContext bdpAppContext2 = bdpAppContext;
                        String[] strArr2 = strArr;
                        jSONObjectOptJSONObject2.put("uniqueId", bdpAppContext2.getUniqueId());
                        jSONObjectOptJSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strArr2[0]);
                        jSONObjectOptJSONObject2.put("query", strArr2[1]);
                    }
                    JsWorker jsWorker2 = jsWorker;
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        ByteBuffer serializedData = V8Serializer.serialize(byteBufferAlloc, jSONObjectRuntimeEnv);
                        if (jsWorker2.enableNativBridge) {
                            UniApp uniApp = jsWorker2.uniApp;
                            Intrinsics.checkNotNull(uniApp);
                            Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                            uniApp.sendToJSC("handlePrefetch", serializedData);
                        } else {
                            ctx.push("handlePrefetch");
                            ctx.pushSerialized(serializedData);
                            ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                        }
                    } finally {
                        BufferPool.release(byteBufferAlloc);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.jsw.JsWorker$handlePrefetch$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "handlePrefetch error:", e, null);
                }
            }
        }).map(new ALambdaS587S0200000_11(preLaunchJsStatus, (BdpAppContext) aLambdaS48S1400000_11.l1, 236));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        PluginMetaInfo meta = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(meta, "meta");
        PluginFileDao pluginFileDao = new PluginFileDao(meta, (Context) aLambdaS48S1400000_11.l1);
        if (pluginFileDao.LIZJ().exists()) {
            InterfaceC471810IVk interfaceC471810IVk = (InterfaceC471810IVk) aLambdaS48S1400000_11.l2;
            if (interfaceC471810IVk != null) {
                String str = aLambdaS48S1400000_11.s0;
                SchemaInfo schemaInfo = (SchemaInfo) aLambdaS48S1400000_11.l3;
                PluginFileManager pluginFileManager = PluginFileManager.LIZ;
                interfaceC471810IVk.onRefreshFinish(str, pluginFileDao, schemaInfo, new C471900IVt(pluginFileDao));
            }
            throw new Event("plugin pkg exists");
        }
        TriggerType triggerType = (TriggerType) aLambdaS48S1400000_11.l4;
        if ((triggerType == TriggerType.preload || triggerType == TriggerType.silence) && !((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).canPreDownloadResourceByHost("other")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in degrade range, not download plugin:");
            sb.append(aLambdaS48S1400000_11.s0);
            BdpLogger.w("important_key_log", StringBuilderCache.release(sb));
            throw new Event("aweme_deep_clean_degrade");
        }
        return pluginFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        boolean z;
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ((MiniAppAppRouterServiceImpl) aLambdaS48S1400000_11.l4).openJump((NavigateToMiniAppEntity) aLambdaS48S1400000_11.l3, aLambdaS48S1400000_11.s0, (MiniAppMetaInfo) aLambdaS48S1400000_11.l1, (ExtendOperateListener) aLambdaS48S1400000_11.l2);
        Event.Builder builder = com.tt.miniapp.event.Event.builder("mp_jump_popup_click", ((MiniAppAppRouterServiceImpl) aLambdaS48S1400000_11.l4).getAppContext(), null, null);
        builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) ((MiniAppAppRouterServiceImpl) aLambdaS48S1400000_11.l4).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
        builder.kv("click_type", "confirm");
        builder.kv("to_mp_id", ((MiniAppMetaInfo) aLambdaS48S1400000_11.l1).appId);
        builder.kv("to_mp_name", ((MiniAppMetaInfo) aLambdaS48S1400000_11.l1).appName);
        builder.kv("to_mp_path", ((NavigateToMiniAppEntity) aLambdaS48S1400000_11.l3).getStartPage());
        builder.kv("popup_version", 1);
        String navigateReason = ((NavigateToMiniAppEntity) aLambdaS48S1400000_11.l3).getNavigateReason();
        if (navigateReason != null && !StringsKt__StringsKt.isBlank(navigateReason)) {
            z = false;
        } else {
            z = true;
        }
        builder.kv("has_reason", Boolean.valueOf(true ^ z));
        String navigateReason2 = ((NavigateToMiniAppEntity) aLambdaS48S1400000_11.l3).getNavigateReason();
        if (navigateReason2 == null) {
            navigateReason2 = "";
        }
        builder.kv("navigate_reason", navigateReason2);
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        long triggerTimeMillis;
        Flow join = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        WebJsFileResult webJsFileResult = ((NestWebView) aLambdaS48S1400000_11.l4).mLoadWebJsResult.get(WebJsFileType.PathFrame.INSTANCE);
        if (webJsFileResult != null) {
            triggerTimeMillis = webJsFileResult.getTriggerTimeMillis();
        } else {
            triggerTimeMillis = -1;
        }
        if (triggerTimeMillis > 0) {
            return Chain.Companion.simple(null);
        }
        List<String> listLIZLLL = appConfig.LIZLLL();
        if (!listLIZLLL.isEmpty() && listLIZLLL.contains(aLambdaS48S1400000_11.s0)) {
            ((LoadStateManager) ((BdpAppContext) aLambdaS48S1400000_11.l1).getService(LoadStateManager.class)).currentSkeletonPage = aLambdaS48S1400000_11.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS48S1400000_11.s0);
            sb.append("-sk.js");
            if (((NestWebView) aLambdaS48S1400000_11.l4).hasLoadJsFile(StringBuilderCache.release(sb))) {
                return Chain.Companion.simple(null);
            }
            ((Ref.LongRef) aLambdaS48S1400000_11.l3).element = SystemClock.elapsedRealtime();
            return ((NestWebView) aLambdaS48S1400000_11.l4).loadSkeletonJs(aLambdaS48S1400000_11.s0, (MiniAppFileDao) aLambdaS48S1400000_11.l2);
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        if (errorCodeEvent != null) {
            return Chain.Companion.simple(errorCodeEvent);
        }
        ((WebJsFileResult) aLambdaS48S1400000_11.l3).setTriggerTimeMillis(System.currentTimeMillis());
        NestWebView nestWebView = (NestWebView) aLambdaS48S1400000_11.l4;
        nestWebView.logInfo(nestWebView.TAG, "triggerPathFrameReady start");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start load path-frame.js pageUrl:");
            sb.append(aLambdaS48S1400000_11.s0);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        return ((NestWebView) aLambdaS48S1400000_11.l4).checkNeedLoadIndustrySdk(aLambdaS48S1400000_11.s0, (MiniAppFileDao) aLambdaS48S1400000_11.l2).join(new ALambdaS587S0200000_11((NestWebView) aLambdaS48S1400000_11.l4, (MiniAppFileDao) aLambdaS48S1400000_11.l2, 265)).join(new ALambdaS230S1100000_11((BdpAppContext) aLambdaS48S1400000_11.l1, aLambdaS48S1400000_11.s0, BuildConfig.VERSION_CODE)).map(new ALambdaS109S1300000_11((WebJsFileResult) aLambdaS48S1400000_11.l3, (NestWebView) aLambdaS48S1400000_11.l4, aLambdaS48S1400000_11.s0, (MiniAppFileDao) aLambdaS48S1400000_11.l2, 17)).foldJoin(0, new ALambdaS120S1300000_11((NestWebView) aLambdaS48S1400000_11.l4, ((NestWebView) aLambdaS48S1400000_11.l4).produceJsVal("_PATH"), (MiniAppFileDao) aLambdaS48S1400000_11.l2, (WebJsFileResult) aLambdaS48S1400000_11.l3, 2)).certain(new ALambdaS362S0300000_11((WebJsFileResult) aLambdaS48S1400000_11.l3, (NestWebView) aLambdaS48S1400000_11.l4, (MiniAppFileDao) aLambdaS48S1400000_11.l2, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S1400000_11 aLambdaS48S1400000_11, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C472830IZi c472830IZi = (C472830IZi) aLambdaS48S1400000_11.l2;
        if (c472830IZi == null) {
            TTWebViewService tTWebViewService = (TTWebViewService) aLambdaS48S1400000_11.l4;
            C472840IZj c472840IZj = (C472840IZj) aLambdaS48S1400000_11.l1;
            c472830IZi = new C472830IZi(tTWebViewService, c472840IZj.LJIIJ, aLambdaS48S1400000_11.s0, c472840IZj, c472840IZj.LJIIL);
        }
        if (!c472830IZi.LIZJ.LIZIZ) {
            BdpLogger.i("TTWebViewService", "set asyncInstallContext");
            ((TTWebViewService) aLambdaS48S1400000_11.l4).asyncInstallContext = c472830IZi;
        }
        map.put("INSTALL_CONTEXT", c472830IZi);
        if (Intrinsics.areEqual(c472830IZi, c472830IZi.LJIILIIL.asyncInstallContext)) {
            TTWebViewService tTWebViewService2 = c472830IZi.LJIILIIL;
            synchronized (tTWebViewService2.listeners) {
                c472830IZi.LJIIL = 2;
                Iterator<WebKernelSwitcherLogic.TTWebLoadingListener> it = tTWebViewService2.listeners.iterator();
                while (it.hasNext()) {
                    it.next().onLoadStarted();
                }
            }
        }
        ((ForeBackgroundService) c472830IZi.LJIILIIL.getAppContext().getService(ForeBackgroundService.class)).registerForeBackgroundListener(c472830IZi);
        ((RemoteDebugManager) c472830IZi.LJIILIIL.getAppContext().getService(RemoteDebugManager.class)).sendHotReloadStartToIde();
        BdpAppContext appContext = c472830IZi.LJIILIIL.getAppContext();
        boolean z = c472830IZi.LIZ;
        String str = c472830IZi.LIZIZ;
        C472840IZj c472840IZj2 = c472830IZi.LIZJ;
        int i = c472840IZj2.LIZLLL;
        boolean z2 = c472830IZi.LIZLLL;
        int i2 = c472830IZi.LJ;
        Set<String> set = c472840IZj2.LJI;
        if (set == null || (string = set.toString()) == null) {
            string = "";
        }
        C472840IZj c472840IZj3 = c472830IZi.LIZJ;
        InnerEventHelper.mpHotReloadStart(appContext, z, str, i, z2, i2, string, c472840IZj3.LJII, c472840IZj3.LIZIZ, false);
        ((TTWebViewService) aLambdaS48S1400000_11.l4).totalTryTimes++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hot_reload, start download, is Sync: ");
        sb.append(((C472840IZj) aLambdaS48S1400000_11.l1).LIZIZ);
        BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
        ((TTWebViewIpcProvider) aLambdaS48S1400000_11.l3).tryDownloadTTWebView(ProcessUtils.getCurProcessName(((TTWebViewService) aLambdaS48S1400000_11.l4).getAppContext().getApplicationContext()), null);
        MiniAppTTWebLoadStateManager.State loadState = ((TTWebViewIpcProvider) aLambdaS48S1400000_11.l3).getLoadState();
        if (loadState.a == 1) {
            c472830IZi.LJIIIZ = loadState.b;
        }
        return loadState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(Application application, SchemaInfo schemaInfo, PreloadEntryType preloadEntryType, ExtraParams extraParams, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = application;
        this.l4 = schemaInfo;
        this.l2 = preloadEntryType;
        this.l3 = extraParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S1400000_11(MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl2, NavigateToMiniAppEntity navigateToMiniAppEntity, String str, MiniAppMetaInfo miniAppMetaInfo, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.l4 = miniAppAppRouterServiceImpl;
        this.l3 = miniAppAppRouterServiceImpl2;
        this.s0 = navigateToMiniAppEntity;
        this.l1 = str;
        this.l2 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S1400000_11(AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl, AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl2, String str, Function0<Unit> function0, AppbrandSinglePage appbrandSinglePage, CustomDialogBeforeUnloadConfig customDialogBeforeUnloadConfig) {
        super(2);
        this.$t = customDialogBeforeUnloadConfig;
        this.l4 = alertBeforeUnloadConfigServiceImpl;
        this.s0 = alertBeforeUnloadConfigServiceImpl2;
        this.l2 = str;
        this.l3 = function0;
        this.l1 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, Activity activity, C0JDC c0jdc, String str, SubscribeFeedModel subscribeFeedModel, int i) {
        super(2);
        this.$t = i;
        this.l4 = subscribeFeedServiceImpl;
        this.l1 = activity;
        this.l2 = c0jdc;
        this.s0 = str;
        this.l3 = subscribeFeedModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(C472830IZi c472830IZi, TTWebViewService tTWebViewService, C472840IZj c472840IZj, String str, TTWebViewIpcProvider tTWebViewIpcProvider, int i) {
        super(2);
        this.$t = i;
        this.l2 = c472830IZi;
        this.l4 = tTWebViewService;
        this.l1 = c472840IZj;
        this.s0 = str;
        this.l3 = tTWebViewIpcProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(JsWorker jsWorker, String str, BdpAppContext bdpAppContext, JsBridge jsBridge, String[] strArr, int i) {
        super(2);
        this.$t = i;
        this.l4 = jsWorker;
        this.s0 = str;
        this.l1 = bdpAppContext;
        this.l2 = jsBridge;
        this.l3 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1400000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, String str, MiniAppFileDao miniAppFileDao, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l3 = webJsFileResult;
        this.l4 = nestWebView;
        this.s0 = str;
        this.l2 = miniAppFileDao;
        this.l1 = bdpAppContext;
    }
}
