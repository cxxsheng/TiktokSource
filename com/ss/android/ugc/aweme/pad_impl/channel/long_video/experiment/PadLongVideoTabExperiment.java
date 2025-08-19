package com.ss.android.ugc.aweme.pad_impl.channel.long_video.experiment;

import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class PadLongVideoTabExperiment {
    public static boolean LIZ;
    public static int LIZIZ = IPadCommonServiceDelegate.INSTANCE.isPad() ? 1 : 0;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(467));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(468));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(469));

    public static boolean LIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }
}
