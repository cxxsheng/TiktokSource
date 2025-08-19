package com.bytedance.xbridge.cn.gen;

import X.AbstractC1006520cBr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerSaasExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public class xbridge3_Creator_getLifeTransParentParams {
    public static IDLXBridgeMethod create() {
        return new AbstractC1006520cBr() { // from class: X.0cBp
            /* JADX WARN: Type inference failed for: r0v20, types: [X.0cBq] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                NearbyPageType nearbyPageType;
                String str;
                InterfaceC1006540cBt params = (InterfaceC1006540cBt) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (GrouponContainerSaasExperiment.LIZ()) {
                    new AbstractC1006520cBr() { // from class: X.0cBq
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void handle(IBDXBridgeContext bridgeContext2, InterfaceC1006540cBt params2, CompletionBlock<InterfaceC1006530cBs> callback2) {
                            NearbyPageType nearbyPageType2;
                            String strLJIIIZ;
                            String strLJIIIZ2;
                            String commonTransInfo;
                            Intrinsics.checkNotNullParameter(bridgeContext2, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            try {
                                Integer numValueOf = Integer.valueOf(params2.getPageType().intValue());
                                Map<NearbyPageType, String> map = C0GCK.LIZ;
                                if (numValueOf != null) {
                                    if (numValueOf.intValue() == 1) {
                                        nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                                    } else if (numValueOf.intValue() == 2) {
                                        nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
                                    } else if (numValueOf.intValue() == 0) {
                                        nearbyPageType2 = NearbyPageType.TAB_NEARBY;
                                    }
                                    if (nearbyPageType2 != null) {
                                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1006530cBs.class));
                                        InterfaceC1006530cBs interfaceC1006530cBs = (InterfaceC1006530cBs) xBaseModelCreateXModel;
                                        InterfaceC1006410cBg interfaceC1006410cBg = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                        if (interfaceC1006410cBg != null) {
                                            strLJIIIZ = interfaceC1006410cBg.LJIIIZ();
                                        } else {
                                            strLJIIIZ = null;
                                        }
                                        interfaceC1006530cBs.setDiamondTrackParams(strLJIIIZ);
                                        InterfaceC1006410cBg interfaceC1006410cBg2 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                        if (interfaceC1006410cBg2 != null) {
                                            strLJIIIZ2 = interfaceC1006410cBg2.LJIIIZ();
                                        } else {
                                            strLJIIIZ2 = null;
                                        }
                                        interfaceC1006530cBs.setFeedTrackParams(strLJIIIZ2);
                                        InterfaceC1006410cBg interfaceC1006410cBg3 = (InterfaceC1006410cBg) C1014820cPF.LIZ(InterfaceC1006410cBg.class);
                                        if (interfaceC1006410cBg3 != null) {
                                            commonTransInfo = interfaceC1006410cBg3.getCommonTransInfo();
                                        } else {
                                            commonTransInfo = null;
                                        }
                                        interfaceC1006530cBs.setCommonTransInfo(commonTransInfo);
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback2, (InterfaceC1006530cBs) xBaseModelCreateXModel, null, 2, null);
                                        return;
                                    }
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, -300, "pageType must be 0,1,2", null, 4, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.br.groupon.met.get108", "h", "java/lang/Exception", ProfileManager.VERSION);
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, -1, String.valueOf(e.getMessage()), null, 4, null);
                            }
                        }
                    }.handle(bridgeContext, params, callback);
                    return;
                }
                try {
                    Integer numValueOf = Integer.valueOf(params.getPageType().intValue());
                    Map<String, NearbyPageType> map = C979750bUg.LIZ;
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 1) {
                            nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                        } else if (numValueOf.intValue() == 2) {
                            nearbyPageType = NearbyPageType.PAGE_GROUP_BUY;
                        } else if (numValueOf.intValue() == 0) {
                            nearbyPageType = NearbyPageType.TAB_NEARBY;
                        }
                        if (nearbyPageType != null) {
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1006530cBs.class));
                            InterfaceC1006530cBs interfaceC1006530cBs = (InterfaceC1006530cBs) xBaseModelCreateXModel;
                            interfaceC1006530cBs.setDiamondTrackParams(C989900bl3.LJFF(nearbyPageType));
                            interfaceC1006530cBs.setFeedTrackParams(C989900bl3.LJFF(nearbyPageType));
                            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyPageType);
                            if (c993790brKLJIIL == null || (str = c993790brKLJIIL.LIZLLL) == null) {
                                str = null;
                            }
                            interfaceC1006530cBs.setCommonTransInfo(str);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC1006530cBs) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -300, "pageType must be 0,1,2", null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.bri.get108", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, String.valueOf(e.getMessage()), null, 4, null);
                }
            }
        };
    }
}
