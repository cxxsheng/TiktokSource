package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("AnrReasonAB")
/* loaded from: classes48.dex */
public final class AnrReasonAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS349S0000000_51.get$arr$(171));

    @Group(isDefault = true, value = "默认")
    public static final AnrReasonConfig LIZIZ = new AnrReasonConfig();
}
