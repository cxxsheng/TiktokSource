package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.dynamic.commerce.core.EffectMessageController;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge_Creator_x_studioSetRecordContextForReplay {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ou5
            public final String a = "x.studioSetRecordContextForReplay";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
                    return;
                }
                InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) contextProviderFactory.provideInstance(InterfaceC697230RGk.class);
                if (interfaceC697230RGk == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "StickerCoreApiComponent not found", null, 8, null);
                    return;
                }
                C0R1H c0r1h = (C0R1H) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (c0r1h == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "CameraApiComponent not found", null, 8, null);
                    return;
                }
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) contextProviderFactory.provideInstance(InterfaceC692890Qzs.class);
                if (interfaceC692890Qzs == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "RecordControlApi not found", null, 8, null);
                    return;
                }
                EffectMessageController effectMessageController = (EffectMessageController) contextProviderFactory.provideInstance(EffectMessageController.class);
                if (effectMessageController == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "EffectMessageController not found", null, 8, null);
                    return;
                }
                interfaceC697230RGk.De().LIZIZ();
                Workspace workspace = c0r1h.vD0().j;
                if (workspace != null) {
                    workspace.a.Oo();
                }
                interfaceC692890Qzs.uO(true, false);
                effectMessageController.LJI = -1;
                interfaceC692890Qzs.a81(new C0R50(this.a));
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
