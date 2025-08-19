package com.bytedance.android.livesdk.performance.biz;

import X.C06H6;
import X.C1461740o25;
import X.C1611030rus;
import X.C1611210rvA;
import X.C1611380rvR;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.performance.biz.LiveMessageWithPerf;
import com.bytedance.android.livesdk.performance.degrade.LiveDegradeConfigHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;

/* loaded from: classes27.dex */
public final class LiveMessageWithPerf {
    public static String LIZJ = ProfileManager.VERSION;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final boolean LIZIZ = LiveDegradeConfigHelper.LIZ().LJIILLIIL;

    public static void LIZIZ(String str) {
        LIZJ = str;
        IMessageManager iMessageManagerLIZIZ = C1461740o25.LIZIZ();
        if (iMessageManagerLIZIZ != null) {
            C1611380rvR.LJI(iMessageManagerLIZIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PL", LIZJ)));
        }
    }

    public final void LIZ(RoomContext roomContext) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Disposable disposableRegisterExpBizListener;
        Disposable disposableRegisterExpBizListener2;
        if (!this.LIZIZ) {
            return;
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener2 = iLiveExpMiddlewareService.registerExpBizListener(C1611210rvA.LJ, new C06H6() { // from class: X.0rvD
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZ() {
                this.LIZ.getClass();
                LiveMessageWithPerf.LIZIZ(ProfileManager.VERSION);
                return super.LIZ();
            }

            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                this.LIZ.getClass();
                LiveMessageWithPerf.LIZIZ("2");
                return super.LIZJ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableRegisterExpBizListener2, this.LIZ);
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService2 = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService2 != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService2.registerExpBizListener(new C1611030rus() { // from class: X.0rv9
        }, new C06H6() { // from class: X.0rvC
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                this.LIZ.getClass();
                LiveMessageWithPerf.LIZIZ("3");
                return super.LIZJ();
            }

            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZ() {
                InterfaceC1620900sAn sceneState;
                ILiveExpMiddlewareService iLiveExpMiddlewareService3 = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
                if (iLiveExpMiddlewareService3 != null && (sceneState = iLiveExpMiddlewareService3.getSceneState(null, C1611210rvA.LJ)) != null && sceneState.LIZ()) {
                    this.LIZ.getClass();
                    LiveMessageWithPerf.LIZIZ("2");
                } else {
                    this.LIZ.getClass();
                    LiveMessageWithPerf.LIZIZ(ProfileManager.VERSION);
                }
                return super.LIZ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableRegisterExpBizListener, this.LIZ);
        }
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(AFLambdaS390S0000000_32.get$arr$(315));
        }
    }
}
