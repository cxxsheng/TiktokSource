package com.ss.android.ugc.aweme.live.livehostimpl;

import O.O;
import X.C0B4N;
import X.C0VMG;
import X.C0VSU;
import X.C0YU2;
import X.C10935049i;
import X.C12D3;
import X.C1621630sBy;
import X.C20049013Px;
import X.C2246781Cq1;
import X.C2360621HMb;
import X.C2360671HMg;
import X.C692702gM;
import X.C909570ZfU;
import X.C919390ZvK;
import X.C937420aOP;
import X.InterfaceC1034210cuW;
import X.InterfaceC10936049j;
import X.InterfaceC1269100j1N;
import X.InterfaceC2360691HMi;
import X.InterfaceC300720Bjn;
import X.InterfaceC300730Bjo;
import X.InterfaceC300740Bjp;
import Y.ACListenerS569S0100000_51;
import Y.AConsumerS138S0100000_51;
import Y.AObjectS338S0100000_51;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveCircleHashTag;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback;
import com.bytedance.android.livehostapi.foundation.depend.SwitchAccountSource;
import com.bytedance.android.livehostapi.hostdefault.HostAppDefault;
import com.bytedance.android.livesdk.utils.LiveLoggerUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveDummyActivity;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.xiaomi.clientreport.data.Config;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class LiveHostApp extends HostAppDefault {
    public IChallengeDetailService challengeDetailService = ChallengeDetailServiceImpl.LIZ();
    public C2360671HMg liveGameCenterService;
    public C12D3 liveOpenPlatFormGameService;

    public static /* synthetic */ IExternalService LJFF(IToolsPluginInstallCallback iToolsPluginInstallCallback, IExternalService iExternalService) {
        lambda$installToolsPlugin$3(iToolsPluginInstallCallback, iExternalService);
        return iExternalService;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getAudioAccessibilityServiceName() {
        return "com.ss.android.ugc.aweme.live.livehostimpl.AudioAccessibilityService";
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getBgBroadcastServiceName() {
        return "com.ss.android.ugc.aweme.live.livehostimpl.BgBroadcastService";
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public String getRecordServiceName() {
        return "com.ss.android.ugc.aweme.live.livehostimpl.RecordService";
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean startVideoRecordActivity(Activity activity, String str) {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public ITTNetNQEConfigHelper getTTNetNQEConfigHelper() {
        return C919390ZvK.LIZ;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public C0B4N avatarBorderController() {
        return new C2246781Cq1();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getCurrentActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getMainActivity() {
        return ActivityStack.getMainActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Boolean isAvatarAnimRunning() {
        return Boolean.valueOf(C0YU2.LJIJ);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public List<Activity> getAllActivity() {
        return LiveHostOuterService.LJ().getAllActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public List<Class> getAllLiveActivity() {
        return LiveHostOuterService.LJ().getAllLiveActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public long getAppStorageByMB() {
        return DeviceInfo.LJFF(C1621630sBy.LJI()) / Config.DEFAULT_MAX_FILE_LENGTH;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HMg] */
    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public InterfaceC300740Bjp getGameCenterService() {
        if (this.liveGameCenterService == null) {
            this.liveGameCenterService = new InterfaceC300740Bjp() { // from class: X.1HMg
            };
        }
        return this.liveGameCenterService;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12D3] */
    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public IHostOpenPlatformGameService getOpenPlatformGameService() {
        if (this.liveOpenPlatFormGameService == null) {
            this.liveOpenPlatFormGameService = new IHostOpenPlatformGameService() { // from class: X.12D3
                @Override // com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService
                public final IXplayApi getXplayApiV2() {
                    return C19760612Cz.LIZ;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService
                public final void updateMicroRecord(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    MiniAppServiceProxy.inst().getService().updateMicroRecord(schema);
                }
            };
        }
        return this.liveOpenPlatFormGameService;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public Activity getPreviousActivity() {
        return LiveHostOuterService.LJ().getPreviousActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public int getRenderThreadId() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            return iLiveOuterServiceLLLLLLIL.getRenderThreadId();
        }
        return -1;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String getSessionId() {
        return LiveHostOuterService.LJ().getSessionId();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public String getTimingCloseActivityName() {
        return LiveHostOuterService.LJ().getTimingCloseActivityName();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Activity getTopActivity() {
        return LiveHostOuterService.LJ().getTopActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Boolean isHostPlaying() {
        return LiveHostOuterService.LJ().isHostPlaying();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public Boolean isHostUnMutePlaying() {
        return LiveHostOuterService.LJ().isHostUnMutePlaying();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean isToolsPluginReady() {
        if (IExternalService.Companion.getOrNull() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public boolean shouldUseScopedStorage() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllWatchLiveActivity() {
        return LiveHostOuterService.LJ().getAllWatchLiveActivity();
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Class getLiveActivityClass() {
        if (LiveOuterService.LLLLLLIL() != null) {
            return LiveOuterService.LLLLLLIL().getLivePlayActivityClass();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public long getTotalStorageByMB() {
        if (DeviceInfo.LJIL(C1621630sBy.LJI()) > 0) {
            return DeviceInfo.LJIIZILJ(C1621630sBy.LJI()) / Config.DEFAULT_MAX_FILE_LENGTH;
        }
        return DeviceInfo.getTotalInternalStorageSize() / Config.DEFAULT_MAX_FILE_LENGTH;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Map<String, String> getNQEParams() {
        HashMap map = new HashMap();
        try {
            C909570ZfU packetLossRateMetrics = TTNetInit.getPacketLossRateMetrics(1);
            map.put("quic_send_loss_rate", String.valueOf(packetLossRateMetrics.LIZ));
            map.put("quic_receive_loss_rate", String.valueOf(packetLossRateMetrics.LIZIZ));
            map.put("net_effective_connection_type", String.valueOf(TTNetInit.getEffectiveConnectionType()));
            map.put("video_download_speed", String.valueOf(C20049013Px.LIZLLL()));
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv140", "gnqep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return map;
        }
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public InterfaceC300730Bjo createHostWebViewHolder(final Activity activity) {
        return new InterfaceC300730Bjo(activity) { // from class: X.1HMe
            {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        };
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Long getDelayTimeDirect(String str) {
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public InterfaceC10936049j liveCircleView(Context context) {
        return new C10935049i(context);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllWatchLiveActivity(boolean z) {
        return LiveHostOuterService.LJ().getAllWatchLiveActivity(z);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Class getHostActivity(int i) {
        return ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getHostActivity(i);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void killChildProcess(Context context) {
        ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).killChildProcess(context);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void openWallet(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) LiveDummyActivity.class);
        intent.putExtra("intent_type", 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(String str) {
        return BrandService.INSTANCE.getString(str, (Map<String, String>) null);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Observable<String> getRecommendHashTag(C2360621HMb c2360621HMb) {
        Challenge challenge;
        LiveHashTag liveHashTag = c2360621HMb.LIZIZ;
        if (liveHashTag != null) {
            challenge = new Challenge();
            challenge.setCid(liveHashTag.getId());
            challenge.setChallengeName(liveHashTag.getName());
        } else {
            challenge = null;
        }
        return this.challengeDetailService.LJIILIIL(new ChallengeSelectParams(c2360621HMb.LIZ, challenge, c2360621HMb.LIZJ, c2360621HMb.LIZLLL, Boolean.valueOf(c2360621HMb.LJ).booleanValue()));
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(int i) {
        return BrandService.INSTANCE.getString(i, (Map<String, String>) null);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public void setStartLivePageSize2Camera(int i) {
        try {
            ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).setStartLivePageSize2Camera(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.liv140", "sestlivpagsiz2cam", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.i("BroadCastActivityUtil", O.C("setStartLivePageSize2Camera :", th.toString()));
        }
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N) {
        if (interfaceC1269100j1N == null) {
            return;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        interfaceC1269100j1N.LJ(appMonitor.isAppBackground(), true);
        appMonitor.getActivityCreatedObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 41));
        appMonitor.getActivityStartedObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 42));
        appMonitor.getActivityResumedObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 43));
        appMonitor.getActivityPausedObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 44));
        appMonitor.getActivityStoppedObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 45));
        appMonitor.getActivityDestroyedObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 46));
        appMonitor.getActivitySaveInstanceObSync().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 47));
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS138S0100000_51(interfaceC1269100j1N, 48));
    }

    public static /* synthetic */ IExternalService lambda$installToolsPlugin$3(IToolsPluginInstallCallback iToolsPluginInstallCallback, IExternalService iExternalService) {
        iToolsPluginInstallCallback.onSuccess();
        return iExternalService;
    }

    public static /* synthetic */ Unit lambda$installToolsPlugin$4(IToolsPluginInstallCallback iToolsPluginInstallCallback, Throwable th) {
        iToolsPluginInstallCallback.onFailure(th);
        return null;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(String str, HashMap<String, String> map) {
        return BrandService.INSTANCE.getString(str, map);
    }

    public static void lambda$registerLiveLifeCycleListener$0(InterfaceC1269100j1N interfaceC1269100j1N, C692702gM c692702gM) {
        if (c692702gM != null) {
            interfaceC1269100j1N.onActivityCreated(c692702gM.LIZ, c692702gM.LIZIZ);
        }
    }

    public static void lambda$registerLiveLifeCycleListener$1(InterfaceC1269100j1N interfaceC1269100j1N, C692702gM c692702gM) {
        if (c692702gM != null) {
            interfaceC1269100j1N.onActivitySaveInstanceState(c692702gM.LIZ, c692702gM.LIZIZ);
        }
    }

    public static /* synthetic */ void lambda$registerLiveLifeCycleListener$2(InterfaceC1269100j1N interfaceC1269100j1N, Boolean bool) {
        interfaceC1269100j1N.LJ(bool.booleanValue(), false);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public String replaceBrand(int i, HashMap<String, String> map) {
        return BrandService.INSTANCE.getString(i, map);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void installToolsPlugin(Context context, IToolsPluginInstallCallback iToolsPluginInstallCallback) {
        IExternalService.Companion.asyncSpi(context).execute(new AObjectS338S0100000_51(iToolsPluginInstallCallback, 3)).onFailure(new AObjectS338S0100000_51(iToolsPluginInstallCallback, 4));
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void sendHostLogEvent(String str, Bundle bundle) {
        if (TextUtils.equals(str, "host_event_flow_free_click")) {
            LiveHostOuterService.LJ().LJJIJIIJIL("click_free_flow");
        } else {
            if (!TextUtils.equals(str, "host_event_flow_free_popups")) {
                return;
            }
            LiveHostOuterService.LJ().LJJIJIIJIL("popups");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:5:0x0005, B:6:0x001d, B:7:0x0020, B:8:0x0023, B:9:0x002c, B:11:0x0032, B:12:0x0044, B:14:0x004c, B:15:0x005e), top: B:22:0x0005 }] */
    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void centerIconToast(android.content.Context r9, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            r8 = this;
            java.lang.String r0 = "1"
            if (r10 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "text"
            java.lang.Object r1 = r10.get(r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = "status"
            java.lang.Object r1 = r10.get(r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L68
            int r1 = r2.hashCode()     // Catch: java.lang.Throwable -> L68
            switch(r1) {
                case 49: goto L2c;
                case 50: goto L44;
                case 51: goto L5e;
                default: goto L20;
            }     // Catch: java.lang.Throwable -> L68
        L20:
            com.bytedance.common.utility.UIUtils.displayToast(r9, r5)     // Catch: java.lang.Throwable -> L68
        L23:
            com.bytedance.android.livesdk.utils.LiveLoggerUtil r1 = com.bytedance.android.livesdk.utils.LiveLoggerUtil.LIZ     // Catch: java.lang.Throwable -> L68
            r1.getClass()     // Catch: java.lang.Throwable -> L68
            com.bytedance.android.livesdk.utils.LiveLoggerUtil.LIZ(r5)     // Catch: java.lang.Throwable -> L68
            goto L67
        L2c:
            boolean r1 = r2.equals(r0)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L20
            X.0WHI r1 = new X.0WHI     // Catch: java.lang.Throwable -> L68
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L68
            r3 = 2131248081(0x7f0843d1, float:1.8112713E38)
            r2 = 0
            r4 = 0
            r6 = 2000(0x7d0, float:2.803E-42)
            r7 = 17
            r1.LIZ(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L68
            goto L23
        L44:
            java.lang.String r1 = "2"
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L20
            X.0WHI r1 = new X.0WHI     // Catch: java.lang.Throwable -> L68
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L68
            r3 = 2131248080(0x7f0843d0, float:1.811271E38)
            r2 = 0
            r4 = 0
            r6 = 2000(0x7d0, float:2.803E-42)
            r7 = 17
            r1.LIZ(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L68
            goto L23
        L5e:
            java.lang.String r1 = "3"
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L20
            goto L20
        L67:
            return
        L68:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "c.s.a.u.aw.l.liv3.liv140"
            java.lang.String r1 = "ceictoa"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r2, r1, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.livehostimpl.LiveHostApp.centerIconToast(android.content.Context, java.util.Map):void");
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void systemToast(Context context, String str, int i) {
        DmtToast.makeNeutralToast(context, str).show();
        LiveLoggerUtil.LIZ.getClass();
        LiveLoggerUtil.LIZ(str);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void centerToast(Context context, String str, int i) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof ICustomToast) {
            DmtToast.makeNeutralToast(currentActivity, str).show();
        } else {
            DmtToast.makeNeutralToast(context, str).show();
        }
        LiveLoggerUtil.LIZ.getClass();
        LiveLoggerUtil.LIZ(str);
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public void makeShowCustomToast(String str, int i, boolean z) {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Activity context = getTopActivity();
        DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(str);
        DuxToastCenterLocation duxToastCenterLocation = new DuxToastCenterLocation(0, 0);
        duxToastV2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        duxToastV2.LJFF(context, duxToastTextContent, null, duxToastCenterLocation, i, z, true, false);
        LiveLoggerUtil.LIZ.getClass();
        LiveLoggerUtil.LIZ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1HMh] */
    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public Dialog selectHashTag(Context context, C2360621HMb c2360621HMb, final InterfaceC2360691HMi interfaceC2360691HMi) {
        Challenge challenge;
        LiveHashTag liveHashTag = c2360621HMb.LIZIZ;
        if (liveHashTag != null) {
            challenge = new Challenge();
            challenge.setCid(liveHashTag.getId());
            challenge.setChallengeName(liveHashTag.getName());
        } else {
            challenge = null;
        }
        Dialog dialogLJIIIZ = this.challengeDetailService.LJIIIZ(context, new ChallengeSelectParams(c2360621HMb.LIZ, challenge, c2360621HMb.LIZJ, c2360621HMb.LIZLLL, Boolean.valueOf(c2360621HMb.LJ).booleanValue()), new IChallengeSelectCallback() { // from class: X.1HMh
            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZ() {
                interfaceC2360691HMi.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZJ() {
                interfaceC2360691HMi.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZLLL() {
                interfaceC2360691HMi.LJFF();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LJ(String str) {
                interfaceC2360691HMi.LIZLLL(str);
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LIZIZ(LiveCircleItem liveCircleItem) {
                interfaceC2360691HMi.LJ(new LiveCircleHashTag(liveCircleItem.circleId, liveCircleItem.circleName));
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback
            public final void LJFF(Challenge challenge2, String str, boolean z) {
                interfaceC2360691HMi.LIZJ(new LiveHashTag(challenge2.getCid(), challenge2.getChallengeName(), z, str));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJIIIZ);
        return dialogLJIIIZ;
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindMobileFullFragment(Activity activity, String str, String str2, final InterfaceC1034210cuW interfaceC1034210cuW) {
        ((C0VMG) AccountProxyService.bindService()).LIZIZ(activity, str2, null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.1HMc
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                if (i == 7 && i2 == 1) {
                    InterfaceC1034210cuW interfaceC1034210cuW2 = interfaceC1034210cuW;
                    if (interfaceC1034210cuW2 != null) {
                        interfaceC1034210cuW2.LIZ(true);
                        return;
                    }
                    return;
                }
                InterfaceC1034210cuW interfaceC1034210cuW3 = interfaceC1034210cuW;
                if (interfaceC1034210cuW3 != null) {
                    interfaceC1034210cuW3.LIZ(false);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public void showSwitchAccount(Activity activity, SwitchAccountSource switchAccountSource, final List<String> list, final C0VSU c0vsu) {
        if (activity == 0) {
            return;
        }
        IAccountSwitchRestartHandler.SwitchFrom switchFrom = IAccountSwitchRestartHandler.SwitchFrom.LIVE_MORE_FUNCTION_PANEL;
        if (switchAccountSource == SwitchAccountSource.SOURCE_PERSONAL_CENTER) {
            switchFrom = IAccountSwitchRestartHandler.SwitchFrom.LIVE_PERSONAL_CENTER;
        }
        AccountProxyService.loginService().LJIIIIZZ((LifecycleOwner) activity, switchFrom, new IAccountSwitchRestartHandler() { // from class: X.0VST
            @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
            public final AvoidRestartData LIZIZ() {
                return new AvoidRestartData(true, list, true, false);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
            public final void LIZ(C801430VPe c801430VPe) {
                C0VSU c0vsu2 = c0vsu;
                if (c0vsu2 == null) {
                    return;
                }
                c0vsu2.onSuccess();
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindPhoneDialogFragment(final Activity activity, String str, final String str2, final InterfaceC1034210cuW interfaceC1034210cuW) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setCustomTitle(LiveHostOuterService.LJ().LJJJJZI(activity)).setNegativeButton(R.string.__res_0x7f110dcf, new ACListenerS569S0100000_51(interfaceC1034210cuW, 7)).setPositiveButton(R.string.__res_0x7f110dd2, new DialogInterface.OnClickListener() { // from class: X.0cuU
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                Context context = activity;
                final InterfaceC1034210cuW interfaceC1034210cuW2 = interfaceC1034210cuW;
                String str3 = str2;
                if (context == null) {
                    if (interfaceC1034210cuW2 != null) {
                        interfaceC1034210cuW2.LIZ(false);
                    }
                } else {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.util.LiveBindMobileUtil", "com.ss.android.ugc.aweme.live.util.LiveBindMobileUtil", "toBindActivity", "(Landroid/content/Context;Lcom/bytedance/android/livehostapi/foundation/depend/OnBindPhoneListener;Ljava/lang/String;)V", ProfileManager.VERSION);
                    ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) context, str3, null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0cuV
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i2, int i3, Object obj) {
                            if (i2 == 7 && i3 == 1) {
                                InterfaceC1034210cuW interfaceC1034210cuW3 = interfaceC1034210cuW2;
                                if (interfaceC1034210cuW3 != null) {
                                    interfaceC1034210cuW3.LIZ(true);
                                    return;
                                }
                                return;
                            }
                            InterfaceC1034210cuW interfaceC1034210cuW4 = interfaceC1034210cuW2;
                            if (interfaceC1034210cuW4 != null) {
                                interfaceC1034210cuW4.LIZ(false);
                            }
                        }
                    });
                }
            }
        }).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.util.LiveBindMobileUtil", "com.ss.android.ugc.aweme.live.util.LiveBindMobileUtil", "createDialog", "(Landroid/content/Context;Lcom/bytedance/android/livehostapi/foundation/depend/OnBindPhoneListener;Ljava/lang/String;)V", ProfileManager.VERSION);
        alertDialogCreate.getButton(-1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0601f4));
        alertDialogCreate.getButton(-2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061b3e));
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp
    public void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC300720Bjn interfaceC300720Bjn) {
        LuckyDogSDK.doActionWithToken(str, str2, str3, jSONObject, new IDoActionRequestCallback() { // from class: X.1HMf
            @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
            public final void onSuccess(JSONObject jSONObject2) {
                throw null;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
            public final void onFailed(int i, String str4) {
                throw null;
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.hostdefault.HostAppDefault, com.bytedance.android.livehostapi.foundation.IHostApp, com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp
    public void startBindSafeMobileFullFragment(Activity activity, String str, String str2, Bundle bundle, final InterfaceC1034210cuW interfaceC1034210cuW) {
        ((C0VMG) AccountProxyService.bindService()).LIZJ(activity, str2, null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.1HMd
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                if (i == 7 && i2 == 1) {
                    InterfaceC1034210cuW interfaceC1034210cuW2 = interfaceC1034210cuW;
                    if (interfaceC1034210cuW2 != null) {
                        interfaceC1034210cuW2.LIZ(true);
                        return;
                    }
                    return;
                }
                InterfaceC1034210cuW interfaceC1034210cuW3 = interfaceC1034210cuW;
                if (interfaceC1034210cuW3 != null) {
                    interfaceC1034210cuW3.LIZ(false);
                }
            }
        });
    }
}
