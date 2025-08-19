package com.bytedance.locallife.pdp.biz.common.cache;

import X.C1003500c6z;
import X.C1022990ccQ;
import X.C1213340hZR;
import X.C1501880p4p;
import X.C16MN;
import X.C16MP;
import X.C16PI;
import X.C16PK;
import X.C1903330zWK;
import X.C1908320zeN;
import X.C20810216Or;
import X.InterfaceC1908420zeX;
import X.InterfaceC1913620zmv;
import Y.AConsumerS129S0100000_42;
import Y.AConsumerS287S0200000_42;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS31S1400000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public final class DefaultCacheManager {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(PoiBizCode bizCode, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        return C20810216Or.LIZ.LIZ(bizCode.bizCode).LLLLLLJ().LIZIZ(detailEnterPage);
    }

    public static void LIZIZ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map params, boolean z, Map map) {
        String strLJJJJIZL;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C20810216Or c20810216Or = C20810216Or.LIZ;
        C16MP c16mpLLLLLLJ = c20810216Or.LIZ(bizCode.bizCode).LLLLLLJ();
        if (!LIZ(bizCode, detailEnterPage)) {
            return;
        }
        if ((!z && c16mpLLLLLLJ.LIZ(activityId, detailEnterPage, params) != null) || c16mpLLLLLLJ.LIZJ(activityId, detailEnterPage, params)) {
            return;
        }
        C1213340hZR.LIZ(map);
        ALambdaS31S1400000_42 aLambdaS31S1400000_42 = new ALambdaS31S1400000_42(c16mpLLLLLLJ, (C16MP) activityId, (String) detailEnterPage, (DetailEnterPage) params, (Map<String, String>) map, (Map<String, String>) 0);
        C16MP c16mpLLLLLLJ2 = c20810216Or.LIZ(bizCode.bizCode).LLLLLLJ();
        if (c16mpLLLLLLJ2 instanceof DefaultCachePageProvider) {
            DefaultCachePageProvider defaultCachePageProvider = (DefaultCachePageProvider) c16mpLLLLLLJ2;
            defaultCachePageProvider.getClass();
            C1003500c6z c1003500c6z = new C1003500c6z(HostServiceUtilsKt.LJI().getUid(), defaultCachePageProvider.LJIIJJI(), params);
            CopyOnWriteArraySet<InterfaceC1913620zmv> copyOnWriteArraySet = C16MN.LIZ;
            if (!copyOnWriteArraySet.contains(c1003500c6z)) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                C1903330zWK.LIZIZ.set(string);
                copyOnWriteArraySet.add(c1003500c6z);
                Map<String, String> mapLIZ = C1501880p4p.LIZ(params, null);
                C1022990ccQ.LIZJ("is_from_pre_cache", ProfileManager.VERSION, mapLIZ);
                C1908320zeN c1908320zeN = GoodsDetailRequestApi.LIZ;
                InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(params);
                linkedHashMap.put("biz_code", bizCode.toString());
                Map<String, String> mapLJI = interfaceC1908420zeXLJJIJLIJ.LJI(linkedHashMap);
                c1908320zeN.getClass();
                GoodsDetailRequestApi goodsDetailRequestApiLIZIZ = C1908320zeN.LIZIZ(string, mapLJI, false);
                C16PI c16pi = C16PK.LIZ;
                if (c16pi == null || (strLJJJJIZL = c16pi.LJJJJIZL()) == null) {
                    strLJJJJIZL = "/aweme/v2/poi/user/trade/product/info/";
                }
                C16MN.LIZIZ.add(goodsDetailRequestApiLIZIZ.getGoodsDetailInfoAhead(strLJJJJIZL, mapLIZ).subscribeOn(Schedulers.single()).observeOn(Schedulers.single()).map(new Function() { // from class: X.0zW3
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        Integer numValueOf;
                        String strLIZIZ;
                        DitoPage ditoPageLIZLLL;
                        SsResponse originResponse = (SsResponse) obj;
                        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
                        C1903130zW0 c1903130zW0 = (C1903130zW0) originResponse.body();
                        String strLIZJ = null;
                        if (c1903130zW0 != null) {
                            numValueOf = Integer.valueOf(c1903130zW0.LIZ());
                        } else {
                            numValueOf = null;
                        }
                        String strValueOf = String.valueOf(numValueOf);
                        if (c1903130zW0 != null) {
                            strLIZIZ = c1903130zW0.LIZIZ();
                            ditoPageLIZLLL = c1903130zW0.LIZLLL();
                        } else {
                            strLIZIZ = null;
                            ditoPageLIZLLL = null;
                        }
                        List<Header> listHeaders = originResponse.headers();
                        Intrinsics.checkNotNullExpressionValue(listHeaders, "originResponse.headers()");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10)), 16));
                        for (Header header : listHeaders) {
                            Pair pair = TuplesKt.to(header.getName(), header.getValue());
                            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                        }
                        C1914690zoe c1914690zoe = new C1914690zoe(ditoPageLIZLLL, linkedHashMap2, 4);
                        if (c1903130zW0 != null) {
                            strLIZJ = c1903130zW0.LIZJ();
                        }
                        return new C1916570zrg(strValueOf, strLIZIZ, strLIZJ, c1914690zoe);
                    }
                }).map(new Function() { // from class: X.0zof
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        C1916570zrg goodsDetailEntity = (C1916570zrg) obj;
                        Intrinsics.checkNotNullParameter(goodsDetailEntity, "goodsDetailEntity");
                        C1914690zoe c1914690zoe = goodsDetailEntity.LJ;
                        return new C1914690zoe(c1914690zoe.LIZ, c1914690zoe.LIZIZ, 4);
                    }
                }).doOnError(new AConsumerS129S0100000_42(c1003500c6z, 31)).subscribe(new AConsumerS287S0200000_42(aLambdaS31S1400000_42, c1003500c6z, 4)));
            }
        }
    }
}
