package com.tt.miniapp.jsbridge;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class NativeMessagePortSwitch {
    public static final NativeMessagePortSwitch INSTANCE = new NativeMessagePortSwitch();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(546));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
