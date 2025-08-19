package com.ss.android.ugc.aweme.discover.lynx.delegate;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchBulletDataCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(235));

    public static void LIZ(String bulletSessionId) {
        Intrinsics.checkNotNullParameter(bulletSessionId, "bulletSessionId");
        Lazy lazy = LIZ;
        if (((HashMap) lazy.getValue()).containsKey(bulletSessionId)) {
            ((HashMap) lazy.getValue()).remove(bulletSessionId);
        }
    }
}
