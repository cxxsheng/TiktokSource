package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import X.C0OGU;
import X.C0OP7;
import X.C0OTZ;
import X.C0OUI;
import X.C0OUK;
import X.C0OWY;
import X.C0OXR;
import X.C0OY9;
import X.C0OYD;
import X.C622130OLo;
import X.C624480OUp;
import X.C624810OVw;
import X.C625110OXa;
import X.InterfaceC19884712kM;
import X.InterfaceC625260OXp;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask;
import com.bytedance.android.ec.adapter.api.performance.IECPerformanceStrategyMonitor;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.event.CloseAnchorV3PageEvent;
import com.bytedance.android.ec.model.event.LivePDPExpandedEvent;
import com.bytedance.android.ec.model.event.LiveShowAnchorV3Event;
import com.bytedance.android.ec.model.event.PurchasingIntentionActionEvent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetailResponse;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveEventHelper$openOrder$2$1;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS2S4400000_14;
import kotlin.jvm.internal.ALambdaS36S2100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ExtraController extends C0OXR {

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<HashSet<String>> f6860m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(181));
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;
    public JSONObject l;

    public final JSONObject LJJIJLIJ() {
        return this.l;
    }

    public final String LJJIZ() {
        return this.h;
    }

    public final boolean LJJJ() {
        return this.i;
    }

    public final boolean LJJJI() {
        return this.k;
    }

    public final boolean LJJJIL() {
        return this.j;
    }

    @JvmStatic
    public static final ExtraController LJJIJL() {
        return ControllerCenter.LJI(null, null);
    }

    @Override // X.C0OXR
    public void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        this.l = null;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onStop() {
        super.onStop();
        this.i = false;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        this.c = false;
        this.d = false;
        this.e = 0;
        this.f = false;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onStart() throws JSONException {
        super.onStart();
        this.i = true;
        LJJJJJL();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        this.c = true;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.clearRoomLifecycleData();
        }
    }

    private final void LJJJJJL() throws JSONException {
        if (Intrinsics.areEqual(LJJIIJZLJL(), ControllerCenter.LIZJ) && !this.j && this.i && this.h != null && LJIJI()) {
            Context contextLJIIIZ = LJIIIZ();
            String str = this.h;
            Intrinsics.checkNotNull(str);
            ECLiveHybridUtil.LIZLLL(contextLJIIIZ, str, null, false, false);
            this.h = null;
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        super.onExitRoom();
        EventBusWrapper.unregister(this);
        ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
        ECLogService.INSTANCE.tag("ECLiveEventHelper").d("unRegisterOrderAndSkuJsEvent");
        ECLiveHybridUtil.unregisterJsEventSubscriber("openOrder", (ECLiveEventHelper$openOrder$2$1) ECLiveEventHelper.LJFF.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("ec.live.jump_dispatcher.handle_click", ECLiveEventHelper.LJIIJJI);
        EventBusWrapper.unregister(eCLiveEventHelper);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.buynow", ECLiveEventHelper.LJIIIIZZ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.add.cart", ECLiveEventHelper.LJI);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.dismiss", ECLiveEventHelper.LJII);
        ECLiveEventHelper.LJ = false;
        ECLiveEventHelper.LIZIZ = null;
        ECLiveEventHelper.LIZJ = null;
        ECLiveEventHelper.LIZLLL = null;
        ((C624810OVw) ECLiveEventHelper.LJIIIZ.getValue()).clearDisposable();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            iAdapterService.unregisterPerformanceStrategyTask();
        }
        C0OWY.LIZ = false;
        this.h = null;
        this.j = false;
        this.g = false;
    }

    public final JSONObject LJJIL() throws JSONException {
        JSONObject jSONObjectLJIJ;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        if (this.l == null && (jSONObjectLJIJ = C622130OLo.LJIJ(ControllerCenter.LIZIZ(LJJIIJ().LJJII()).LIZ)) != null) {
            this.l = jSONObjectLJIJ;
            if (LJJ() && (jSONObject3 = this.l) != null) {
                if (!jSONObject3.has("draw_order") && (jSONObject5 = this.l) != null) {
                    jSONObject5.put("draw_order", LJJIIZ().getExtra().getInt("EXTRA_ROOM_DRAW_INDEX", -1));
                }
                if (jSONObject3.has("outflow_order") && !jSONObject3.has("click_order") && (jSONObject4 = this.l) != null) {
                    jSONObject4.put("click_order", jSONObject3.get("outflow_order"));
                }
            }
            if (LJJ()) {
                Map<String, String> enterRoomParams = LJJIIZ().getEnterRoomParams();
                if (Intrinsics.areEqual(ProfileManager.VERSION, enterRoomParams.get("is_ec_shopping"))) {
                    String str = enterRoomParams.get("share_content");
                    if (str != null && (jSONObject2 = this.l) != null) {
                        jSONObject2.put("share_content", str);
                    }
                    String str2 = enterRoomParams.get("share_object");
                    if (str2 != null && (jSONObject = this.l) != null) {
                        jSONObject.put("share_object", str2);
                    }
                }
            }
        }
        return this.l;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() throws JSONException {
        super.onWidgetLoadFinished();
        LJJJJ(LJIIIZ(), LJJIIZ());
        LJJJJIZL(LJIIIZ(), LJJIIZ(), false);
        ECLiveEventHelper eCLiveEventHelper = ECLiveEventHelper.LIZ;
        ECLogService.INSTANCE.tag("ECLiveEventHelper").d("registerOrderAndSkuJsEvent");
        if (!ECLiveEventHelper.LJ) {
            ECLiveHybridUtil.registerJsEventSubscriber("openOrder", (ECLiveEventHelper$openOrder$2$1) ECLiveEventHelper.LJFF.getValue());
            ECLiveHybridUtil.LJII("ec.live.jump_dispatcher.handle_click", ECLiveEventHelper.LJIIJJI);
            EventBusWrapper.register(eCLiveEventHelper);
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.buynow", ECLiveEventHelper.LJIIIIZZ);
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.add.cart", ECLiveEventHelper.LJI);
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.dismiss", ECLiveEventHelper.LJII);
            ECLiveEventHelper.LJ = true;
        }
        if (!((Boolean) EComABUtils.getLiveSettingValue("live_ecom_trigger_degrade_enable", Boolean.FALSE)).booleanValue()) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null) {
                iAdapterService.unregisterPerformanceStrategyTask();
            }
            C0OWY.LIZ = false;
            return;
        }
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 == null) {
            return;
        }
        iAdapterService2.registerPerformanceStrategyTask(new ECBasePerformanceStrategyTask() { // from class: X.0OWd
            @Override // com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask
            public final boolean onTriggerEnhance(int i, Map<String, String> basePerformanceInfo, IECPerformanceStrategyMonitor monitor) {
                Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                return false;
            }

            @Override // com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask
            public final void onTriggerOrigin(Map<String, String> basePerformanceInfo, IECPerformanceStrategyMonitor monitor) {
                Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "ecom"));
                monitor.updatePerformanceNotifyMonitor(mapMapOf, 0);
                C0OWY.LIZ = false;
                monitor.updatePerformanceExecuteMonitor(mapMapOf, 0);
            }

            @Override // com.bytedance.android.ec.adapter.api.performance.ECBasePerformanceStrategyTask
            public final boolean onTriggerDegrade(int i, Map<String, String> basePerformanceInfo, IECPerformanceStrategyMonitor monitor) {
                Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "ecom"));
                monitor.updatePerformanceNotifyMonitor(mapMapOf, i);
                C0OWY.LIZ = true;
                monitor.updatePerformanceExecuteMonitor(mapMapOf, i);
                return true;
            }
        });
    }

    public final void LJJJJL(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public final void LJJJJLI(boolean z) {
        this.i = z;
    }

    public final void LJJJJLL(boolean z) {
        this.k = z;
    }

    public final void LJJJJZ(String str) {
        this.h = str;
    }

    public final void LJJJJZI(boolean z) {
        this.j = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraController(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseAnchorV3PageEvent(CloseAnchorV3PageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.h = event.getLynxUrl();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveExpandProductDetailPage(LivePDPExpandedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.k = event.isExpanded();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveShowAnchorV3Event(LiveShowAnchorV3Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        this.j = event.isShowAnchorV3Fragment();
        LJJJJJL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPurchasingIntentionActionEvent(PurchasingIntentionActionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILJJIL().onPurchasingIntentionAction();
    }

    public final void LJJIJIL(JSONObject inputJson) throws JSONException {
        Intrinsics.checkNotNullParameter(inputJson, "inputJson");
        Iterator<String> itKeys = inputJson.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            LJJIL();
            JSONObject jSONObject = this.l;
            if (jSONObject != null) {
                jSONObject.put(next, inputJson.get(next));
            }
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onRoomStatusChanged(ECRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onRoomStatusChanged(state);
        String str = state.getEnterRoomParams().get("cps_track");
        if (!this.d && StringUtilKt.isNotNullOrEmpty(str) && !this.c) {
            this.d = true;
            LJJJJJ(state.getRoomId(), str);
        }
    }

    @JvmStatic
    public static final ExtraController LJJJJI(String str, String str2) {
        return ControllerCenter.LJI(str, str2);
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        EventBusWrapper.unregister(this);
        if (this.f) {
            ECLiveHybridUtil.enqueueEvent("ecomTaskLiveDidFinish", new JSONObject());
        }
        if (context != null) {
            LJJJJIZL(context, eCRoomState, true);
        }
    }

    public final void LJJJJJ(final String str, final String str2) {
        String str3 = C0OY9.LIZ;
        Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJIL, new InterfaceC19884712kM<C0OUK>() { // from class: X.0OXj
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C0OUK> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("cps_track", str2));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJJIL, filterNullArrayList), C0OUK.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS36S2100000_14(this, str, str2, 0), 24), new AConsumerS101S0100000_14((Function1) new ALambdaS36S2100000_14(this, str, str2, 1), 24));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C0OGU.LIZIZ(disposableSubscribe);
    }

    private final void LJJJJ(Context context, ECRoomState eCRoomState) throws JSONException {
        String strOptString;
        String str;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (eCRoomState == null) {
            return;
        }
        String str2 = null;
        if (C624480OUp.LIZ(eCRoomState)) {
            C0OUI.LIZIZ = new C0OUI();
            ECMegaUrlDataUtils.INSTANCE.setMegaObjectById("live_ecom_task_progress", null);
        } else {
            JSONObject megaObjectById = ECMegaUrlDataUtils.INSTANCE.getMegaObjectById("live_ecom_task_has_finished");
            if (megaObjectById != null) {
                strOptString = megaObjectById.optString("uniqueID");
            } else {
                strOptString = null;
            }
            C0OUI c0oui = C0OUI.LIZIZ;
            if (c0oui != null) {
                str = c0oui.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(strOptString, str)) {
                return;
            }
        }
        if (!LJIL()) {
            jSONObject = C0OTZ.LIZ(null);
        } else {
            jSONObject = new JSONObject();
        }
        final String strOptString2 = jSONObject.optString("task_enter_from");
        final String strOptString3 = jSONObject.optString("task_type");
        String strOptString4 = jSONObject.optString("task_request_params");
        Intrinsics.checkNotNull(strOptString4);
        if (strOptString4.length() > 0) {
            try {
                jSONObject2 = new JSONObject(strOptString4);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ext26", "loflwita", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                jSONObject2 = new JSONObject();
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        String strOptString5 = jSONObject.optString("extra_params");
        String roomId = eCRoomState.getRoomId();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("roomID", roomId);
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (strOptString3 != null && strOptString3.length() != 0) {
            C0OUI c0oui2 = C0OUI.LIZIZ;
            if (c0oui2 != null) {
                str2 = c0oui2.LIZ;
            }
            String str3 = C0OY9.LIZ;
            final String str4 = str2;
            final JSONObject jSONObject4 = jSONObject2;
            Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJIZ, new InterfaceC19884712kM<ECFloatWindowDetailResponse>() { // from class: X.0OXb
                /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
                @Override // X.InterfaceC19884712kM
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C21386718g2<com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetailResponse> execute() {
                    /*
                        r6 = this;
                        com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList r5 = new com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList
                        r5.<init>()
                        java.lang.String r1 = r1
                        java.lang.String r0 = "taskType"
                        X.12kN r0 = X.C19884912kO.LIZ(r0, r1)
                        r5.add(r0)
                        java.lang.String r1 = r2
                        java.lang.String r0 = "extraParams"
                        X.12kN r0 = X.C19884912kO.LIZ(r0, r1)
                        r5.add(r0)
                        java.lang.String r1 = r3
                        if (r1 != 0) goto L21
                        java.lang.String r1 = ""
                    L21:
                        java.lang.String r0 = "uniqueID"
                        X.12kN r0 = X.C19884912kO.LIZ(r0, r1)
                        r5.add(r0)
                        com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
                        java.lang.String r1 = r0.getCurrentUserId()
                        java.lang.String r0 = "user_id"
                        X.12kN r0 = X.C19884912kO.LIZ(r0, r1)
                        r5.add(r0)
                        org.json.JSONObject r0 = r4
                        java.lang.String r4 = "bizID"
                        r3 = 0
                        if (r0 == 0) goto L67
                        java.util.Iterator r2 = r0.keys()
                    L44:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L65
                        java.lang.Object r1 = r2.next()
                        java.lang.String r1 = (java.lang.String) r1
                        boolean r0 = r4.equals(r1)
                        if (r0 == 0) goto L57
                        r3 = 1
                    L57:
                        org.json.JSONObject r0 = r4
                        java.lang.String r0 = r0.optString(r1)
                        X.12kN r0 = X.C19884912kO.LIZ(r1, r0)
                        r5.add(r0)
                        goto L44
                    L65:
                        if (r3 != 0) goto L70
                    L67:
                        java.lang.String r0 = r5
                        X.12kN r0 = X.C19884912kO.LIZ(r4, r0)
                        r5.add(r0)
                    L70:
                        java.util.Map r3 = X.C19884412kJ.LIZ(r5)
                        java.lang.String r0 = X.C0OYD.LJJIZ
                        java.lang.String r2 = X.C0OY9.LIZLLL(r0, r5)
                        com.google.gson.Gson r1 = X.C19871112iA.LIZ
                        java.lang.Class<com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetailResponse> r0 = com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetailResponse.class
                        java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)
                        com.bytedance.android.ec.model.ECApiData r1 = (com.bytedance.android.ec.model.ECApiData) r1
                        r0 = 0
                        X.18g2 r0 = X.C0OY9.LIZJ(r1, r3, r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C625120OXb.execute():X.18g2");
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS2S4400000_14(this, context, strOptString2, strOptString3, strOptString5, jSONObject2, roomId, eCRoomState, 0), 24), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(context, 196), 24));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C0OGU.LIZIZ(disposableSubscribe);
        }
    }

    private final void LJJJJIZL(Context context, ECRoomState eCRoomState, boolean z) {
        String str;
        if (eCRoomState != null && !this.g) {
            this.g = true;
            String str2 = eCRoomState.getEnterRoomParams().get("common_live_schema");
            if (!LJIIZILJ() && str2 != null && str2.length() != 0) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    builderBuildUpon.appendQueryParameter("is_live_end", str);
                    String string = builderBuildUpon.build().toString();
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    C625110OXa.LIZIZ(context, string);
                    ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OUJ
                    };
                    eCEventV3.LIZLLL("schema", string);
                    eCEventV3.LJII();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ext26", "opcomsc", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
    }
}
