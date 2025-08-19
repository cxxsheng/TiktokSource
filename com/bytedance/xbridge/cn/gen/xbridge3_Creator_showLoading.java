package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496860owj;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.BridgeLoader;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class xbridge3_Creator_showLoading {
    public static final xbridge3_Creator_showLoading INSTANCE = new xbridge3_Creator_showLoading();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1496860owj() { // from class: X.0owm
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1496870owk params = (InterfaceC1496870owk) xBaseParamModel;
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
                IDLXBridgeMethod iDLXBridgeMethodFindMethod = bridgeLoader.findMethod(bridgeContext.getNamespace(), "x.showLoading");
                if (iDLXBridgeMethodFindMethod == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "xShowLoading is NULL", null, 4, null);
                } else if (!(iDLXBridgeMethodFindMethod instanceof AbstractC1496150ova)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "xShowLoading is NOT AbsXShowLoadingMethodIDL", null, 4, null);
                } else {
                    ((XCoreIDLBridgeMethod) iDLXBridgeMethodFindMethod).handle(bridgeContext, new InterfaceC811930VmO(params.getText()) { // from class: X.0Urs
                        public final String LIZ;

                        @Override // X.InterfaceC811930VmO
                        public final String getText() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("text", this.LIZ);
                            return jSONObject;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            Pair pair;
                            String str = this.LIZ;
                            if (str != null) {
                                pair = TuplesKt.to("text", str);
                            } else {
                                pair = null;
                            }
                            return MapsKt__MapsKt.toMap(CollectionsKt__CollectionsKt.listOfNotNull(pair));
                        }

                        {
                            this.LIZ = str;
                        }
                    }, new CompletionBlock<InterfaceC812610VnU>() { // from class: X.0owh
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onRawSuccess(XBaseResultModel xBaseResultModel) {
                            XBaseResultModel xBaseResultModel2;
                            if (xBaseResultModel != null) {
                                xBaseResultModel2 = (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496850owi.class));
                            } else {
                                xBaseResultModel2 = null;
                            }
                            callback.onRawSuccess(xBaseResultModel2);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onSuccess(XBaseResultModel result, String msg) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC1496850owi interfaceC1496850owi = (InterfaceC1496850owi) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496850owi.class));
                            interfaceC1496850owi.setCode(1);
                            interfaceC1496850owi.setMsg(msg);
                            callback.onSuccess(interfaceC1496850owi, msg);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                            InterfaceC1496850owi interfaceC1496850owi;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (xBaseResultModel != null) {
                                interfaceC1496850owi = (InterfaceC1496850owi) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496850owi.class));
                                if (interfaceC1496850owi != null) {
                                    interfaceC1496850owi.setCode(Integer.valueOf(i));
                                    interfaceC1496850owi.setMsg(msg);
                                }
                            } else {
                                interfaceC1496850owi = null;
                            }
                            callback.onFailure(i, msg, interfaceC1496850owi);
                        }
                    });
                }
            }
        };
    }
}
