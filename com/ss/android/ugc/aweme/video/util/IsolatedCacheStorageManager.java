package com.ss.android.ugc.aweme.video.util;

import X.C1FMG;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.video.local.LocalVideoUrlModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class IsolatedCacheStorageManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(530));

    public static void LIZ(LocalVideoUrlModel localVideoUrlModel, C1FMG onSuccess) {
        Intrinsics.checkNotNullParameter(localVideoUrlModel, "localVideoUrlModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        AwemeAdRankUtilsKt.LIZJ(new ALambdaS535S0200000_10(localVideoUrlModel, (LocalVideoUrlModel) onSuccess, (Function1<? super String, Unit>) 14));
    }
}
