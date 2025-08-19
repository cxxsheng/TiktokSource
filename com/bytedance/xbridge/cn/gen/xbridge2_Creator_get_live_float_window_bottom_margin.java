package com.bytedance.xbridge.cn.gen;

import X.AbstractC20828516Vs;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_get_live_float_window_bottom_margin {
    public static IDLXBridgeMethod create() {
        return new AbstractC20828516Vs() { // from class: X.16Vr
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                float fIntValue;
                InterfaceC20828716Vu params = (InterfaceC20828716Vu) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    AbstractC20828516Vs abstractC20828516Vs = new AbstractC20828516Vs() { // from class: X.16Vq
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC20828716Vu params2, CompletionBlock<InterfaceC20828616Vt> callback2, XBridgePlatformType type2) {
                            float fIntValue2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            InterfaceC20828616Vt interfaceC20828616Vt = (InterfaceC20828616Vt) XBridgeKTXKt.createXModel(InterfaceC20828616Vt.class);
                            if (HostServiceUtilsKt.LJJLIIIJILLIZJL().isFloatWindowShowing()) {
                                Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
                                Integer floatWindowBottomMargin = HostServiceUtilsKt.LJJLIIIJILLIZJL().getFloatWindowBottomMargin();
                                if (floatWindowBottomMargin != null) {
                                    fIntValue2 = floatWindowBottomMargin.intValue();
                                } else {
                                    fIntValue2 = 0.0f;
                                }
                                interfaceC20828616Vt.setBottomMargin(Integer.valueOf(C1878450ysC.LIZJ(applicationContext, fIntValue2)));
                            } else {
                                interfaceC20828616Vt.setBottomMargin(-1);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC20828616Vt, null, 2, null);
                        }
                    };
                    abstractC20828516Vs.setProviderFactory(getContextProviderFactory());
                    abstractC20828516Vs.handle(params, callback, type);
                    return;
                }
                InterfaceC20828616Vt interfaceC20828616Vt = (InterfaceC20828616Vt) XBridgeKTXKt.createXModel(InterfaceC20828616Vt.class);
                if (FloatWindowHelper.LIZJ()) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Integer numLIZ = FloatWindowHelper.LIZ();
                    if (numLIZ != null) {
                        fIntValue = numLIZ.intValue();
                    } else {
                        fIntValue = 0.0f;
                    }
                    interfaceC20828616Vt.setBottomMargin(Integer.valueOf(UIUtils.px2dip(applicationContext, fIntValue)));
                } else {
                    interfaceC20828616Vt.setBottomMargin(-1);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC20828616Vt, null, 2, null);
            }
        };
    }
}
