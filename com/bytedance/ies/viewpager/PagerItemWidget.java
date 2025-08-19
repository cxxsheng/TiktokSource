package com.bytedance.ies.viewpager;

import X.InterfaceC673990QPa;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sve_core.PureWidget;

/* loaded from: classes35.dex */
public abstract class PagerItemWidget<P extends InterfaceC673990QPa> extends PureWidget<P> {
    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void uh();

    public PagerItemWidget() {
        super(null);
    }
}
