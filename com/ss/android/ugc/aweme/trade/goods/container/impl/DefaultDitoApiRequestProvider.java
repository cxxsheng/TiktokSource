package com.ss.android.ugc.aweme.trade.goods.container.impl;

import X.C16MT;
import X.C1903140zW1;
import X.C1908480zed;
import X.C1908580zen;
import X.C1916580zrh;
import X.C1916720zrv;
import X.C1916760zrz;
import X.C1916780zs1;
import X.C440801gp;
import X.InterfaceC1916740zrx;
import X.InterfaceC1918100zu9;
import Y.AFunctionS469S0100000_37;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DefaultDitoApiRequestProvider implements InterfaceC1916740zrx {
    @Override // X.InterfaceC1916740zrx
    public final Observable<C1916580zrh> LIZ(InterfaceC1918100zu9 context, C1908480zed requestData, Function0<? extends Map<String, String>> defaultParamsBuilder, C1916780zs1 requestInfoFeedback, C1916760zrz c1916760zrz) {
        Observable<SsResponse<C1903140zW1>> goodsDetailInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(defaultParamsBuilder, "defaultParamsBuilder");
        Intrinsics.checkNotNullParameter(requestInfoFeedback, "requestInfoFeedback");
        String strNW = context.getInfo().NW();
        if (strNW != null) {
            Map<String, String> mapInvoke = defaultParamsBuilder.invoke();
            requestInfoFeedback.LIZ = new C1916720zrv(mapInvoke);
            C440801gp.LIZIZ.LIZ(mapInvoke.get("product_id"));
            C1908580zen c1908580zen = GoodsDetailRequestApi.LIZ;
            Map mapLIZIZ = C16MT.LIZIZ(context.getInfo().f13640X);
            c1908580zen.getClass();
            GoodsDetailRequestApi goodsDetailRequestApiLIZIZ = C1908580zen.LIZIZ(strNW, mapLIZIZ, false);
            if (c1916760zrz != null) {
                goodsDetailInfo = goodsDetailRequestApiLIZIZ.getGoodsDetailInfoWhenDowngrade(c1916760zrz.LIZ, mapInvoke);
            } else {
                goodsDetailInfo = goodsDetailRequestApiLIZIZ.getGoodsDetailInfo(mapInvoke);
            }
            Observable map = goodsDetailInfo.map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(135), 15));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        throw new IllegalStateException("noMonitorUUIDInfo");
    }
}
