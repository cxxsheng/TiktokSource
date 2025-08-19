package com.bytedance.android.livesdk.liveinit.community;

import X.InterfaceC1241640iJ5;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.browse.LiveBrowserService;
import com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LivePreinitUnit extends AbsLiveInitUnit {
    public static final LivePreinitUnit INSTANCE = new LivePreinitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LivePreinitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.PRE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        ServiceManager.LJIIIZ(ILiveFeedOuterService.class, AFLambdaS328S0000000_30.get$arr$(416));
        ServiceManager.LJIIIZ(IAppointmentService.class, AFLambdaS328S0000000_30.get$arr$(417));
        ServiceManager.LJIIIZ(IHostFeed.class, AFLambdaS328S0000000_30.get$arr$(418));
        ServiceManager.LJIIIIZZ(ILiveBrowserService.class, new Callable() { // from class: X.0nDE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new LiveBrowserService();
            }
        });
        ServiceManager.LJIIIIZZ(InterfaceC1241640iJ5.class, new Callable() { // from class: X.0niR
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new C1449550niQ();
            }
        });
        ServiceManager.LJIIIIZZ(IBaseLiveActionHandler.class, new Callable() { // from class: X.0niT
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new LiveActionHandlerImpl();
            }
        });
    }
}
