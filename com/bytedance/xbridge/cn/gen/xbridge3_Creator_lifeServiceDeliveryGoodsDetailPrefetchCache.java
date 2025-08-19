package com.bytedance.xbridge.cn.gen;

import X.C14X4;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class xbridge3_Creator_lifeServiceDeliveryGoodsDetailPrefetchCache {
    public static IDLXBridgeMethod create() {
        return new C14X4() { // from class: X.14XH
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C14X7 params = (C14X7) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C20807416Np c20807416Np = C20807516Nq.LIZ;
                if (!C20807516Nq.LIZIZ(params.getCacheKey().getBizCode())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 1000, "ab_switch_not_open", null, 4, null);
                    return;
                }
                if (Intrinsics.areEqual(params.getType(), "only_data")) {
                    DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = DeliveryGoodsDetailPrefetchDataManager.LIZ;
                    String poiId = params.getCacheKey().getPoiId();
                    String spuId = params.getCacheKey().getSpuId();
                    String bizCode = params.getCacheKey().getBizCode();
                    String data = params.getData();
                    deliveryGoodsDetailPrefetchDataManager.getClass();
                    Intrinsics.checkNotNullParameter(poiId, "poiId");
                    Intrinsics.checkNotNullParameter(spuId, "spuId");
                    Intrinsics.checkNotNullParameter(bizCode, "bizCode");
                    Intrinsics.checkNotNullParameter(data, "data");
                    CrashlyticsWrapper.log(4, "GoodsDetailPrefetch", "setPreFetchData");
                    DeliveryGoodsDetailPrefetchDataManager.LIZLLL(deliveryGoodsDetailPrefetchDataManager, poiId, spuId, bizCode, data, 0L, 48);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C14X5.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "not_support_type", null, 4, null);
            }
        };
    }
}
