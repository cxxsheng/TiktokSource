package com.ss.android.ugc.aweme.photo;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class TakePhotoSize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(257));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(256));

    public static int LIZ() {
        if (PhotoMvEnable1080p.LIZ()) {
            return 1080;
        }
        return OpenOptimizeTakePhotoMaxW.OPTION_W;
    }
}
