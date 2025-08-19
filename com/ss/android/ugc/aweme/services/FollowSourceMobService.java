package com.ss.android.ugc.aweme.services;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class FollowSourceMobService {
    public static final FollowSourceMobService INSTANCE = new FollowSourceMobService();
    public static final Lazy proxy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(843));

    public final IFollowSourceMobService getProxy() {
        return (IFollowSourceMobService) proxy$delegate.getValue();
    }
}
