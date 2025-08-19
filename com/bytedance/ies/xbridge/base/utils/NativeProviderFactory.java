package com.bytedance.ies.xbridge.base.utils;

import android.content.Context;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.bytedance.ies.xbridge.base.utils.NativeStorageImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NativeProviderFactory {
    public static final NativeProviderFactory INSTANCE = new NativeProviderFactory();

    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Object] */
    @JvmStatic
    public static final INativeStorage providerNativeStorage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NativeStorageImpl.Companion companion = NativeStorageImpl.LIZIZ;
        Object obj = companion.LIZIZ;
        if (obj == null) {
            synchronized (companion) {
                Object obj2 = companion.LIZIZ;
                obj = obj2;
                if (obj2 == null) {
                    Function1<? super A, ? extends T> function1 = companion.LIZ;
                    Intrinsics.checkNotNull(function1);
                    ?? Invoke = function1.invoke(context);
                    companion.LIZIZ = Invoke;
                    companion.LIZ = null;
                    obj = Invoke;
                }
            }
        }
        return (INativeStorage) obj;
    }
}
