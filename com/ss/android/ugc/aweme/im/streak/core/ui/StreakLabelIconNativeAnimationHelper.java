package com.ss.android.ugc.aweme.im.streak.core.ui;

import X.C0FXG;
import X.C1749990vX0;
import X.C20551915Ni;
import X.ViewOnLayoutChangeListenerC20552615Np;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelIconNativeAnimationHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class StreakLabelIconNativeAnimationHelper extends C20551915Ni {
    public final ImageView b;
    public final Lazy c;
    public final Lazy d;
    public AnimatorSet e;
    public final ViewOnLayoutChangeListenerC20552615Np f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C20551915Ni
    public final void onDestroy() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.15Np] */
    public StreakLabelIconNativeAnimationHelper(ImageView imageView) {
        LifecycleOwner lifecycleOwnerLIZJ;
        Context context;
        if (imageView != null && (context = imageView.getContext()) != null) {
            lifecycleOwnerLIZJ = C0FXG.LIZJ(context);
        } else {
            lifecycleOwnerLIZJ = null;
        }
        super(lifecycleOwnerLIZJ);
        this.b = imageView;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(336));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(BuildConfig.VERSION_CODE));
        this.f = new View.OnLayoutChangeListener() { // from class: X.15Np
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                StreakLabelIconNativeAnimationHelper streakLabelIconNativeAnimationHelper = this.a;
                Intrinsics.checkNotNull(view);
                streakLabelIconNativeAnimationHelper.getClass();
                StreakLabelIconNativeAnimationHelper.LIZ(view);
            }
        };
    }

    public static void LIZ(View view) {
        view.setPivotX(C1749990vX0.LIZIZ(Integer.valueOf(view.getWidth())) * 0.5f);
        view.setPivotY(C1749990vX0.LIZIZ(Integer.valueOf(view.getHeight())) * 0.8715f);
    }
}
