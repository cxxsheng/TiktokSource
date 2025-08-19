package com.bytedance.xbridge.cn.gen;

import X.AbstractC1322140kOv;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_getAddictionInfoCache {
    public static IDLXBridgeMethod create() {
        return new AbstractC1322140kOv() { // from class: X.0kOu
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                AntiAddictionNoticeComponent.a.getClass();
                String string = C1317600kHb.LJJJJJ.getString(AntiAddictionNoticeComponent.i.LIZLLL.LJJIIJZLJL, null);
                InterfaceC1322150kOw interfaceC1322150kOw = (InterfaceC1322150kOw) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1322150kOw.class);
                if (string == null) {
                    string = "";
                }
                interfaceC1322150kOw.setAddictionInfo(string);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1322150kOw, null, 2, null);
            }
        };
    }
}
