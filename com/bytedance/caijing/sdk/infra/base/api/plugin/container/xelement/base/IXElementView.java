package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base;

import android.view.View;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base.IViewController;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base.IViewListener;

/* loaded from: classes46.dex */
public interface IXElementView<T extends IViewController, R extends IViewListener> {
    void bindListener(R r);

    T getController();

    View getView();
}
