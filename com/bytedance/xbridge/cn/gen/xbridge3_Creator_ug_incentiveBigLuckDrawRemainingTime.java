package com.bytedance.xbridge.cn.gen;

import X.AbstractC517740KCb;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_incentiveBigLuckDrawRemainingTime {
    public static IDLXBridgeMethod create() {
        return new AbstractC517740KCb() { // from class: X.0KCf
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                int iLJFF;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC517750KCc.class);
                InterfaceC517750KCc interfaceC517750KCc = (InterfaceC517750KCc) xBaseModelCreateXModel;
                interfaceC517750KCc.setCode(1);
                BigAwardTaskManger.LIZ.getClass();
                InterfaceC1125690fI4 interfaceC1125690fI4 = BigAwardTaskManger.LJIIJ;
                if (interfaceC1125690fI4 != null) {
                    iLJFF = interfaceC1125690fI4.LJFF();
                } else {
                    iLJFF = 0;
                }
                interfaceC517750KCc.setRemainingSeconds(Integer.valueOf(iLJFF));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
