package com.bytedance.xbridge.cn.gen;

import X.C16WF;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_set_live_float_window_bottom_margin {
    public static IDLXBridgeMethod create() {
        return new C16WF() { // from class: X.16WD
            /* JADX WARN: Type inference failed for: r1v4, types: [X.16WE, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
                C16WG params = (C16WG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new C16WF() { // from class: X.16WE
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(C16WG params2, CompletionBlock<C16WH> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            C16WH c16wh = (C16WH) XBridgeKTXKt.createXModel(C16WH.class);
                            if (HostServiceUtilsKt.LJJLIIIJILLIZJL().isFloatWindowShowing()) {
                                C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                                Number bottomMargin = params2.getBottomMargin();
                                Intrinsics.checkNotNull(bottomMargin, "null cannot be cast to non-null type kotlin.Int");
                                c16m8LJJLIIIJILLIZJL.setFloatWindowBottomMargin(((Integer) bottomMargin).intValue());
                                c16wh.setSuccess(Boolean.TRUE);
                            } else {
                                c16wh.setSuccess(Boolean.FALSE);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, c16wh, null, 2, null);
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                C16WH c16wh = (C16WH) XBridgeKTXKt.createXModel(C16WH.class);
                if (FloatWindowHelper.LIZJ()) {
                    Number bottomMargin = params.getBottomMargin();
                    Intrinsics.checkNotNull(bottomMargin, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) bottomMargin).intValue();
                    if (FloatWindowHelper.LIZIZ() && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
                        iLiveVideoFloatWindowService.setFloatWindowBottomMargin(iIntValue);
                    }
                    c16wh.setSuccess(Boolean.TRUE);
                } else {
                    c16wh.setSuccess(Boolean.FALSE);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, c16wh, null, 2, null);
            }
        };
    }
}
