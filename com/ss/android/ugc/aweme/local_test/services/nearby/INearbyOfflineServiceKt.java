package com.ss.android.ugc.aweme.local_test.services.nearby;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class INearbyOfflineServiceKt {
    public static final Lazy nearbyLocalService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(742));

    public static final INearbyLocalService getNearbyLocalService() {
        return (INearbyLocalService) nearbyLocalService$delegate.getValue();
    }
}
