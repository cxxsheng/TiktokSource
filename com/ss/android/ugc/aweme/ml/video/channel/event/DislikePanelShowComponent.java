package com.ss.android.ugc.aweme.ml.video.channel.event;

import X.C1B6Z;
import X.C1B7M;
import X.C1I11;
import X.C2200971AyK;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class DislikePanelShowComponent extends C1B6Z {
    public final int b;
    public final String c;
    public Observer<C1I11> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikePanelShowComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = "outer_long_press";
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C2200971AyK.class), new ALambdaS930S0100000_46(this, 611));
    }
}
