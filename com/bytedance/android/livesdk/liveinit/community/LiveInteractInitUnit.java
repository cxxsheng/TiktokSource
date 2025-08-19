package com.bytedance.android.livesdk.liveinit.community;

import X.C1484630od0;
import com.bytedance.android.live.MsgWindowProxyService;
import com.bytedance.android.live.NavigationProxyService;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.messagewindow.framework.CardInnerService;
import com.bytedance.android.live.messagewindow.service.PlatformCardService;
import com.bytedance.android.live.profile.api.service.ILiveProfileProxyService;
import com.bytedance.android.live.room.api.IAudienceRankService;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.room.api.ILiveExperienceProxyService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.ISoundCardService;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.room.api.panel.IPanelService;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.room.discovery.SoundCardService;
import com.bytedance.android.live.room.navi.NavigationService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.dynamicstrategy.impl.DynamicStrategyService;
import com.bytedance.android.livesdk.experience.service.IExperienceProjectModeService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.interactivity.FansClubMemberUser;
import com.bytedance.android.livesdk.interactivity.GiftImageGetter;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformService;
import com.bytedance.android.livesdk.interactivity.InteractivityService;
import com.bytedance.android.livesdk.interactivity.api.AnchorAsrService;
import com.bytedance.android.livesdk.interactivity.api.EnterAnimService;
import com.bytedance.android.livesdk.interactivity.api.EpisodeInteractiveService;
import com.bytedance.android.livesdk.interactivity.api.HighlightService;
import com.bytedance.android.livesdk.interactivity.api.IAnchorAsrService;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.android.livesdk.interactivity.api.IEnterAnimService;
import com.bytedance.android.livesdk.interactivity.api.IHighlightService;
import com.bytedance.android.livesdk.interactivity.api.IIMService;
import com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityDegradeService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityPlatformService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityService;
import com.bytedance.android.livesdk.interactivity.api.IMService;
import com.bytedance.android.livesdk.interactivity.api.IMultiCameraService;
import com.bytedance.android.livesdk.interactivity.api.INotifyService;
import com.bytedance.android.livesdk.interactivity.api.IPSTopContainerService;
import com.bytedance.android.livesdk.interactivity.api.IPinService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenPluginService;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.IQuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.interactivity.api.IRoomIntroService;
import com.bytedance.android.livesdk.interactivity.api.IRoomNoticeService;
import com.bytedance.android.livesdk.interactivity.api.ITextAudioService;
import com.bytedance.android.livesdk.interactivity.api.IVirtualInteractService;
import com.bytedance.android.livesdk.interactivity.api.ImageRecognitionService;
import com.bytedance.android.livesdk.interactivity.api.InteractivityDegradeService;
import com.bytedance.android.livesdk.interactivity.api.MultiCameraService;
import com.bytedance.android.livesdk.interactivity.api.NotifyService;
import com.bytedance.android.livesdk.interactivity.api.PSTopContainerService;
import com.bytedance.android.livesdk.interactivity.api.PinService;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenPluginService;
import com.bytedance.android.livesdk.interactivity.api.RoomIntroService;
import com.bytedance.android.livesdk.interactivity.api.RoomNoticeService;
import com.bytedance.android.livesdk.interactivity.api.TextAudioService;
import com.bytedance.android.livesdk.interactivity.api.VirtualInteractService;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IFansClubMemberUser;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter;
import com.bytedance.android.livesdk.toolbarservice.ToolbarServiceImpl;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class LiveInteractInitUnit extends AbsLiveInitUnit {
    public static final LiveInteractInitUnit INSTANCE = new LiveInteractInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveInteractInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        ServiceManager.registerService(IInteractivityService.class, new InteractivityService());
        ServiceManager.registerService(IMultiCameraService.class, new MultiCameraService());
        ServiceManager.registerService(IInteractivityPlatformService.class, new InteractivityPlatformService());
        ServiceManager.registerService(IGiftImageGetter.class, new GiftImageGetter());
        ServiceManager.registerService(IFansClubMemberUser.class, new FansClubMemberUser());
        ServiceManager.registerService(IPublicScreenPluginService.class, new PublicScreenPluginService());
        ServiceManager.registerService(IPSTopContainerService.class, new PSTopContainerService());
        ServiceManager.registerService(ITextAudioService.class, new TextAudioService());
        ServiceManager.registerService(IPinService.class, new PinService());
        ServiceManager.registerService(INotifyService.class, new NotifyService());
        ServiceManager.registerService(IAnchorAsrService.class, new AnchorAsrService());
        ServiceManager.registerService(IImageRecognitionService.class, new ImageRecognitionService());
        ServiceManager.registerService(IEnterAnimService.class, new EnterAnimService());
        ServiceManager.registerService(IRoomIntroService.class, new RoomIntroService());
        ServiceManager.registerService(IRoomNoticeService.class, new RoomNoticeService());
        ServiceManager.registerService(IIMService.class, new IMService());
        ServiceManager.registerService(IEpisodeInteractiveService.class, new EpisodeInteractiveService());
        ServiceManager.registerService(IHighlightService.class, new HighlightService());
        ServiceManager.registerService(IVirtualInteractService.class, new VirtualInteractService());
        ServiceManager.registerService(IInteractivityDegradeService.class, new InteractivityDegradeService());
        C1484630od0.LIZ(IQuickCommentService.class, AFLambdaS330S0000000_32.get$arr$(394));
        LiveServiceProviderManager.LIZ(IInteractivityInjectService.class, AFLambdaS330S0000000_32.get$arr$(400));
        LiveServiceProviderManager.LIZ(IBarrageService.class, AFLambdaS330S0000000_32.get$arr$(401));
        LiveServiceProviderManager.LIZ(IPublicScreenService.class, AFLambdaS330S0000000_32.get$arr$(402));
        LiveServiceProviderManager.LIZ(IRoomChannelService.class, AFLambdaS330S0000000_32.get$arr$(403));
        LiveServiceProviderManager.LIZ(ICommentService.class, AFLambdaS330S0000000_32.get$arr$(404));
        LiveServiceProviderManager.LIZ(IDiggService.class, AFLambdaS330S0000000_32.get$arr$(405));
        LiveServiceProviderManager.LIZ(IBaseDiggService.class, AFLambdaS330S0000000_32.get$arr$(406));
        LiveServiceProviderManager.LIZ(IDiscoveryService.class, AFLambdaS299S0000000_3.get$arr$(314));
        LiveServiceProviderManager.LIZ(IReportService.class, AFLambdaS299S0000000_3.get$arr$(305));
        LiveServiceProviderManager.LIZ(IMiddlewareReportService.class, AFLambdaS299S0000000_3.get$arr$(306));
        LiveServiceProviderManager.LIZ(ILiveShareService.class, AFLambdaS328S0000000_30.get$arr$(413));
        LiveServiceProviderManager.LIZ(ILiveMiddlewareShareService.class, AFLambdaS328S0000000_30.get$arr$(414));
        LiveServiceProviderManager.LIZ(IDraggableComponentService.class, AFLambdaS299S0000000_3.get$arr$(307));
        LiveServiceProviderManager.LIZ(IAudienceRankService.class, AFLambdaS299S0000000_3.get$arr$(308));
        LiveServiceProviderManager.LIZ(IVisibilityControlService.class, AFLambdaS299S0000000_3.get$arr$(309));
        LiveServiceProviderManager.LIZ(IVisibilityControlBrickService.class, AFLambdaS299S0000000_3.get$arr$(310));
        LiveServiceProviderManager.LIZ(IScreenRotateService.class, AFLambdaS299S0000000_3.get$arr$(311));
        LiveServiceProviderManager.LIZ(ILoginGuideService.class, AFLambdaS299S0000000_3.get$arr$(312));
        LiveServiceProviderManager.LIZ(IToolbarPlatformService.class, AFLambdaS330S0000000_32.get$arr$(395));
        LiveServiceProviderManager.LIZ(ILiveProfileProxyService.class, AFLambdaS328S0000000_30.get$arr$(415));
        LiveServiceProviderManager.LIZ(ILiveExperienceProxyService.class, AFLambdaS330S0000000_32.get$arr$(396));
        LiveServiceProviderManager.LIZ(IExperienceProjectModeService.class, AFLambdaS299S0000000_3.get$arr$(313));
        LiveServiceProviderManager.LIZ(IPanelService.class, AFLambdaS330S0000000_32.get$arr$(397));
        ServiceManager.registerService(ISoundCardService.class, new SoundCardService());
        ServiceManager.registerService(IMsgWindowProxyService.class, new MsgWindowProxyService());
        ServiceManager.registerService(INavigationProxyService.class, new NavigationProxyService());
        ServiceManager.registerService(IDynamicStrategyService.class, new DynamicStrategyService());
        ServiceManager.registerService(IToolbarService.class, new ToolbarServiceImpl());
        ServiceManager.registerService(INavigationService.class, new NavigationService());
        LiveServiceProviderManager.LIZ(IMsgWindowService.class, AFLambdaS330S0000000_32.get$arr$(398));
        LiveServiceProviderManager.LIZ(IMiddlewareMsgWindowService.class, AFLambdaS330S0000000_32.get$arr$(399));
        ServiceManager.registerService(ICardInnerService.class, new CardInnerService());
        ServiceManager.registerService(IPlatformCardService.class, new PlatformCardService());
    }
}
