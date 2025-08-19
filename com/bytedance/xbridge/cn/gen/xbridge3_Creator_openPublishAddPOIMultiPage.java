package com.bytedance.xbridge.cn.gen;

import X.AbstractC1503920p87;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_openPublishAddPOIMultiPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1503920p87() { // from class: X.0p86
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objCreateFailure;
                HashMap map;
                InterfaceC1503930p88 params = (InterfaceC1503930p88) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.getParams() instanceof Map) {
                    Object params2 = params.getParams();
                    if ((params2 instanceof HashMap) && params2 != null) {
                        if (params2 == null) {
                            try {
                                params2 = new HashMap();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.xop", "h", "java/lang/Throwable", ProfileManager.VERSION);
                                params2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(params2);
                            }
                        }
                        Result.m1866constructorimpl(params2);
                        if (Result.m1869exceptionOrNullimpl(params2) != null) {
                            params2 = new HashMap();
                        }
                        HashMap<String, Object> map2 = (HashMap) params2;
                        map2.put("from_jsb", Boolean.TRUE);
                        String spuPageSchema = params.getSpuPageSchema();
                        boolean showSpuTab = params.getShowSpuTab();
                        Object params3 = params.getParams();
                        try {
                            if ((params3 instanceof HashMap) && (map = (HashMap) params3) != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    map2.put((String) entry.getKey(), entry.getValue());
                                }
                                objCreateFailure = Unit.INSTANCE;
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.xb.xop", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        IPoiSearchService iPoiSearchServiceLJII = PoiSearchService.LJII();
                        Activity ownerActivity = bridgeContext.getOwnerActivity();
                        if (iPoiSearchServiceLJII != null) {
                            iPoiSearchServiceLJII.LJFF(ownerActivity, map2, showSpuTab, spuPageSchema);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1503940p89.class), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "参数空或转map发生了异常", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "入参不是map格式", null, 4, null);
            }
        };
    }
}
