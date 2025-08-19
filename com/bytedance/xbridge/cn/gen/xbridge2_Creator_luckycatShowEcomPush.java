package com.bytedance.xbridge.cn.gen;

import X.AbstractC1144810fmu;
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
public class xbridge2_Creator_luckycatShowEcomPush {
    public static IDLXBridgeMethod create() {
        return new AbstractC1144810fmu() { // from class: X.0fmt
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1144820fmv params = (InterfaceC1144820fmv) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, Object> pushParams = params.getPushParams();
                params.getPageName();
                params.getExtra();
                IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
                if (iGrowthShoppingServiceLJIL != null) {
                    iGrowthShoppingServiceLJIL.LJIIL(pushParams);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1144830fmw.class), null, 2, null);
            }
        };
    }
}
