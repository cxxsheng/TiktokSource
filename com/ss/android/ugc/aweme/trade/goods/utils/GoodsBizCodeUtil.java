package com.ss.android.ugc.aweme.trade.goods.utils;

import X.C041T;
import X.C1002310c54;
import X.C1490050olk;
import X.C1501920p4t;
import X.C16MT;
import X.C1908580zen;
import Y.AConsumerS118S0100000_31;
import android.net.Uri;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.poi.bean.PoiRouterExtra;
import com.ss.android.ugc.aweme.trade.goods.entity.GoodsBizCodeInfo;
import com.ss.android.ugc.aweme.trade.goods.entity.GoodsBizCodeRealInfo;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S5000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GoodsBizCodeUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static C1501920p4t LIZ(Uri uri) {
        String queryParameter;
        GoodsDetailRequestApi goodsDetailRequestApiLIZJ;
        final C1501920p4t c1501920p4t = new C1501920p4t(PoiRouterExtra.DEFAULT.routerMode);
        if (uri == null || C041T.LIZ(uri.getQueryParameter("biz_code")) || !C1490050olk.LIZ() || (queryParameter = uri.getQueryParameter("activity_id")) == null) {
            return c1501920p4t;
        }
        final String queryParameter2 = uri.getQueryParameter("detail_enter_page");
        final String queryParameter3 = uri.getQueryParameter("detail_enter_method");
        final String queryParameter4 = uri.getQueryParameter("enter_from");
        final String queryParameter5 = uri.getQueryParameter("enter_method");
        C1908580zen c1908580zen = GoodsDetailRequestApi.LIZ;
        Map headers = C16MT.LIZIZ(uri);
        c1908580zen.getClass();
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (headers.isEmpty()) {
            goodsDetailRequestApiLIZJ = c1908580zen.LIZ();
        } else {
            goodsDetailRequestApiLIZJ = C1908580zen.LIZJ(headers);
        }
        goodsDetailRequestApiLIZJ.getProductBizCode(queryParameter).subscribeOn(Schedulers.io()).timeout(C1490050olk.LIZIZ(), TimeUnit.MILLISECONDS).blockingSubscribe(new AConsumerS118S0100000_31((Function1) new Function1<GoodsBizCodeInfo, Unit>() { // from class: com.ss.android.ugc.aweme.trade.goods.utils.GoodsBizCodeUtil$getBizCodeFromIndependentRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GoodsBizCodeInfo goodsBizCodeInfo) {
                String bizCode;
                GoodsBizCodeRealInfo data;
                GoodsBizCodeRealInfo data2;
                GoodsBizCodeInfo goodsBizCodeInfo2 = goodsBizCodeInfo;
                C1501920p4t c1501920p4t2 = c1501920p4t;
                String bizCode2 = null;
                if (goodsBizCodeInfo2 != null && (data2 = goodsBizCodeInfo2.getData()) != null) {
                    bizCode = data2.getBizCode();
                } else {
                    bizCode = null;
                }
                c1501920p4t2.LIZ = bizCode;
                c1501920p4t.LIZIZ = PoiRouterExtra.BIZ_CODE_REQ.routerMode;
                String str = queryParameter2;
                String str2 = queryParameter3;
                String str3 = queryParameter4;
                String str4 = queryParameter5;
                if (goodsBizCodeInfo2 != null && (data = goodsBizCodeInfo2.getData()) != null) {
                    bizCode2 = data.getBizCode();
                }
                GoodsBizCodeUtil.LIZIZ(str, str2, str3, str4, "0", bizCode2);
                return Unit.INSTANCE;
            }
        }, 32), new AConsumerS118S0100000_31((Function1) new ALambdaS3S5000000_31(queryParameter2, queryParameter3, queryParameter4, queryParameter5, queryParameter, 1), 32));
        return c1501920p4t;
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5, String str6) {
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "goods_detail");
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("detail_enter_page", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("detail_enter_method", str2);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[3] = TuplesKt.to("enter_from", str3);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[4] = TuplesKt.to("enter_method", str4);
        pairArr[5] = TuplesKt.to("status", str5);
        if (str6 == null) {
            str6 = "";
        }
        pairArr[6] = TuplesKt.to("biz_code", str6);
        C1002310c54.LIZJ("life_biz_code_missing", MapsKt__MapsKt.mapOf(pairArr));
    }
}
