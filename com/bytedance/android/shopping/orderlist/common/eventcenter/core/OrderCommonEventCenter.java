package com.bytedance.android.shopping.orderlist.common.eventcenter.core;

import X.C0E16;
import X.C0E19;
import X.C0E1A;
import X.InterfaceC20318814Vr;
import X.InterfaceC359500DwP;
import android.app.Activity;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonCloseMaskLayerFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDelayFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonDoOnceFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonHeaderShowMenuFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonOpenMaskLayerFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonOrderShowMoreMenuFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonQueryWhenAppearFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonQuitPageFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonRegisterScrollStrategyFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonResetGuessYouLikeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonScrollToGULFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonScrollToTopFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonSelfSaveNodeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonSetStatusBarFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonToTabFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonTransformLocationFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonUpdateRawParamsFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderCommonUseBridgeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderScrollToPositionFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfCloseBottomBarFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfRegisterBridgeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfScrollMainListFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfShowBottomBarFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfUnregisterBridgeFunction;
import com.bytedance.android.shopping.orderlist.common.eventcenter.function.OrderSelfUpdateCustomFieldFunction;
import com.bytedance.android.shopping.orderlist.common.freq.func.OrderCommonSelfControlFreqFunction;
import com.bytedance.android.shopping.orderlist.common.freq.func.OrderSelfJudgeFreqFunction;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderCommonEventCenter {
    public final Activity LIZ;
    public final C0E1A LIZIZ;
    public final YaTaInstance LIZJ;
    public final C0E16 LIZLLL;
    public final Lazy LJ;
    public final Map<String, OrderCommonEventCenter$jsFuncSubscriber$1> LJFF;
    public final List<Pair<String, InterfaceC20318814Vr>> LJI;

    public final void LIZ() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZLLL.LJI(), "OrderCommonEventCenter-registerAll", new ALambdaS838S0100000_7(this, 763));
    }

    public final void LIZIZ() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZLLL.LJI(), "OrderCommonEventCenter-unregisterAll", new ALambdaS838S0100000_7(this, 764));
    }

    public OrderCommonEventCenter(Activity context, C0E1A orderCommonPage, YaTaInstance yaTaInstance, C0E16 ability) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderCommonPage, "orderCommonPage");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = context;
        this.LIZIZ = orderCommonPage;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = ability;
        if (yaTaInstance == null) {
            OrderCommonErrorMonitorKt.LIZ(ability.LJI(), "SERIOUS_BUSINESS_ERROR", "OrderCommonEventCenter-init: yataInstance is null", MapsKt__MapsKt.emptyMap());
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 762));
        this.LJ = lazy;
        final String str = "operateSuccess";
        final String str2 = "operateFail";
        final String str3 = "continuePaySuccess";
        final String str4 = "ecomSkuAddCart";
        this.LJFF = MapsKt__MapsKt.mapOf(TuplesKt.to("operate_success", new IECJsEventSubscriber() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter$jsFuncSubscriber$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC359500DwP interfaceC359500DwPLJI = this.LIZ.LIZLLL.LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OrderCommonEventCenter-");
                sb.append(str);
                sb.append("-onReceiveJsEvent");
                OrderCommonErrorMonitorKt.LIZJ(interfaceC359500DwPLJI, StringBuilderCache.release(sb), new ALambdaS136S1200000_7(params, str, this.LIZ, 9));
            }
        }), TuplesKt.to("operate_fail", new IECJsEventSubscriber() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter$jsFuncSubscriber$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC359500DwP interfaceC359500DwPLJI = this.LIZ.LIZLLL.LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OrderCommonEventCenter-");
                sb.append(str2);
                sb.append("-onReceiveJsEvent");
                OrderCommonErrorMonitorKt.LIZJ(interfaceC359500DwPLJI, StringBuilderCache.release(sb), new ALambdaS136S1200000_7(params, str2, this.LIZ, 9));
            }
        }), TuplesKt.to("continue_pay_success", new IECJsEventSubscriber() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter$jsFuncSubscriber$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC359500DwP interfaceC359500DwPLJI = this.LIZ.LIZLLL.LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OrderCommonEventCenter-");
                sb.append(str3);
                sb.append("-onReceiveJsEvent");
                OrderCommonErrorMonitorKt.LIZJ(interfaceC359500DwPLJI, StringBuilderCache.release(sb), new ALambdaS136S1200000_7(params, str3, this.LIZ, 9));
            }
        }), TuplesKt.to("ecom.sku.add.cart", new IECJsEventSubscriber() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.core.OrderCommonEventCenter$jsFuncSubscriber$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC359500DwP interfaceC359500DwPLJI = this.LIZ.LIZLLL.LJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OrderCommonEventCenter-");
                sb.append(str4);
                sb.append("-onReceiveJsEvent");
                OrderCommonErrorMonitorKt.LIZJ(interfaceC359500DwPLJI, StringBuilderCache.release(sb), new ALambdaS136S1200000_7(params, str4, this.LIZ, 9));
            }
        }));
        this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("selfScrollToTop", new OrderCommonScrollToTopFunction(ability)), TuplesKt.to("selfQueryWhenAppear", new OrderCommonQueryWhenAppearFunction(ability)), TuplesKt.to("selfQuitPage", new OrderCommonQuitPageFunction(ability)), TuplesKt.to("selfUseBridge", new OrderCommonUseBridgeFunction(ability, yaTaInstance, (C0E19) lazy.getValue())), TuplesKt.to("selfOrderShowMoreMenu", new OrderCommonOrderShowMoreMenuFunction(ability, context, yaTaInstance)), TuplesKt.to("selfHeaderShowMenu", new OrderCommonHeaderShowMenuFunction(ability, context, yaTaInstance)), TuplesKt.to("selfScrollToGuessYouLike", new OrderCommonScrollToGULFunction(ability)), TuplesKt.to("selfToTab", new OrderCommonToTabFunction(ability)), TuplesKt.to("selfDelay", new OrderCommonDelayFunction(ability)), TuplesKt.to("selfSetStatusBar", new OrderCommonSetStatusBarFunction(context, ability)), TuplesKt.to("selfShowBottomBar", new OrderSelfShowBottomBarFunction(ability, orderCommonPage.Bw())), TuplesKt.to("selfCloseBottomBar", new OrderSelfCloseBottomBarFunction(ability, orderCommonPage.Bw())), TuplesKt.to("selfSaveNode", new OrderCommonSelfSaveNodeFunction(ability)), TuplesKt.to("selfDoOnce", new OrderCommonDoOnceFunction(ability)), TuplesKt.to("selfRegisterScrollStrategy", new OrderCommonRegisterScrollStrategyFunction(ability)), TuplesKt.to("selfUpdateRawParams", new OrderCommonUpdateRawParamsFunction(ability)), TuplesKt.to("selfResetGuessYouLike", new OrderCommonResetGuessYouLikeFunction(ability)), TuplesKt.to("selfUpdateCustomFields", new OrderSelfUpdateCustomFieldFunction()), TuplesKt.to("selfRegisterBridgeEvent", new OrderSelfRegisterBridgeFunction(ability, yaTaInstance)), TuplesKt.to("selfUnregisterBridgeEvent", new OrderSelfUnregisterBridgeFunction(ability)), TuplesKt.to("selfScrollMainList", new OrderSelfScrollMainListFunction(ability)), TuplesKt.to("selfScrollToPosition", new OrderScrollToPositionFunction(ability)), TuplesKt.to("selfJudgeFrequency", new OrderSelfJudgeFreqFunction(ability)), TuplesKt.to("selfControlFrequency", new OrderCommonSelfControlFreqFunction(ability)), TuplesKt.to("selfTransformLocation", new OrderCommonTransformLocationFunction(ability, yaTaInstance)), TuplesKt.to("selfOpenMaskLayer", new OrderCommonOpenMaskLayerFunction(ability)), TuplesKt.to("selfCloseMaskLayer", new OrderCommonCloseMaskLayerFunction(ability))});
    }
}
