package com.bytedance.xbridge.cn.gen;

import X.AbstractC524401uJ;
import android.view.View;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_pia_internal_trigger {
    public static IDLXBridgeMethod create() {
        return new AbstractC524401uJ() { // from class: X.01uM
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.01uH] */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.01uN] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                JsonElement jsonObject;
                InterfaceC524601uL params = (InterfaceC524601uL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View engineView = bridgeContext.getEngineView();
                if (engineView != null) {
                    InterfaceC524901uO interfaceC524901uO = (InterfaceC524901uO) C525001uP.LIZ(InterfaceC524901uO.class);
                    String name = params.getName();
                    Map<String, Object> data = params.getData();
                    if (data != null && !data.isEmpty()) {
                        jsonObject = GsonProtectorUtils.toJsonTree(new Gson(), params.getData());
                    } else {
                        jsonObject = new JsonObject();
                    }
                    interfaceC524901uO.LIZ(engineView, name, jsonObject, new InterfaceC1508420pFN() { // from class: X.01uH
                        @Override // X.InterfaceC1508420pFN
                        public final void accept(Object obj) {
                            CompletionBlock<InterfaceC524301uI> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC524301uI.class);
                            InterfaceC524301uI interfaceC524301uI = (InterfaceC524301uI) xBaseModelCreateXModel;
                            if (obj instanceof JsonObject) {
                                interfaceC524301uI.setData((Map) GsonProtectorUtils.fromJson(new Gson(), (JsonElement) obj, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T5
                                }.getType()));
                                interfaceC524301uI.setCode(1);
                                interfaceC524301uI.setMsg("success");
                            } else {
                                interfaceC524301uI.setData((Map) GsonProtectorUtils.fromJson(new Gson(), GsonProtectorUtils.toJsonTree(new Gson(), obj), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T6
                                }.getType()));
                                interfaceC524301uI.setCode(1);
                                interfaceC524301uI.setMsg("success");
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    }, new InterfaceC1508420pFN() { // from class: X.01uN
                        @Override // X.InterfaceC1508420pFN
                        public final void accept(Object obj) {
                            int code;
                            String message;
                            PiaMethod.Error error = (PiaMethod.Error) obj;
                            CompletionBlock<InterfaceC524301uI> completionBlock = callback;
                            if (error != null) {
                                code = error.getCode();
                                message = error.getMessage();
                                if (message == null) {
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, code, message, null, 4, null);
                            }
                            code = 0;
                            message = "";
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, code, message, null, 4, null);
                        }
                    });
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "lack of engineView", null, 4, null);
            }
        };
    }
}
