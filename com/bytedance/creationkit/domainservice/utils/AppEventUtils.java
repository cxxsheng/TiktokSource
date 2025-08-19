package com.bytedance.creationkit.domainservice.utils;

import X.InterfaceC281440Atn;
import com.bytedance.creationkit.jni.INPMonitor;
import com.bytedance.creationkit.jni.NPMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AppEventUtils {
    public static InterfaceC281440Atn LIZ;
    public static final Lazy LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(312));
        LIZIZ = lazy;
        NPMonitor.obtain().addListener((INPMonitor) lazy.getValue());
    }

    @JvmStatic
    public static final void LIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC281440Atn interfaceC281440Atn = LIZ;
        if (interfaceC281440Atn != null) {
            interfaceC281440Atn.onEventV3(eventName, map);
        }
    }
}
