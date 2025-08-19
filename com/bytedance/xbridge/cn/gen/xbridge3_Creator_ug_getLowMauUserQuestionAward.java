package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.ug.expore.lowmau.LowMauQuestionAwardManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.t1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_getLowMauUserQuestionAward {
    public static IDLXBridgeMethod create() {
        return new t1() { // from class: X.0fCV
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1122250fCW params = (InterfaceC1122250fCW) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LowMauQuestionAwardManager lowMauQuestionAwardManager = LowMauQuestionAwardManager.LIZ;
                String token = params.getToken();
                String itemId = params.getItemId();
                String ugId = params.getUgId();
                String taskId = params.getTaskId();
                InterfaceC1122220fCT<C1122210fCS> interfaceC1122220fCT = new InterfaceC1122220fCT<C1122210fCS>() { // from class: X.0fCU
                    @Override // X.InterfaceC1122220fCT
                    public final void LIZ(C1122210fCS data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        InterfaceC1122260fCX interfaceC1122260fCX = (InterfaceC1122260fCX) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1122260fCX.class);
                        interfaceC1122260fCX.setTitle(data.LIZIZ());
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1122260fCX, null, 2, null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onSuccess ");
                        sb.append(data);
                        CrashlyticsWrapper.log(4, "GetLowMauUserQuestionAwardMethod", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1122220fCT
                    public final void onFailed(String reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFailed ");
                        sb.append(reason);
                        CrashlyticsWrapper.log(4, "GetLowMauUserQuestionAwardMethod", StringBuilderCache.release(sb));
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, reason, null, 4, null);
                    }
                };
                lowMauQuestionAwardManager.getClass();
                LowMauQuestionAwardManager.LIZ(token, itemId, ugId, taskId, interfaceC1122220fCT);
            }
        };
    }
}
