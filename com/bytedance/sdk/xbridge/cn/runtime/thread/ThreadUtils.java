package com.bytedance.sdk.xbridge.cn.runtime.thread;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class ThreadUtils {
    public static final ThreadUtils LIZ = new ThreadUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(135));

    public static final Handler LIZ() {
        return (Handler) LIZIZ.getValue();
    }
}
