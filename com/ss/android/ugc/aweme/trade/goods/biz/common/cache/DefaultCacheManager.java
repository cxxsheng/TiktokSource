package com.ss.android.ugc.aweme.trade.goods.biz.common.cache;

import X.C1003490c6y;
import X.C1022980ccP;
import X.C1501900p4r;
import X.C16MO;
import X.C16MR;
import X.C16MT;
import X.C16OP;
import X.C16PI;
import X.C16PJ;
import X.C1903340zWL;
import X.C1908580zen;
import X.C1914680zod;
import X.C20947082k;
import X.InterfaceC1913610zmu;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS69S1300000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DefaultCacheManager {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(PoiBizCode bizCode, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        return C16OP.LIZ.LIZ(bizCode.bizCode).LLLLLLJ().LIZIZ(detailEnterPage);
    }

    public static void LIZIZ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map params, boolean z) {
        String strLJJJJIZL;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C16OP c16op = C16OP.LIZ;
        C16MR c16mrLLLLLLJ = c16op.LIZ(bizCode.bizCode).LLLLLLJ();
        if (!LIZ(bizCode, detailEnterPage)) {
            return;
        }
        if ((!z && c16mrLLLLLLJ.LIZ(activityId, detailEnterPage, params) != null) || c16mrLLLLLLJ.LIZJ(activityId, detailEnterPage, params)) {
            return;
        }
        ALambdaS69S1300000_42 aLambdaS69S1300000_42 = new ALambdaS69S1300000_42(c16mrLLLLLLJ, (C16MR) activityId, (String) detailEnterPage, (DetailEnterPage) params, (Map<String, String>) 9);
        C16MR c16mrLLLLLLJ2 = c16op.LIZ(bizCode.bizCode).LLLLLLJ();
        if (c16mrLLLLLLJ2 instanceof DefaultCachePageProvider) {
            DefaultCachePageProvider defaultCachePageProvider = (DefaultCachePageProvider) c16mrLLLLLLJ2;
            defaultCachePageProvider.getClass();
            C1003490c6y c1003490c6y = new C1003490c6y(AccountProxyService.userService().getCurUserId(), defaultCachePageProvider.LJIIJJI(), params);
            CopyOnWriteArraySet<InterfaceC1913610zmu> copyOnWriteArraySet = C16MO.LIZ;
            if (!copyOnWriteArraySet.contains(c1003490c6y)) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C1903340zWL.LIZIZ.set(string);
                copyOnWriteArraySet.add(c1003490c6y);
                Map<String, String> mapLIZ = C1501900p4r.LIZ(params, null);
                C1022980ccP.LIZIZ("is_from_pre_cache", ProfileManager.VERSION, mapLIZ);
                C1908580zen c1908580zen = GoodsDetailRequestApi.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(params);
                linkedHashMap.put("biz_code", bizCode.toString());
                Map mapLIZJ = C16MT.LIZJ(new C20947082k(linkedHashMap));
                c1908580zen.getClass();
                GoodsDetailRequestApi goodsDetailRequestApiLIZIZ = C1908580zen.LIZIZ(string, mapLIZJ, false);
                String[] strArr = C16PJ.LIZ;
                C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi == null || (strLJJJJIZL = c16pi.LJJJJIZL()) == null) {
                    strLJJJJIZL = "/aweme/v2/poi/user/trade/product/info/";
                }
                C16MO.LIZIZ.add(goodsDetailRequestApiLIZIZ.getGoodsDetailInfoAhead(strLJJJJIZL, mapLIZ).subscribeOn(Schedulers.single()).observeOn(Schedulers.single()).map(new AFunctionS474S0100000_42(AFLambdaS395S0000000_37.get$arr$(130), 34)).map(new AFunctionS474S0100000_42(AFLambdaS395S0000000_37.get$arr$(131), 34)).doOnError(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42((InterfaceC1913610zmu) c1003490c6y, 503), 104)).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42((InterfaceC1913610zmu) c1003490c6y, (InterfaceC1913610zmu) aLambdaS69S1300000_42, (Function1<? super C1914680zod, Unit>) 95), 104)));
            }
        }
    }
}
