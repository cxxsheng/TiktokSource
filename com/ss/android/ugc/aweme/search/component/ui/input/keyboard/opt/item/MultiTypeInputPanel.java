package com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.item;

import X.InterfaceC1204880hLn;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class MultiTypeInputPanel implements InterfaceC1204880hLn {
    public final ViewGroup LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1204880hLn
    public final int LIZ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public MultiTypeInputPanel(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(821));
    }
}
