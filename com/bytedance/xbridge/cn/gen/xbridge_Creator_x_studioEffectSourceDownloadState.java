package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge_Creator_x_studioEffectSourceDownloadState {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0m8M
            public final String a = "x.studioEffectSourceDownloadState";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            public final void LIZ(int i, XBridgeMethod.Callback callback, String str) {
                onSuccess(callback, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("effectID", str), TuplesKt.to("result", Integer.valueOf(i))), "success");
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
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "DynamicRecordContext not found", null, 8, null);
                    return;
                }
                C0GU1 c0gu1 = (C0GU1) contextProviderFactory.provideInstance(C0GU1.class);
                if (c0gu1 == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "IEffectPlatform not found", null, 8, null);
                    return;
                }
                String string = params.getString("effectID");
                if (!dynamicRecordContext.g.LIZIZ(string)) {
                    LIZ(0, callback, string);
                    return;
                }
                Effect effectLIZ = dynamicRecordContext.g.LIZ(string);
                if (effectLIZ == null) {
                    LIZ(0, callback, string);
                    return;
                }
                List<String> children = effectLIZ.getChildren();
                if (children != null && !children.isEmpty()) {
                    List<String> children2 = effectLIZ.getChildren();
                    Intrinsics.checkNotNull(children2);
                    String str = children2.get(0);
                    if (!dynamicRecordContext.g.LIZIZ(str)) {
                        LIZ(0, callback, string);
                        return;
                    }
                    Effect effectLIZ2 = dynamicRecordContext.g.LIZ(str);
                    if (c0gu1.LJIJI(effectLIZ2)) {
                        LIZ(1, callback, string);
                        return;
                    } else if (c0gu1.LJJIIJ(effectLIZ2)) {
                        LIZ(2, callback, string);
                        return;
                    } else {
                        LIZ(0, callback, string);
                        return;
                    }
                }
                LIZ(0, callback, string);
            }
        };
    }
}
