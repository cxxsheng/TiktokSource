package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496810owe;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.BridgeLoader;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class xbridge3_Creator_hideLoading {
    public static final xbridge3_Creator_hideLoading INSTANCE = new xbridge3_Creator_hideLoading();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1496810owe() { // from class: X.0own
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, final CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1514770pPc.LIZ(bridgeContext, callback);
                C1498740ozl.LIZ(bridgeContext);
                BridgeLoader bridgeLoader = (BridgeLoader) bridgeContext.getService(BridgeLoader.class);
                if (bridgeLoader == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "bridgeLoader is NULL", null, 4, null);
                    return;
                }
                IDLXBridgeMethod iDLXBridgeMethodFindMethod = bridgeLoader.findMethod(bridgeContext.getNamespace(), "x.hideLoading");
                if (iDLXBridgeMethodFindMethod == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "xHideLoading is NULL", null, 4, null);
                } else if (!(iDLXBridgeMethodFindMethod instanceof AbstractC1496160ovb)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "xHideLoading is NOT AbsXHideLoadingMethodIDL", null, 4, null);
                } else {
                    ((XCoreIDLBridgeMethod) iDLXBridgeMethodFindMethod).handle(bridgeContext, new InterfaceC818570Vx6() { // from class: X.0UQc
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsKt.emptyMap();
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject();
                        }
                    }, new CompletionBlock<InterfaceC818580Vx7>() { // from class: X.0owc
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onRawSuccess(XBaseResultModel xBaseResultModel) {
                            XBaseResultModel xBaseResultModel2;
                            if (xBaseResultModel != null) {
                                xBaseResultModel2 = (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496800owd.class));
                            } else {
                                xBaseResultModel2 = null;
                            }
                            callback.onRawSuccess(xBaseResultModel2);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onSuccess(XBaseResultModel result, String msg) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC1496800owd interfaceC1496800owd = (InterfaceC1496800owd) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496800owd.class));
                            interfaceC1496800owd.setCode(1);
                            interfaceC1496800owd.setMsg(msg);
                            callback.onSuccess(interfaceC1496800owd, msg);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                            InterfaceC1496800owd interfaceC1496800owd;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (xBaseResultModel != null) {
                                interfaceC1496800owd = (InterfaceC1496800owd) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496800owd.class));
                                if (interfaceC1496800owd != null) {
                                    interfaceC1496800owd.setCode(Integer.valueOf(i));
                                    interfaceC1496800owd.setMsg(msg);
                                }
                            } else {
                                interfaceC1496800owd = null;
                            }
                            callback.onFailure(i, msg, interfaceC1496800owd);
                        }
                    });
                }
            }
        };
    }
}
