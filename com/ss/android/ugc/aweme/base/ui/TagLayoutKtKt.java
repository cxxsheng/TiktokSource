package com.ss.android.ugc.aweme.base.ui;

import X.C0WJ0;
import android.view.ViewGroup;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class TagLayoutKtKt {
    public static final boolean LIZ(TagLayout tagLayout) {
        ViewGroup viewGroupLIZIZ;
        Intrinsics.checkNotNullParameter(tagLayout, "<this>");
        if (tagLayout.getVisibility() != 0 || (viewGroupLIZIZ = C0WJ0.LIZIZ(tagLayout)) == null || viewGroupLIZIZ.getVisibility() != 0 || tagLayout.getChildCount() == 0) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0WJ0.LIZ(tagLayout, new ALambdaS904S0100000_20(booleanRef, 97));
        return booleanRef.element;
    }
}
