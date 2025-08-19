package com.bytedance.creativex.mediaimport.repository.internal.main;

import X.C0M9L;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultMaterialRepositoryReleaser implements LifecycleEventObserver, C0M9L {
    public final LifecycleOwner a;
    public final Lazy b;

    @Override // X.C0M9L
    public final void release() {
        if (((List) this.b.getValue()).isEmpty()) {
            return;
        }
        Iterator it = ((List) this.b.getValue()).iterator();
        while (it.hasNext()) {
            ((C0M9L) it.next()).release();
        }
        ((List) this.b.getValue()).clear();
    }

    public DefaultMaterialRepositoryReleaser(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(29));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }
}
