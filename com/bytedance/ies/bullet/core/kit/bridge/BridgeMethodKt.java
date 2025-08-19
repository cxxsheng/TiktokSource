package com.bytedance.ies.bullet.core.kit.bridge;

import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BridgeMethodKt {
    public static final <INPUT, OUTPUT> void actualHandle(IIDLGenericBridgeMethod<INPUT, OUTPUT> iIDLGenericBridgeMethod, Object params, final IIDLGenericBridgeMethod.ICallback<?> callback) {
        Intrinsics.checkNotNullParameter(iIDLGenericBridgeMethod, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IIDLGenericBridgeMethod.ICallback<OUTPUT> iCallback = new IIDLGenericBridgeMethod.ICallback<OUTPUT>() { // from class: X.0p9V
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
            public final void onComplete(OUTPUT output) {
                IIDLGenericBridgeMethod.ICallback<Object> iCallback2 = callback;
                Intrinsics.checkNotNull(output, "null cannot be cast to non-null type kotlin.Any");
                iCallback2.onComplete(output);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
            public final void onError(int i, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                callback.onError(i, message);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
            public final void onError(int i, String message, OUTPUT output) {
                Intrinsics.checkNotNullParameter(message, "message");
                IIDLGenericBridgeMethod.ICallback<Object> iCallback2 = callback;
                Intrinsics.checkNotNull(output, "null cannot be cast to non-null type kotlin.Any");
                iCallback2.onError(i, message, output);
            }
        };
        iIDLGenericBridgeMethod.Qj(iCallback);
        iIDLGenericBridgeMethod.Nz(params, iCallback);
    }
}
