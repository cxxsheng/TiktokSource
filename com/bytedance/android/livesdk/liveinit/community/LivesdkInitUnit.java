package com.bytedance.android.livesdk.liveinit.community;

import X.C1484630od0;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.i18n.I18nService;
import com.bytedance.android.live.lottie.ILottieService;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IHighlightAnnouncementService;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdk.browse.LiveBrowserService;
import com.bytedance.android.livesdk.explore.LiveExploreService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.jsbridge.JsMethodsProvideServiceImpl;
import com.bytedance.android.livesdk.lifecycle.LifeCycleService;
import com.bytedance.android.livesdk.module.HighlightAnnouncementService;
import com.bytedance.android.livesdk.module.RoomService;
import com.bytedance.android.livesdk.module.UserService;
import com.bytedance.android.livesdk.performance.LiveCleanScreenManager;
import com.bytedance.android.livesdk.performance.LiveHotRoomManager;
import com.bytedance.android.livesdk.player.LiveCellularService;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.explore.ILiveExploreService;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.service.ICleanScreenManager;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.livesdkapi.service.IHotRoomManager;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.service.IPerformanceEventKitService;
import com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LivesdkInitUnit extends AbsLiveInitUnit {
    public static final LivesdkInitUnit INSTANCE = new LivesdkInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LivesdkInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        LiveServiceProviderManager.LIZ(IExternalFunctionInjector.class, AFLambdaS328S0000000_30.get$arr$(425));
        ServiceManager.registerService(IUserService.class, new UserService());
        LiveServiceProviderManager.LIZ(ILiveUxTracer.class, AFLambdaS328S0000000_30.get$arr$(429));
        LiveServiceProviderManager.LIZ(ILiveVideoFloatWindowService.class, AFLambdaS328S0000000_30.get$arr$(430));
        LiveServiceProviderManager.LIZ(IInnerLiveFloatWindowService.class, AFLambdaS328S0000000_30.get$arr$(431));
        LiveServiceProviderManager.LIZ(ILiveMiscService.class, AFLambdaS320S0000000_22.get$arr$(507));
        LiveServiceProviderManager.LIZ(IAnnouncementService.class, AFLambdaS328S0000000_30.get$arr$(432));
        LiveServiceProviderManager.LIZ(ILiveAdService.class, AFLambdaS328S0000000_30.get$arr$(433));
        LiveServiceProviderManager.LIZ(ILiveLocalLifeService.class, AFLambdaS328S0000000_30.get$arr$(434));
        LiveServiceProviderManager.LIZ(ILiveMiniAppService.class, AFLambdaS328S0000000_30.get$arr$(435));
        LiveServiceProviderManager.LIZ(ILiveSDKService.class, AFLambdaS328S0000000_30.get$arr$(419));
        LiveServiceProviderManager.LIZ(I18nService.class, AFLambdaS328S0000000_30.get$arr$(420));
        LiveServiceProviderManager.LIZ(IPaidOuterService.class, AFLambdaS299S0000000_3.get$arr$(315));
        LiveServiceProviderManager.LIZ(ILottieService.class, AFLambdaS328S0000000_30.get$arr$(421));
        LiveServiceProviderManager.LIZ(IFloatWindowDegradeManager.class, AFLambdaS328S0000000_30.get$arr$(422));
        LiveServiceProviderManager.LIZ(IPreviewPerformanceManager.class, AFLambdaS320S0000000_22.get$arr$(505));
        LiveServiceProviderManager.LIZ(ILiveFeedbackService.class, AFLambdaS320S0000000_22.get$arr$(506));
        LiveServiceProviderManager.LIZ(ILiveLongPressPanelService.class, AFLambdaS299S0000000_3.get$arr$(316));
        LiveServiceProviderManager.LIZ(IGamecpDependService.class, AFLambdaS328S0000000_30.get$arr$(423));
        LiveServiceProviderManager.LIZ(ILiveNetworkPredict.class, AFLambdaS328S0000000_30.get$arr$(424));
        LiveServiceProviderManager.LIZ(IPerformanceEventKitService.class, AFLambdaS328S0000000_30.get$arr$(426));
        C1484630od0.LIZ(IMicRoomService.class, AFLambdaS328S0000000_30.get$arr$(427));
        C1484630od0.LIZ(ILiveActionHandler.class, AFLambdaS328S0000000_30.get$arr$(428));
        RoomService roomService = new RoomService();
        ServiceManager.registerService(IRoomService.class, roomService);
        ServiceManager.registerService(ILiveRoomService.class, roomService);
        ServiceManager.registerService(ILiveLifecycle.class, new LifeCycleService());
        ServiceManager.registerService(ICleanScreenManager.class, new LiveCleanScreenManager());
        ServiceManager.registerService(IHotRoomManager.class, new LiveHotRoomManager());
        ServiceManager.registerService(IJsMethodsProvideService.class, new JsMethodsProvideServiceImpl());
        ServiceManager.registerService(ILiveExploreService.class, new LiveExploreService());
        ServiceManager.registerService(IHighlightAnnouncementService.class, new HighlightAnnouncementService());
        ServiceManager.registerService(ILiveCellularService.class, new LiveCellularService());
        ServiceManager.LJIIIIZZ(ILiveBrowserService.class, new Callable() { // from class: X.0nDF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new LiveBrowserService();
            }
        });
    }
}
