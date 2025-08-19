package com.bytedance.sdk.xbridge.cn.storage.utils;

import X.InterfaceC525700Kcn;
import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NativeProviderFactory {
    static {
        new NativeProviderFactory();
    }

    @JvmStatic
    public static final InterfaceC525700Kcn LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NativeStorageImpl.LIZJ.LIZ(context.getApplicationContext());
    }

    @JvmStatic
    public static final INativeStorage providerNativeStorage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NativeStorageImpl.LIZJ.LIZ(context.getApplicationContext());
    }
}
