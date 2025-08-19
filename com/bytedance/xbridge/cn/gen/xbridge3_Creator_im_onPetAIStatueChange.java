package com.bytedance.xbridge.cn.gen;

import X.AbstractC530290KkC;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_im_onPetAIStatueChange {
    public static IDLXBridgeMethod create() {
        return new AbstractC530290KkC() { // from class: X.0KkA
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                final InterfaceC530300KkD params = (InterfaceC530300KkD) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC530310KkE.class), null, 2, null);
                if (C1846380y2T.LIZIZ.LIZIZ().LIZJ()) {
                    PetAIServiceImpl.LIZ.getClass();
                    MemoryManagerImpl memoryManagerImplLJII = PetAIServiceImpl.LJII();
                    String conShortId = params.getConShortId();
                    if (conShortId != null) {
                        long jLJ = C522410KUa.LJ(conShortId);
                        Boolean boolValueOf = Boolean.valueOf(params.isOpen());
                        Boolean boolValueOf2 = Boolean.valueOf(params.isOpenMemory());
                        Boolean boolValueOf3 = Boolean.valueOf(params.getFeatureEnable());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("jsb-");
                        sb.append(params.getScene());
                        memoryManagerImplLJII.LJJIJL(jLJ, boolValueOf, boolValueOf2, boolValueOf3, StringBuilderCache.release(sb));
                    }
                    if (Intrinsics.areEqual(params.getScene(), "change")) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ImOnPetAIStatueChangeMethodIDL_handle");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0KkB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.getConId());
                                if (conversationLJII != null) {
                                    C530270KkA c530270KkA = this;
                                    InterfaceC530300KkD interfaceC530300KkD = params;
                                    c530270KkA.getClass();
                                    if (interfaceC530300KkD.isOpen()) {
                                        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
                                        IMLog2.LJIIJ(iMModuleTag, "wwwww has bot jsb", null);
                                        C1854630yFm.LIZ(conversationLJII, true);
                                        if (!ConversationExtKt.LJLJLJ(conversationLJII)) {
                                            IMLog2.LJIIJ(iMModuleTag, "wwwww add bot failed, pull conversation", null);
                                            C1723450uqC.LIZ().LJJ(C522410KUa.LJ(interfaceC530300KkD.getConShortId()), null, interfaceC530300KkD.getConId());
                                            return;
                                        }
                                        return;
                                    }
                                    if (interfaceC530300KkD.isOpen()) {
                                        return;
                                    }
                                    IMModuleTag iMModuleTag2 = IMModuleTag.PETAI;
                                    IMLog2.LJIIJ(iMModuleTag2, "wwwww no bot jsb", null);
                                    C1854630yFm.LIZ(conversationLJII, false);
                                    if (!ConversationExtKt.LJLJLJ(conversationLJII)) {
                                        return;
                                    }
                                    IMLog2.LJIIJ(iMModuleTag2, "wwwww remove bot failed, pull conversation", null);
                                    C1723450uqC.LIZ().LJJ(C522410KUa.LJ(interfaceC530300KkD.getConShortId()), null, interfaceC530300KkD.getConId());
                                }
                            }
                        }, C174400ex.LIZ);
                    }
                }
            }
        };
    }
}
