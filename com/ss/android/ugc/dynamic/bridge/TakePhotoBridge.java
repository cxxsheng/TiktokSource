package com.ss.android.ugc.dynamic.bridge;

import X.C0R1H;
import X.C2268221DjV;
import X.InterfaceC1759540vmP;
import X.InterfaceC687550QrG;
import android.graphics.Bitmap;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.HashMap;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TakePhotoBridge extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "x.studioTakeCameraSnap";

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
        C0R1H c0r1h = (C0R1H) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
        if (c0r1h == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "CameraApiComponent not found", null, 8, null);
            return;
        }
        String strLIZIZ = C2268221DjV.LIZ().LJJLIIIJLJLI().LIZJ().LIZ(Bitmap.CompressFormat.PNG, UUID.randomUUID().toString()).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
        c0r1h.l0().getMediaController().LJJ(strLIZIZ, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, Bitmap.CompressFormat.JPEG, new ALambdaS94S1200000_12(this, callback, strLIZIZ, 47), null, new InterfaceC1759540vmP() { // from class: X.0KsJ
            @Override // X.InterfaceC1759540vmP
            public final void LIZ(HashMap<String, String> infoMap) {
                Intrinsics.checkNotNullParameter(infoMap, "infoMap");
            }
        }, false, -1);
    }
}
