package com.bytedance.xbridge.cn.gen;

import X.AbstractC1508650pFk;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_life_storage_unsubscribe_domain {
    public static IDLXBridgeMethod create() {
        return new AbstractC1508650pFk() { // from class: X.0pFj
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
                ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>> concurrentHashMap;
                ConcurrentHashMap<String, C1508730pFs> concurrentHashMap2;
                ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>> concurrentHashMap3;
                ConcurrentHashMap<String, C1508730pFs> concurrentHashMap4;
                C1508730pFs c1508730pFs;
                InterfaceC1509010pGK interfaceC1509010pGK;
                ILifeDataBoardService iLifeDataBoardServiceLJIIJ;
                ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>> concurrentHashMap5;
                ConcurrentHashMap<String, C1508730pFs> concurrentHashMap6;
                ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>> concurrentHashMap7;
                ConcurrentHashMap<String, C1508730pFs> concurrentHashMap8;
                C1508730pFs c1508730pFs2;
                InterfaceC1509010pGK interfaceC1509010pGK2;
                ILifeDataBoardService iLifeDataBoardServiceLJIIJ2;
                InterfaceC1508660pFl params = (InterfaceC1508660pFl) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (C1491220ond.LIZ()) {
                    new AbstractC1508650pFk() { // from class: X.0pFi
                        public final ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> d = C1508910pGA.LIZLLL();

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1508660pFl params2, CompletionBlock<InterfaceC1508670pFm> callback2) {
                            ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>> concurrentHashMap9;
                            ConcurrentHashMap<String, C1508740pFt> concurrentHashMap10;
                            ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>> concurrentHashMap11;
                            ConcurrentHashMap<String, C1508740pFt> concurrentHashMap12;
                            C1508740pFt c1508740pFt;
                            InterfaceC1508950pGE interfaceC1508950pGE;
                            ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>> concurrentHashMap13;
                            ConcurrentHashMap<String, C1508740pFt> concurrentHashMap14;
                            ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>> concurrentHashMap15;
                            ConcurrentHashMap<String, C1508740pFt> concurrentHashMap16;
                            C1508740pFt c1508740pFt2;
                            InterfaceC1508950pGE interfaceC1508950pGE2;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            String domain = params2.getDomain();
                            String containerID = bridgeContext2.getContainerID();
                            if (HostServiceUtilsKt.LJIJJ().LIZ("ls_memory_leak_fix", 0) == 1) {
                                ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> concurrentHashMap17 = this.d;
                                if (concurrentHashMap17 != null && (concurrentHashMap13 = concurrentHashMap17.get(domain)) != null && (concurrentHashMap14 = concurrentHashMap13.get("")) != null && concurrentHashMap14.containsKey(containerID)) {
                                    ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> concurrentHashMap18 = this.d;
                                    if (concurrentHashMap18 != null && (concurrentHashMap15 = concurrentHashMap18.get(domain)) != null && (concurrentHashMap16 = concurrentHashMap15.get("")) != null && (c1508740pFt2 = concurrentHashMap16.get(containerID)) != null && c1508740pFt2.LJ().decrementAndGet() <= 0) {
                                        concurrentHashMap16.remove(containerID);
                                        WeakReference<InterfaceC1508950pGE> weakReferenceLIZ = c1508740pFt2.LIZ();
                                        if (weakReferenceLIZ != null && (interfaceC1508950pGE2 = weakReferenceLIZ.get()) != null) {
                                            C1508910pGA.LJII(domain, interfaceC1508950pGE2);
                                        }
                                        c1508740pFt2.LIZLLL();
                                    }
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1508670pFm.class), null, 2, null);
                                    return;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "no xBridge inner storage callback", null, 4, null);
                                return;
                            }
                            ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> concurrentHashMap19 = this.d;
                            if (concurrentHashMap19 != null && (concurrentHashMap9 = concurrentHashMap19.get(domain)) != null && (concurrentHashMap10 = concurrentHashMap9.get("")) != null && concurrentHashMap10.contains(containerID)) {
                                ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508740pFt>>> concurrentHashMap20 = this.d;
                                if (concurrentHashMap20 != null && (concurrentHashMap11 = concurrentHashMap20.get(domain)) != null && (concurrentHashMap12 = concurrentHashMap11.get("")) != null && (c1508740pFt = concurrentHashMap12.get(containerID)) != null && c1508740pFt.LJ().decrementAndGet() <= 0) {
                                    concurrentHashMap12.remove(containerID);
                                    WeakReference<InterfaceC1508950pGE> weakReferenceLIZ2 = c1508740pFt.LIZ();
                                    if (weakReferenceLIZ2 != null && (interfaceC1508950pGE = weakReferenceLIZ2.get()) != null) {
                                        C1508910pGA.LJII(domain, interfaceC1508950pGE);
                                    }
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1508670pFm.class), null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, "no xBridge inner storage callback", null, 4, null);
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                String domain = params.getDomain();
                String containerID = bridgeContext.getContainerID();
                if (C2401111IsM.LIZIZ.LLLFFI()) {
                    ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMap9 = this.d;
                    if (concurrentHashMap9 != null && (concurrentHashMap5 = concurrentHashMap9.get(domain)) != null && (concurrentHashMap6 = concurrentHashMap5.get("")) != null && concurrentHashMap6.containsKey(containerID)) {
                        ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMap10 = this.d;
                        if (concurrentHashMap10 != null && (concurrentHashMap7 = concurrentHashMap10.get(domain)) != null && (concurrentHashMap8 = concurrentHashMap7.get("")) != null && (c1508730pFs2 = concurrentHashMap8.get(containerID)) != null && c1508730pFs2.LIZJ.decrementAndGet() <= 0) {
                            concurrentHashMap8.remove(containerID);
                            WeakReference<InterfaceC1509010pGK> weakReference = c1508730pFs2.LIZIZ;
                            if (weakReference != null && (interfaceC1509010pGK2 = weakReference.get()) != null && (iLifeDataBoardServiceLJIIJ2 = LifeDataBoardServiceImpl.LJIIJ()) != null) {
                                iLifeDataBoardServiceLJIIJ2.LJII(domain, interfaceC1509010pGK2);
                            }
                            c1508730pFs2.LIZ();
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1508670pFm.class), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "no xBridge inner storage callback", null, 4, null);
                    return;
                }
                ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMap11 = this.d;
                if (concurrentHashMap11 != null && (concurrentHashMap = concurrentHashMap11.get(domain)) != null && (concurrentHashMap2 = concurrentHashMap.get("")) != null && concurrentHashMap2.contains(containerID)) {
                    ConcurrentHashMap<String, ConcurrentHashMap<String, ConcurrentHashMap<String, C1508730pFs>>> concurrentHashMap12 = this.d;
                    if (concurrentHashMap12 != null && (concurrentHashMap3 = concurrentHashMap12.get(domain)) != null && (concurrentHashMap4 = concurrentHashMap3.get("")) != null && (c1508730pFs = concurrentHashMap4.get(containerID)) != null && c1508730pFs.LIZJ.decrementAndGet() <= 0) {
                        concurrentHashMap4.remove(containerID);
                        WeakReference<InterfaceC1509010pGK> weakReference2 = c1508730pFs.LIZIZ;
                        if (weakReference2 != null && (interfaceC1509010pGK = weakReference2.get()) != null && (iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ()) != null) {
                            iLifeDataBoardServiceLJIIJ.LJII(domain, interfaceC1509010pGK);
                        }
                        c1508730pFs.LIZ();
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1508670pFm.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "no xBridge inner storage callback", null, 4, null);
            }
        };
    }
}
