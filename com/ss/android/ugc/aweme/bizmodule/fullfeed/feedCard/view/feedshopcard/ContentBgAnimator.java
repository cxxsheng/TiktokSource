package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard;

import android.view.View;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ContentBgAnimator {
    public final List<View> LIZ;
    public final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public ContentBgAnimator(List<? extends View> mAnimatorViews) {
        Intrinsics.checkNotNullParameter(mAnimatorViews, "mAnimatorViews");
        this.LIZ = mAnimatorViews;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 108));
    }
}
