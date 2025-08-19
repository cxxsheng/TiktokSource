package com.bytedance.android.shopping.orderlist.list.yata.ability;

import X.C352260Dkj;
import X.C353250DmK;
import X.InterfaceC359680Dwh;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderListYataApiProtocol implements InterfaceC359680Dwh {
    public final OrderListFragment LIZ;

    @Override // X.InterfaceC359680Dwh
    public final C353250DmK LIZ(C352260Dkj info) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListYataApiProtocol", AFLambdaS303S0000000_7.get$arr$(599));
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm("a1.b6871.c36711.d543737");
        PageFinder pageFinderVia = PageFinder.via((Fragment) this.LIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        btmModel.setBcm(new BcmParams());
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("page_type", "YATA_Android");
        JSONObject jSONObjectAppendEntranceInfoWhenCartAdd = EcomBcmTracker.appendEntranceInfoWhenCartAdd(btmModel, new JSONObject());
        if (jSONObjectAppendEntranceInfoWhenCartAdd != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAppendEntranceInfoWhenCartAdd);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        pairArr[1] = TuplesKt.to("cart_track", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        pairArr[2] = TuplesKt.to("bcm_chain", EcomBcmTracker.getBcmChainWhenCartAdd(btmModel));
        return new C353250DmK("order/yata/orderListUpdate", MapsKt__MapsKt.mapOf(pairArr));
    }

    public OrderListYataApiProtocol(OrderListFragment fragment, OrderListViewModel viewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = fragment;
    }
}
