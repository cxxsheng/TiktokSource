package com.bytedance.android.livesdk.livecommerce.room.utils;

import X.C0OSD;
import X.InterfaceC624060OSz;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.event.sku.SkuRestoreStateUpdateEvent;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLiveEventHelper {
    public static PromotionParams LIZIZ;
    public static IPromotionJumpDispatcher LIZJ;
    public static InterfaceC624060OSz LIZLLL;
    public static boolean LJ;
    public static final ECLiveEventHelper LIZ = new ECLiveEventHelper();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(184));
    public static final ECLiveEventHelper$skuAddCartEventSubscriber$1 LJI = new IECJsEventSubscriber() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$skuAddCartEventSubscriber$1
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
            ECLiveEventHelper.LIZ(params, new ALambdaS951S0100000_14(params, 18));
        }
    };
    public static final ECLiveEventHelper$skuDismissEventSubscriber$1 LJII = new IECJsEventSubscriber() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$skuDismissEventSubscriber$1
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
            ECLiveEventHelper.LIZ(params, AFLambdaS427S0000000_14.get$arr$(5));
        }
    };
    public static final ECLiveEventHelper$adLogCallbackEventSubscriber$1 LJIIIIZZ = new IECJsEventSubscriber() { // from class: com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$adLogCallbackEventSubscriber$1
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
            ECLiveEventHelper.LIZ(params, new ALambdaS951S0100000_14(params, 17));
        }
    };
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(182));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(183));
    public static final C0OSD LJIIJJI = new IECJsEventSubscriber() { // from class: X.0OSD
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Object objCreateFailure;
            String strLJ;
            String strLJFF;
            View viewSafe;
            C0OXX c0oxxLIZIZ;
            C0OXX c0oxxLIZIZ2;
            Intrinsics.checkNotNullParameter(params, "params");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            try {
                objCreateFailure = (C0OSC) C19871112iA.LIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0OSC.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.ut.ECLiveEventHelper$handleClick$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            BtmModel btmModelLIZJ = null;
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                objCreateFailure = null;
            }
            C0OSC c0osc = (C0OSC) objCreateFailure;
            if (c0osc == null) {
                return;
            }
            C0OSE c0oseLJI = c0osc.LJI();
            if (c0oseLJI != null) {
                strLJ = c0oseLJI.LJ();
            } else {
                strLJ = null;
            }
            C0OSE c0oseLJI2 = c0osc.LJI();
            if (c0oseLJI2 != null) {
                strLJFF = c0oseLJI2.LJFF();
            } else {
                strLJFF = null;
            }
            C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(strLJ, strLJFF);
            boolean z = EntryController.T1;
            EntryController entryControllerLJ = ControllerCenter.LJ(strLJ, strLJFF);
            Context contextLJJIJL = c0ov6LIZLLL.LJJIJL();
            if (contextLJJIJL == null) {
                contextLJJIJL = ECBaseHostService.INSTANCE.getIECHostAppInfo().getApplicationContext();
            }
            C0OXX c0oxxLIZ = entryControllerLJ.LJJJJ().LIZ("livesdk_live_room", null);
            if (c0oxxLIZ != null) {
                c0oxxLIZ.LIZIZ("recv_live_event_js", null, true, MapsKt__MapsKt.mapOf(TuplesKt.to("params", params), TuplesKt.to("subscriber", "handle_click")), null, null);
            } else {
                c0oxxLIZ = null;
            }
            if (contextLJJIJL == null) {
                if (c0oxxLIZ != null && (c0oxxLIZIZ2 = c0oxxLIZ.LIZIZ("check_live_js_event", "context_is_null", false, null, null, null)) != null) {
                    c0oxxLIZIZ2.LIZLLL(false);
                    return;
                }
                return;
            }
            if (c0osc.LIZIZ() == null) {
                if (c0oxxLIZ != null && (c0oxxLIZIZ = c0oxxLIZ.LIZIZ("check_live_js_event", "action_is_null", false, null, null, null)) != null) {
                    c0oxxLIZIZ.LIZLLL(false);
                    return;
                }
                return;
            }
            ShoppingCart shoppingCartLJJLIIJ = entryControllerLJ.LJJLIIJ();
            if (shoppingCartLJJLIIJ != null) {
                viewSafe = shoppingCartLJJLIIJ.getViewSafe();
            } else {
                viewSafe = null;
            }
            PageFinder pageFinderVia = PageFinder.via(viewSafe);
            if (c0oxxLIZ != null) {
                c0oxxLIZ.LIZIZ("check_live_js_event", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", c0osc.LIZIZ())), null, null);
            }
            IPromotionJumpDispatcher iPromotionJumpDispatcher = (IPromotionJumpDispatcher) ECLiveEventHelper.LJIIJ.getValue();
            String strLIZLLL = c0osc.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "button";
            }
            Integer numLJ = c0osc.LJ();
            Intrinsics.checkNotNull(pageFinderVia);
            PromotionParams promotionParamsLIZ = c0osc.LIZ(pageFinderVia, null);
            C0A42 c0a42LIZIZ = c0osc.LIZIZ();
            int iLJFF = c0osc.LJFF();
            int iLJII = c0osc.LJII();
            C0OEX c0oexLIZJ = c0osc.LIZJ();
            if (c0oexLIZJ != null) {
                btmModelLIZJ = c0oexLIZJ.LIZJ(pageFinderVia);
            }
            if (c0oxxLIZ != null) {
                c0oxxLIZ.LIZIZ = btmModelLIZJ;
            }
            iPromotionJumpDispatcher.LIZIZ(0, iLJFF, iLJII, contextLJJIJL, btmModelLIZJ, null, promotionParamsLIZ, c0a42LIZIZ, null, c0oxxLIZ, numLJ, strLIZLLL);
        }
    };

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveSkuRestoreStateUpdateEvent(SkuRestoreStateUpdateEvent event) {
        SkuRestoreState skuRestoreState;
        InterfaceC624060OSz interfaceC624060OSz;
        Function1<SkuShowAndDismissState, Unit> function1LIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getSkuSessionId().length() > 0 && (skuRestoreState = event.getSkuRestoreState()) != null && (interfaceC624060OSz = LIZLLL) != null && Intrinsics.areEqual(interfaceC624060OSz.LIZIZ(), event.getSkuSessionId()) && (function1LIZJ = interfaceC624060OSz.LIZJ()) != null) {
            function1LIZJ.invoke(new SkuShowAndDismissState(false, skuRestoreState, new SkuPageState()));
        }
    }

    public static void LIZ(JSONObject jSONObject, Function2 function2) {
        InterfaceC624060OSz interfaceC624060OSz;
        try {
            String strOptString = jSONObject.optString("sku_session_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (strOptString.length() > 0 && (interfaceC624060OSz = LIZLLL) != null && Intrinsics.areEqual(interfaceC624060OSz.LIZIZ(), strOptString)) {
                function2.invoke(strOptString, interfaceC624060OSz);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.ut.ECLiveEventHelper", "handleSkuSessionTask", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
