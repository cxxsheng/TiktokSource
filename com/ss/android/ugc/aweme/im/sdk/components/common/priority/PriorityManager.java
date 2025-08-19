package com.ss.android.ugc.aweme.im.sdk.components.common.priority;

import X.InterfaceC205063155u;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PriorityManager {
    public final FragmentActivity LIZ;
    public final InterfaceC205063155u LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public PriorityManager(FragmentActivity activity, InterfaceC205063155u provider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = activity;
        this.LIZIZ = provider;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(397));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(396));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(398));
    }
}
