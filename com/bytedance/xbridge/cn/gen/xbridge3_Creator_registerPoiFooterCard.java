package com.bytedance.xbridge.cn.gen;

import X.AbstractC20323714Xo;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public class xbridge3_Creator_registerPoiFooterCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC20323714Xo() { // from class: X.14Xr
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC20323814Xp params = (InterfaceC20323814Xp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC20323714Xo() { // from class: X.14Xq
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC20323814Xp params2, CompletionBlock<InterfaceC20324114Xs> callback2) {
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String sessionID = params2.getSessionID();
                            String cardKey = params2.getCardKey();
                            int iIntValue = params2.getCardPriority().intValue();
                            if ((!StringsKt__StringsKt.isBlank(sessionID)) && (!StringsKt__StringsKt.isBlank(cardKey)) && iIntValue > 0) {
                                if (C1906960zcB.LIZ(new C786010Ulg(cardKey, iIntValue), sessionID)) {
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC20324114Xs.class), null, 2, null);
                                    return;
                                } else {
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "register fail", null, 4, null);
                                    return;
                                }
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "param is blank", null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String sessionID = params.getSessionID();
                String cardKey = params.getCardKey();
                int iIntValue = params.getCardPriority().intValue();
                if ((!StringsKt__StringsKt.isBlank(sessionID)) && (!StringsKt__StringsKt.isBlank(cardKey)) && iIntValue > 0) {
                    if (C1906980zcD.LIZ(new C786020Ulh(cardKey, iIntValue), sessionID)) {
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC20324114Xs.class), null, 2, null);
                        return;
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "register fail", null, 4, null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "param is blank", null, 4, null);
            }
        };
    }
}
