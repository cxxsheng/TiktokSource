package com.bytedance.xbridge.cn.gen;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.u1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_incentivePendantActivate {
    public static IDLXBridgeMethod create() {
        return new u1() { // from class: X.0f7S
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1119120f7T params = (InterfaceC1119120f7T) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String reqFrom = params.getReqFrom();
                Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("activateFromJsb reqFrom:");
                sb.append(reqFrom);
                campaignLogger.i("CoinTempStateManager", StringBuilderCache.release(sb));
                if (CoinTempStateManager.LIZ) {
                    CoinTempStateManager.LIZ(reqFrom);
                } else {
                    CoinTempStateManager.LIZIZ = reqFrom;
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1119130f7U.class), null, 2, null);
            }
        };
    }
}
