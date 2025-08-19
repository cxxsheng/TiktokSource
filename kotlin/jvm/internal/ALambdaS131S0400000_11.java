package kotlin.jvm.internal;

import X.C0J14;
import X.C0J2A;
import X.C0JDC;
import X.C0JRQ;
import X.C0JRU;
import X.C0JSK;
import X.C0JSL;
import X.C2226471ByM;
import X.C2226751Byo;
import X.C482810Ipo;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.reader.Reader;
import com.bytedance.bdp.app.miniapp.reader.util.PerformanceMonitor;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.directplay.UnityGameActivityProxyHelper;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin;
import com.ss.android.ugc.aweme.minigame.merge.views.BdpHostMiniGameViewServiceImpl;
import com.tt.SafeBundle;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentApiCallbackDataHelper;
import com.tt.miniapp.component.nativeview.api.InsertWebViewApiHandler;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.game.IBdpMiniGameViewService;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.VerticalPosition;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.util.TimeMeter;
import com.tt.option.ext.WebEventCallback;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS131S0400000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(UnityGameActivity unityGameActivity, MiniAppFileDao miniAppFileDao, SchemaInfo schemaInfo, LaunchData launchData, int i) {
        super(0);
        this.$t = i;
        this.l3 = unityGameActivity;
        this.l0 = miniAppFileDao;
        this.l2 = schemaInfo;
        this.l1 = launchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0400000_11(UnityJsEngine unityJsEngine, UnityJsEngine unityJsEngine2, UnityJsModel unityJsModel, Function2<? super TimeMeter, ? super JsRuntime, Unit> function2, TimeMeter timeMeter) {
        super(0);
        this.$t = timeMeter;
        this.l3 = unityJsEngine;
        this.l2 = unityJsEngine2;
        this.l1 = unityJsModel;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, C0JDC c0jdc, SubscribeFeedModel subscribeFeedModel, SubscribeFeedTemplateModel subscribeFeedTemplateModel, int i) {
        super(0);
        this.$t = i;
        this.l3 = subscribeFeedServiceImpl;
        this.l0 = c0jdc;
        this.l1 = subscribeFeedModel;
        this.l2 = subscribeFeedTemplateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0400000_11(GameTimeline gameTimeline, GameTimeline gameTimeline2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, JSONObject jSONObject) {
        super(0);
        this.$t = jSONObject;
        this.l3 = gameTimeline;
        this.l1 = gameTimeline2;
        this.l2 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(BdpHostMiniGameViewServiceImpl bdpHostMiniGameViewServiceImpl, Bundle bundle, BdpAppContainer bdpAppContainer, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(0);
        this.$t = i;
        this.l3 = bdpHostMiniGameViewServiceImpl;
        this.l2 = bundle;
        this.l1 = bdpAppContainer;
        this.l0 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(InsertWebViewApiHandler insertWebViewApiHandler, JSONObject jSONObject, C0JRQ c0jrq, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l3 = insertWebViewApiHandler;
        this.l2 = jSONObject;
        this.l1 = c0jrq;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(AppbrandViewWindowRoot appbrandViewWindowRoot, View view, BulletLocation bulletLocation, IBulletLifecycleListener iBulletLifecycleListener, int i) {
        super(0);
        this.$t = i;
        this.l3 = appbrandViewWindowRoot;
        this.l2 = view;
        this.l1 = bulletLocation;
        this.l0 = iBulletLifecycleListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0400000_11(Map map, Map<String, String> map2, IpcBaseCallback<TaskResultIpcWrapper> ipcBaseCallback, TaskConfig taskConfig, JSONObject jSONObject) {
        super(0);
        this.$t = jSONObject;
        this.l1 = map;
        this.l2 = map2;
        this.l3 = ipcBaseCallback;
        this.l0 = taskConfig;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        ((AppbrandViewWindowRoot) aLambdaS131S0400000_11.l3).addBulletContainers((View) aLambdaS131S0400000_11.l2, (BulletLocation) aLambdaS131S0400000_11.l1, (IBulletLifecycleListener) aLambdaS131S0400000_11.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        SubscribeFeedServiceImpl subscribeFeedServiceImpl = (SubscribeFeedServiceImpl) aLambdaS131S0400000_11.l3;
        subscribeFeedServiceImpl.showInternalSubscribeFeedDialog(subscribeFeedServiceImpl.getAppContext().getCurrentActivity(), (C0JDC) aLambdaS131S0400000_11.l0, "exit", (SubscribeFeedModel) aLambdaS131S0400000_11.l1, (SubscribeFeedTemplateModel) aLambdaS131S0400000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        MiniGameInitMgr.INSTANCE.sdkInitFromOuter("mini_app_process");
        BdpHostMiniGameViewServiceImpl bdpHostMiniGameViewServiceImpl = (BdpHostMiniGameViewServiceImpl) aLambdaS131S0400000_11.l3;
        Bundle bundle = (Bundle) aLambdaS131S0400000_11.l2;
        BdpAppContainer bdpAppContainer = (BdpAppContainer) aLambdaS131S0400000_11.l1;
        BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS131S0400000_11.l0;
        bdpHostMiniGameViewServiceImpl.getClass();
        BdpPool.runOnMainQuickly(new ALambdaS131S0400000_11(bundle, bdpHostMiniGameViewServiceImpl, bdpAppStatusListener, bdpAppContainer, 11));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        DebugSettingHelper.showResult((Activity) aLambdaS131S0400000_11.l0, 1, (DebugSettingHelper.ErrorReason) ((Ref.ObjectRef) aLambdaS131S0400000_11.l1).element);
        T t2 = ((Ref.ObjectRef) aLambdaS131S0400000_11.l1).element;
        if (t2 == DebugSettingHelper.ErrorReason.NONE) {
            Runnable runnable = (Runnable) aLambdaS131S0400000_11.l3;
            if (runnable != null) {
                runnable.run();
            }
        } else if (t2 == DebugSettingHelper.ErrorReason.APPID_ERROR) {
            Runnable runnable2 = (Runnable) aLambdaS131S0400000_11.l2;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            Runnable runnable3 = (Runnable) aLambdaS131S0400000_11.l2;
            if (runnable3 != null) {
                runnable3.run();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        BdpPool.postMain(100L, new ALambdaS842S0100000_11((UnityGameActivity) aLambdaS131S0400000_11.l3, 294));
        UnityGameActivity unityGameActivity = (UnityGameActivity) aLambdaS131S0400000_11.l3;
        unityGameActivity.localGamePlusAbility = unityGameActivity.createLocalGameAbility((MiniAppFileDao) aLambdaS131S0400000_11.l0);
        UnityGameActivity unityGameActivity2 = (UnityGameActivity) aLambdaS131S0400000_11.l3;
        C0J2A c0j2a = unityGameActivity2.localGamePlusAbility;
        Intrinsics.checkNotNull(c0j2a);
        unityGameActivity2.iGameAbility = c0j2a;
        C0J2A c0j2a2 = ((UnityGameActivity) aLambdaS131S0400000_11.l3).iGameAbility;
        if (c0j2a2 != null) {
            c0j2a2.onCreate((SchemaInfo) aLambdaS131S0400000_11.l2, (LaunchData) aLambdaS131S0400000_11.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BdpUnityGameSdkService bdpUnityGameSdkService = (BdpUnityGameSdkService) BdpManager.getInst().getService(BdpUnityGameSdkService.class);
        String index = ((UnityJsModel) aLambdaS131S0400000_11.l2).getIndex();
        TMGRuntime tMGRuntime = ((UnityJsEngine) aLambdaS131S0400000_11.l3).jsRuntime;
        Intrinsics.checkNotNull(tMGRuntime);
        return bdpUnityGameSdkService.loadUnityGameScript(index, tMGRuntime, new ALambdaS12S0400100_11((Function2) aLambdaS131S0400000_11.l1, (Function2<? super TimeMeter, ? super JsRuntime, Unit>) aLambdaS131S0400000_11.l0, (TimeMeter) aLambdaS131S0400000_11.l3, (UnityJsEngine) aLambdaS131S0400000_11.l2, (UnityJsModel) jElapsedRealtime, 1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        BdpPool.postMain(100L, new ALambdaS842S0100000_11((UnityGameActivityProxyHelper) aLambdaS131S0400000_11.l3, 302));
        UnityGameActivityProxyHelper unityGameActivityProxyHelper = (UnityGameActivityProxyHelper) aLambdaS131S0400000_11.l3;
        unityGameActivityProxyHelper.localGamePlusAbility = unityGameActivityProxyHelper.createLocalGameAbility((MiniAppFileDao) aLambdaS131S0400000_11.l0);
        UnityGameActivityProxyHelper unityGameActivityProxyHelper2 = (UnityGameActivityProxyHelper) aLambdaS131S0400000_11.l3;
        C0J2A c0j2a = unityGameActivityProxyHelper2.localGamePlusAbility;
        Intrinsics.checkNotNull(c0j2a);
        unityGameActivityProxyHelper2.iGameAbility = c0j2a;
        C0J2A c0j2a2 = ((UnityGameActivityProxyHelper) aLambdaS131S0400000_11.l3).iGameAbility;
        if (c0j2a2 != null) {
            c0j2a2.onCreate((SchemaInfo) aLambdaS131S0400000_11.l2, (LaunchData) aLambdaS131S0400000_11.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        try {
            GameTimeline gameTimeline = (GameTimeline) aLambdaS131S0400000_11.l3;
            GameTimeline.LJIIIZ(gameTimeline, gameTimeline.mColdLaunchRouteId, (String) ((Ref.ObjectRef) aLambdaS131S0400000_11.l1).element, (String) ((Ref.ObjectRef) aLambdaS131S0400000_11.l2).element, LiveAudienceAvatarConfig.DEFAULT, false, 0L, (JSONObject) aLambdaS131S0400000_11.l0, 32);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.rep1.gam53.GameTimeline$pkgLoadEndEventForUnity$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        String absolutePath;
        Activity activity = (Activity) aLambdaS131S0400000_11.l0;
        Bitmap bitmap = (Bitmap) aLambdaS131S0400000_11.l1;
        File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(activity, SnapshotManager.compressSnapshot(SnapshotManager.getCropBitmap(bitmap, Math.min(bitmap.getWidth(), ((Bitmap) aLambdaS131S0400000_11.l1).getHeight()), Math.min(((Bitmap) aLambdaS131S0400000_11.l1).getWidth(), ((Bitmap) aLambdaS131S0400000_11.l1).getHeight()))));
        if (fileSaveSnapshotFile != null) {
            absolutePath = fileSaveSnapshotFile.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        BdpPool.runOnMain(new ALambdaS140S1200000_11((Function1) aLambdaS131S0400000_11.l2, (Function1<? super String, Unit>) absolutePath, (String) aLambdaS131S0400000_11.l3, (LiveAnchorPlugin) 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(((Bundle) aLambdaS131S0400000_11.l1).getString("real_schema_info"));
        if (schemaInfo == null) {
            BdpLogger.e(((BdpHostMiniGameViewServiceImpl) aLambdaS131S0400000_11.l3).a, "#addGameContainer (failed: SchemaInfo is null)");
            BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS131S0400000_11.l0;
            String code = ErrorCode.MAIN.SCHEME_NULL_ERROR.getCode();
            Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
            bdpAppStatusListener.onLaunchFinish(Integer.parseInt(code), "#addGameContainer (failed: SchemaInfo is null)", null);
        } else {
            SafeBundle safeBundle = new SafeBundle((Bundle) aLambdaS131S0400000_11.l1);
            BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
            bdpStartUpParam.setAppContainer((BdpAppContainer) aLambdaS131S0400000_11.l2);
            ((IBdpMiniGameViewService) BdpManager.getInst().getService(IBdpMiniGameViewService.class)).openMiniGameView(schemaInfo, safeBundle, bdpStartUpParam, (BdpAppStatusListener) aLambdaS131S0400000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        TaskResultCallback taskResultCallback;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) aLambdaS131S0400000_11.l1).entrySet()) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) entry.getValue());
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                linkedHashMap.put(entry.getKey(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("executeModel() ipc 通信。图片入参文件转 bitmap 为 null\nbitmapFile = ");
                sb.append((String) entry.getValue());
                BdpLogger.e("MainStrategyProviderImpl", StringBuilderCache.release(sb));
            }
        }
        final IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS131S0400000_11.l2;
        if (ipcBaseCallback != null) {
            taskResultCallback = new TaskResultCallback() { // from class: X.0Icm
                @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
                public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
                    ipcBaseCallback.onResponse(100, null, new TaskResultIpcWrapper(z, strategyError, jSONObject, jSONObject2, pitayaPackageInfo));
                }
            };
        } else {
            taskResultCallback = null;
        }
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).executeModel((TaskConfig) aLambdaS131S0400000_11.l3, taskResultCallback, (JSONObject) aLambdaS131S0400000_11.l0, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        ((UnityJsEngine) aLambdaS131S0400000_11.l3).loadingView.updateGameLoadProgress(WebGlGameLoadingState.BIND_GAME_ENGINE_SUCCESS.getProgress());
        ((UnityJsEngine) aLambdaS131S0400000_11.l3).loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_GAME_JS_START.getProgress());
        ALambdaS131S0400000_11 aLambdaS131S0400000_112 = new ALambdaS131S0400000_11((UnityJsModel) aLambdaS131S0400000_11.l2, (UnityJsModel) aLambdaS131S0400000_11.l3, (UnityJsEngine) aLambdaS131S0400000_11.l1, (Function2<? super TimeMeter, ? super JsRuntime, Unit>) aLambdaS131S0400000_11.l0, (TimeMeter) 4);
        if (C482810Ipo.LJ()) {
            return ((UnityJsEngine) aLambdaS131S0400000_11.l3).registerNativeSCConfig((UnityJsModel) aLambdaS131S0400000_11.l2).join(new ALambdaS587S0200000_11((UnityJsEngine) aLambdaS131S0400000_11.l3, (UnityJsModel) aLambdaS131S0400000_11.l2, 113)).join(new ALambdaS948S0100000_11(aLambdaS131S0400000_112, (Function0<Chain<Throwable>>) 238));
        }
        return (Chain) aLambdaS131S0400000_112.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        String str = ((BdpAwemeService.AwemeOfficialAccountInfo) aLambdaS131S0400000_11.l2).mAvatar;
        if (str != null && str.length() != 0) {
            ((RelativeLayout) aLambdaS131S0400000_11.l0).setVisibility(0);
            RelativeLayout awemeInfoView = ((AbsMoreMenuDialog) aLambdaS131S0400000_11.l3).getAwemeInfoView();
            if (awemeInfoView != null) {
                awemeInfoView.setVisibility(0);
            }
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(((BdpAwemeService.AwemeOfficialAccountInfo) aLambdaS131S0400000_11.l2).mAvatar));
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0J8i
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                }
            });
            bdpLoadImageOptions.into((RoundedImageView) aLambdaS131S0400000_11.l1);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(((AbsMoreMenuDialog) aLambdaS131S0400000_11.l3).getMAppContext().getCurrentActivity(), bdpLoadImageOptions);
        } else {
            RelativeLayout awemeInfoView2 = ((AbsMoreMenuDialog) aLambdaS131S0400000_11.l3).getAwemeInfoView();
            if (awemeInfoView2 != null) {
                awemeInfoView2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        AbsoluteLayout.LayoutParams layoutParams;
        try {
            C0JSK c0jsk = new C0JSK((ParamsProvider) aLambdaS131S0400000_11.l1);
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doAddView : ");
                sb.append(c0jsk);
                BdpLogger.i("ReaderComponent", StringBuilderCache.release(sb));
            }
            if (c0jsk.LIZIZ) {
                int i = c0jsk.LJ;
                int i2 = c0jsk.LJFF;
                int webScrollX = c0jsk.LIZJ;
                int webScrollY = c0jsk.LIZLLL;
                if (!c0jsk.LJIIJ && !c0jsk.LJIIIIZZ) {
                    webScrollX -= ((AbsoluteLayout) aLambdaS131S0400000_11.l0).getWebScrollX();
                    webScrollY -= ((AbsoluteLayout) aLambdaS131S0400000_11.l0).getWebScrollY();
                }
                layoutParams = new AbsoluteLayout.LayoutParams(i, i2, webScrollX, webScrollY);
            } else {
                layoutParams = new AbsoluteLayout.LayoutParams(-1, -1, 0, 0);
            }
            if (c0jsk.LJII) {
                layoutParams.zIndex = c0jsk.LJI;
            }
            if (c0jsk.LJIIIZ) {
                layoutParams.isFixed = c0jsk.LJIIIIZZ;
            }
            ((AbsoluteLayout) aLambdaS131S0400000_11.l0).addView((Reader) aLambdaS131S0400000_11.l2, layoutParams);
            Lazy<PerformanceMonitor> lazy = PerformanceMonitor.LJ;
            C0JSL.LIZ().LIZ();
            WebEventCallback webEventCallback = (WebEventCallback) aLambdaS131S0400000_11.l3;
            if (webEventCallback != null) {
                webEventCallback.invokeHandler(ApiCallbackData.Builder.Companion.createOk("insertNovelRender").toString());
            }
        } catch (JsonFieldConstraintException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ReaderComponent$onCreateView$1", "inv1", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
            BdpLogger.e("ReaderComponent", e);
            WebEventCallback webEventCallback2 = (WebEventCallback) aLambdaS131S0400000_11.l3;
            if (webEventCallback2 != null) {
                webEventCallback2.invokeHandler(CallbackDataHelper.buildInternalError("insertNovelRender", "reader view model parse fail").toString());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.rea1.ReaderComponent$onCreateView$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("ReaderComponent", th);
            WebEventCallback webEventCallback3 = (WebEventCallback) aLambdaS131S0400000_11.l3;
            if (webEventCallback3 != null) {
                webEventCallback3.invokeHandler(CallbackDataHelper.buildInternalError("insertNovelRender", "unknown error").toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        int iIntValue;
        int height = ((BulletLocation) aLambdaS131S0400000_11.l2).getHeight();
        VerticalPosition verticalPosition = ((BulletLocation) aLambdaS131S0400000_11.l2).getVerticalPosition();
        int[] iArr = C0J14.LIZ;
        int i = iArr[verticalPosition.ordinal()];
        if (i != 1) {
            if (i == 3) {
                BulletLocation bulletLocation = (BulletLocation) aLambdaS131S0400000_11.l2;
                bulletLocation.setTop(bulletLocation.getTop());
                height = -1;
            }
        } else {
            BulletLocation bulletLocation2 = (BulletLocation) aLambdaS131S0400000_11.l2;
            bulletLocation2.setTop(bulletLocation2.getTop());
        }
        C2226751Byo c2226751Byo = (C2226751Byo) aLambdaS131S0400000_11.l0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((BulletLocation) aLambdaS131S0400000_11.l2).getWidth(), height);
        BulletLocation bulletLocation3 = (BulletLocation) aLambdaS131S0400000_11.l2;
        layoutParams.leftMargin = bulletLocation3.getLeft();
        int i2 = iArr[bulletLocation3.getVerticalPosition().ordinal()];
        int iIntValue2 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    Integer top = bulletLocation3.getTop();
                    if (top != null) {
                        iIntValue = top.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    layoutParams.topMargin = iIntValue;
                    Integer bottom = bulletLocation3.getBottom();
                    if (bottom != null) {
                        iIntValue2 = bottom.intValue();
                    }
                    layoutParams.bottomMargin = iIntValue2;
                    layoutParams.gravity = 80;
                }
            } else {
                Integer bottom2 = bulletLocation3.getBottom();
                if (bottom2 != null) {
                    iIntValue2 = bottom2.intValue();
                }
                layoutParams.bottomMargin = iIntValue2;
                layoutParams.gravity = 80;
            }
        } else {
            Integer top2 = bulletLocation3.getTop();
            if (top2 != null) {
                iIntValue2 = top2.intValue();
            }
            layoutParams.topMargin = iIntValue2;
            layoutParams.gravity = 48;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2226751Byo, layoutParams);
        BdpPool.runOnMain(new ALambdaS285S0300000_11((C2226751Byo) aLambdaS131S0400000_11.l0, (MiniGameBulletCard) aLambdaS131S0400000_11.l3, (C2226471ByM) aLambdaS131S0400000_11.l1, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS131S0400000_11 aLambdaS131S0400000_11) {
        ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent;
        NativeComponentService nativeComponentService = (NativeComponentService) ((InsertWebViewApiHandler) aLambdaS131S0400000_11.l3).getContext().getService(NativeComponentService.class);
        NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.WEB;
        nativeComponentService.setComponentExperiment(nativeComponent, (JSONObject) aLambdaS131S0400000_11.l2);
        if (nativeComponentService.isComponentExperiment(nativeComponent)) {
            String str = ((C0JRQ) aLambdaS131S0400000_11.l1).LIZLLL;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.htmlId");
            Integer num = ((C0JRQ) aLambdaS131S0400000_11.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(num, "paramParser.webViewId");
            extendDataFetchResultCreateComponent = nativeComponentService.createComponentV1(str, num.intValue(), nativeComponent, NativeComponentService.RenderType.COVER, ParamsProvider.Companion.from((JSONObject) aLambdaS131S0400000_11.l2));
        } else {
            Integer num2 = ((C0JRQ) aLambdaS131S0400000_11.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.webViewId");
            int iIntValue = num2.intValue();
            String str2 = ((C0JRQ) aLambdaS131S0400000_11.l1).LIZLLL;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.htmlId");
            extendDataFetchResultCreateComponent = nativeComponentService.createComponent(iIntValue, "webHtml", Integer.parseInt(str2), ParamsProvider.Companion.from((JSONObject) aLambdaS131S0400000_11.l2), null);
        }
        if (!extendDataFetchResultCreateComponent.isSuccess()) {
            ((InsertWebViewApiHandler) aLambdaS131S0400000_11.l3).callbackData(ComponentApiCallbackDataHelper.INSTANCE.buildComponentApiFail((ApiInvokeInfo) aLambdaS131S0400000_11.l0, extendDataFetchResultCreateComponent));
        } else {
            InsertWebViewApiHandler insertWebViewApiHandler = (InsertWebViewApiHandler) aLambdaS131S0400000_11.l3;
            C0JRU c0jru = new C0JRU();
            String str3 = ((C0JRQ) aLambdaS131S0400000_11.l1).LIZLLL;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.htmlId");
            c0jru.LIZ.put("webViewId", Integer.valueOf(Integer.parseInt(str3)));
            insertWebViewApiHandler.callbackOk(c0jru.LIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo, AbsMoreMenuDialog absMoreMenuDialog, RelativeLayout relativeLayout, RoundedImageView roundedImageView, int i) {
        super(0);
        this.$t = i;
        this.l2 = awemeOfficialAccountInfo;
        this.l3 = absMoreMenuDialog;
        this.l0 = relativeLayout;
        this.l1 = roundedImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(ParamsProvider paramsProvider, AbsoluteLayout absoluteLayout, Reader reader, WebEventCallback webEventCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = paramsProvider;
        this.l0 = absoluteLayout;
        this.l2 = reader;
        this.l3 = webEventCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(Bundle bundle, BdpHostMiniGameViewServiceImpl bdpHostMiniGameViewServiceImpl, BdpAppStatusListener bdpAppStatusListener, BdpAppContainer bdpAppContainer, int i) {
        super(0);
        this.$t = i;
        this.l1 = bundle;
        this.l3 = bdpHostMiniGameViewServiceImpl;
        this.l0 = bdpAppStatusListener;
        this.l2 = bdpAppContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(BulletLocation bulletLocation, C2226751Byo c2226751Byo, MiniGameBulletCard miniGameBulletCard, C2226471ByM c2226471ByM, int i) {
        super(0);
        this.$t = i;
        this.l2 = bulletLocation;
        this.l0 = c2226751Byo;
        this.l3 = miniGameBulletCard;
        this.l1 = c2226471ByM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0400000_11(Activity activity, Activity activity2, Bitmap bitmap, Function1<? super String, Unit> function1, LiveAnchorPlugin liveAnchorPlugin) {
        super(0);
        this.$t = liveAnchorPlugin;
        this.l0 = activity;
        this.l1 = activity2;
        this.l2 = bitmap;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0400000_11(Activity activity, Activity activity2, Ref.ObjectRef<DebugSettingHelper.ErrorReason> objectRef, Runnable runnable, Runnable runnable2) {
        super(0);
        this.$t = runnable2;
        this.l0 = activity;
        this.l1 = activity2;
        this.l3 = objectRef;
        this.l2 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0400000_11(UnityJsModel unityJsModel, UnityJsModel unityJsModel2, UnityJsEngine unityJsEngine, Function2<? super TimeMeter, ? super JsRuntime, Unit> function2, TimeMeter timeMeter) {
        super(0);
        this.$t = timeMeter;
        this.l2 = unityJsModel;
        this.l3 = unityJsModel2;
        this.l1 = unityJsEngine;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0400000_11(UnityGameActivityProxyHelper unityGameActivityProxyHelper, MiniAppFileDao miniAppFileDao, SchemaInfo schemaInfo, LaunchData launchData, int i) {
        super(0);
        this.$t = i;
        this.l3 = unityGameActivityProxyHelper;
        this.l0 = miniAppFileDao;
        this.l2 = schemaInfo;
        this.l1 = launchData;
    }
}
