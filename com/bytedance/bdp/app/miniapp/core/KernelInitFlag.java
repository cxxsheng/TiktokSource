package com.bytedance.bdp.app.miniapp.core;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class KernelInitFlag {
    public static final KernelInitFlag INSTANCE = new KernelInitFlag();
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @JvmStatic
    public static final boolean LIZ() {
        return LIZ.get();
    }
}
