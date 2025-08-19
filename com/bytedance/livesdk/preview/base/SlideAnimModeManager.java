package com.bytedance.livesdk.preview.base;

import Y.AConsumerS109S0100000_22;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SlideAnimModeManager {
    public final View LIZ;
    public final Disposable LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final void LIZ() {
        ((ValueAnimator) this.LIZJ.getValue()).cancel();
        ((ValueAnimator) this.LIZLLL.getValue()).cancel();
        this.LIZ.setAlpha(1.0f);
    }

    public SlideAnimModeManager(View animView, VHPreviewContext previewContext) {
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.LIZ = animView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 471));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 472));
        this.LIZIZ = previewContext.getVhEvent().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 270), 119));
    }
}
