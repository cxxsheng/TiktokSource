package kotlin.jvm.internal;

import X.C0E05;
import X.C0E0U;
import X.C0E6Y;
import X.C350280DhX;
import X.C350400Dhj;
import X.C350410Dhk;
import X.C357760Dtb;
import X.C358600Dux;
import X.C361850E0m;
import X.InterfaceC337280D3z;
import android.os.SystemClock;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.inflow.product.ui.vh.FeedProductCardVH;
import com.bytedance.android.shopping.inflow.theme.ui.vh.ThemeProductCardVH;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.skeleton.OrderCommonSkeletonMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultStateController;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS75S0210000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0210000_7 aLambdaS75S0210000_7) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hitCache:");
        sb.append(aLambdaS75S0210000_7.z2);
        sb.append(";cache is exist:");
        if (((C350280DhX) aLambdaS75S0210000_7.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append((char) 65292);
        sb.append((C350400Dhj) aLambdaS75S0210000_7.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0210000_7 aLambdaS75S0210000_7) {
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        InterfaceC337280D3z interfaceC337280D3z = (InterfaceC337280D3z) aLambdaS75S0210000_7.l0;
        Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), (String) ((SsResponse) aLambdaS75S0210000_7.l1).body(), (Class<Object>) C350410Dhk.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        UltimateBuyCacheHelper.LJFF(interfaceC337280D3z, new C350280DhX((C350410Dhk) objFromJson, C357760Dtb.LIZ((SsResponse) aLambdaS75S0210000_7.l1), SystemClock.elapsedRealtime(), ((String) ((SsResponse) aLambdaS75S0210000_7.l1).body()).length(), aLambdaS75S0210000_7.z2), aLambdaS75S0210000_7.z2, false, 8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S0210000_7 aLambdaS75S0210000_7) {
        String str;
        if (aLambdaS75S0210000_7.z2) {
            str = "已取消收藏";
        } else {
            str = "添加收藏成功";
        }
        UIUtils.displayToast(((FeedProductCardVH) aLambdaS75S0210000_7.l1).a.getContext(), str);
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aLambdaS75S0210000_7.l0).getExtraInfo();
        if (extraInfo != null) {
            extraInfo.setFavorited(Boolean.valueOf(!aLambdaS75S0210000_7.z2));
        }
        ((FeedProductCardVH) aLambdaS75S0210000_7.l1).a.getAbilityBar().getAbilityCollect().LIZLLL((PromotionProductStruct) aLambdaS75S0210000_7.l0, Contants$InflowType.ORIGIN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S0210000_7 aLambdaS75S0210000_7) {
        String str;
        if (aLambdaS75S0210000_7.z2) {
            str = "已取消收藏";
        } else {
            str = "添加收藏成功";
        }
        UIUtils.displayToast(((ThemeProductCardVH) aLambdaS75S0210000_7.l1).a.getContext(), str);
        PromotionProductExtraStruct extraInfo = ((PromotionProductStruct) aLambdaS75S0210000_7.l0).getExtraInfo();
        if (extraInfo != null) {
            extraInfo.setFavorited(Boolean.valueOf(!aLambdaS75S0210000_7.z2));
        }
        ((ThemeProductCardVH) aLambdaS75S0210000_7.l1).a.getAbilityBar().getAbilityCollect().LIZLLL((PromotionProductStruct) aLambdaS75S0210000_7.l0, Contants$InflowType.ORIGIN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS75S0210000_7 aLambdaS75S0210000_7) {
        Object objLJIIIIZZ;
        List listEmptyList;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultActivity", new ALambdaS56S0010000_7(aLambdaS75S0210000_7.z2, 5));
        if (!aLambdaS75S0210000_7.z2) {
            YaTaInstance yaTaInstance = ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).f;
            String str = null;
            if (yaTaInstance != null) {
                objLJIIIIZZ = yaTaInstance.LJIIIIZZ("hide_loading_operate_type_list");
            } else {
                objLJIIIIZZ = null;
            }
            if (!(objLJIIIIZZ instanceof List) || (listEmptyList = (List) objLJIIIIZZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C358600Dux c358600Dux = (C358600Dux) aLambdaS75S0210000_7.l0;
            if (c358600Dux != null) {
                str = c358600Dux.LIZJ;
            }
            if (CollectionsKt___CollectionsKt.contains(listEmptyList, str)) {
                if (((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).j4().Zk1().LIZ <= 0) {
                    ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).j4().Zk1().LIZJ = System.currentTimeMillis();
                    ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).j4().Zk1().LIZIZ = 0;
                }
                ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).j4().Zk1().LIZ++;
                ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).j4().Zk1().LIZIZ++;
                ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).d4().LJI();
            } else {
                ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).d4().LJI();
                OrderSearchResultStateController orderSearchResultStateControllerH4 = ((OrderSearchResultActivity) aLambdaS75S0210000_7.l1).h4();
                OrderSearchResultActivity orderSearchResultActivity = (OrderSearchResultActivity) aLambdaS75S0210000_7.l1;
                OrderSearchRequestType type = orderSearchResultActivity.k;
                SlcRenderContext slcRenderContext = orderSearchResultActivity.g;
                orderSearchResultStateControllerH4.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                OrderCommonErrorMonitorKt.LIZJ(orderSearchResultStateControllerH4.LJII.j4().d, "OrderListStateController-startLoading", new ALambdaS281S0300000_7(orderSearchResultStateControllerH4, type, slcRenderContext, 63));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS75S0210000_7 aLambdaS75S0210000_7) throws JSONException {
        Object objLJIIIIZZ;
        List listEmptyList;
        OrderCommonSkeletonMonitor orderCommonSkeletonMonitor;
        String strLJIJ;
        String str;
        String previousPage;
        C0E6Y c0e6y;
        OrderCommonSkeletonMonitor orderCommonSkeletonMonitor2;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListFragment", new ALambdaS56S0010000_7(aLambdaS75S0210000_7.z2, 0));
        if (!aLambdaS75S0210000_7.z2) {
            OrderListFragment orderListFragment = (OrderListFragment) aLambdaS75S0210000_7.l1;
            C0E05 c0e05 = orderListFragment.I;
            if (c0e05 != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
                orderCommonBusinessMonitor.LJIIIZ(orderListFragment.q.name());
            }
            YaTaInstance yaTaInstance = ((OrderListFragment) aLambdaS75S0210000_7.l1).l;
            String str2 = null;
            if (yaTaInstance != null) {
                objLJIIIIZZ = yaTaInstance.LJIIIIZZ("hide_loading_operate_type_list");
            } else {
                objLJIIIIZZ = null;
            }
            if (!(objLJIIIIZZ instanceof List) || (listEmptyList = (List) objLJIIIIZZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C358600Dux c358600Dux = (C358600Dux) aLambdaS75S0210000_7.l0;
            if (c358600Dux != null) {
                str2 = c358600Dux.LIZJ;
            }
            if (CollectionsKt___CollectionsKt.contains(listEmptyList, str2)) {
                if (((C0E0U) ((OrderListFragment) aLambdaS75S0210000_7.l1).zV().d.getValue()).LIZ <= 0) {
                    ((C0E0U) ((OrderListFragment) aLambdaS75S0210000_7.l1).zV().d.getValue()).LIZJ = System.currentTimeMillis();
                    ((C0E0U) ((OrderListFragment) aLambdaS75S0210000_7.l1).zV().d.getValue()).LIZIZ = 0;
                }
                ((C0E0U) ((OrderListFragment) aLambdaS75S0210000_7.l1).zV().d.getValue()).LIZ++;
                ((C0E0U) ((OrderListFragment) aLambdaS75S0210000_7.l1).zV().d.getValue()).LIZIZ++;
                OrderListRefreshHelper orderListRefreshHelper = ((OrderListFragment) aLambdaS75S0210000_7.l1).G;
                if (orderListRefreshHelper != null) {
                    OrderCommonLog.LIZJ("OrderListRefreshHelper", AFLambdaS303S0000000_7.get$arr$(540));
                    orderListRefreshHelper.LJFF = true;
                }
            } else {
                OrderListRefreshHelper orderListRefreshHelper2 = ((OrderListFragment) aLambdaS75S0210000_7.l1).G;
                if (orderListRefreshHelper2 != null) {
                    OrderCommonLog.LIZJ("OrderListRefreshHelper", AFLambdaS303S0000000_7.get$arr$(540));
                    orderListRefreshHelper2.LJFF = true;
                }
                C361850E0m c361850E0mXV = ((OrderListFragment) aLambdaS75S0210000_7.l1).xV();
                OrderListFragment orderListFragment2 = (OrderListFragment) aLambdaS75S0210000_7.l1;
                OrderListRequestType type = orderListFragment2.q;
                SlcRenderContext slcRenderContext = orderListFragment2.f7204m;
                c361850E0mXV.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                OrderCommonErrorMonitorKt.LIZJ(c361850E0mXV.LJII.zV().c, "OrderListStateController-startLoading", new ALambdaS281S0300000_7(c361850E0mXV, type, slcRenderContext, 56));
                C0E05 c0e052 = ((OrderListFragment) aLambdaS75S0210000_7.l1).I;
                if (c0e052 != null && (orderCommonSkeletonMonitor2 = c0e052.LJ) != null) {
                    orderCommonSkeletonMonitor2.LJIIIIZZ = new JSONObject();
                }
                C0E05 c0e053 = ((OrderListFragment) aLambdaS75S0210000_7.l1).I;
                if (c0e053 != null && (orderCommonSkeletonMonitor = c0e053.LJ) != null) {
                    Pair[] pairArr = new Pair[5];
                    C358600Dux c358600Dux2 = (C358600Dux) aLambdaS75S0210000_7.l0;
                    if (c358600Dux2 == null || (c0e6y = c358600Dux2.LIZ) == null || (strLJIJ = c0e6y.LJIJ()) == null) {
                        strLJIJ = "null";
                    }
                    pairArr[0] = TuplesKt.to("node_name", strLJIJ);
                    C358600Dux c358600Dux3 = (C358600Dux) aLambdaS75S0210000_7.l0;
                    if (c358600Dux3 == null || (str = c358600Dux3.LIZIZ) == null) {
                        str = "query";
                    }
                    pairArr[1] = TuplesKt.to("trigger_type", str);
                    pairArr[2] = TuplesKt.to("is_requesting", 1);
                    OrderListParams orderListParams = ((OrderListFragment) aLambdaS75S0210000_7.l1).zV().b.LJ;
                    if (orderListParams == null || (previousPage = orderListParams.getPreviousPage()) == null) {
                        previousPage = "";
                    }
                    pairArr[3] = TuplesKt.to("history_path", previousPage);
                    pairArr[4] = TuplesKt.to("yata_version", "1.21.0");
                    orderCommonSkeletonMonitor.LJFF(MapsKt__MapsKt.mutableMapOf(pairArr));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0210000_7(boolean z, OrderSearchResultActivity orderSearchResultActivity, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = orderSearchResultActivity;
        this.l0 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0210000_7(boolean z, C350280DhX c350280DhX, C350400Dhj c350400Dhj, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = c350280DhX;
        this.l1 = c350400Dhj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0210000_7(boolean z, FeedProductCardVH feedProductCardVH, PromotionProductStruct promotionProductStruct, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = feedProductCardVH;
        this.l0 = promotionProductStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0210000_7(boolean z, ThemeProductCardVH themeProductCardVH, PromotionProductStruct promotionProductStruct, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = themeProductCardVH;
        this.l0 = promotionProductStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0210000_7(boolean z, OrderListFragment orderListFragment, C358600Dux c358600Dux, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = orderListFragment;
        this.l0 = c358600Dux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0210000_7(InterfaceC337280D3z interfaceC337280D3z, InterfaceC337280D3z interfaceC337280D3z2, SsResponse<String> ssResponse, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = interfaceC337280D3z;
        this.l1 = interfaceC337280D3z2;
        this.z2 = ssResponse;
    }
}
