package com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager;

import android.content.Context;
import android.widget.Scroller;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class IMHorizontalViewPagerScroller extends Scroller {
    public final int LIZ;
    public final Lazy LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMHorizontalViewPagerScroller(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 700;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager.IMHorizontalViewPagerScroller$manualScrollDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(700 * RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(1.0f, 0.5f), 1.0f));
            }
        });
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (this.LIZJ) {
            super.startScroll(i, i2, i3, i4, this.LIZ);
        } else {
            super.startScroll(i, i2, i3, i4, (int) ((Number) this.LIZIZ.getValue()).floatValue());
        }
    }
}
