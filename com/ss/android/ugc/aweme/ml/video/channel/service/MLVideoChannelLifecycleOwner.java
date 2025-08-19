package com.ss.android.ugc.aweme.ml.video.channel.service;

import X.C1690660tzJ;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MLVideoChannelLifecycleOwner implements LifecycleOwner, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final LifecycleRegistry b;
    public boolean c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final void LIZ(boolean z) {
        LJ(new ALambdaS883S0100000_52(this, 154));
    }

    public final void LIZIZ(C1690660tzJ c1690660tzJ) {
        LJ(new ALambdaS883S0100000_52(this, 155));
    }

    public final void LIZLLL(C1690660tzJ c1690660tzJ) {
        LJ(new ALambdaS883S0100000_52(this, 156));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJ(new ALambdaS883S0100000_52(this, 157));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJ(new ALambdaS883S0100000_52(this, 158));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJ(new ALambdaS883S0100000_52(this, 159));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJ(new ALambdaS883S0100000_52(this, BalanceExecutionNormalLow.ID));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJ(new ALambdaS883S0100000_52(this, 161));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJ(new ALambdaS883S0100000_52(this, 162));
    }

    public MLVideoChannelLifecycleOwner(MLVideoChannelFragment parentOwner) {
        Intrinsics.checkNotNullParameter(parentOwner, "parentOwner");
        this.a = parentOwner;
        this.b = new LifecycleRegistry(this);
        this.c = true;
    }

    public final void LJ(Function0<Unit> function0) {
        if (this.b.getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            function0.invoke();
        }
    }
}
