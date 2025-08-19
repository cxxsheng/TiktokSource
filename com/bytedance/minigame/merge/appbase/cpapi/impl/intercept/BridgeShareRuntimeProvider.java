package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import X.C484670Iso;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BridgeShareRuntimeProvider {
    public static final BridgeShareRuntimeProvider INSTANCE = new BridgeShareRuntimeProvider();
    public static BufferArrayBridgeShareRuntimeProvider arrayBridgeShareRuntimeProvider;
    public static CommonBridgeShareRuntimeProvider commonBridgeShareRuntimeProvider;

    @JvmStatic
    public static final synchronized BufferArrayBridgeShareRuntimeProvider getBufferArrayProvider(C484670Iso appContext) {
        BufferArrayBridgeShareRuntimeProvider bufferArrayBridgeShareRuntimeProvider;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (arrayBridgeShareRuntimeProvider == null) {
            arrayBridgeShareRuntimeProvider = new BufferArrayBridgeShareRuntimeProvider(appContext);
        }
        bufferArrayBridgeShareRuntimeProvider = arrayBridgeShareRuntimeProvider;
        Intrinsics.checkNotNull(bufferArrayBridgeShareRuntimeProvider);
        return bufferArrayBridgeShareRuntimeProvider;
    }

    @JvmStatic
    public static final synchronized CommonBridgeShareRuntimeProvider getCommonProvider(C484670Iso appContext) {
        CommonBridgeShareRuntimeProvider commonBridgeShareRuntimeProvider2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (commonBridgeShareRuntimeProvider == null) {
            commonBridgeShareRuntimeProvider = new CommonBridgeShareRuntimeProvider(appContext);
        }
        commonBridgeShareRuntimeProvider2 = commonBridgeShareRuntimeProvider;
        Intrinsics.checkNotNull(commonBridgeShareRuntimeProvider2);
        return commonBridgeShareRuntimeProvider2;
    }
}
