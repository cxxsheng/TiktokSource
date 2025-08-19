package com.minigame.merge.miniapp;

import X.C0J23;
import X.C0J27;
import X.C0J2B;
import X.C0J2S;
import X.C0J4I;
import X.C0JGA;
import X.C477550IhK;
import X.C481550Inm;
import X.C484670Iso;
import X.C485530IuC;
import X.C488540Iz3;
import X.C496360JRv;
import X.InterfaceC1793130wea;
import X.InterfaceC1793660wfR;
import X.InterfaceC487020Iwb;
import X.InterfaceC489530J1o;
import Y.ARunnableS148S0000000_11;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import android.text.TextUtils;
import android.view.Choreographer;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.more.common.entity.MGMetaInfoDataEntity;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class GameModuleManagerServiceImpl extends IGameModuleManagerService {
    public final Class<?> mGameLiveImplClass;
    public AbsGameLiveService mGameLiveService;

    private AntiAddictionMgr getAntiAddictionMgr() {
        return (AntiAddictionMgr) getAppContext().getService(GameHealthService.class);
    }

    public static /* synthetic */ void lambda$getGameActivity$0() {
        BdpLogger.d("GameModuleManagerServiceImpl", "onEnvReady...");
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public InterfaceC1793130wea getGameRecordManager() {
        return (InterfaceC1793130wea) getAppContext().getService(GameRecordManager.class);
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public InterfaceC1793660wfR getPreEditManager() {
        return (InterfaceC1793660wfR) getAppContext().getService(PreEditManager.class);
    }

    private void handleTeenMode() {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS150S0200000_11(this, (AwemeMainIpcProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(AwemeMainIpcProvider.class), 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getGameActivity$1() {
        BdpLogger.d("GameModuleManagerServiceImpl", "firstFramePaint...");
        setGameInfoTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getGameActivity$2() {
        BdpLogger.d("GameModuleManagerServiceImpl", "fail...");
        C481550Inm.LIZJ(getAppContext(), GeckoXAdapter.INVALID_BUCKET_ID, "xplay init fail");
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public String getMarkConfig() {
        String markConfigForMp = new MarkArrowHelper(getAppContext()).getMarkConfigForMp();
        if (markConfigForMp == null) {
            return "";
        }
        return markConfigForMp;
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onHide() {
        ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).onEnterBackground();
        getAntiAddictionMgr().onAppHide();
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onShow() {
        ((GameRecordManager) getAppContext().getService(GameRecordManager.class)).onEnterForeground();
        getAntiAddictionMgr().onAppShow();
    }

    private void setGameInfoTask() {
        PerformanceService performanceService = (PerformanceService) getAppContext().getService(PerformanceService.class);
        performanceService.setFpsMonitorTask(new C0JGA(getAppContext(), Choreographer.getInstance()));
        if (performanceService.isReportPerformance()) {
            ((PerformanceService) getAppContext().getService(PerformanceService.class)).setGameInfoTask(new GameInfoTask(getAppContext()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public AppBaseModule[] getDependAppBaseModule() {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.minigame.merge.appbase.module.GameLiveModule").newInstance();
            if (AppBaseModule.class.isInstance(objNewInstance)) {
                Object objCast = AppBaseModule.class.cast(objNewInstance);
                if (objCast != null) {
                    return new AppBaseModule[]{objCast};
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.uti.ReflexUtil", "tryNewImpl", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.d("ReflexUtil", "tryNewImpl Exception", th);
        }
        return new AppBaseModule[0];
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onPayStateChanged(String str) {
        AbsGameLiveService absGameLiveService = this.mGameLiveService;
        if (absGameLiveService != null) {
            absGameLiveService.onPayStateChanged(str);
        }
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void initServiceMap(BdpAppContext bdpAppContext) {
        bdpAppContext.registerService(IGameLiveService.class, newGameLiveService(bdpAppContext));
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void onGameInstall(JSONArray jSONArray) {
        ((MoreGameManager) getAppContext().getService(MoreGameManager.class)).initOnPkgInstalled(jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleTeenMode$4(AwemeMainIpcProvider awemeMainIpcProvider) {
        awemeMainIpcProvider.getTeenMode(getAppContext().e.getAppId(), new IpcBaseCallback() { // from class: X.0J3J
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str, Object obj) {
                this.LIZ.lambda$handleTeenMode$3(i, str, (Boolean) obj);
            }
        });
    }

    private AbsGameLiveService newGameLiveService(BdpAppContext bdpAppContext) {
        AbsGameLiveService stub = (AbsGameLiveService) C0J2S.LIZ(this.mGameLiveImplClass, AbsGameLiveService.class, BdpAppContext.class, bdpAppContext);
        if (stub == null) {
            stub = new AbsGameLiveService.Stub(bdpAppContext);
        }
        this.mGameLiveService = stub;
        return stub;
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void handleHostClientLoginResult(InterfaceC487020Iwb interfaceC487020Iwb) {
        handleTeenMode();
        getAntiAddictionMgr().pollTiming(1);
        AbsGameLiveService absGameLiveService = this.mGameLiveService;
        if (absGameLiveService != null) {
            absGameLiveService.onTimeToCheckLive(2);
        }
    }

    public GameModuleManagerServiceImpl(C484670Iso c484670Iso) {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        super(c484670Iso);
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.uti.ReflexUtil", "trlocla", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl");
            sb.append(" not found!");
            AppBrandLogger.d("ReflexUtil", StringBuilderCache.release(sb));
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        this.mGameLiveImplClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public void coverByTransparentActivity(boolean z) {
        FragmentActivity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        Object objCallMethod = ReflectUtil.callMethod(currentActivity, "getActivityProxy", new Object[0]);
        if (objCallMethod instanceof C0J2B) {
            ((C0J2B) objCallMethod).isCoverByTransparentActivity = z;
        } else {
            if (!(objCallMethod instanceof BaseAppbrandGameActivity)) {
                return;
            }
            ((BaseAppbrandGameActivity) objCallMethod).isCoverByTransparentActivity = z;
        }
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public C485530IuC callMGNavTo(NavigateToMiniAppEntity navigateToMiniAppEntity) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strMkMsg;
        C477550IhK c477550IhK;
        C484670Iso appContext = getAppContext();
        if (navigateToMiniAppEntity.getExtraData() == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(navigateToMiniAppEntity.getExtraData());
        }
        C0J4I boxHelper = ((MoreGameManager) appContext.getService(MoreGameManager.class)).getBoxHelper();
        String location = navigateToMiniAppEntity.getLocation();
        String appId = navigateToMiniAppEntity.getAppId();
        String versionType = navigateToMiniAppEntity.getVersionType();
        String query = navigateToMiniAppEntity.getQuery();
        boxHelper.getClass();
        if (TextUtils.isEmpty(location)) {
            strMkMsg = MGUtil.mkMsg(false, "location is required");
        } else {
            JSONObject readContent = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getReadContent();
            if (readContent == null) {
                strMkMsg = MGUtil.mkMsg(false, "cannot get data");
            } else {
                MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData = MGUtil.str2AppMetaInfoData(readContent.optString("originInfo"));
                if (mGMetaInfoDataEntityStr2AppMetaInfoData == null) {
                    strMkMsg = MGUtil.mkMsg(false, "cannot rebuild originInfo");
                } else {
                    JSONObject jSONObjectOptJSONObject = readContent.optJSONObject("targetInfoMap");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(appId)) {
                        MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData2 = MGUtil.str2AppMetaInfoData(jSONObjectOptJSONObject.optString(appId));
                        if (mGMetaInfoDataEntityStr2AppMetaInfoData2 == null) {
                            strMkMsg = MGUtil.mkMsg(false, "cannot rebuild targetInfo");
                        } else {
                            JSONObject launchOption = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getLaunchOption(appId);
                            if (TextUtils.isEmpty(versionType)) {
                                versionType = launchOption.optString("versionType");
                            }
                            mGMetaInfoDataEntityStr2AppMetaInfoData2.g = versionType;
                            C477550IhK c477550IhK2 = new C477550IhK(launchOption);
                            if (!TextUtils.isEmpty(query)) {
                                c477550IhK2.LIZIZ(query, "query");
                            }
                            if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                c477550IhK = new C477550IhK(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            } else {
                                c477550IhK = new C477550IhK(launchOption.optJSONObject("extraData"));
                            }
                            c477550IhK.LIZIZ(location, "location");
                            c477550IhK2.LIZIZ(c477550IhK.LIZ(), "extraData");
                            strMkMsg = C488540Iz3.LIZ(boxHelper.LIZJ, mGMetaInfoDataEntityStr2AppMetaInfoData, mGMetaInfoDataEntityStr2AppMetaInfoData2, c477550IhK2.LIZ(), false, false);
                        }
                    } else {
                        strMkMsg = MGUtil.mkMsg(false, "cannot get targetInfo");
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callMGNavTo: resp ");
        sb.append(strMkMsg);
        AppBrandLogger.d("_MG_C.api", StringBuilderCache.release(sb));
        if (MGUtil.getResFromMsg(strMkMsg)) {
            return new C485530IuC(true, null);
        }
        return new C485530IuC(true, strMkMsg.replace("fail: ", ""));
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onShow();
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            onHide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleTeenMode$3(int i, String str, Boolean bool) {
        if (i == 100 && bool != null) {
            if (bool.booleanValue()) {
                ((AntiAddictionMgr) getAppContext().getService(GameHealthService.class)).applyTeenTip(C496360JRv.LJIJJLI(R.string.__res_0x7f1157ff));
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTeenMode ipc error, code=");
            sb.append(i);
            sb.append(", msg=");
            sb.append(str);
            BdpLogger.e("GameModuleManagerServiceImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.minigame.merge.miniapphost.game.IGameModuleManagerService
    public InterfaceC489530J1o getGameActivity(FragmentActivity fragmentActivity, String str, boolean z) {
        if (MonsterSingleTon.getServiceFromMap(IBatManManger.class, false) == null) {
            BatmanManagerDefaultImpl.LJJI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId ");
        sb.append(str);
        BdpLogger.d("TAG", StringBuilderCache.release(sb));
        if (getAppContext().e.isCloudNormalGame()) {
            BdpLogger.d("TAG", "isCloud ...");
            return new C0J27(getAppContext(), fragmentActivity, new ARunnableS148S0000000_11(0), new ARunnableS347S0100000_11(this, 5), new ARunnableS347S0100000_11(this, 17));
        }
        BdpLogger.d("TAG", "isLocal ...");
        return new C0J23(getAppContext(), fragmentActivity);
    }
}
