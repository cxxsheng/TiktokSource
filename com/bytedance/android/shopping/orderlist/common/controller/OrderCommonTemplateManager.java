package com.bytedance.android.shopping.orderlist.common.controller;

import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateFetchType;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonTemplateManager {
    public static WeakReference<OrderListFragment> LIZIZ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final Function0<OrderListFragment> LIZJ = AFLambdaS303S0000000_7.get$arr$(460);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(465));

    public static void LIZ() {
        if (!LIZ.compareAndSet(false, true)) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderCommonTemplateManager", AFLambdaS303S0000000_7.get$arr$(461));
            return;
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonTemplateManager", AFLambdaS303S0000000_7.get$arr$(462));
        SliceRender sliceRender = SliceRender.INSTANCE;
        sliceRender.registerCustomElement("ECOrderTabContainer", AFLambdaS359S0000000_7.get$arr$(244));
        sliceRender.registerCustomElement("ECOrderOftenBuyList", AFLambdaS359S0000000_7.get$arr$(245));
    }

    public static void LIZIZ(Context context, String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(context, "context");
        List<SlcTemplatePreloadInfo> preloadList = ((SlcGeckoChannelPreloadInfo) LIZLLL.getValue()).getPreloadList();
        if (preloadList != null) {
            for (SlcTemplatePreloadInfo slcTemplatePreloadInfo : preloadList) {
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZJ("OrderCommonTemplateManager", new ALambdaS838S0100000_7(slcTemplatePreloadInfo, 761));
            }
        } else {
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderCommonTemplateManager", AFLambdaS303S0000000_7.get$arr$(463));
        }
        SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
        SlcGeckoTemplateMgr.initBiz$default(slcGeckoTemplateMgr, biz, "ecommerce_order_list_component", C599240NVn.LIZIZ(context), AFLambdaS303S0000000_7.get$arr$(464), null, 16, null);
        slcGeckoTemplateMgr.registerForestFetcherSequenceWithChannel("ecommerce_order_list_component", CollectionsKt__CollectionsKt.listOf((Object[]) new SlcTemplateFetchType[]{SlcTemplateFetchType.Gecko, SlcTemplateFetchType.CDN, SlcTemplateFetchType.Builtin}), MapsKt__MapsKt.emptyMap());
    }
}
