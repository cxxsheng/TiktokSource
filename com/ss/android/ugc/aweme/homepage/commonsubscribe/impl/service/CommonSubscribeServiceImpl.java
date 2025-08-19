package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.service;

import X.C0FV1;
import X.C0FV6;
import X.C0FV7;
import X.C389920FAl;
import X.C390120FBf;
import X.C390130FBg;
import X.C390140FBh;
import X.C394970FTw;
import X.C394980FTx;
import X.C808090VgC;
import X.InterfaceC390170FBk;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService;
import com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeManagePageExperiment;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.service.CommonSubscribePanelServiceImpl;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public final class CommonSubscribeServiceImpl implements ICommonSubscribeService, ILiveHostOuterService.ILiveJsbProvider {
    public static volatile CommonSubscribeServiceImpl LIZ;

    public static CommonSubscribeServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (CommonSubscribeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommonSubscribeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final ICommonSubscribePanelService LJFF() {
        return new ICommonSubscribePanelService() { // from class: X.0FUj
            public final /* synthetic */ ICommonSubscribePanelService LIZ;

            @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService
            public final void LIZ(String popId, InterfaceC395120FUl interfaceC395120FUl) {
                Intrinsics.checkNotNullParameter(popId, "popId");
                this.LIZ.LIZ(popId, interfaceC395120FUl);
            }

            @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService
            public final void LIZIZ(C0FUU panelConfig) {
                Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
                this.LIZ.LIZIZ(panelConfig);
            }

            {
                ICommonSubscribePanelService iCommonSubscribePanelServiceLIZJ;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonSubscribePanelService.class, false);
                if (serviceFromMap != null) {
                    iCommonSubscribePanelServiceLIZJ = (ICommonSubscribePanelService) serviceFromMap;
                } else {
                    iCommonSubscribePanelServiceLIZJ = CommonSubscribePanelServiceImpl.LIZJ();
                }
                this.LIZ = iCommonSubscribePanelServiceLIZJ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService.ILiveJsbProvider
    public final List<Class<? extends XBridgeMethod>> LJIJI() {
        return registerXBridge();
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final List<IInterceptor> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C394980FTx());
        arrayList.add(new C394970FTw());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final List<Class<? extends XBridgeMethod>> registerXBridge() {
        return CollectionsKt__CollectionsKt.mutableListOf(C0FV1.class, C0FV6.class, C0FV7.class);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LIZ(C389920FAl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CommonSubscribeChangeObserverManager.LIZLLL(listener);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LJ(C389920FAl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CommonSubscribeChangeObserverManager.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final boolean LIZIZ(boolean z) {
        if (C390120FBf.LIZ()) {
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService iCommonSubscribeService = (com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService.class));
            if (iCommonSubscribeService == null) {
                return false;
            }
            return iCommonSubscribeService.LIZIZ(z);
        }
        CommonSubscribeManager.ServiceEnableReason reason = CommonSubscribeManager.LIZIZ(z);
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason != CommonSubscribeManager.ServiceEnableReason.ENABLE || !((Boolean) CommonSubscribeManagePageExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final boolean LJII(boolean z) {
        if (C390120FBf.LIZ()) {
            com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService iCommonSubscribeService = (com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService.class));
            if (iCommonSubscribeService == null) {
                return false;
            }
            return iCommonSubscribeService.LJII(true);
        }
        CommonSubscribeManager.ServiceEnableReason reason = CommonSubscribeManager.LIZIZ(z);
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == CommonSubscribeManager.ServiceEnableReason.ENABLE) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final Disposable LIZJ(C390130FBg request, C390140FBh c390140FBh) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommonSubscribeApi.LJ(request, c390140FBh);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LJI(String str, InterfaceC390170FBk<SubscribeGetResponse> interfaceC390170FBk) {
        CommonSubscribeManager.ServiceEnableReason reason = CommonSubscribeManager.LIZIZ(true);
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == CommonSubscribeManager.ServiceEnableReason.ENABLE) {
            CommonSubscribeApi.LIZ(str, interfaceC390170FBk);
        } else {
            interfaceC390170FBk.onFailure(new Throwable("no_permission"));
        }
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LJIIJJI(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//common/subscribe/manage");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("bundle", (Bundle) null);
        smartRouteBuildRoute.withParam("trigger_time", SystemClock.elapsedRealtime());
        smartRouteBuildRoute.open();
    }
}
