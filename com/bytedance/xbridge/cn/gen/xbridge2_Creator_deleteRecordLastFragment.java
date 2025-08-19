package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124050fFQ;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_deleteRecordLastFragment {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124050fFQ() { // from class: X.0fFj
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
                C706090Rg4 c706090Rg4 = (C706090Rg4) contextProviderFactory.provideInstance(C706090Rg4.class);
                if (c706090Rg4 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "RecordController not found", null, 4, null);
                    return;
                }
                ((C705360Ret) c706090Rg4.LIZIZ.Ep()).LJIIZILJ.removeLastSegment();
                File file = (File) CollectionsKt__MutableCollectionsKt.removeLastOrNull(C706130Rg8.LIZ);
                if (file != null) {
                    FileUtils.LJIJI(file.getAbsolutePath());
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1124070fFS.class), null, 2, null);
            }
        };
    }
}
