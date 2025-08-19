package com.bytedance.xbridge.cn.gen;

import X.AbstractC1494460osr;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.dynamic.cklynx.befview.BEFViewController;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_applyEffect {
    public static IDLXBridgeMethod create() {
        return new AbstractC1494460osr() { // from class: X.0otz
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1494470oss params = (InterfaceC1494470oss) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) contextProviderFactory.provideInstance(InterfaceC697230RGk.class);
                if (interfaceC697230RGk == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "StickerApiComponent not found", null, 4, null);
                    return;
                }
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "DynamicRecordContext not found", null, 4, null);
                    return;
                }
                C0R1H c0r1h = (C0R1H) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (c0r1h == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "CameraApiComponent not found", null, 4, null);
                    return;
                }
                Effect effectLIZ = dynamicRecordContext.g.LIZ(params.getEffectID());
                if (effectLIZ != null) {
                    BEFViewController bEFViewController = (BEFViewController) contextProviderFactory.provideInstance(BEFViewController.class);
                    if (bEFViewController != null) {
                        bEFViewController.LIZJ(effectLIZ);
                    }
                    if (C0RQX.LJJIJIL(effectLIZ, "camera_front") && c0r1h.getCameraFacing() != 1) {
                        C685620Qo9 c685620Qo9LIZ = C685620Qo9.LIZ();
                        Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZ, "toFront(...)");
                        c0r1h.Db1(c685620Qo9LIZ, C1496380ovx.LIZ("bpea-camera_tools_record_sticker_switch_to_front"), null);
                    } else if (C0RQX.LJJIJIL(effectLIZ, "camera_back") && c0r1h.getCameraFacing() != 0) {
                        C685620Qo9 c685620Qo9LIZIZ = C685620Qo9.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZIZ, "toRear(...)");
                        c0r1h.Db1(c685620Qo9LIZIZ, C1496380ovx.LIZ("bpea-camera_tools_record_sticker_switch_to_back"), null);
                    }
                    interfaceC697230RGk.De().LIZJ(effectLIZ, false);
                    dynamicRecordContext.a = params.getEffectID();
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1494480ost.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "effect not downloaded", null, 4, null);
            }
        };
    }
}
