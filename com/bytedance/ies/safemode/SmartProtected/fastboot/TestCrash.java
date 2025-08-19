package com.bytedance.ies.safemode.SmartProtected.fastboot;

import X.C438260H0j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class TestCrash {
    public static final Lazy<C438260H0j> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(72));

    @JvmStatic
    public static final native void triggerNativeCrash();
}
