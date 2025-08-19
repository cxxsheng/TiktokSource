package com.bytedance.xbridge.cn.gen;

import X.AbstractC1006260cBR;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge3_Creator_localLife_grouponInnerPageLifecycle {
    public static IDLXBridgeMethod create() {
        return new AbstractC1006260cBR() { // from class: X.0cBQ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1006270cBS params = (InterfaceC1006270cBS) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C0G0F.LIZ(params.getEnterFrom()) && C0G0F.LIZ(params.getPage()) && C0G0F.LIZ(params.getPageUniqueId()) && C0G0F.LIZ(params.getState())) {
                    String state = params.getState();
                    if (Intrinsics.areEqual(state, "show")) {
                        String enterFrom = params.getEnterFrom();
                        String pageUniqueId = params.getPageUniqueId();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
                        InterfaceC989510bkQ interfaceC989510bkQ = (InterfaceC989510bkQ) ((LinkedHashMap) C989210bjw.LIZ).get(enterFrom);
                        if (interfaceC989510bkQ != null) {
                            interfaceC989510bkQ.LIZ(pageUniqueId);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1006280cBT.class), null, 2, null);
                        return;
                    }
                    if (Intrinsics.areEqual(state, "close")) {
                        String enterFrom2 = params.getEnterFrom();
                        String pageUniqueId2 = params.getPageUniqueId();
                        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                        Intrinsics.checkNotNullParameter(pageUniqueId2, "pageUniqueId");
                        InterfaceC989510bkQ interfaceC989510bkQ2 = (InterfaceC989510bkQ) ((LinkedHashMap) C989210bjw.LIZ).get(enterFrom2);
                        if (interfaceC989510bkQ2 != null) {
                            interfaceC989510bkQ2.LIZIZ(pageUniqueId2);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1006280cBT.class), null, 2, null);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("state params ");
                    sb.append(params.getState());
                    sb.append(" is invalid");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "params is invalid", null, 4, null);
            }
        };
    }
}
