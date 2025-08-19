package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492900oqL;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openSchemaWithSearchQueue {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492900oqL() { // from class: X.0oqP
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1492930oqO params = (InterfaceC1492930oqO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String schema = params.getSchema();
                Map<String, Object> data = params.getData();
                final int iIntValue = params.getPopId().intValue();
                if (params.getStatus().intValue() != 1) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "openSchemaWithSearchQueue: status != 1, do not openSchema", null, 4, null);
                    C1508490pFU.LIZ(iIntValue, "openSchemaWithSearchQueue: status != 1, do not openSchema");
                    return;
                }
                if (schema.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "openSchemaWithSearchQueue: schema is empty", null, 4, null);
                    C1508490pFU.LIZ(iIntValue, "openSchemaWithSearchQueue: schema is empty");
                    return;
                }
                Context context = (Context) provideContext(Context.class);
                if (context == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "openSchemaWithSearchQueue: context is null", null, 4, null);
                    C1508490pFU.LIZ(iIntValue, "openSchemaWithSearchQueue: context is null");
                } else {
                    C1508530pFY.LIZ(context, schema, data, new InterfaceC1508510pFW() { // from class: X.0pFV
                        @Override // X.InterfaceC1508510pFW
                        public final boolean LIZ() {
                            InterfaceC1508510pFW interfaceC1508510pFW;
                            WeakReference<InterfaceC1508510pFW> weakReference = C1508490pFU.LIZ.get(Integer.valueOf(iIntValue));
                            if (weakReference != null && (interfaceC1508510pFW = weakReference.get()) != null) {
                                return interfaceC1508510pFW.LIZ();
                            }
                            return false;
                        }

                        @Override // X.InterfaceC1508510pFW
                        public final void onClose() {
                            InterfaceC1508510pFW interfaceC1508510pFW;
                            WeakReference<InterfaceC1508510pFW> weakReference = C1508490pFU.LIZ.get(Integer.valueOf(iIntValue));
                            if (weakReference != null && (interfaceC1508510pFW = weakReference.get()) != null) {
                                interfaceC1508510pFW.onClose();
                            }
                        }

                        @Override // X.InterfaceC1508510pFW
                        public final void onLoadSuccess() {
                            InterfaceC1508510pFW interfaceC1508510pFW;
                            WeakReference<InterfaceC1508510pFW> weakReference = C1508490pFU.LIZ.get(Integer.valueOf(iIntValue));
                            if (weakReference != null && (interfaceC1508510pFW = weakReference.get()) != null) {
                                interfaceC1508510pFW.onLoadSuccess();
                            }
                        }

                        @Override // X.InterfaceC1508510pFW
                        public final void onOpen() {
                            InterfaceC1508510pFW interfaceC1508510pFW;
                            WeakReference<InterfaceC1508510pFW> weakReference = C1508490pFU.LIZ.get(Integer.valueOf(iIntValue));
                            if (weakReference != null && (interfaceC1508510pFW = weakReference.get()) != null) {
                                interfaceC1508510pFW.onOpen();
                            }
                        }

                        @Override // X.InterfaceC1508510pFW
                        public final void onFailed(String str) {
                            C1508490pFU.LIZ(iIntValue, str);
                        }

                        @Override // X.InterfaceC1508510pFW
                        public final void onLoadFailed(Throwable throwable) {
                            InterfaceC1508510pFW interfaceC1508510pFW;
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            WeakReference<InterfaceC1508510pFW> weakReference = C1508490pFU.LIZ.get(Integer.valueOf(iIntValue));
                            if (weakReference != null && (interfaceC1508510pFW = weakReference.get()) != null) {
                                interfaceC1508510pFW.onLoadFailed(throwable);
                            }
                        }
                    });
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1492910oqM.class)), null, 2, null);
                }
            }
        };
    }
}
