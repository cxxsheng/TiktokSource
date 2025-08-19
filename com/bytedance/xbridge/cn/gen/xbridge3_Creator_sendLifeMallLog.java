package com.bytedance.xbridge.cn.gen;

import X.AbstractC1507290pDY;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge3_Creator_sendLifeMallLog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1507290pDY() { // from class: X.0pDW
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Map<String, String> LIZ(View view) {
                View view2;
                if (view instanceof InterfaceC996420bvZ) {
                    return ((InterfaceC996420bvZ) view).LIZ();
                }
                Object parent = view.getParent();
                if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                    return null;
                }
                return LIZ(view2);
            }

            /* JADX WARN: Type inference failed for: r0v16, types: [X.0pDX] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Map<String, String> mapLIZ;
                final InterfaceC1507320pDb params = (InterfaceC1507320pDb) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1507290pDY() { // from class: X.0pDX
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                        public final boolean canRunInBackground() {
                            return true;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Map<String, String> LIZ(View view) {
                            View view2;
                            if (view instanceof C0JY3) {
                                return ((C0JY3) view).LIZ();
                            }
                            Object parent = view.getParent();
                            if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                                return null;
                            }
                            return LIZ(view2);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, final InterfaceC1507320pDb params2, CompletionBlock<InterfaceC1507330pDc> callback2) {
                            Map<String, String> mapLIZ2;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            View engineView = bridgeContext2.getEngineView();
                            if (engineView != null && (mapLIZ2 = LIZ(engineView)) != null) {
                                for (Map.Entry<String, String> entry : mapLIZ2.entrySet()) {
                                    String value = entry.getValue();
                                    if (value != null) {
                                        linkedHashMap.put(entry.getKey(), value);
                                    }
                                }
                            }
                            linkedHashMap.putAll(params2.getParams());
                            if (C1507180pDN.LIZ(new InterfaceC1507200pDP() { // from class: X.0pDZ
                                @Override // X.InterfaceC1507200pDP
                                public final Map<String, Object> getParams() {
                                    return linkedHashMap;
                                }

                                @Override // X.InterfaceC1507200pDP
                                public final Boolean getAddBtmChain() {
                                    return params2.getAddBtmChain();
                                }

                                @Override // X.InterfaceC1507200pDP
                                public final String getBtm() {
                                    return params2.getBtm();
                                }

                                @Override // X.InterfaceC1507200pDP
                                public final Number getChainLength() {
                                    return params2.getChainLength();
                                }

                                @Override // X.InterfaceC1507200pDP
                                public final Boolean getEnterNewPage() {
                                    return params2.getEnterNewPage();
                                }

                                @Override // X.InterfaceC1507200pDP
                                public final String getEventName() {
                                    return params2.getEventName();
                                }

                                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                                public final JSONObject toJSON() {
                                    return C1507180pDN.LIZIZ(convert());
                                }

                                @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    boolean zBooleanValue;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    InterfaceC1507320pDb interfaceC1507320pDb = params2;
                                    linkedHashMap2.put("eventName", getEventName());
                                    linkedHashMap2.put("params", interfaceC1507320pDb);
                                    String btm = getBtm();
                                    if (btm == null) {
                                        btm = "";
                                    }
                                    linkedHashMap2.put("btm", btm);
                                    Boolean enterNewPage = getEnterNewPage();
                                    boolean zBooleanValue2 = false;
                                    if (enterNewPage != null) {
                                        zBooleanValue = enterNewPage.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    linkedHashMap2.put("enter_new_page", Boolean.valueOf(zBooleanValue));
                                    Boolean addBtmChain = getAddBtmChain();
                                    if (addBtmChain != null) {
                                        zBooleanValue2 = addBtmChain.booleanValue();
                                    }
                                    linkedHashMap2.put("add_btm_chain", Boolean.valueOf(zBooleanValue2));
                                    Object chainLength = getChainLength();
                                    if (chainLength == null) {
                                        chainLength = Boolean.FALSE;
                                    }
                                    linkedHashMap2.put("chain_length", chainLength);
                                    return linkedHashMap2;
                                }
                            }, bridgeContext2.getEngineView(), null, true)) {
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1507330pDc.class), null, 2, null);
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, null, null, 6, null);
                            }
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                View engineView = bridgeContext.getEngineView();
                if (engineView != null && (mapLIZ = LIZ(engineView)) != null) {
                    for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            linkedHashMap.put(entry.getKey(), value);
                        }
                    }
                }
                linkedHashMap.putAll(params.getParams());
                if (C1507240pDT.LIZ(new InterfaceC1507200pDP() { // from class: X.0pDa
                    @Override // X.InterfaceC1507200pDP
                    public final Map<String, Object> getParams() {
                        return linkedHashMap;
                    }

                    @Override // X.InterfaceC1507200pDP
                    public final Boolean getAddBtmChain() {
                        return params.getAddBtmChain();
                    }

                    @Override // X.InterfaceC1507200pDP
                    public final String getBtm() {
                        return params.getBtm();
                    }

                    @Override // X.InterfaceC1507200pDP
                    public final Number getChainLength() {
                        return params.getChainLength();
                    }

                    @Override // X.InterfaceC1507200pDP
                    public final Boolean getEnterNewPage() {
                        return params.getEnterNewPage();
                    }

                    @Override // X.InterfaceC1507200pDP
                    public final String getEventName() {
                        return params.getEventName();
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return C1507240pDT.LIZIZ(convert());
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        boolean zBooleanValue;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        InterfaceC1507320pDb interfaceC1507320pDb = params;
                        linkedHashMap2.put("eventName", getEventName());
                        linkedHashMap2.put("params", interfaceC1507320pDb);
                        String btm = getBtm();
                        if (btm == null) {
                            btm = "";
                        }
                        linkedHashMap2.put("btm", btm);
                        Boolean enterNewPage = getEnterNewPage();
                        boolean zBooleanValue2 = false;
                        if (enterNewPage != null) {
                            zBooleanValue = enterNewPage.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        linkedHashMap2.put("enter_new_page", Boolean.valueOf(zBooleanValue));
                        Boolean addBtmChain = getAddBtmChain();
                        if (addBtmChain != null) {
                            zBooleanValue2 = addBtmChain.booleanValue();
                        }
                        linkedHashMap2.put("add_btm_chain", Boolean.valueOf(zBooleanValue2));
                        Object chainLength = getChainLength();
                        if (chainLength == null) {
                            chainLength = Boolean.FALSE;
                        }
                        linkedHashMap2.put("chain_length", chainLength);
                        return linkedHashMap2;
                    }
                }, bridgeContext.getEngineView(), null, true)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1507330pDc.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
