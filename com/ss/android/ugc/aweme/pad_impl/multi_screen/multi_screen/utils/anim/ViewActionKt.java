package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim;

import X.C0ZP2;
import android.view.View;
import kotlin.jvm.internal.ALambdaS108S0101000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class ViewActionKt {
    public static final C0ZP2 LIZIZ(View view) {
        if (view == null) {
            return null;
        }
        return new C0ZP2(view, new ALambdaS906S0100000_22(view, 648), new ALambdaS906S0100000_22(view, 649));
    }

    public static final C0ZP2 LIZ(int i, View view) {
        return new C0ZP2(view, new ALambdaS108S0101000_2(view, i, 1), new ALambdaS886S0100000_2(view, 311));
    }
}
