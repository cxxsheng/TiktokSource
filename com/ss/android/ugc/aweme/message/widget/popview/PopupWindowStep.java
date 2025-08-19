package com.ss.android.ugc.aweme.message.widget.popview;

import X.C112J;
import X.C15IS;
import X.C856600XcF;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class PopupWindowStep {
    public WeakReference<C15IS> LIZ;
    public PopupWindowStep LIZIZ;

    public abstract C15IS LIZIZ(C112J c112j, C856600XcF c856600XcF);

    public final void LIZ(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C15IS c15isLIZIZ = LIZIZ(context, wrapper);
        if (c15isLIZIZ != null) {
            c15isLIZIZ.LIZ = new ALambdaS316S0300000_42(this, context, wrapper, 10);
        } else {
            wrapper.LIZJ();
        }
    }
}
