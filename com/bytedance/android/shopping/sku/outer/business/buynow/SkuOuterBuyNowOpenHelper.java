package com.bytedance.android.shopping.sku.outer.business.buynow;

import X.AbstractC347910Ddi;
import X.C347790DdW;
import X.C347840Ddb;
import X.C349920Dgx;
import android.content.Context;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.BuyNowMonitorContext;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuOuterBuyNowOpenHelper {
    public final Context LIZ;
    public final C347790DdW LIZIZ;
    public final PageFinder LIZJ;
    public final C349920Dgx LIZLLL;
    public String LJ;

    public final void LIZ() {
        JSONObject jSONObjectOrNull;
        IECBuyNowService buyNowService;
        String entranceInfo = this.LIZIZ.LIZ.getEntranceInfo();
        IChainMonitor iChainMonitorCreateChainMonitor = null;
        if (entranceInfo != null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo);
        } else {
            jSONObjectOrNull = null;
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null && (iChainMonitorCreateChainMonitor = buyNowService.createChainMonitor(new BuyNowMonitorContext(this.LIZ, "SkuOuterBuyNowOpenHelper", System.currentTimeMillis()))) != null) {
            iChainMonitorCreateChainMonitor.addPoint(ChainPoint.PAGE_INIT, Long.valueOf(System.currentTimeMillis()));
            iChainMonitorCreateChainMonitor.addPoint(ChainPoint.PAGE_START, Long.valueOf(System.currentTimeMillis()));
        }
        C347840Ddb.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC347910Ddi[]{C347840Ddb.LIZ("监控", new ALambdaS480S0200000_7(this, jSONObjectOrNull, 161)), C347840Ddb.LIZ("提单以后的周期内把小窗关掉", AFLambdaS359S0000000_7.get$arr$(282)), C347840Ddb.LIZ("提单", new ALambdaS480S0200000_7(iChainMonitorCreateChainMonitor, this, 162)), C347840Ddb.LIZ("ecom.sku.buynow", new ALambdaS891S0100000_7(this, 473)), C347840Ddb.LIZ("通知营销层用户下单行为", AFLambdaS359S0000000_7.get$arr$(283)), C347840Ddb.LIZ("logAdEvent host service", new ALambdaS480S0200000_7(this, jSONObjectOrNull, 163))}));
    }

    public SkuOuterBuyNowOpenHelper(Context context, C347790DdW buyNowData, PageFinder btmPageFinder, C349920Dgx c349920Dgx) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buyNowData, "buyNowData");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        this.LIZ = context;
        this.LIZIZ = buyNowData;
        this.LIZJ = btmPageFinder;
        this.LIZLLL = c349920Dgx;
        this.LJ = "";
    }
}
