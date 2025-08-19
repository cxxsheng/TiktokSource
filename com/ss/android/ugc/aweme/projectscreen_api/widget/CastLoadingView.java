package com.ss.android.ugc.aweme.projectscreen_api.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CastLoadingView implements ICastLoadingView {
    public final Context a;
    public final Lazy b;

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final View getView() {
        return (View) this.b.getValue();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final boolean isAnimating() {
        return ((DoubleColorBallAnimationView) this.b.getValue()).isAnimating();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final void startAnimation() {
        ((DoubleColorBallAnimationView) this.b.getValue()).startAnimate();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public final void stopAnimation() {
        ((DoubleColorBallAnimationView) this.b.getValue()).stopAnimate();
    }

    public CastLoadingView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 197));
    }
}
