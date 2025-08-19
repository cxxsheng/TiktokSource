package com.ss.android.ugc.aweme.scheduler;

import X.C501460Jen;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.ALambdaS849S0100000_18;

/* loaded from: classes11.dex */
public final class PublishLifecycleRegistry implements LifecycleOwner {
    public final LifecycleRegistry a;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a;
    }

    public PublishLifecycleRegistry() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        C501460Jen.LIZ(new ALambdaS849S0100000_18(lifecycleRegistry, 35));
        this.a = lifecycleRegistry;
    }
}
