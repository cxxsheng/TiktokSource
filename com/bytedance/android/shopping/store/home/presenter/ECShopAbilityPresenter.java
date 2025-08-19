package com.bytedance.android.shopping.store.home.presenter;

import X.C0NRW;
import X.C0NVS;
import X.C0NVU;
import X.C0O0X;
import X.C599500NWn;
import X.C615010NxY;
import X.InterfaceC290750BLa;
import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.utils.ECScreenCaptureHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.OnECScreenCaptureListener;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.store.product.ECStoreValuePreloader;
import com.bytedance.android.ec.store.view.ECMultiDispatchFrameLayout;
import com.bytedance.android.shopping.api.host.IECLightMissionService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote;
import com.bytedance.android.shopping.store.hybrid.download.ISVDownloadManager;
import com.bytedance.android.shopping.store.lifecycle.ShopEventListenCenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopAbilityPresenter extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public final C0NRW r;
    public final List<C0NVS> s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, IDLXBridgeMethod> f7222t;
    public Object u;
    public long v;
    public boolean w;
    public int x;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C0O0X.LIZIZ(getQContext().context());
    }

    public final void M0() {
        String taskType;
        if (!isFullScreen()) {
            return;
        }
        final ECStoreParam eCStoreParam = d0().f;
        if (!this.w && (taskType = eCStoreParam.getTaskType()) != null && taskType.length() != 0) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ECShopAbilityPresenter_mayDisplayTaskBanner");
            transmitHandler.post(new Runnable() { // from class: X.0NU5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject;
                    JSONObject jSONObject2;
                    JSONObject jSONObject3;
                    String extra;
                    String taskRequestParams;
                    String frame = eCStoreParam.getFrame();
                    if (frame != null) {
                        try {
                            jSONObject = new JSONObject(frame);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopAbilityPresenter$mayDisplayTaskBanner$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    } else {
                        jSONObject = null;
                    }
                    try {
                        taskRequestParams = eCStoreParam.getTaskRequestParams();
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hom.pre.ECShopAbilityPresenter$mayDisplayTaskBanner$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    if (taskRequestParams != null) {
                        jSONObject2 = new JSONObject(taskRequestParams);
                    } else {
                        jSONObject2 = null;
                    }
                    try {
                        extra = eCStoreParam.getExtra();
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.sh.sto.hom.pre.ECShopAbilityPresenter$mayDisplayTaskBanner$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    if (extra != null) {
                        jSONObject3 = new JSONObject(extra);
                    } else {
                        jSONObject3 = null;
                    }
                    C337650D5k.LIZ(this.getQContext().context(), MapsKt__MapsKt.mapOf(TuplesKt.to("frame", jSONObject), TuplesKt.to("task_enter_from", eCStoreParam.getTaskEnterFrom()), TuplesKt.to("task_type", eCStoreParam.getTaskType()), TuplesKt.to("enter_from", eCStoreParam.getEnterFrom()), TuplesKt.to("source_page", eCStoreParam.getEnterFrom()), TuplesKt.to("author_id", eCStoreParam.getStoreAccountParam().getUserId()), TuplesKt.to("page_name", eCStoreParam.getPageName()), TuplesKt.to("task_request_params", jSONObject2), TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONObject3)), null);
                }
            });
            this.w = true;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Context context = getQContext().context();
        boolean zIsFullScreen = isFullScreen();
        DialogFragment dialogFragmentB0 = b0();
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0O0X.LIZ) {
            C0O0X.LIZ(context, zIsFullScreen, dialogFragmentB0);
        }
        Context context2 = getQContext().context();
        ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
        ECScreenCaptureHelper.observers.put(context2, this.r);
        eCScreenCaptureHelper.registerScreenCaptureObserver(context2);
        this.v = SystemClock.elapsedRealtime();
        ShopEventListenCenter.LIZ.onResume(d0().f.getShopId());
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(d0().f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LIZ(getQContext().context());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ShopEventListenCenter.LIZ.onPause(d0().f.getShopId());
        ECStoreViewModel eCStoreViewModelD0 = d0();
        PageFinder pageFinderVia = PageFinder.via(getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCStoreViewModelD0.doAnyEventActionWithBtm("a1.b6269.c0.d0", pageFinderVia, "stay_store_page", MapsKt__MapsKt.emptyMap(), TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.v)), TuplesKt.to("store_source_page", d0().f.getStoreSourcePage()), TuplesKt.to("store_source_method", d0().f.getStoreSourceMethod()), TuplesKt.to("store_group_type", d0().f.getStoreGroupType()));
        ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
        Context context = getQContext().context();
        ECScreenCaptureHelper.observers.put(context, null);
        eCScreenCaptureHelper.unRegisterScreenCaptureObserver(context);
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(d0().f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        IECLightMissionService iECLightMissionService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECLightMissionService();
        if (iECLightMissionService != null && activityFindActivity != null) {
            Intrinsics.checkNotNull(activityFindActivity);
            iECLightMissionService.removeObserver(activityFindActivity, this.u);
        }
        this.u = null;
        for (C0NVS c0nvs : this.s) {
            ECLiveHybridUtil.unregisterJsEventSubscriber(c0nvs.LIZ, c0nvs);
        }
        Iterator<Map.Entry<String, IDLXBridgeMethod>> it = this.f7222t.entrySet().iterator();
        while (it.hasNext()) {
            ECBridgeMethodFinder.Companion.unregisterLynxBridge(d0().D4, it.next().getKey());
        }
        E0().removeObserver(this);
        ImageCallerContextRegistry.LIZJ(getQContext().context());
        C615010NxY c615010NxY = ISVDownloadManager.LIZJ;
        if (c615010NxY != null && c615010NxY.LIZLLL) {
            c615010NxY.LIZLLL = false;
            try {
                c615010NxY.LIZIZ();
                FileWriter fileWriter = new FileWriter(c615010NxY.LJ);
                fileWriter.write("");
                fileWriter.flush();
                Iterator<String> it2 = c615010NxY.LJI.iterator();
                while (it2.hasNext()) {
                    fileWriter.write(it2.next());
                }
                fileWriter.close();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ut.ecp7", "udtdis3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        ECStoreViewModel eCStoreViewModelD0 = d0();
        Map<String, Integer> map = d0().b2;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it3 = ((LinkedHashMap) map).entrySet().iterator();
        while (it3.hasNext()) {
            arrayList.add(TuplesKt.to(((Map.Entry) it3.next()).getKey(), Float.valueOf(((Number) r0.getValue()).intValue() / ScreenUtils.getScreenHeight())));
        }
        eCStoreViewModelD0.doEventAction("store_user_slide", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("slide_cnt", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ECHybridGsonUtilKt.toJSONObject(MapsKt__MapsKt.toMap(arrayList))))), new Pair[0]);
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(d0().f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJIJJLI(d0(), d0().f, ((ScreenUtils.getScreenHeight(getQContext().context()) - y0()) - x0()) - ECUIExtensionsKt.navigationOrGestureBarHeight(getQContext().context()));
        }
        long lifecycleMonitorId = d0().f.getLifecycleMonitorId();
        C0NVU.LIZ.remove(Long.valueOf(lifecycleMonitorId));
        C0NVU.LIZIZ.remove(Long.valueOf(lifecycleMonitorId));
        Integer valuePreloaderHashCode = d0().f.getValuePreloaderHashCode();
        HashMap<Integer, ECStoreValuePreloader> map2 = ECStoreValuePreloader.LIZIZ;
        if (map2.containsKey(valuePreloaderHashCode)) {
            TypeIntrinsics.asMutableMap(map2).remove(valuePreloaderHashCode);
        }
    }

    public final void Q0(int i) {
        if (i == this.x) {
            return;
        }
        this.x = i;
        Event event = new Event("ecom.shop.state_change", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", Integer.valueOf(i))));
        EventCenter.enqueueEvent(event);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0NRW] */
    public ECShopAbilityPresenter(Fragment fragment) {
        super(fragment);
        this.r = new OnECScreenCaptureListener() { // from class: X.0NRW
            @Override // com.bytedance.android.ec.core.utils.OnECScreenCaptureListener
            public final void onChange(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                this.LIZ.d0().doEventAction("store_screenshot", TuplesKt.to("author_id", this.LIZ.d0().f.getStoreAccountParam().getUserId()), TuplesKt.to("shop_id", this.LIZ.d0().f.getShopId()), TuplesKt.to("sec_shop_id", this.LIZ.d0().f.getSecShopId()), TuplesKt.to("entrance_location", this.LIZ.d0().f.getEntranceLocation()), TuplesKt.to("store_source_page", this.LIZ.d0().f.getStoreSourcePage()), TuplesKt.to("store_source_method", this.LIZ.d0().f.getStoreSourceMethod()), TuplesKt.to("store_group_type", this.LIZ.d0().f.getStoreGroupType()), TuplesKt.to("store_type", "shop"));
            }
        };
        this.s = CollectionsKt__CollectionsKt.listOf((Object[]) new C0NVS[]{new C0NVS() { // from class: X.0NVe
            {
                super("IESLiveKit_ecom_pendant_close_event");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZIZ.a0();
            }
        }, new C0NVS() { // from class: X.0NVZ
            {
                super("ecom.shop.attach_live_mini_window");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (JSONObjectProtectorUtils.getBoolean(params, "attach")) {
                    C602640Ndb.LJIIIZ(this.LIZIZ.d0().p2, false, false, 3);
                } else {
                    this.LIZIZ.d0().p2.LIZLLL();
                }
            }
        }, new C0NVS() { // from class: X.0NOB
            {
                super("ecom.shop.update_max_swipe_distance");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("tab_name");
                int iOptInt = params.optInt("max_swipe_distance");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() != 0 && iOptInt != 0) {
                    this.LIZIZ.d0().b2.put(strOptString, Integer.valueOf(iOptInt));
                }
            }
        }, new C0NVS() { // from class: X.0NSQ
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("action_type");
                String strOptString = params.optString("business_id");
                String strLJIIJ = C337620D5h.LJIIJ(params.optString("sec_shop_id"), GeckoXAdapter.INVALID_BUCKET_ID);
                String strLJIIJ2 = C337620D5h.LJIIJ(params.optString("user_id"), GeckoXAdapter.INVALID_BUCKET_ID);
                String strOptString2 = params.optString("data");
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    if (iOptInt != 0 && iOptInt != 1 && iOptInt != 2 && iOptInt != 3) {
                        return;
                    }
                    ECShopDataStorageForRemote.LIZ.LIZJ(iOptInt, strLJIIJ, strLJIIJ2, strOptString, strOptString2);
                }
            }
        }, new C0NVS() { // from class: X.0NNz
            {
                super("ecom.shop.refresh_filter_field");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                String string;
                boolean zBooleanValue;
                Boolean bool;
                String string2;
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    Object objOpt = params.opt("filter_params");
                    String str = "";
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sj
                    }.getType();
                    Map map = (Map) new Gson().fromJson(string, type);
                    Object objOpt2 = params.opt("client_state");
                    if (objOpt2 != null && (string2 = objOpt2.toString()) != null) {
                        str = string2;
                    }
                    Map map2 = (Map) new Gson().fromJson(str, type);
                    int iOptInt = params.optInt("tab_id");
                    String strOptString = params.optString("shop_id");
                    if (C337620D5h.LIZJ(strOptString) && !Intrinsics.areEqual(strOptString, this.LIZIZ.d0().f.getShopId())) {
                        return;
                    }
                    C2330211G3c.LIZLLL(this.LIZIZ.d0(), new C597170NNo(Integer.valueOf(iOptInt), map, map2));
                    Object obj = map.get("has_filter");
                    if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    this.LIZIZ.d0().B.LIZ(Boolean.valueOf(zBooleanValue));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopAbilityPresenter$jsEventSubscribers$5", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }, new C0NVS() { // from class: X.0NNy
            {
                super("ecom.shop.refresh_layout_type");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                Integer num;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params.get("layout_type");
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    if (num.intValue() != 0 && num.intValue() != 1) {
                        return;
                    }
                    C2330211G3c.LIZLLL(this.LIZIZ.d0(), new C597180NNp(num, Integer.valueOf(params.optInt("tab_id"))));
                }
            }
        }, new C0NVS() { // from class: X.0NVa
            {
                super("ecom.shop.show_coupon_anim");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZIZ.d0().H3.LIZ(Boolean.TRUE);
            }
        }, new C0NVS() { // from class: X.0NVW
            {
                super("ecom.shop.switch_scroll");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("scroll");
                if (iOptInt != 0) {
                    if (iOptInt == 1) {
                        this.LIZIZ.d0().A.LIZ(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                this.LIZIZ.d0().A.LIZ(Boolean.FALSE);
            }
        }, new C0NVS() { // from class: X.0NVR
            {
                super("ecom.shop.switch_state");
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("state");
                if (iOptInt != 0) {
                    if (iOptInt != 1) {
                        if (iOptInt == 2) {
                            if (C337620D5h.LJ(this.LIZIZ.d0().y1.getValue()) < 1.0f) {
                                this.LIZIZ.d0().F.LIZ(new C602230Ncw(1));
                            }
                            if (this.LIZIZ.d0().V1.getValue() == ShopStatus.PREVIEW_EXPANDED) {
                                this.LIZIZ.d0().z.setValue(new C602170Ncq(3, ShopStatus.PREVIEW_COLLAPSE, 2));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (C337620D5h.LJ(this.LIZIZ.d0().y1.getValue()) == 0.0f) {
                        return;
                    }
                    this.LIZIZ.d0().F.LIZ(new C602230Ncw(0));
                    return;
                }
                if (this.LIZIZ.d0().V1.getValue() != ShopStatus.PREVIEW_COLLAPSE) {
                    return;
                }
                this.LIZIZ.d0().z.setValue(new C602170Ncq(4, ShopStatus.PREVIEW_EXPANDED, 2));
            }
        }});
        this.f7222t = MapsKt__MapsKt.mapOf(TuplesKt.to("sendAdLog", new LynxStatefulBridgeProxy(AFLambdaS359S0000000_7.get$arr$(308), "sendAdLog")), TuplesKt.to("redirect_to_goods_detail", new LynxStatefulBridgeProxy(new ALambdaS487S0200000_14(fragment, this, 64), "redirect_to_goods_detail")), TuplesKt.to("ecom.shop.handle_native_for_remote_data", new LynxStatefulBridgeProxy(AFLambdaS368S0000000_14.get$arr$(144), "ecom.shop.handle_native_for_remote_data")), TuplesKt.to("ecom.shop.refresh_layout_type", new LynxStatefulBridgeProxy(new ALambdaS898S0100000_14(this, 287), "ecom.shop.refresh_layout_type")), TuplesKt.to("ecom.shop.refresh_filter_field", new LynxStatefulBridgeProxy(new ALambdaS898S0100000_14(this, 286), "ecom.shop.refresh_filter_field")));
        this.x = -1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ECMultiDispatchFrameLayout eCMultiDispatchFrameLayout;
        ImageCallerContextRegistry.LIZIZ(getQContext().context(), d0().nl1());
        E0().addObserver(this);
        for (C0NVS c0nvs : this.s) {
            ECLiveHybridUtil.registerJsEventSubscriber(c0nvs.LIZ, c0nvs);
        }
        for (Map.Entry<String, IDLXBridgeMethod> entry : this.f7222t.entrySet()) {
            ECBridgeMethodFinder.Companion.registerLynxBridge(d0().D4, entry.getKey(), entry.getValue());
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        IECLightMissionService iECLightMissionService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECLightMissionService();
        Object lifeCycleObserver = null;
        if (iECLightMissionService != null && activityFindActivity != null) {
            Intrinsics.checkNotNull(activityFindActivity);
            lifeCycleObserver = iECLightMissionService.getLifeCycleObserver(activityFindActivity);
        }
        this.u = lifeCycleObserver;
        View view = getView();
        if ((view instanceof ECMultiDispatchFrameLayout) && (eCMultiDispatchFrameLayout = (ECMultiDispatchFrameLayout) view) != null) {
            eCMultiDispatchFrameLayout.d.add(new InterfaceC290750BLa() { // from class: X.0NVd
                @Override // X.InterfaceC290750BLa
                public final void onDispatchTouchEvent(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    IECLightMissionService iECLightMissionService2 = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECLightMissionService();
                    if (iECLightMissionService2 != null) {
                        iECLightMissionService2.dispatchShopPageTouchEvent(ev, this.LIZ.u);
                    }
                }
            });
        }
        M0();
        d0().k4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 37), false);
        d0().V1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 38), false);
        d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 39), false);
    }
}
