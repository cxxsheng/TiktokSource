package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497690oy4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_groupon_saveFeedCardSchema {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497690oy4() { // from class: X.0oy7
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String productId;
                InterfaceC1497730oy8 params = (InterfaceC1497730oy8) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1497690oy4() { // from class: X.0oy6
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1497730oy8 params2, CompletionBlock<InterfaceC1497700oy5> callback2) {
                            String productId2;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            try {
                                String schema = params2.getSchema();
                                if (schema != null && schema.length() != 0) {
                                    String poiId = params2.getPoiId();
                                    if ((poiId == null || poiId.length() == 0) && ((productId2 = params2.getProductId()) == null || productId2.length() == 0)) {
                                        CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "poiId and productId cannot be empty at the same time", null, 4, null);
                                        return;
                                    }
                                    String cardType = params2.getCardType();
                                    if (Intrinsics.areEqual(cardType, "poi")) {
                                        InterfaceC1006410cBg interfaceC1006410cBg = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                        if (interfaceC1006410cBg != null) {
                                            params2.getPoiId();
                                            params2.getSchema();
                                            interfaceC1006410cBg.LJIIL();
                                        }
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1497700oy5.class), null, 2, null);
                                        return;
                                    }
                                    if (Intrinsics.areEqual(cardType, "product")) {
                                        InterfaceC1006410cBg interfaceC1006410cBg2 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                        if (interfaceC1006410cBg2 != null) {
                                            params2.getProductId();
                                            params2.getSchema();
                                            interfaceC1006410cBg2.LIZLLL();
                                        }
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1497700oy5.class), null, 2, null);
                                        return;
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "cardType must be poi or product", null, 4, null);
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "schema cannot be empty", null, 4, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.br.groupon.met.gro65", "h", "java/lang/Exception", ProfileManager.VERSION);
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, String.valueOf(e.getMessage()), null, 4, null);
                            }
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                try {
                    String schema = params.getSchema();
                    if (schema != null && schema.length() != 0) {
                        String poiId = params.getPoiId();
                        if ((poiId == null || poiId.length() == 0) && ((productId = params.getProductId()) == null || productId.length() == 0)) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "poiId and productId cannot be empty at the same time", null, 4, null);
                            return;
                        }
                        String cardType = params.getCardType();
                        if (Intrinsics.areEqual(cardType, "poi")) {
                            String poiId2 = params.getPoiId();
                            String schema2 = params.getSchema();
                            if (poiId2 != null && poiId2.length() != 0 && schema2 != null && schema2.length() != 0) {
                                LinkedHashMap<String, String> linkedHashMap = C981470bXS.LIZ;
                                if (linkedHashMap.size() >= 30) {
                                    Set<String> setKeySet = linkedHashMap.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                                    linkedHashMap.remove(CollectionsKt___CollectionsKt.first(setKeySet));
                                }
                                linkedHashMap.put(poiId2, schema2);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1497700oy5.class), null, 2, null);
                            return;
                        }
                        if (Intrinsics.areEqual(cardType, "product")) {
                            String productId2 = params.getProductId();
                            String schema3 = params.getSchema();
                            if (productId2 != null && productId2.length() != 0 && schema3 != null && schema3.length() != 0) {
                                LinkedHashMap<String, String> linkedHashMap2 = C981470bXS.LIZIZ;
                                if (linkedHashMap2.size() >= 30) {
                                    Set<String> setKeySet2 = linkedHashMap2.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                                    linkedHashMap2.remove(CollectionsKt___CollectionsKt.first(setKeySet2));
                                }
                                linkedHashMap2.put(productId2, schema3);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1497700oy5.class), null, 2, null);
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cardType must be poi or product", null, 4, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "schema cannot be empty", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.bri.gro65", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, String.valueOf(e.getMessage()), null, 4, null);
                }
            }
        };
    }
}
