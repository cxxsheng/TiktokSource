package com.ss.android.ugc.aweme.im.sdk.components.common;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;

/* loaded from: classes31.dex */
public abstract class ViewComponent<T extends View> extends VisibleComponent {
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent, X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final T LJIJI() {
        return (T) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent
    public final void LJIJ(int i) {
        View viewLJIJI = LJIJI();
        if (viewLJIJI != null) {
            viewLJIJI.setVisibility(i);
        }
    }

    public ViewComponent(T t2) {
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(t2, this, (ViewComponent<ViewComponent<T>>) 94));
    }
}
