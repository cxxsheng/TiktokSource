package kotlin.jvm.internal;

import X.C0E1G;
import X.C0E26;
import X.C0E2C;
import X.C350280DhX;
import X.C350400Dhj;
import X.C350410Dhk;
import android.os.SystemClock;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ALambdaS29S1201000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S1201000_7 aLambdaS29S1201000_7) {
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        C350400Dhj c350400Dhj = ((UltimateBuyCacheQueryHelper) aLambdaS29S1201000_7.l2).LIZJ;
        Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), (String) ((SsResponse) aLambdaS29S1201000_7.l1).body(), (Class<Object>) C350410Dhk.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        UltimateBuyCacheHelper.LJFF(c350400Dhj, new C350280DhX((C350410Dhk) objFromJson, aLambdaS29S1201000_7.s0, SystemClock.elapsedRealtime(), aLambdaS29S1201000_7.i3), false, false, 12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S1201000_7 aLambdaS29S1201000_7) {
        C0E26 c0e26;
        Map<String, Object> mapEmptyMap;
        C0E2C c0e2cLIZJ;
        final OrderListRefreshHelper orderListRefreshHelper = (OrderListRefreshHelper) aLambdaS29S1201000_7.l2;
        OrderListTabLayout orderListTabLayout = orderListRefreshHelper.LJIIIIZZ;
        if (orderListTabLayout == null) {
            OrderCommonErrorMonitorKt.LIZ(orderListRefreshHelper.LIZIZ.c, "SERIOUS_BUSINESS_ERROR", "OrderListRefreshHelper-changeTabInner: tabLayout is null", MapsKt__MapsKt.emptyMap());
        } else {
            Lazy lazy = OrderCommonLog.LIZ;
            final int i = aLambdaS29S1201000_7.i3;
            final String str = aLambdaS29S1201000_7.s0;
            OrderCommonLog.LIZJ("OrderListRefreshHelper", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper$changeTabInner$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    Integer numValueOf;
                    Integer numValueOf2;
                    int i2 = i;
                    String str2 = str;
                    OrderListRefreshHelper orderListRefreshHelper2 = orderListRefreshHelper;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("changeTabInner tabId:");
                    sb2.append(i2);
                    sb2.append("  eventName:");
                    sb2.append(str2);
                    sb2.append("  ");
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("发送changeTab事件  tabId:");
                    sb3.append(i2);
                    sb3.append("  ");
                    sb.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("rightTabId:");
                    C0E26 c0e262 = orderListRefreshHelper2.LIZIZ.b.LJFF;
                    Integer numValueOf3 = null;
                    if (c0e262 != null) {
                        numValueOf = Integer.valueOf(c0e262.LJ);
                    } else {
                        numValueOf = null;
                    }
                    sb4.append(numValueOf);
                    sb4.append("  ");
                    sb.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("curTabId:");
                    C0E26 c0e263 = orderListRefreshHelper2.LIZIZ.b.LJFF;
                    if (c0e263 != null) {
                        numValueOf2 = Integer.valueOf(c0e263.LIZLLL);
                    } else {
                        numValueOf2 = null;
                    }
                    sb5.append(numValueOf2);
                    sb5.append("  ");
                    sb.append(StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("leftTabId:");
                    C0E26 c0e264 = orderListRefreshHelper2.LIZIZ.b.LJFF;
                    if (c0e264 != null) {
                        numValueOf3 = Integer.valueOf(c0e264.LIZJ);
                    }
                    sb6.append(numValueOf3);
                    sb6.append("  ");
                    sb.append(StringBuilderCache.release(sb6));
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
            });
            OrderListRefreshHelper orderListRefreshHelper2 = (OrderListRefreshHelper) aLambdaS29S1201000_7.l2;
            OrderListTracker orderListTracker = orderListRefreshHelper2.LIZIZ.c;
            OrderListTracker.ChangeTabType changeType = (OrderListTracker.ChangeTabType) aLambdaS29S1201000_7.l1;
            OrderListTabLayout orderListTabLayout2 = orderListRefreshHelper2.LJIIIIZZ;
            if (orderListTabLayout2 != null && (c0e2cLIZJ = orderListTabLayout2.LIZJ(aLambdaS29S1201000_7.i3)) != null) {
                c0e26 = c0e2cLIZJ.LIZ;
            } else {
                c0e26 = null;
            }
            orderListTracker.getClass();
            Intrinsics.checkNotNullParameter(changeType, "changeType");
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_type", changeType.getValue()));
            if (c0e26 == null || (mapEmptyMap = c0e26.LJIIIZ) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            mapMutableMapOf.putAll(mapEmptyMap);
            orderListTracker.LIZ("click_order_select_button", mapMutableMapOf);
            ((OrderListRefreshHelper) aLambdaS29S1201000_7.l2).LJ = true;
            ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(orderListTabLayout);
            if (slcViewManager != null) {
                String str2 = aLambdaS29S1201000_7.s0;
                HashMap map = new HashMap();
                map.put("tab_id", Integer.valueOf(aLambdaS29S1201000_7.i3));
                slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction(str2, map), orderListTabLayout, slcViewManager.getDataCtx(), null);
            } else {
                OrderCommonErrorMonitorKt.LIZ(((OrderListRefreshHelper) aLambdaS29S1201000_7.l2).LIZIZ.c, "SERIOUS_BUSINESS_ERROR", "OrderListRefreshHelper-changeTabInner: getSlcViewManager is null", MapsKt__MapsKt.emptyMap());
            }
            List<C0E1G> list = ((OrderListRefreshHelper) aLambdaS29S1201000_7.l2).LJI;
            OrderListTracker.ChangeTabType changeTabType = (OrderListTracker.ChangeTabType) aLambdaS29S1201000_7.l1;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((C0E1G) it.next()).LIZ(changeTabType);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1201000_7(OrderListRefreshHelper orderListRefreshHelper, OrderListTracker.ChangeTabType changeTabType, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = orderListRefreshHelper;
        this.l1 = changeTabType;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S1201000_7(UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper, UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper2, SsResponse<String> ssResponse, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = ultimateBuyCacheQueryHelper;
        this.l1 = ultimateBuyCacheQueryHelper2;
        this.s0 = ssResponse;
        this.i3 = str;
    }
}
