package com.bytedance.xbridge.cn.gen;

import X.AbstractC1321950kOc;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class xbridge3_Creator_setTimingCloseTotalTime {
    public static IDLXBridgeMethod create() {
        return new AbstractC1321950kOc() { // from class: X.0kOY
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1321930kOa params = (InterfaceC1321930kOa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                long jLongValue = params.getTimingCloseTotalTime().longValue();
                TimingCloseType timingCloseTypeLIZ = C1318930kJk.LIZ(params.getTimingCloseType().intValue());
                if (timingCloseTypeLIZ == TimingCloseType.NOT_OPEN || (timingCloseTypeLIZ != TimingCloseType.PLAY_OVER && jLongValue <= 0)) {
                    TimingCloseManager.LIZ.LIZ(CountDownCancelToken.USER_CANCEL);
                } else {
                    TimingCloseManager.LIZ.LIZJ(jLongValue, timingCloseTypeLIZ, params.getPrePage());
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1322000kOh.class), null, 2, null);
            }
        };
    }
}
