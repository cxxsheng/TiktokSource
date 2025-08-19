package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("AnrThreadPriortyOpt")
/* loaded from: classes48.dex */
public final class AnrThreadPriorityOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS349S0000000_51.get$arr$(172));

    @Group(isDefault = true, value = "默认")
    public static final ThreadPriortyWhiteListConfig LIZIZ = new ThreadPriortyWhiteListConfig();
}
