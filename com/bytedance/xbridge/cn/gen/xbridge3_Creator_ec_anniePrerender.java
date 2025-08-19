package com.bytedance.xbridge.cn.gen;

import X.AbstractC1500290p2G;
import android.app.Activity;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalAnnieOnPrerenderCallback;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_ec_anniePrerender {
    public static IDLXBridgeMethod create() {
        return new AbstractC1500290p2G() { // from class: X.0p2K
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1500320p2J params = (InterfaceC1500320p2J) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null && iExternaHybridService != null) {
                    iExternaHybridService.prerenderAnnieWithSchema(ownerActivity, params.getSchema(), "webcast", (Integer) params.getExpiredTime(), params.getStrategy(), new IExternalAnnieOnPrerenderCallback() { // from class: X.0p2L
                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalAnnieOnPrerenderCallback
                        public final void onSuccess(String schema) throws IllegalAccessException, InstantiationException {
                            Intrinsics.checkNotNullParameter(schema, "schema");
                            try {
                                CompletionBlock<InterfaceC1500300p2H> completionBlock = callback;
                                Object objNewInstance = InterfaceC1500300p2H.class.newInstance();
                                Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) objNewInstance, null, 2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.ECAnniePrerenderMethod$handle$1$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                            }
                        }

                        @Override // com.bytedance.android.ec.adapter.api.browser.IExternalAnnieOnPrerenderCallback
                        public final void onFailed(String schema, String reason) {
                            Intrinsics.checkNotNullParameter(schema, "schema");
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, reason, null, 4, null);
                        }
                    });
                }
            }
        };
    }
}
