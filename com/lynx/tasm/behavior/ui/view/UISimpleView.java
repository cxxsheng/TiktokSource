package com.lynx.tasm.behavior.ui.view;

import android.content.Context;
import android.view.ViewGroup;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.UIGroup;

/* loaded from: classes46.dex */
public abstract class UISimpleView<T extends ViewGroup> extends UIGroup<T> {
    public UISimpleView(LynxContext lynxContext) {
        this(lynxContext, null);
    }

    public UISimpleView(Context context) {
        this((LynxContext) context);
    }

    public UISimpleView(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
    }
}
