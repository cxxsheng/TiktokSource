package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge_Creator_x_studioApplyLocalEffect {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ou0
            public final String a = "x.studioApplyLocalEffect";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                String strLIZIZ;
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
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "DynamicRecordContext not found", null, 8, null);
                    return;
                }
                Effect effect = dynamicRecordContext.b;
                if (effect == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "currentEffect is null", null, 8, null);
                    return;
                }
                String str = dynamicRecordContext.c;
                if (str != null && (strLIZIZ = StickerBindMusicKeva.LIZIZ(str)) != null) {
                    c0r1h.l0().getMediaController().LJJLIIIJLJLI(0L, 0L, strLIZIZ, true);
                    c0r1h.l0().getMediaController().enableAudio(true);
                }
                if (C0RQX.LJJIJIL(effect, "camera_front") && c0r1h.getCameraFacing() != 1) {
                    C685620Qo9 c685620Qo9LIZ = C685620Qo9.LIZ();
                    Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZ, "toFront(...)");
                    c0r1h.Db1(c685620Qo9LIZ, C1496380ovx.LIZ("bpea-camera_tools_record_sticker_switch_to_front"), null);
                } else if (C0RQX.LJJIJIL(effect, "camera_back") && c0r1h.getCameraFacing() != 0) {
                    C685620Qo9 c685620Qo9LIZIZ = C685620Qo9.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZIZ, "toRear(...)");
                    c0r1h.Db1(c685620Qo9LIZIZ, C1496380ovx.LIZ("bpea-camera_tools_record_sticker_switch_to_back"), null);
                }
                interfaceC697230RGk.De().LIZJ(effect, false);
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
