package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492700oq1;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.api.back.ISearchBackService;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openSearchBackDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492700oq1() { // from class: X.0oq5
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ISearchBackService iSearchBackService = (ISearchBackService) ServiceManagerExt.getOrNull(ISearchBackService.class);
                if (iSearchBackService != null && iSearchBackService.isNeedShowBackDialog()) {
                    Context context = (Context) provideContext(Context.class);
                    if (context == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "openSearchBackDialog: context is null", null, 4, null);
                        return;
                    } else {
                        iSearchBackService.showBackDialog(context, new ALambdaS915S0100000_31(callback, (CompletionBlock<InterfaceC1492720oq3>) 168));
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "openSearchBackDialog: no need show dialog", null, 4, null);
            }
        };
    }
}
