package com.ss.android.ugc.aweme.live.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;

/* loaded from: classes48.dex */
public final class LiveLocalLifeRoomLifecycleOwner implements LifecycleOwner {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 291));

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return LIZ();
    }

    public final LifecycleRegistry LIZ() {
        return (LifecycleRegistry) this.a.getValue();
    }
}
