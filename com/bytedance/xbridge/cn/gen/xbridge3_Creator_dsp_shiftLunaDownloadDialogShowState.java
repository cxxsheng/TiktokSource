package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import defpackage.f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_dsp_shiftLunaDownloadDialogShowState {
    public static IDLXBridgeMethod create() {
        return new f() { // from class: X.0oyB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1497750oyA params = (InterfaceC1497750oyA) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadUtils.LJIJI(params.isShowing());
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1497770oyC.class), null, 2, null);
            }
        };
    }
}
