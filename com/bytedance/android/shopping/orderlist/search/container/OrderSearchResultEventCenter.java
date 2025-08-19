package com.bytedance.android.shopping.orderlist.search.container;

import X.C0D6O;
import X.C0E00;
import X.C0E16;
import X.C0E1R;
import X.C0E62;
import X.C0E6Y;
import X.C361830E0k;
import X.C361890E0q;
import X.C361900E0r;
import X.InterfaceC359500DwP;
import X.InterfaceC362410E2q;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.orderlist.common.controller.OrderCommonScrollStrategyController;
import com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter;
import com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.orderlist.search.widget.linkedlist.OrderSearchResultLinkedScrollView;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderSearchResultEventCenter {
    public final OrderSearchResultActivity LIZ;
    public final OrderSearchResultViewModel LIZIZ;
    public final YaTaInstance LIZJ;
    public final OrderSearchResultLinkedScrollView LIZLLL;
    public final Lazy LJ;
    public final OrderCommonEventCenter LJFF;

    public OrderSearchResultEventCenter(OrderSearchResultActivity activity, OrderSearchResultViewModel viewModel, YaTaInstance yaTaInstance, OrderSearchResultLinkedScrollView linkedScrollView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        this.LIZ = activity;
        this.LIZIZ = viewModel;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = linkedScrollView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 905));
        this.LJFF = new OrderCommonEventCenter(activity, activity, yaTaInstance, new C0E16() { // from class: com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultEventCenter$baseEventCenter$1
            @Override // X.C0E16
            public final void LIZIZ(int i, boolean z) {
            }

            @Override // X.C0E16
            public final C0E1R LJII() {
                return null;
            }

            @Override // X.C0E16
            public final OrderFreqControlManager LJIILIIL() {
                return null;
            }

            @Override // X.C0E16
            public final void LJIILL(int i) {
            }

            @Override // X.C0E16
            public final void LJIILLIIL(C0E6Y c0e6y) {
            }

            @Override // X.C0E16
            public final View LJIJI() {
                return null;
            }

            @Override // X.C0E16
            public final SlcRenderContext LIZ() {
                return this.LIZ.LIZ.g;
            }

            @Override // X.C0E16
            public final InterfaceC362410E2q LJFF() {
                return this.LIZ.LIZ;
            }

            @Override // X.C0E16
            public final InterfaceC359500DwP LJI() {
                return this.LIZ.LIZIZ.d;
            }

            @Override // X.C0E16
            public final void quitPage() {
                this.LIZ.LIZ.finish();
            }

            @Override // X.C0E16
            public final void scrollToTop() {
                this.LIZ.LIZLLL.LJIILIIL();
            }

            @Override // X.C0E16
            public final void LJIIJJI() {
                this.LIZ.LIZ.d4().LJIIIIZZ();
            }

            @Override // X.C0E16
            public final void LJIILJJIL() {
                this.LIZ.LIZ.h4().LJ();
            }

            @Override // X.C0E16
            public final String getCurrentSessionId() {
                return this.LIZ.LIZIZ.b.LIZJ;
            }

            @Override // X.C0E16
            public final void LIZJ() {
                OrderSearchRequestType orderSearchRequestType = OrderSearchRequestType.NORMAL;
                this.LIZ.LIZ.d4().LJIIIZ(orderSearchRequestType, new ALambdaS480S0200000_7(this.LIZ, orderSearchRequestType, 149), AFLambdaS303S0000000_7.get$arr$(625));
            }

            @Override // X.C0E16
            public final void LJIIZILJ(float f) {
                this.LIZ.LIZLLL.LJIIL(f);
            }

            @Override // X.C0E16
            public final void LJIIIIZZ(C0E00 info) {
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ.LIZIZ.b.LJFF = info;
            }

            @Override // X.C0E16
            public final void LJIIL(String bridgeName) {
                Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                IECJsEventSubscriber iECJsEventSubscriberRemove = this.LIZ.LIZIZ.b.LJI.remove(bridgeName);
                if (iECJsEventSubscriberRemove != null) {
                    ECLiveHybridUtil.unregisterJsEventSubscriber(bridgeName, iECJsEventSubscriberRemove);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0E16
            public final void LJ(Map<String, String> newData) {
                Map<String, String> schemaParamsMap;
                Intrinsics.checkNotNullParameter(newData, "newData");
                OrderSearchResultViewModel orderSearchResultViewModel = this.LIZ.LIZIZ;
                orderSearchResultViewModel.getClass();
                for (Map.Entry entry : ((LinkedHashMap) newData).entrySet()) {
                    OrderSearchResultParams orderSearchResultParams = orderSearchResultViewModel.b.LJ;
                    if (orderSearchResultParams != null && (schemaParamsMap = orderSearchResultParams.getSchemaParamsMap()) != 0) {
                        schemaParamsMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }

            @Override // X.C0E16
            public final void LJIIJ(JSONObject param) throws JSONException {
                Object obj;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                AbsYataEventCenter absYataEventCenterLJIIJJI;
                Intrinsics.checkNotNullParameter(param, "param");
                if (!Intrinsics.areEqual(param.optString("sku_session_id"), this.LIZ.LIZIZ.b.LIZJ)) {
                    return;
                }
                Map<String, Object> map = C361900E0r.LIZIZ;
                if (map != null) {
                    obj = map.get("event_name");
                } else {
                    obj = null;
                }
                String strValueOf = String.valueOf(obj);
                JSONObject jSONObjectOptJSONObject = param.optJSONObject("response");
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                param.put("response", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                YaTaInstance yaTaInstance2 = this.LIZ.LIZJ;
                if (yaTaInstance2 != null && (absYataEventCenterLJIIJJI = yaTaInstance2.LJIIJJI()) != null) {
                    absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(this.LIZ.LIZJ, null, C361900E0r.LIZ, strValueOf, C0D6O.LIZ(param), "operateCartAdd"));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0E16
            public final void LJIIIZ(JSONObject param) throws JSONException {
                boolean z;
                AbsYataEventCenter absYataEventCenterLJIIJJI;
                Intrinsics.checkNotNullParameter(param, "param");
                String str = "";
                String strOptString = param.optString("yata_session_id", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    OrderCommonErrorMonitorKt.LIZ(this.LIZ.LIZIZ.d, "TRIGGER_SAVE_NODE_EVENT_ERROR", "OrderSearchEventCenter yata_session_id is empty", C0D6O.LIZ(param));
                    return;
                }
                if (!Intrinsics.areEqual(strOptString, this.LIZ.LIZIZ.b.LIZJ)) {
                    return;
                }
                String strOptString2 = param.optString("event_name");
                if (strOptString2 != null) {
                    str = strOptString2;
                }
                if (str.length() == 0) {
                    OrderCommonErrorMonitorKt.LIZ(this.LIZ.LIZIZ.d, "TRIGGER_SAVE_NODE_EVENT_ERROR", "OrderSearchEventCenter event_name is empty", C0D6O.LIZ(param));
                    return;
                }
                String str2 = C361900E0r.LIZ;
                if (str2 != null && str2.length() != 0) {
                    JSONObject jSONObjectOptJSONObject = param.optJSONObject("event_params");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    Map<String, Object> mapLIZ = C0D6O.LIZ(jSONObjectOptJSONObject);
                    Map<String, Object> map = C361900E0r.LIZIZ;
                    for (Map.Entry entry : ((HashMap) mapLIZ).entrySet()) {
                        if (map != 0) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                    YaTaInstance yaTaInstance2 = this.LIZ.LIZJ;
                    if (yaTaInstance2 != null && (absYataEventCenterLJIIJJI = yaTaInstance2.LJIIJJI()) != null) {
                        absYataEventCenterLJIIJJI.LJII(C0E62.LIZIZ.LIZ(this.LIZ.LIZJ, null, C361900E0r.LIZ, str, map, "operateSuccessToYataEvent"));
                        return;
                    }
                    return;
                }
                OrderCommonErrorMonitorKt.LIZ(this.LIZ.LIZIZ.d, "TRIGGER_SAVE_NODE_EVENT_ERROR", "TAG node saved is empty", C0D6O.LIZ(param));
            }

            @Override // X.C0E16
            public final void LIZLLL(String bridgeName, C361830E0k subscriber) {
                Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                this.LIZ.LIZIZ.b.LJI.put(bridgeName, subscriber);
            }

            @Override // X.C0E16
            public final void LJIJ(String key, C361890E0q scrollStrategy) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(scrollStrategy, "scrollStrategy");
                ((OrderCommonScrollStrategyController) this.LIZ.LJ.getValue()).LIZ(key, scrollStrategy);
            }
        });
    }
}
