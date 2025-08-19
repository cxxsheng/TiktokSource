package com.bytedance.xbridge.cn.gen;

import X.C0K5N;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public class xbridge3_Creator_mainArch_cancelCommonSubscribePopup {
    public static IDLXBridgeMethod create() {
        return new C0K5N() { // from class: X.0FVP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C0FVQ params = (C0FVQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C390120FBf.LIZ()) {
                    String popId = params.getPopId();
                    params.getEnterFrom();
                    InterfaceC389730F9s interfaceC389730F9s = new InterfaceC389730F9s() { // from class: X.0JeV
                        @Override // X.InterfaceC389730F9s
                        public final void onSuccess() {
                            CompletionBlock<C0K5V> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5V.class);
                            ((C0K5V) xBaseModelCreateXModel).setCode(1);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.InterfaceC389730F9s
                        public final void onFailure(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, msg, null, 4, null);
                        }
                    };
                    ICommonSubscribePanelService iCommonSubscribePanelService = (ICommonSubscribePanelService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePanelService.class));
                    if (iCommonSubscribePanelService != null) {
                        iCommonSubscribePanelService.LJIJ(popId, interfaceC389730F9s);
                        return;
                    }
                    return;
                }
                String popId2 = params.getPopId();
                params.getEnterFrom();
                C0FVR.LIZIZ.LJFF().LIZ(popId2, new InterfaceC395120FUl() { // from class: X.0JeU
                    @Override // X.InterfaceC395120FUl
                    public final void onSuccess() {
                        CompletionBlock<C0K5V> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5V.class);
                        ((C0K5V) xBaseModelCreateXModel).setCode(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }

                    @Override // X.InterfaceC395120FUl
                    public final void onFailure(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, msg, null, 4, null);
                    }
                });
            }
        };
    }
}
