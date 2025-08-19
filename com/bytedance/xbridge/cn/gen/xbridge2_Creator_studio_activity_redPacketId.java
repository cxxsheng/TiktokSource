package com.bytedance.xbridge.cn.gen;

import X.AbstractC1388580m85;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApiImpl;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApiImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_studio_activity_redPacketId {
    public static IDLXBridgeMethod create() {
        return new AbstractC1388580m85() { // from class: X.0m81
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Integer numValueOf;
                Integer numValueOf2;
                InterfaceC1388570m84 params = (InterfaceC1388570m84) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (params.getOutOrderId().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "creationId is null", null, 4, null);
                    C1G59.LIZLLL(C1776250wDM.LIZIZ, this.a, "creationId is null");
                    return;
                }
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    C1G59.LIZLLL(C1776250wDM.LIZIZ, this.a, "ContextProviderFactory not found");
                    return;
                }
                EditRedPacketApi editRedPacketApi = (EditRedPacketApi) contextProviderFactory.provideInstance(EditRedPacketApi.class);
                if (editRedPacketApi == null) {
                    EditRedPacketApi editRedPacketApiLIZIZ = EditRedPacketApiImpl.LIZIZ();
                    if (editRedPacketApiLIZIZ.pi()) {
                        editRedPacketApi = editRedPacketApiLIZIZ;
                    }
                }
                InfiniRedPacketApi infiniRedPacketApi = (InfiniRedPacketApi) contextProviderFactory.provideInstance(InfiniRedPacketApi.class);
                if (infiniRedPacketApi == null) {
                    InfiniRedPacketApi infiniRedPacketApiLIZIZ = InfiniRedPacketApiImpl.LIZIZ();
                    if (infiniRedPacketApiLIZIZ.pi()) {
                        infiniRedPacketApi = infiniRedPacketApiLIZIZ;
                    }
                }
                if (editRedPacketApi == null) {
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    C1G59.LIZLLL(c1776250wDM, this.a, "EditRedPacketApi not found");
                    if (infiniRedPacketApi == null) {
                        C1G59.LIZLLL(c1776250wDM, this.a, "InfiniRedPacketApi not found");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "EditRedPacketApi not found", null, 4, null);
                        return;
                    }
                    String outOrderId = params.getOutOrderId();
                    String redPacketId = params.getRedPacketId();
                    String couponId = params.getCouponId();
                    Number redPacketNum = params.getRedPacketNum();
                    if (redPacketNum != null) {
                        numValueOf2 = Integer.valueOf(redPacketNum.intValue());
                    } else {
                        numValueOf2 = null;
                    }
                    infiniRedPacketApi.h8(new C1385480m35(outOrderId, redPacketId, couponId, numValueOf2, params.getExtra()));
                } else {
                    String outOrderId2 = params.getOutOrderId();
                    String redPacketId2 = params.getRedPacketId();
                    String couponId2 = params.getCouponId();
                    Number redPacketNum2 = params.getRedPacketNum();
                    if (redPacketNum2 != null) {
                        numValueOf = Integer.valueOf(redPacketNum2.intValue());
                    } else {
                        numValueOf = null;
                    }
                    editRedPacketApi.h8(new C1385480m35(outOrderId2, redPacketId2, couponId2, numValueOf, params.getExtra()));
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1388610m88.class), null, 2, null);
            }
        };
    }
}
