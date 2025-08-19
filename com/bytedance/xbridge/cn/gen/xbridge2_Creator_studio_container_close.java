package com.bytedance.xbridge.cn.gen;

import X.AbstractC1388560m83;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApiImpl;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApi;
import com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketApiImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_studio_container_close {
    public static IDLXBridgeMethod create() {
        return new AbstractC1388560m83() { // from class: X.0m82
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1388590m86 params = (InterfaceC1388590m86) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    C1G59.LIZLLL(C530450KkS.LIZIZ, "StudioContainerClose", "ContextProviderFactory not found");
                    return;
                }
                if (Intrinsics.areEqual(params.getParams(), "red_packet")) {
                    EditRedPacketApi editRedPacketApi = (EditRedPacketApi) contextProviderFactory.provideInstance(EditRedPacketApi.class);
                    if (editRedPacketApi == null) {
                        EditRedPacketApi editRedPacketApiLIZIZ = EditRedPacketApiImpl.LIZIZ();
                        if (editRedPacketApiLIZIZ.pi()) {
                            editRedPacketApi = editRedPacketApiLIZIZ;
                        }
                    }
                    InfiniRedPacketApi infiniRedPacketApi = (InfiniRedPacketApi) contextProviderFactory.provideInstance(InfiniRedPacketApi.class);
                    if (infiniRedPacketApi == null) {
                        InfiniRedPacketApi infiniRedPacketApiLIZIZ = InfiniRedPacketApiImpl.LIZIZ();
                        if (infiniRedPacketApiLIZIZ.pi()) {
                            infiniRedPacketApi = infiniRedPacketApiLIZIZ;
                        }
                    }
                    if (editRedPacketApi == null) {
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        C1G59.LIZLLL(c1776250wDM, this.a, "EditRedPacketApi not found");
                        if (infiniRedPacketApi == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "EditRedPacketApi not found", null, 4, null);
                            C1G59.LIZLLL(c1776250wDM, this.a, "InfiniRedPacketApi not found");
                            return;
                        }
                        infiniRedPacketApi.ze();
                    } else {
                        editRedPacketApi.ze();
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1388600m87.class), null, 2, null);
                    return;
                }
                InterfaceC1388640m8B interfaceC1388640m8B = (InterfaceC1388640m8B) contextProviderFactory.provideInstance(InterfaceC1388640m8B.class);
                if (interfaceC1388640m8B == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "RecordControlApi not found", null, 4, null);
                    C1G59.LIZLLL(C530450KkS.LIZIZ, "StudioContainerClose", "RecordControlApi not found");
                    return;
                }
                String params2 = params.getParams();
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(interfaceC1388640m8B);
                sb.append(" deal hybrid view close, params: ");
                sb.append(params2);
                C1G59.LIZLLL(c530450KkS, "StudioContainerClose", StringBuilderCache.release(sb));
                interfaceC1388640m8B.LIZ();
            }
        };
    }
}
