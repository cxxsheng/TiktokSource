package com.bytedance.xbridge.cn.gen;

import X.AbstractC1508850pG4;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_life_storage_subscribe_domain {
    public static IDLXBridgeMethod create() {
        return new AbstractC1508850pG4() { // from class: X.0pG3
            public final ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> d;

            {
                ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMapLIZJ;
                ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
                if (iLifeDataBoardServiceLJIIJ != null) {
                    concurrentHashMapLIZJ = iLifeDataBoardServiceLJIIJ.LIZJ();
                } else {
                    concurrentHashMapLIZJ = null;
                }
                this.d = concurrentHashMapLIZJ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>> concurrentHashMap;
                ConcurrentHashMap<String, C1508730pFs> concurrentHashMap2;
                C1508730pFs c1508730pFs;
                WeakReference<InterfaceC1509010pGK> weakReference;
                InterfaceC1509010pGK interfaceC1509010pGK;
                InterfaceC1508860pG5 params = (InterfaceC1508860pG5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC1508850pG4() { // from class: X.0pG2
                        public final ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> d = C1508910pGA.LIZLLL();

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1508860pG5 params2, CompletionBlock<InterfaceC1508870pG6> callback2) {
                            boolean zBooleanValue2;
                            ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>> concurrentHashMap3;
                            ConcurrentHashMap<String, C1508740pFt> concurrentHashMap4;
                            C1508740pFt c1508740pFt;
                            WeakReference<InterfaceC1508950pGE> weakReferenceLIZ;
                            InterfaceC1508950pGE interfaceC1508950pGE;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String domain = params2.getDomain();
                            String containerID = bridgeContext2.getContainerID();
                            Boolean onlyDiff = params2.getOnlyDiff();
                            if (onlyDiff != null) {
                                zBooleanValue2 = onlyDiff.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            WeakReference weakReference2 = new WeakReference(bridgeContext2);
                            int i = C1508780pFx.e;
                            C1508710pFq.LIZ(this.d, "", domain, containerID, weakReference2);
                            ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> concurrentHashMap5 = this.d;
                            if (concurrentHashMap5 != null && (concurrentHashMap3 = concurrentHashMap5.get(domain)) != null && (concurrentHashMap4 = concurrentHashMap3.get("")) != null && (c1508740pFt = concurrentHashMap4.get(containerID)) != null && (weakReferenceLIZ = c1508740pFt.LIZ()) != null && (interfaceC1508950pGE = weakReferenceLIZ.get()) != null) {
                                C1508910pGA.LJFF(domain, interfaceC1508950pGE, zBooleanValue2);
                                InterfaceC1508870pG6 interfaceC1508870pG6 = (InterfaceC1508870pG6) XBridgeKTXKt.createXModel(InterfaceC1508870pG6.class);
                                interfaceC1508870pG6.setEventName("life_storage_value_update");
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC1508870pG6, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "no xBridge inner storage callback", null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String domain = params.getDomain();
                String containerID = bridgeContext.getContainerID();
                Boolean onlyDiff = params.getOnlyDiff();
                if (onlyDiff != null) {
                    zBooleanValue = onlyDiff.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                WeakReference weakReference2 = new WeakReference(bridgeContext);
                int i = C1508770pFw.e;
                C1508720pFr.LIZ(this.d, "", domain, containerID, weakReference2);
                ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMap3 = this.d;
                if (concurrentHashMap3 != null && (concurrentHashMap = concurrentHashMap3.get(domain)) != null && (concurrentHashMap2 = concurrentHashMap.get("")) != null && (c1508730pFs = concurrentHashMap2.get(containerID)) != null && (weakReference = c1508730pFs.LIZIZ) != null && (interfaceC1509010pGK = weakReference.get()) != null) {
                    ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
                    if (iLifeDataBoardServiceLJIIJ != null) {
                        iLifeDataBoardServiceLJIIJ.LIZLLL(domain, interfaceC1509010pGK, zBooleanValue);
                    }
                    InterfaceC1508870pG6 interfaceC1508870pG6 = (InterfaceC1508870pG6) XBridgeKTXKt.createXModel(InterfaceC1508870pG6.class);
                    interfaceC1508870pG6.setEventName("life_storage_value_update");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1508870pG6, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "no xBridge inner storage callback", null, 4, null);
            }
        };
    }
}
