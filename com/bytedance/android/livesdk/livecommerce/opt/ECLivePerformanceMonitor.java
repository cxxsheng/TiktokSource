package com.bytedance.android.livesdk.livecommerce.opt;

import X.C0E5M;
import X.C0OJW;
import X.C0OY5;
import X.C2346411GmK;
import X.C362360E2l;
import X.C622130OLo;
import X.InterfaceC1162204Zt;
import X.InterfaceC338530D8u;
import Y.AConsumerS128S0100000_41;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.ILIvePerformanceAdapter;
import com.bytedance.android.ec.adapter.api.IUxTracerAdapter;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.IDurationCalculator;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ECToolbarHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS139S1100000_14;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLivePerformanceMonitor {
    public static final C362360E2l LJIJI = new IDurationCalculator() { // from class: X.0E2l
        @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
        public final Long calculateRenderDuration(Map<String, Long> durationOfMetrics) {
            Intrinsics.checkNotNullParameter(durationOfMetrics, "durationOfMetrics");
            return null;
        }

        @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
        public final void hookBeforeReport(Map<String, Long> map) {
            IDurationCalculator.DefaultImpls.hookBeforeReport(this, map);
        }
    };
    public static final C0OY5 LJIJJ = new IDurationCalculator() { // from class: X.0OY5
        @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
        public final Long calculateRenderDuration(Map<String, Long> durationOfMetrics) {
            Intrinsics.checkNotNullParameter(durationOfMetrics, "durationOfMetrics");
            return null;
        }

        @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
        public final void hookBeforeReport(Map<String, Long> durationOfMetrics) {
            Intrinsics.checkNotNullParameter(durationOfMetrics, "durationOfMetrics");
            Lazy<Integer> lazy = ECToolbarHandler.LIZ;
            boolean z = ECToolbarHandler.LIZJ;
            ECToolbarHandler.LIZJ = false;
            if (z) {
                durationOfMetrics.put(MetricNames.DURATION.getMetricNames(), 1L);
            }
        }
    };
    public Long LIZ;
    public boolean LIZIZ;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LIZJ = "";
    public String LIZLLL = "";
    public final Map<String, String> LJIIZILJ = new LinkedHashMap();
    public final Map<String, C0OJW> LJIJ = new LinkedHashMap();

    public final void LJFF() {
        String str = this.LJIILIIL;
        if (str != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.POP_CARD_ANIM_DELAY_DURATION);
            commerceMonitorManager.startMetricDurationMonitor(str, MetricNames.POP_CARD_ANIM_DURATION, null);
        }
    }

    public final void LJI() {
        LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "request_end");
        String str = this.LJIILIIL;
        if (str != null) {
            CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str, MetricNames.POP_API_DURATION);
        }
    }

    public final void LJII() {
        LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "request_start");
        String str = this.LJIILIIL;
        if (str != null) {
            CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(str, MetricNames.POP_API_DURATION, null);
        }
    }

    public final void LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        Observable<Boolean> observableOnValueChanged;
        ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS898S0100000_14(this, 77));
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1162204ZtRl1 = c2346411GmKLJIILLIIL.rl1()) != null && (observableOnValueChanged = interfaceC1162204ZtRl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(this, 11), 11));
        }
    }

    public final void LJIIIIZZ() {
        LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", CollectionsKt__CollectionsJVMKt.listOf("render_start"));
        String str = this.LJIILIIL;
        if (str != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.startMetricDurationMonitor(str, MetricNames.RENDER_DURATION, null);
            commerceMonitorManager.startMetricDurationMonitor(str, MetricNames.POP_CARD_ANIM_DELAY_DURATION, null);
        }
    }

    public final void LJIIJJI() {
        LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_live_shopping_bag", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"real_end", "real_render_end"}));
        String str = this.LJIIL;
        if (str != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.LIVE_CART_REAL_SHOW_DURATION);
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.LIVE_CART_REAL_RENDER_DURATION);
        }
        final ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(this, 78);
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0PyQ
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                aLambdaS882S0100000_51.invoke();
            }
        });
    }

    public final void LJIIJ() {
        String str = this.LJIIL;
        if (str != null) {
            LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_live_shopping_bag", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_room_end", "enter_ec_room_end", "real_render_start", "render_start"}));
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.ENTER_ROOM_DURATION);
            commerceMonitorManager.startMetricDurationMonitor(str, MetricNames.RENDER_DURATION, null);
            commerceMonitorManager.startMetricDurationMonitor(str, MetricNames.LIVE_CART_REAL_RENDER_DURATION, null);
            commerceMonitorManager.startMetricDurationMonitor(str, MetricNames.LIVE_CART_NEXT_FRAME_RENDER_DURATION, null);
            ECSdk.INSTANCE.getService(IAdapterService.class, new ALambdaS139S1100000_14(str, this, 3));
        }
    }

    public final void LJIIL(boolean z) {
        String str;
        LJIJ(null, "ec_perf_duration_promotion_list", "request_start");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZ("ec_perf_duration_promotion_list", "is_request_on_show_fragment", str);
        String str2 = this.LJIILL;
        if (str2 != null) {
            CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(str2, MetricNames.LIVE_PROMOTIONS_API_DURATION, null);
        }
    }

    public final void LJIILIIL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String str = this.LJIILLIIL;
        if (str != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.DURATION);
            commerceMonitorManager.setCategory(str, Scene.SCENE_SERVICE, scene);
            commerceMonitorManager.reportAndRemoveDurationMonitor(str);
        }
    }

    public final void LJIJJ(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        String strLIZLLL = LIZLLL(business, true);
        if (strLIZLLL != null) {
            InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(strLIZLLL);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.report();
            }
            this.LJIIZILJ.remove(business);
        }
    }

    public final void LJJ(boolean z) {
        String str;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZ("ec_perf_duration_shopping_card", "is_preload_ready", str);
        String str3 = this.LJIILIIL;
        if (str3 != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            if (!z) {
                str2 = "0";
            }
            commerceMonitorManager.setCategory(str3, "is_preload_ready", str2);
        }
    }

    public final void LJIILL(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.DURATION_LIVE_EC_ROOM_ENTER_AUTO_POP, null);
        this.LJIILLIIL = strCreateDurationMonitor;
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "room_id", roomId);
        String str = this.LJIIJJI;
        if (str == null) {
            str = "";
        }
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_room_type", str);
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DURATION, this.LIZ);
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.ENTER_ROOM_DURATION, this.LIZ);
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "room_id", roomId);
        String strLJFF = C622130OLo.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getEventEnterFromMerge(...)");
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_from_merge", strLJFF);
        String strLJI = C622130OLo.LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getEventEnterMethod(...)");
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_method", strLJI);
    }

    public final void LIZJ(Long l, Long l2) {
        if (l != null) {
            l.longValue();
            if (l2 != null) {
                l2.longValue();
                LJIJ(l, "ec_perf_duration_shopping_card", "request_start");
                LJIJ(l2, "ec_perf_duration_shopping_card", "request_end");
                String str = this.LJIILIIL;
                if (str != null) {
                    CommerceMonitorManager.INSTANCE.addMetricDurationMonitor(str, MetricNames.POP_API_DURATION, l2.longValue() - l.longValue());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LIZLLL(String str, boolean z) {
        if (z) {
            return (String) ((LinkedHashMap) this.LJIIZILJ).get(str);
        }
        Map<String, String> map = this.LJIIZILJ;
        Object objCreate = ((LinkedHashMap) map).get(str);
        if (objCreate == null) {
            objCreate = C0E5M.LIZ.create(str);
        }
        map.put(str, objCreate);
        return (String) ((LinkedHashMap) this.LJIIZILJ).get(str);
    }

    public final void LJIIIZ(boolean z, boolean z2) {
        if (z2) {
            LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "render_end");
        } else {
            LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", CollectionsKt__CollectionsJVMKt.listOf("render_end"));
        }
        if (z) {
            LJIJJ("ec_perf_duration_shopping_card");
        }
        String str = this.LJIILIIL;
        if (str != null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.POP_CARD_ANIM_DURATION);
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.RENDER_DURATION);
            commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.DURATION);
            if (z) {
                commerceMonitorManager.reportAndRemoveDurationMonitor(str);
                this.LJIILIIL = null;
            }
        }
    }

    public final void LJIIZILJ(int i, boolean z) {
        String str;
        String str2 = this.LJIIJJI;
        if (str2 == null) {
            str2 = "";
        }
        LIZ("ec_perf_duration_shopping_related_card", "enter_room_type", str2);
        String strLJFF = C622130OLo.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getEventEnterFromMerge(...)");
        LIZ("ec_perf_duration_shopping_related_card", "enter_from_merge", strLJFF);
        String strLJI = C622130OLo.LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getEventEnterMethod(...)");
        LIZ("ec_perf_duration_shopping_related_card", "enter_method", strLJI);
        LIZ("ec_perf_duration_shopping_related_card", "instant_type", String.valueOf(i));
        if (z) {
            str = "message";
        } else {
            str = "enter_room";
        }
        LIZ("ec_perf_duration_shopping_related_card", Scene.SCENE_SERVICE, str);
        if (z) {
            LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", "initial");
        } else {
            LJIJI(this.LIZ, "ec_perf_duration_shopping_related_card", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"initial", "enter_room_start", "enter_ec_room_start", "card_visible_start", "main_image_visible_start"}));
        }
    }

    public final void LJIILJJIL(int i, boolean z) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        ILIvePerformanceAdapter livePerformanceManager;
        ILIvePerformanceAdapter livePerformanceManager2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.LJIIIZ = z;
                            }
                        } else {
                            this.LJIIIIZZ = z;
                        }
                    } else {
                        this.LJIIJ = z;
                    }
                } else {
                    this.LJII = z;
                }
            } else {
                this.LJI = z;
            }
        } else {
            this.LJFF = z;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z2 = this.LJFF;
        String str = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_shopping", obj);
        if (!this.LJI) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("shopping_list_show", obj2);
        if (!this.LJII) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("shopping_card_show", obj3);
        if (!this.LJIIJ) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("shopping_detail_show", obj4);
        if (!this.LJIIIZ) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("shopping_preload_view", obj5);
        if (!this.LJIIIIZZ) {
            str = "0";
        }
        linkedHashMap.put("shopping_preload_data", str);
        if (this.LJFF) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (livePerformanceManager2 = iAdapterService.getLivePerformanceManager()) != null) {
                livePerformanceManager2.onModuleStart("shopping", linkedHashMap);
                return;
            }
            return;
        }
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 == null || (livePerformanceManager = iAdapterService2.getLivePerformanceManager()) == null) {
            return;
        }
        livePerformanceManager.onModuleStop("shopping");
    }

    public final void LIZ(String str, String str2, String str3) {
        InterfaceC338530D8u interfaceC338530D8u;
        String strLIZLLL = LIZLLL(str, false);
        if (strLIZLLL != null && str3 != null && (interfaceC338530D8u = C0E5M.LIZ.get(strLIZLLL)) != null) {
            interfaceC338530D8u.LIZIZ(str3, str2);
        }
    }

    public final void LJIJI(Long l, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LJIJ(l, str, (String) it.next());
        }
    }

    public final void LJIJ(Long l, String str, String str2) {
        String strLIZLLL = LIZLLL(str, false);
        if (strLIZLLL != null) {
            if (l != null) {
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(strLIZLLL);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZJ(l.longValue(), str2);
                    return;
                }
                return;
            }
            InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(strLIZLLL);
            if (interfaceC338530D8u2 == null) {
                return;
            }
            interfaceC338530D8u2.LIZ(str2);
        }
    }

    public final void LJIILLIIL(int i, String roomId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        String str2 = this.LJIILIIL;
        if (str2 != null) {
            CommerceMonitorManager.INSTANCE.removeDurationMonitor(str2);
            this.LJIILIIL = null;
        }
        this.LJIILJJIL = z;
        LIZ("ec_perf_duration_shopping_card", "room_id", roomId);
        String str3 = this.LJIIJJI;
        if (str3 == null) {
            str3 = "";
        }
        LIZ("ec_perf_duration_shopping_card", "enter_room_type", str3);
        String strLJFF = C622130OLo.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getEventEnterFromMerge(...)");
        LIZ("ec_perf_duration_shopping_card", "enter_from_merge", strLJFF);
        String strLJI = C622130OLo.LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getEventEnterMethod(...)");
        LIZ("ec_perf_duration_shopping_card", "enter_method", strLJI);
        LIZ("ec_perf_duration_shopping_card", "instant_type", String.valueOf(i));
        String str4 = "enter_room";
        if (z) {
            str = "message";
        } else {
            str = "enter_room";
        }
        LIZ("ec_perf_duration_shopping_card", Scene.SCENE_SERVICE, str);
        if (z) {
            LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", "initial");
        } else {
            LJIJI(this.LIZ, "ec_perf_duration_shopping_card", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"initial", "enter_room_start", "enter_ec_room_start", "card_visible_start", "main_image_visible_start"}));
        }
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_LIVE_SHOP_CARD_SHOW_DURATION, LJIJI);
        this.LJIILIIL = strCreateDurationMonitor;
        String str5 = this.LJIIJJI;
        if (str5 == null) {
            str5 = "";
        }
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_room_type", str5);
        String strLJFF2 = C622130OLo.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getEventEnterFromMerge(...)");
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_from_merge", strLJFF2);
        String strLJI2 = C622130OLo.LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI2, "getEventEnterMethod(...)");
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_method", strLJI2);
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "instant_type", String.valueOf(i));
        if (z) {
            str4 = "message";
        }
        commerceMonitorManager.setCategory(strCreateDurationMonitor, Scene.SCENE_SERVICE, str4);
        if (z) {
            commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DURATION, null);
            return;
        }
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DURATION, this.LIZ);
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.ENTER_ROOM_DURATION, this.LIZ);
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.POP_CARD_VISIBLE_DURATION, this.LIZ);
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.POP_CARD_MAIN_IMAGE_VISIBLE_DURATION, this.LIZ);
    }

    public static void LIZIZ(IUxTracerAdapter iUxTracerAdapter, String str, boolean z, String str2, MetricNames metricNames) {
        long timeStamp;
        if (z) {
            timeStamp = iUxTracerAdapter.getSingleTimeStamp(str);
        } else {
            timeStamp = iUxTracerAdapter.getTimeStamp(str, "start");
        }
        long timeStamp2 = iUxTracerAdapter.getTimeStamp("enter_room", "start");
        if (timeStamp2 > 0 && timeStamp > 0) {
            long j = timeStamp - timeStamp2;
            if (j > 0) {
                CommerceMonitorManager.INSTANCE.addMetricDurationMonitor(str2, metricNames, j);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIL(ECLivePerformanceMonitor eCLivePerformanceMonitor, boolean z, String status, View view, int i) {
        String str;
        if ((i & 2) != 0) {
            status = "";
        }
        if ((i & 8) != 0) {
            view = null;
        }
        Intrinsics.checkNotNullParameter(status, "status");
        if (z) {
            str = "ec_perf_page_start_live_product_list";
        } else {
            str = "ec_perf_page_show_live_product_list";
        }
        Map<String, C0OJW> map = eCLivePerformanceMonitor.LJIJ;
        ECEventV3 c0ojw = (ECEventV3) ((LinkedHashMap) map).get(str);
        if (c0ojw == null) {
            c0ojw = new C0OJW(str);
        }
        PageFinder pageFinderVia = PageFinder.via(view);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b0715", Boolean.FALSE);
        btmItemBuilder.withPageFinder(pageFinderVia);
        String strCreateBtmId = BtmSDK.INSTANCE.createBtmId(btmItemBuilder.build());
        c0ojw.LIZLLL(Scene.SCENE_SERVICE, eCLivePerformanceMonitor.LIZJ);
        c0ojw.LIZLLL("live_list_from", eCLivePerformanceMonitor.LIZLLL);
        c0ojw.LIZLLL("btm_id", strCreateBtmId);
        if (!z) {
            c0ojw.LIZLLL("status", status);
        }
        c0ojw.LJII();
        map.put(str, c0ojw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJLI(boolean z, Boolean bool, FromType fromType, View view, String str) {
        String str2;
        String str3;
        String str4;
        if (z) {
            str2 = "ec_perf_page_start_live_guide_card";
        } else {
            str2 = "ec_perf_page_show_live_guide_card";
        }
        Map<String, C0OJW> map = this.LJIJ;
        ECEventV3 c0ojw = (ECEventV3) ((LinkedHashMap) map).get(str2);
        if (c0ojw == null) {
            c0ojw = new C0OJW(str2);
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c2627.d4434", Boolean.FALSE);
        btmItemBuilder.withPageFinder(PageFinder.via(view));
        String strCreateBtmId = BtmSDK.INSTANCE.createBtmId(btmItemBuilder.build());
        if (bool != null) {
            if (bool.booleanValue()) {
                str4 = "message";
            } else {
                str4 = "enter_room";
            }
            c0ojw.LIZLLL(Scene.SCENE_SERVICE, str4);
        }
        if (fromType != null) {
            if (fromType.isFromLive()) {
                str3 = "live";
            } else {
                str3 = "store";
            }
            c0ojw.LIZLLL("from_type", str3);
        }
        c0ojw.LIZLLL("btm_id", strCreateBtmId);
        if (!z) {
            c0ojw.LIZLLL("status", str);
        }
        c0ojw.LJII();
        map.put(str2, c0ojw);
    }
}
