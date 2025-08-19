package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base.IXElementView;

/* loaded from: classes46.dex */
public interface IXelementFactory<T extends IXElementView<? extends IViewController, ? extends IViewListener>> {
    T create(Context context);
}
