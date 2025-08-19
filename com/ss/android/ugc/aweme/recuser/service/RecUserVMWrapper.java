package com.ss.android.ugc.aweme.recuser.service;

import X.C104E;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserVMWrapper {
    public final LifecycleOwner LIZ;
    public final LifecycleRegistry LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;

    public final RecUserViewModel LIZIZ() {
        return (RecUserViewModel) this.LIZLLL.getValue();
    }

    public final void LIZ() {
        C104E c104e = LIZIZ().c;
        synchronized (c104e.LIZ) {
            ((ArrayList) c104e.LIZIZ).clear();
        }
        c104e.LJ();
    }

    public final synchronized void LIZJ(boolean z) {
        this.LIZJ = z;
    }

    public RecUserVMWrapper(IRecUserDataPreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = new LifecycleOwner() { // from class: X.104g
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.a.LIZIZ;
            }
        };
        this.LIZIZ = new LifecycleRegistry(this.LIZ);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS563S0200000_38(this, scene, 106));
    }
}
