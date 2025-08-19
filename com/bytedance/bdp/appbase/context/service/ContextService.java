package com.bytedance.bdp.appbase.context.service;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ContextService<T extends BdpAppContext> implements LifecycleEventObserver {
    public final T appContext;
    public volatile boolean hasInit;

    public void onDestroy() {
    }

    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final T getAppContext() {
        return this.appContext;
    }

    public final void init$bdp_infrastructure_release() {
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        this.appContext.addLifeObserver(this);
    }

    public ContextService(T appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        stateChanged(source, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
            source.getLifecycle().removeObserver(this);
        }
    }
}
