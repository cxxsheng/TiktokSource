package com.ss.android.ugc.aweme;

import X.C15B9;
import com.ss.android.ugc.aweme.live.ILiveFragmentLifecycleAdDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public final class LiveFragmentLifecycleAdDelegate implements ILiveFragmentLifecycleAdDelegate {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(59));

    public static LiveFragmentLifecycleAdDelegate LIZ() {
        return new LiveFragmentLifecycleAdDelegate();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveFragmentLifecycleAdDelegate
    public final C15B9 getLiveRoomFragmentAdDelegate() {
        return (C15B9) this.LIZ.getValue();
    }
}
