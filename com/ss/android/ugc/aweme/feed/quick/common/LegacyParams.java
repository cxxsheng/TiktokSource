package com.ss.android.ugc.aweme.feed.quick.common;

import X.InterfaceC773400UFj;
import X.InterfaceC928600aAB;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LegacyParams {
    public View.OnTouchListener LIZ;
    public InterfaceC928600aAB LIZIZ;
    public final HashSet<InterfaceC773400UFj> LIZJ = new HashSet<>();

    public final void LIZ() {
        Iterator<InterfaceC773400UFj> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC773400UFj next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.onDestroyView();
        }
    }

    public final void setIHandlePlay(InterfaceC928600aAB interfaceC928600aAB) {
        this.LIZIZ = interfaceC928600aAB;
    }

    public final void setLongPressLayoutTouchListener(View.OnTouchListener onTouchListener) {
        this.LIZ = onTouchListener;
    }
}
