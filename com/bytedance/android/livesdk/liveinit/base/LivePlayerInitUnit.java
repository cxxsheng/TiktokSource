package com.bytedance.android.livesdk.liveinit.base;

import X.C04QS;
import X.C06Z7;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C936120aMJ;
import X.C936140aML;
import X.C936150aMM;
import X.C936190aMQ;
import X.C936230aMU;
import X.C936900aNZ;
import X.C936980aNh;
import X.InterfaceC1486080ofL;
import X.InterfaceC936180aMP;
import android.content.Context;
import com.bytedance.android.live.commonui.LIVE_ENABLE_PLAYER_DROP_FRAME;
import com.bytedance.android.live.livepullstream.PullStreamService;
import com.bytedance.android.live.platformplayer.service.LivePlatformPlayerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.SmoothResolutionServiceImpl;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.headset.HeadsetServiceImpl;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.player.dropframe.DropFrameServiceImpl;
import com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService;
import com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl;
import com.bytedance.android.livesdk.player.stratege.LivePlayerStrategyService;
import com.bytedance.android.livesdkapi.IPlayerStrategyService;
import com.bytedance.android.livesdkapi.performance.IHotRoomLogCollectService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientPool;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerInitUnit extends AbsLiveInitUnit {
    public static final LivePlayerInitUnit INSTANCE = new LivePlayerInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LivePlayerInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    private final void initLivePlayerStrategyService() {
        if (LiveInitSettingKeys.get_LIVE_PLAYER_STRATEGY_SWITCH()) {
            new LivePlayerStrategyService().start();
        }
    }

    private final void initRoiSrService() {
        if (LiveInitSettingKeys.get_LIVE_ROI_SR_ENABLE()) {
            new RoiSrServiceImpl().init();
        }
    }

    private final void initSmoothResolutionService() {
        new SmoothResolutionServiceImpl().init();
    }

    private final void initDropFrameService() {
        if (LIVE_ENABLE_PLAYER_DROP_FRAME.INSTANCE.getValue().intValue() > 0) {
            new DropFrameServiceImpl().init();
        }
    }

    private final void initHotRoomLogService() {
        if (LiveInitSettingKeys.get_LIVE_HOT_ROOM_PERFORMANCE_SETTING().LIZ) {
            ServiceManager.LJIIIZ(IHotRoomLogCollectService.class, AFLambdaS320S0000000_22.get$arr$(501));
        }
    }

    private final void initLivePlayer() {
        new LivePlatformPlayerService();
        ServiceManager.LJIIIIZZ(ILivePlayerClientPool.class, new Callable() { // from class: X.0Zq2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LivePlayerClientPool.INSTANCE;
            }
        });
        ServiceManager.LJIIIIZZ(C06Z7.class, new Callable() { // from class: X.0aMK
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new C1720606hl();
            }
        });
    }

    public final void initPlayerStrategyService() {
        IPlayerStrategyService playerStrategyService = (IPlayerStrategyService) ServiceManager.getService(IPlayerStrategyService.class);
        if (playerStrategyService == null) {
            playerStrategyService = new PlayerStrategyService();
        }
        playerStrategyService.start();
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        Intrinsics.checkNotNull(c1486130ofQ, "null cannot be cast to non-null type com.bytedance.android.livehostapi.IHostService");
        initLiveMiddleLayer(c1486130ofQ);
        initLivePlayer();
        new PullStreamService();
        initRoiSrService();
        initDropFrameService();
        initSmoothResolutionService();
        C1486130ofQ c1486130ofQ2 = C1606010rmm.LIZIZ;
        Intrinsics.checkNotNull(c1486130ofQ2, "null cannot be cast to non-null type com.bytedance.android.livehostapi.IHostService");
        Context context = c1486130ofQ2.appContext().context();
        Intrinsics.checkNotNullExpressionValue(context, "context(...)");
        initHeadsetService(context);
        initLivePlayerStrategyService();
        initHotRoomLogService();
    }

    private final void initHeadsetService(Context context) {
        if (LiveInitSettingKeys.get_LIVE_HEADSET_SWITCH() > 0) {
            HeadsetServiceImpl headsetServiceImpl = new HeadsetServiceImpl();
            headsetServiceImpl.init(context);
            headsetServiceImpl.startListenHeadSetChange();
        }
    }

    private final void initLiveMiddleLayer(InterfaceC1486080ofL interfaceC1486080ofL) {
        new C936140aML();
        C936230aMU c936230aMU = new C936230aMU();
        C936120aMJ c936120aMJ = new C936120aMJ(new InterfaceC936180aMP() { // from class: X.0aMN
        }, c936230aMU, new C04QS(), new C936900aNZ(), new C936190aMQ(), new C936150aMM());
        if (!C936980aNh.LIZIZ) {
            C936980aNh.LIZ = c936120aMJ;
            C936980aNh.LIZIZ = true;
        }
    }
}
