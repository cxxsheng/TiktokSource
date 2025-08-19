package com.bytedance.xbridge.cn.gen;

import X.AbstractC1144750fmo;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatShowCoinToast {
    public static IDLXBridgeMethod create() {
        return new AbstractC1144750fmo() { // from class: X.0fmn
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1144760fmp params = (InterfaceC1144760fmp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, Object> coinToastParams = params.getCoinToastParams();
                params.getPageName();
                params.getExtra();
                IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
                if (iGrowthShoppingServiceLJIL != null) {
                    iGrowthShoppingServiceLJIL.LJIIJJI(coinToastParams);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1144770fmq.class), null, 2, null);
            }
        };
    }
}
