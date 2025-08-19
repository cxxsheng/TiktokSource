package com.bytedance.xbridge.cn.gen;

import X.AbstractC1321960kOd;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_setSleepMaskRemindLater {
    public static IDLXBridgeMethod create() {
        return new AbstractC1321960kOd() { // from class: X.0kOW
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1321970kOe params = (InterfaceC1321970kOe) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Number minute = params.getMinute();
                AntiAddictionNoticeComponent.a.getClass();
                C1316870kGQ c1316870kGQ = AntiAddictionNoticeComponent.i.LJII;
                int iIntValue = minute.intValue();
                c1316870kGQ.getClass();
                C855730Xaq.LIZJ.LIZLLL(iIntValue, c1316870kGQ.LIZLLL);
                BaseUserMaskLayout baseUserMaskLayout = C1316620kG1.LIZ;
                if (baseUserMaskLayout != null && baseUserMaskLayout.getCurrentModel().LJ.LIZ) {
                    baseUserMaskLayout.LJIIIZ();
                }
                BaseUserMaskLayout baseUserMaskLayout2 = C1316620kG1.LIZIZ;
                if (baseUserMaskLayout2 != null && baseUserMaskLayout2.getCurrentModel().LJ.LIZ) {
                    baseUserMaskLayout2.LJIIIZ();
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1321980kOf.class), null, 2, null);
            }
        };
    }
}
