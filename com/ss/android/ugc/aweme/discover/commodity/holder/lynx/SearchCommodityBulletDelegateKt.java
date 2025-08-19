package com.ss.android.ugc.aweme.discover.commodity.holder.lynx;

import X.C1IUN;
import X.C3156014d;
import X.C895310Yxa;
import android.content.Context;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.components.absettings.AwemeJsonMapWriterExperiment;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommodityBulletDelegateKt {
    public static final HashMap<String, Object> LIZ(Map<String, ? extends Object> map, Context context, SearchAggregateCommodity searchAggregateCommodity, final LogPbBean logPbBean, ItemMobParam mobParam, ISearchCommodityLynxParam iSearchCommodityLynxParam, String str) {
        Map mapLogPbToMap;
        String enterSearchFrom;
        String imprId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        mobParam.getClass();
        HashMap<String, Object> map2 = new HashMap<>();
        final ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(map2, (HashMap<String, Object>) 29);
        Lazy lazy = AwemeJsonMapWriterExperiment.LIZ;
        AwemeJsonMapWriterExperiment.LIZJ(new ALambdaS534S0200000_9((Function2) aLambdaS941S0100000_4, (Function2<? super String, Object, Unit>) logPbBean, (LogPbBean) 12));
        Integer numValueOf = null;
        if (!C3156014d.LIZ()) {
            AwemeJsonMapWriterExperiment.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityBulletDelegateKt$appendNewLogData$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    aLambdaS941S0100000_4.invoke("log_pb", GsonUtil.fromJson(GsonUtil.toJson(logPbBean), Map.class));
                    return Unit.INSTANCE;
                }
            });
        } else {
            if (logPbBean != null) {
                mapLogPbToMap = logPbBean.logPbToMap();
            } else {
                mapLogPbToMap = null;
            }
            aLambdaS941S0100000_4.invoke("log_pb", mapLogPbToMap);
        }
        if (str == null && (iSearchCommodityLynxParam == null || (str = iSearchCommodityLynxParam.getSearchEnterFrom()) == null)) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                str = ecommerceServiceLIZIZ.LJJJJZ(context);
            } else {
                str = null;
            }
        }
        if (str == null || str.length() == 0) {
            str = mobParam.LJII;
        }
        aLambdaS941S0100000_4.invoke("enter_from", str);
        aLambdaS941S0100000_4.invoke("previous_page", mobParam.LJIJJ);
        aLambdaS941S0100000_4.invoke("ecom_scene_id", mobParam.LJJJZ);
        aLambdaS941S0100000_4.invoke("enter_from_second", mobParam.LJJLIIIJJI);
        aLambdaS941S0100000_4.invoke("enter_method", mobParam.LJIIIIZZ);
        aLambdaS941S0100000_4.invoke("search_type", mobParam.LIZLLL);
        if (iSearchCommodityLynxParam == null || (enterSearchFrom = iSearchCommodityLynxParam.getSearchPageEnterFrom()) == null) {
            SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
            if (searchEnterParamLLIIIILZ != null) {
                enterSearchFrom = searchEnterParamLLIIIILZ.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
        }
        aLambdaS941S0100000_4.invoke("search_page_enter_from", enterSearchFrom);
        aLambdaS941S0100000_4.invoke("search_id", mobParam.LJIIL);
        aLambdaS941S0100000_4.invoke("search_keyword", mobParam.LJFF);
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        aLambdaS941S0100000_4.invoke("impr_id", imprId);
        aLambdaS941S0100000_4.invoke("is_aladdin", 0);
        if (searchAggregateCommodity != null) {
            numValueOf = Integer.valueOf(searchAggregateCommodity.getRank());
        }
        aLambdaS941S0100000_4.invoke("rank", numValueOf);
        aLambdaS941S0100000_4.invoke("show_format", mobParam.LJJJJJ);
        aLambdaS941S0100000_4.invoke("origin_format", mobParam.LJJJJIZL);
        aLambdaS941S0100000_4.invoke("image_first_request", Integer.valueOf(ECSearchImageOptHelper.LIZ.LIZ(searchAggregateCommodity)));
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }
}
