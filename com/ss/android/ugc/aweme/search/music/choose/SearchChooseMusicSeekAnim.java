package com.ss.android.ugc.aweme.search.music.choose;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchChooseMusicSeekAnim {
    public final WeakReference<View> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public SearchChooseMusicSeekAnim(View mSeekBarLayout) {
        Intrinsics.checkNotNullParameter(mSeekBarLayout, "mSeekBarLayout");
        this.LIZ = new WeakReference<>(mSeekBarLayout);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(886));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 643));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 642));
    }
}
