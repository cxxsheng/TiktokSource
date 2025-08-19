package com.bytedance.xbridge.cn.gen;

import X.AbstractC1494560ot1;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_getRecordVideoUrl {
    public static IDLXBridgeMethod create() {
        return new AbstractC1494560ot1() { // from class: X.0ou3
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
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1494570ot2.class);
                String absolutePath = c0r1h.vD0().j.a.uf().getAbsolutePath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file:///");
                sb.append(absolutePath);
                ((InterfaceC1494570ot2) xBaseModelCreateXModel).setVideoUrl(StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
