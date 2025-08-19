package com.bytedance.android.shopping.orderlist.common.monitor.skeleton;

import X.C361980E0z;
import X.InterfaceC359500DwP;
import Y.AConsumerS95S0100000_7;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.ttnet.TTNetInit;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderCommonSkeletonMonitor {
    public final WeakReference<InterfaceC359500DwP> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public Disposable LIZLLL;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;
    public OrderSkeletonStatus LJII;
    public JSONObject LJIIIIZZ;

    public final void LIZIZ() {
        if (this.LJI && ECSettingKeys.getEC_ORDER_SKELETYON_MONITOR().getOn()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSkeletonMonitor", AFLambdaS303S0000000_7.get$arr$(486));
            LJ(OrderSkeletonMonitorScene.SCENE_LAST_APP_BACKGROUND);
        }
    }

    public final void LIZJ() {
        if (this.LJI && ECSettingKeys.getEC_ORDER_SKELETYON_MONITOR().getOn()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSkeletonMonitor", AFLambdaS303S0000000_7.get$arr$(487));
            LJ(OrderSkeletonMonitorScene.SCENE_LAST_PAGE_LEAVE);
        }
    }

    public OrderCommonSkeletonMonitor(WeakReference<InterfaceC359500DwP> reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZ = reporter;
        this.LIZIZ = ECSettingKeys.getEC_ORDER_SKELETYON_MONITOR().getRenderIntervalThreshold();
        this.LIZJ = ECSettingKeys.getEC_ORDER_SKELETYON_MONITOR().getRevertIntervalThreshold();
        this.LJ = true;
        this.LJII = OrderSkeletonStatus.Pending;
        this.LJIIIIZZ = new JSONObject();
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSkeletonMonitor", new ALambdaS838S0100000_7(this, 795));
    }

    public final void LJ(OrderSkeletonMonitorScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LJI && ECSettingKeys.getEC_ORDER_SKELETYON_MONITOR().getOn()) {
            this.LJI = false;
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSkeletonMonitor", AFLambdaS303S0000000_7.get$arr$(488));
            Disposable disposable = this.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZ(scene, (int) (System.currentTimeMillis() - this.LJFF), new LinkedHashMap());
        }
    }

    public final void LJFF(Map<String, ? extends Object> params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            this.LJIIIIZZ.put(entry.getKey(), entry.getValue());
        }
    }

    public final void LIZLLL(OrderListRequestType type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.LJI && ECSettingKeys.getEC_ORDER_SKELETYON_MONITOR().getOn()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSkeletonMonitor", new ALambdaS838S0100000_7(type, 796));
            this.LJFF = System.currentTimeMillis();
            int i = C361980E0z.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            this.LJ = z;
            this.LJI = true;
            this.LJFF = System.currentTimeMillis();
            OrderCommonLog.LIZJ("OrderSkeletonMonitor", new ALambdaS838S0100000_7(this, 797));
            this.LIZLLL = Observable.timer(this.LIZIZ, TimeUnit.MILLISECONDS).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 427), 84));
        }
    }

    public final void LIZ(OrderSkeletonMonitorScene scene, int i, Map<String, ? extends Object> params) {
        OrderSkeletonType orderSkeletonType;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        if (i < this.LIZIZ) {
            return;
        }
        if (scene != OrderSkeletonMonitorScene.SCENE_SKELETON_SHOW && i < this.LIZJ) {
            return;
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("type", "CUSTOM_ERROR");
        pairArr[1] = TuplesKt.to("desc", "skeleton_monitor");
        if (this.LJ) {
            orderSkeletonType = OrderSkeletonType.FIRST_SCREEN;
        } else {
            orderSkeletonType = OrderSkeletonType.CHANGE_TAB;
        }
        pairArr[2] = TuplesKt.to("skeleton_type", Integer.valueOf(orderSkeletonType.getValue()));
        pairArr[3] = TuplesKt.to("report_scene", Integer.valueOf(scene.getValue()));
        pairArr[4] = TuplesKt.to("show_duration", Integer.valueOf(i));
        pairArr[5] = TuplesKt.to("render_status", Integer.valueOf(this.LJII.getValue()));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(params);
        Integer value = Integer.valueOf(TTNetInit.getEffectiveConnectionType());
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIIIIZZ.put("network_quality", value);
        mapMutableMapOf.put("last_request", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJIIIIZZ));
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSkeletonMonitor", new ALambdaS532S0200000_7(scene, (OrderSkeletonMonitorScene) mapMutableMapOf, (Map<String, Object>) 157));
        InterfaceC359500DwP interfaceC359500DwP = this.LIZ.get();
        if (interfaceC359500DwP != null) {
            interfaceC359500DwP.LIZ("ies_ecommerce_fe_custom_log", mapMutableMapOf);
        }
        this.LJII = OrderSkeletonStatus.Pending;
    }
}
