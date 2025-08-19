package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492480opf;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_clearRecordData {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492480opf() { // from class: X.0ou4
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                C0R1H c0r1h = (C0R1H) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (c0r1h == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "CameraApiComponent not found", null, 4, null);
                    return;
                }
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) contextProviderFactory.provideInstance(InterfaceC692890Qzs.class);
                if (interfaceC692890Qzs == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "RecordControlApi not found", null, 4, null);
                    return;
                }
                interfaceC692890Qzs.h01(true);
                Workspace workspace = c0r1h.vD0().j;
                if (workspace != null) {
                    workspace.a.Oo();
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1492500oph.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Workspace is null", null, 4, null);
                }
            }
        };
    }
}
