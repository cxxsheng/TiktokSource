package com.bytedance.xbridge.cn.gen;

import X.C0KPS;
import android.view.View;
import com.bytedance.android.marketing.sdk.api.IMarketingBridgeService;
import com.bytedance.android.marketing.sdk.impl.MarketingBridgeServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS633S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_requestECMarketingBridge {
    public static IDLXBridgeMethod create() {
        return new C0KPS() { // from class: X.0KPR
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object objCreateFailure;
                IMarketingBridgeService iMarketingBridgeServiceLIZIZ;
                C0KPT params = (C0KPT) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    objCreateFailure = C539440Kyx.LIZ(getContextProviderFactory());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.hy.br.req13", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Map<String, ? extends Object> map = null;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                View view = (View) objCreateFailure;
                Object params2 = params.getParams();
                if (params2 instanceof Map) {
                    map = (Map) params2;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarketingBridgeService.class, false);
                if (serviceFromMap != null) {
                    iMarketingBridgeServiceLIZIZ = (IMarketingBridgeService) serviceFromMap;
                } else {
                    iMarketingBridgeServiceLIZIZ = MarketingBridgeServiceImpl.LIZIZ();
                }
                if (iMarketingBridgeServiceLIZIZ != null) {
                    iMarketingBridgeServiceLIZIZ.LIZ(params.getAction(), map, view, new ALambdaS633S0200000_12(callback, (CompletionBlock<Object>) this, (C0KPR) 3));
                }
            }
        };
    }
}
