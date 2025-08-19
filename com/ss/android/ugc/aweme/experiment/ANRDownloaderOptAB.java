package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("ANRDownloaderOptAB")
/* loaded from: classes35.dex */
public final class ANRDownloaderOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS337S0000000_39.get$arr$(474));

    @Group(isDefault = true, value = "默认")
    public static final DownloaderConfig LIZIZ = new DownloaderConfig();
}
