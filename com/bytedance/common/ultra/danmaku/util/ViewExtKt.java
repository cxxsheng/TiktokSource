package com.bytedance.common.ultra.danmaku.util;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ViewExtKt {
    public static final boolean getContainerVisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            while (view2 != null) {
                if (view2.getVisibility() != 0) {
                    return false;
                }
                Object parent2 = view2.getParent();
                if (parent2 instanceof View) {
                    view2 = (View) parent2;
                } else {
                    return true;
                }
            }
            return true;
        }
        return true;
    }
}
