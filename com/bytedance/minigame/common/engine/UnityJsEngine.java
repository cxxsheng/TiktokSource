package com.bytedance.minigame.common.engine;

import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.event.EventTrackService;
import com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.debug.StarkDebugUtil;
import com.bytedance.minigame.webglgame.event.StarkWebGLEvent;
import com.bytedance.minigame.webglgame.loader.StarkLoader;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.minigame.webglgame.service.event.EventTrackServiceImpl;
import com.bytedance.minigame.webglgame.service.file.FileServiceImpl;
import com.bytedance.minigame.webglgame.service.path.NativePathServiceImpl;
import com.bytedance.minigame.webglgame.service.path.PathServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.TimeMeter;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.ALambdaS187S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityJsEngine {
    public static final Companion Companion = new Companion();
    public static boolean didReportLoadResult;
    public final BdpAppContext appContext;
    public final MiniAppFileDao fileDao;
    public IMglGameEngineAbility gameEngine;
    public boolean hasLoadError;
    public TMGRuntime jsRuntime;
    public Function1<? super TextWatcher, Unit> keyBoardTextChangeListener;
    public final LaunchData launchData;
    public final MiniGameLaunchViewService loadingView;
    public final ViewGroup rootView;
    public final Lazy useEngineFirstFrameCallback$delegate;

    public final void onStop() {
    }

    public final void onWindowFocusChanged(boolean z) {
    }

    public static final class Companion {
        public final boolean isReportLoadResult() {
            return UnityJsEngine.didReportLoadResult;
        }
    }

    public final void onPause() {
        doPause();
    }

    public final void onResume() {
        doResume();
    }

    public final TextWatcher getTextWatcher() {
        return new TextWatcher() { // from class: com.bytedance.minigame.common.engine.UnityJsEngine.getTextWatcher.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int i, int i2, int i3) throws JSONException {
                Intrinsics.checkNotNullParameter(s, "s");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("value", s.toString());
                    ((JsRuntimeService) UnityJsEngine.this.appContext.getService(JsRuntimeService.class)).sendMsgToJsCore("onKeyboardInput", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.com.eng.UnityJsEngine$getTextWatcher$1", "otecha1", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("UnityWebGlEngine", e.getStackTrace());
                }
            }
        };
    }

    private final void cleanTempDirAsync() {
        BdpPool.execute(new Runnable() { // from class: com.bytedance.minigame.common.engine.UnityJsEngine.cleanTempDirAsync.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((FileService) UnityJsEngine.this.appContext.getService(FileService.class)).cleanTempDirAsync();
            }
        });
    }

    public final IMglGameEngineAbility getGameEngine() {
        IMglGameEngineAbility iMglGameEngineAbility = this.gameEngine;
        if (iMglGameEngineAbility != null) {
            return iMglGameEngineAbility;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gameEngine");
        return null;
    }

    public final boolean getUseEngineFirstFrameCallback() {
        return ((Boolean) this.useEngineFirstFrameCallback$delegate.getValue()).booleanValue();
    }

    public final void onDestroy() {
        TMGRuntime tMGRuntime = this.jsRuntime;
        if (tMGRuntime != null) {
            tMGRuntime.release();
        }
        cleanTempDirAsync();
    }

    private final void doResume() {
        try {
            getGameEngine().resume();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.com.eng.uni15", "dores3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UnityWebGlEngine", "WebGL: resume exception", e);
        }
    }

    private final void doPause() {
        AudioService audioService = (AudioService) this.appContext.getService(AudioService.class);
        if (audioService != null) {
            audioService.onEnterBackground();
        }
        if (((FeedDirectPlayCardService) this.appContext.getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            return;
        }
        try {
            getGameEngine().pause();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.com.eng.uni15", "dopau", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("UnityWebGlEngine", "WebGL: pause exception", th);
        }
    }

    public final void setGameEngine(IMglGameEngineAbility iMglGameEngineAbility) {
        Intrinsics.checkNotNullParameter(iMglGameEngineAbility, "<set-?>");
        this.gameEngine = iMglGameEngineAbility;
    }

    public final Bitmap screenshot(int i) {
        return getGameEngine().screenshot(i);
    }

    public final Chain<Throwable> registerNativeSCConfig(final UnityJsModel unityJsModel) {
        TMGRuntime tMGRuntime = this.jsRuntime;
        Intrinsics.checkNotNull(tMGRuntime);
        return tMGRuntime.exeInJsc("registerNativeSCConfig", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.common.engine.UnityJsEngine.registerNativeSCConfig.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext it) {
                BdpLogger.d("UnityWebGlEngine", "registerNativeSCConfig, start");
                StarkLoader starkLoader = StarkLoader.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                starkLoader.registerNativeSCConfig(it, UnityJsEngine.this.getGameEngine(), UnityJsEngine.this.fileDao, null, unityJsModel);
                BdpLogger.d("UnityWebGlEngine", "registerNativeSCConfig, over");
            }
        });
    }

    public final Chain<Throwable> loadWebGLBundlesScript(UnityJsModel unityJsModel) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("loadWebGLBundlesScript");
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS587S0200000_11(this, unityJsModel, 111)).certain(AFLambdaS473S0000000_11.get$arr$(4));
    }

    public final void showErrorMessage(UnityJsModel unityJsModel, String str, String str2) {
        if (str != null && str.length() != 0 && this.appContext.getCurrentActivity() != null) {
            BdpLogger.e("UnityWebGlEngine", str);
            if (StarkDebugUtil.INSTANCE.isDebugMode(unityJsModel)) {
                BdpPool.runOnMain(new ALambdaS65S2100000_11(str2, str, this, 2));
            }
        }
    }

    private final void registerServices(boolean z, final Map<String, Object> map, final Function2<? super Boolean, ? super Boolean, Unit> function2) {
        BdpAppContext bdpAppContext = this.appContext;
        bdpAppContext.registerService(WebGLLoadStateService.class, new WebGLLoadStateService(bdpAppContext) { // from class: com.bytedance.minigame.common.engine.UnityJsEngine.registerServices.1
            @Override // com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService
            public void onDomReady() {
                BdpLogger.i("UnityWebGlEngine", "js call onDomReady");
                UnityJsEngine.this.loadingView.updateGameLoadProgress(WebGlGameLoadingState.FIRST_FRAME_SUCCESS.getProgress());
                function2.invoke(Boolean.TRUE, null);
            }

            @Override // com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService
            public void onGameLoadCompleted() {
                BdpLogger.i("UnityWebGlEngine", "js call game load completed");
                if (!UnityJsEngine.this.getUseEngineFirstFrameCallback()) {
                    BdpLogger.i("UnityWebGlEngine", "use js first frame callback");
                    UnityJsEngine.this.loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_WASM_SUCCESS.getProgress());
                    function2.invoke(null, Boolean.TRUE);
                    if (DebugUtil.DEBUG) {
                        ToastManager.Companion.getGlobalInstance().showToast(getAppContext().getApplicationContext(), "【使用JS首帧】");
                    }
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService
            public void loadProgress(int i) {
                int i2 = (int) ((i / 100.0f) * 5);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("wasm progress: ");
                sb.append(i2);
                BdpLogger.i("UnityWebGlEngine", StringBuilderCache.release(sb));
                UnityJsEngine.this.loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_WASM_START.getProgress() + i2);
            }

            @Override // com.bytedance.minigame.merge.appbase.load.WebGLLoadStateService
            public void onLoadResult(String result, String errMsg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                UnityJsEngine.this.onLoadResult(map, result, errMsg);
            }
        });
        BdpAppContext bdpAppContext2 = this.appContext;
        bdpAppContext2.registerService(EventTrackService.class, new EventTrackServiceImpl(bdpAppContext2));
        this.appContext.registerService(FileService.class, new FileServiceImpl(this.appContext));
        if (z) {
            this.appContext.registerService(PathService.class, new PathServiceImpl(this.appContext));
        } else {
            this.appContext.registerService(PathService.class, new NativePathServiceImpl(this.appContext));
        }
        ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).loadJsRuntime().map(new ALambdaS587S0200000_11(this, (UnityJsEngine) function2, (Function2<? super Boolean, ? super Boolean, Unit>) 112)).start();
    }

    private final void setupJsRuntime(UnityJsModel unityJsModel, Function2<? super TimeMeter, ? super JsRuntime, Unit> function2, Function2<? super Throwable, ? super TimeMeter, Unit> function22) {
        BdpLogger.i("UnityWebGlEngine", "setupJsRuntime");
        this.loadingView.updateGameLoadProgress(WebGlGameLoadingState.BIND_JS_RUNTIME_START.getProgress());
        TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
        ((JscCoreService) this.appContext.getService(JscCoreService.class)).loadStartUnityGameServiceTask(new ALambdaS536S0200000_11(this, unityJsModel, 52), new ALambdaS131S0400000_11(this, (UnityJsEngine) unityJsModel, (UnityJsModel) function2, (Function2<? super TimeMeter, ? super JsRuntime, Unit>) timeMeterNewAndStart, (TimeMeter) 5), new ALambdaS536S0200000_11(this, unityJsModel, 53)).certain(new ALambdaS187S0400000_11((Function2) function22, (Function2<? super Throwable, ? super TimeMeter, Unit>) timeMeterNewAndStart, (TimeMeter) this, (UnityJsEngine) unityJsModel, (UnityJsModel) 2)).start();
    }

    public final Chain<Throwable> rebindGameEngine(MiniAppFileDao miniAppFileDao, UnityJsModel unityJsModel, TMGRuntime tMGRuntime) {
        AbsentValue<Throwable> mRegisterScConfigResult = ((JscCoreService) this.appContext.getService(JscCoreService.class)).getMRegisterScConfigResult();
        AbsentValue<Throwable> mReCreateGameEngineResult = ((JscCoreService) this.appContext.getService(JscCoreService.class)).getMReCreateGameEngineResult();
        return Chain.Companion.create().joinIfAbsent(mReCreateGameEngineResult, new ALambdaS331S0300000_11(this, tMGRuntime, unityJsModel, 95)).waitIfAbsent(mReCreateGameEngineResult).joinIfAbsent(mRegisterScConfigResult, new ALambdaS331S0300000_11(tMGRuntime, this, miniAppFileDao, 96)).waitIfAbsent(mRegisterScConfigResult).certain(AFLambdaS473S0000000_11.get$arr$(6));
    }

    public final void onLoadResult(Map<String, Object> map, String str, String str2) {
        Integer num;
        String str3;
        int iIntValue;
        String str4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadResult - result: ");
        sb.append(str);
        sb.append(", errMsg: ");
        sb.append(str2);
        BdpLogger.i("UnityWebGlEngine", StringBuilderCache.release(sb));
        Object obj = map.get("netPkgCount");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        String str5 = "";
        if (num == null || num.intValue() != 0) {
            str3 = "";
        } else {
            str3 = "restart";
        }
        if (!didReportLoadResult) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "success")) {
                StarkWebGLEvent starkWebGLEvent = StarkWebGLEvent.INSTANCE;
                starkWebGLEvent.reportLaunchEvent();
                starkWebGLEvent.reportLoadSuccessEvent(this.appContext, str3);
            } else {
                StarkWebGLEvent.INSTANCE.reportLoadFailedEvent(this.appContext, "", str2);
            }
            didReportLoadResult = true;
        }
        Locale ROOT2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
        String lowerCase2 = str.toLowerCase(ROOT2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (!Intrinsics.areEqual(lowerCase2, "success")) {
            this.hasLoadError = true;
        }
        String lowerCase3 = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (!Intrinsics.areEqual(lowerCase3, "success")) {
            GameTimeline gameTimeline = (GameTimeline) this.appContext.getService(GameTimeline.class);
            LaunchData launchData = this.launchData;
            if (launchData != null && (str4 = launchData.routeId) != null) {
                str5 = str4;
            }
            LoadFailedType.JscFailed jscFailed = LoadFailedType.JscFailed.INSTANCE;
            String code = ErrorCode.JSCORE.TMA_JS_ENGINE_ERROR.getCode();
            Intrinsics.checkNotNullExpressionValue(code, "TMA_JS_ENGINE_ERROR.code");
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(code);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 5109;
            }
            gameTimeline.loadFailed(str5, jscFailed, str2, iIntValue);
        }
    }

    public UnityJsEngine(BdpAppContext appContext, MiniAppFileDao fileDao, ViewGroup viewGroup, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.appContext = appContext;
        this.fileDao = fileDao;
        this.rootView = viewGroup;
        this.launchData = launchData;
        this.loadingView = (MiniGameLaunchViewService) appContext.getService(MiniGameLaunchViewService.class);
        this.useEngineFirstFrameCallback$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(253));
    }

    public final void initJsEngine(UnityJsModel webGLModel, boolean z, Map<String, Object> result, Function2<? super Boolean, ? super Boolean, Unit> firstFrameCallback, Function2<? super TimeMeter, ? super JsRuntime, Unit> jsCoreLoadSuccess, Function2<? super Throwable, ? super TimeMeter, Unit> jsCoreLoadFailed, Function1<? super TextWatcher, Unit> keyBoardTextChangeListener) {
        Intrinsics.checkNotNullParameter(webGLModel, "webGLModel");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(firstFrameCallback, "firstFrameCallback");
        Intrinsics.checkNotNullParameter(jsCoreLoadSuccess, "jsCoreLoadSuccess");
        Intrinsics.checkNotNullParameter(jsCoreLoadFailed, "jsCoreLoadFailed");
        Intrinsics.checkNotNullParameter(keyBoardTextChangeListener, "keyBoardTextChangeListener");
        BdpLogger.i("UnityWebGlEngine", "initJsEngine");
        this.keyBoardTextChangeListener = keyBoardTextChangeListener;
        registerServices(z, result, firstFrameCallback);
        ((GameTimeline) this.appContext.getService(GameTimeline.class)).appConfigReady(0L, null);
        setupJsRuntime(webGLModel, jsCoreLoadSuccess, jsCoreLoadFailed);
    }
}
