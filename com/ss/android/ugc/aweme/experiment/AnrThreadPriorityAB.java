package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("AnrThreadPriorityAB")
/* loaded from: classes44.dex */
public final class AnrThreadPriorityAB {

    @Group(isDefault = true, value = "默认")
    public static final AnrThreadPriorityABConfig LIZ = new AnrThreadPriorityABConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS346S0000000_48.get$arr$(96));
}
