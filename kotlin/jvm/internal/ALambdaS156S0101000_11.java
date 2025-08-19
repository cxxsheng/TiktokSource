package kotlin.jvm.internal;

import X.C0IV4;
import X.C485550IuE;
import X.InterfaceC485590IuI;
import X.InterfaceC492940JEr;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmPermissionDialog;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.bdp.unitycontainer.loading.LoadingErrorCode;
import com.bytedance.minigame.cloudgame.UnityCloudGameAbility;
import com.bytedance.minigame.common.GameReStartUtil;
import com.bytedance.minigame.directplay.UnityGameActivityProxyHelper;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.timonbase.scene.SensesUpdateBroadcastReceiver;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS156S0101000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(int i, UnityCloudGameAbility unityCloudGameAbility, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = unityCloudGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(int i, Object obj, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(UnityGameActivity unityGameActivity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = unityGameActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(LaunchLoadingView launchLoadingView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = launchLoadingView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(NativeNestWebViewLoadBase nativeNestWebViewLoadBase, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = nativeNestWebViewLoadBase;
        this.i1 = i;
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
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        ((LaunchLoadingView) aLambdaS156S0101000_11.l0).setProgressTvVisibility(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        ((LaunchLoadingView) aLambdaS156S0101000_11.l0).setTargetProgress(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS156S0101000_11 aLambdaS156S0101000_11) throws JSONException {
        MiniAppBaseContainerActivity miniAppBaseContainerActivity = (MiniAppBaseContainerActivity) aLambdaS156S0101000_11.l0;
        int i = aLambdaS156S0101000_11.i1;
        miniAppBaseContainerActivity.moveBackOrFinish(i, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        ((NativeNestWebViewLoadBase) aLambdaS156S0101000_11.l0).mWebView.setOverScrollMode(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MicroApkConfirmPermissionDialog((BdpAppContext) aLambdaS156S0101000_11.l0, aLambdaS156S0101000_11.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i("UnityMixServiceImpl", "firstFramePaint");
        ((Function1) aLambdaS156S0101000_11.l0).invoke(Integer.valueOf(aLambdaS156S0101000_11.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        C0IV4<? extends Object> c0iv4 = SensesUpdateBroadcastReceiver.LIZIZ.get(Integer.valueOf(aLambdaS156S0101000_11.i1));
        if (c0iv4 != null) {
            c0iv4.LIZ(aLambdaS156S0101000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        ((DeviceMonitorService) aLambdaS156S0101000_11.l0).onMemoryWarning(aLambdaS156S0101000_11.i1);
        DeviceMonitorService deviceMonitorService = (DeviceMonitorService) aLambdaS156S0101000_11.l0;
        DeviceMonitorService.MemoryDialogManager memoryDialogManager = deviceMonitorService.mMemoryDialogManager;
        if (memoryDialogManager != null) {
            memoryDialogManager.tryPopUpDialog(deviceMonitorService.memoryWarningTimes, deviceMonitorService.memoryWarningAccLevel, deviceMonitorService.sysAvailMemoryMB);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        ((MiniAppView) aLambdaS156S0101000_11.l0).getMLoadingView().updateProgressTv(0, aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i(((UnityGameActivity) aLambdaS156S0101000_11.l0).TAG, "firstFramePaint");
        ((UnityGameActivity) aLambdaS156S0101000_11.l0).receiveFirstFrameEvent(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i(((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).TAG, "firstFramePaint");
        ((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).receiveFirstFrameEvent(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i(((UnityGameActivity) aLambdaS156S0101000_11.l0).TAG, "firstFramePaint");
        ((UnityGameActivity) aLambdaS156S0101000_11.l0).setGameInfoTask();
        ((UnityGameActivity) aLambdaS156S0101000_11.l0).receiveFirstFrameEvent(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i(((UnityGameActivity) aLambdaS156S0101000_11.l0).TAG, "firstFramePaint");
        ((UnityGameActivity) aLambdaS156S0101000_11.l0).setGameInfoTask();
        ((UnityGameActivity) aLambdaS156S0101000_11.l0).receiveFirstFrameEvent(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i(((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).TAG, "firstFramePaint");
        ((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).setGameInfoTask();
        ((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).receiveFirstFrameEvent(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        BdpLogger.i(((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).TAG, "firstFramePaint");
        ((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).setGameInfoTask();
        ((UnityGameActivityProxyHelper) aLambdaS156S0101000_11.l0).receiveFirstFrameEvent(aLambdaS156S0101000_11.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS156S0101000_11 aLambdaS156S0101000_11) throws JSONException {
        BdpLogger.i("UnityMixServiceImpl", "firstFramePaint");
        InterfaceC485590IuI interfaceC485590IuI = (InterfaceC485590IuI) aLambdaS156S0101000_11.l0;
        int i = aLambdaS156S0101000_11.i1;
        C485550IuE c485550IuE = (C485550IuE) interfaceC485590IuI;
        c485550IuE.LIZ.setGameInfoTask();
        c485550IuE.LIZ.receiveFirstFrameEvent(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        String str;
        if (aLambdaS156S0101000_11.i1 == 0) {
            ((UnityCloudGameAbility) aLambdaS156S0101000_11.l0).LIZIZ();
        } else {
            final UnityCloudGameAbility unityCloudGameAbility = (UnityCloudGameAbility) aLambdaS156S0101000_11.l0;
            MiniGameLaunchViewService miniGameLaunchViewService = (MiniGameLaunchViewService) unityCloudGameAbility.LIZ.getService(MiniGameLaunchViewService.class);
            LoadingErrorCode loadingErrorCode = LoadingErrorCode.CLOUD_GAME_PLUGIN_LOAD_FAILED;
            miniGameLaunchViewService.showGameLoadingFail(String.valueOf(loadingErrorCode.getValue()), loadingErrorCode.getDesc(), "重试", new InterfaceC492940JEr() { // from class: X.0Ial
                @Override // X.InterfaceC492940JEr
                public final void btnClick() {
                    GameReStartUtil.Companion.reStartGame(unityCloudGameAbility.LIZ);
                }
            });
            GameTimeline gameTimeline = (GameTimeline) unityCloudGameAbility.LIZ.getService(GameTimeline.class);
            LaunchData launchData = unityCloudGameAbility.getLaunchData();
            if (launchData == null || (str = launchData.routeId) == null) {
                str = "";
            }
            gameTimeline.loadFailed(str, LoadFailedType.MiniGameInitError.INSTANCE, "cloud game plugin load failed", loadingErrorCode.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS156S0101000_11 aLambdaS156S0101000_11) {
        JSONObject liveConfig;
        long j;
        GLiveGameConfigHelper mGameConfigHelper$minigame_ext_live_stream_release = ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMGameConfigHelper$minigame_ext_live_stream_release();
        AppConfig appConfigCache = ((PkgSources) ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getAppContext().getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            liveConfig = appConfigCache.getLiveConfig();
        } else {
            liveConfig = null;
        }
        mGameConfigHelper$minigame_ext_live_stream_release.parseConfig(liveConfig);
        if (!((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMPrepareHelper$minigame_ext_live_stream_release().checkUserInfo()) {
            BdpLogger.d("GLive.client.service", "onTimeToCheckLive: user not logged in");
        } else {
            GLiveStreamHelper mStreamHelper$minigame_ext_live_stream_release = ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMStreamHelper$minigame_ext_live_stream_release();
            if (mStreamHelper$minigame_ext_live_stream_release != null) {
                mStreamHelper$minigame_ext_live_stream_release.initHostEnv();
            }
            if (((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMSpHelper$minigame_ext_live_stream_release().canAutoShowLive()) {
                BdpLogger.d("GLive.client.service", "onTimeToCheckLive: triggerAutoLive");
                ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).triggerAutoLive();
            } else if (!((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMGameConfigHelper$minigame_ext_live_stream_release().getEnableEnterGuideModal()) {
                BdpLogger.d("GLive.client.service", "onTimeToCheckLive: game disable guide");
            } else if (Intrinsics.areEqual(Boolean.TRUE, ((AdApiService) ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getAppContext().getService(AdApiService.class)).isNewUser())) {
                BdpLogger.d("GLive.client.service", "onTimeToCheckLive: new user disable guide");
            } else if (!((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMSpHelper$minigame_ext_live_stream_release().needShowGuide2Live()) {
                BdpLogger.d("GLive.client.service", "onTimeToCheckLive: config disable guide");
            } else {
                if (aLambdaS156S0101000_11.i1 == 1) {
                    GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMCfgHelper$minigame_ext_live_stream_release();
                    Intrinsics.checkNotNullExpressionValue(GameSettings.BdpGameLiveConfig.START_GUIDE_DELAY.toString(), "START_GUIDE_DELAY.toString()");
                    j = mCfgHelper$minigame_ext_live_stream_release.getInt(r1, 3) * 1000;
                } else {
                    j = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTimeToCheckLive: checkAndShowGuide delay ");
                sb.append(j);
                sb.append("ms");
                BdpLogger.d("GLive.client.service", StringBuilderCache.release(sb));
                ((GameLiveServiceImpl) aLambdaS156S0101000_11.l0).getMGuideIntoHelper$minigame_ext_live_stream_release().checkAndShowGuide(j, AFLambdaS364S0000000_11.get$arr$(30));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(UnityGameActivityProxyHelper unityGameActivityProxyHelper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = unityGameActivityProxyHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS156S0101000_11(Function1 function1, Function1<? super Integer, Unit> function12, int i) {
        super(0);
        this.$t = i;
        this.l0 = function1;
        this.i1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(InterfaceC485590IuI interfaceC485590IuI, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interfaceC485590IuI;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(DeviceMonitorService deviceMonitorService, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = deviceMonitorService;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(GameLiveServiceImpl gameLiveServiceImpl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = gameLiveServiceImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(BdpAppContext bdpAppContext, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = bdpAppContext;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(MiniAppView miniAppView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = miniAppView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS156S0101000_11(MiniAppBaseContainerActivity miniAppBaseContainerActivity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = miniAppBaseContainerActivity;
        this.i1 = i;
    }
}
