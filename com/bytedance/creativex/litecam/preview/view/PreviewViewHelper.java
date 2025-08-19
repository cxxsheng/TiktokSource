package com.bytedance.creativex.litecam.preview.view;

import X.C1099204Bn;
import X.C1773870w9W;
import X.InterfaceC1765840vwZ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class PreviewViewHelper {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final InterfaceC1765840vwZ LIZJ;
    public Function0<Boolean> LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final ImageView LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;

    public final C1099204Bn LIZIZ() {
        return (C1099204Bn) this.LJFF.getValue();
    }

    public final AnimatorSet LIZ(final View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.5f);
        objectAnimatorOfFloat2.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.5f, 0.5f);
        objectAnimatorOfFloat3.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.5f, 0.0f);
        objectAnimatorOfFloat4.setDuration(500L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: com.bytedance.creativex.litecam.preview.view.PreviewViewHelper$getAlphaDisappearAnimation$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this.a, view, 24));
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        return animatorSet;
    }

    public PreviewViewHelper(Context context, C1773870w9W rootView, InterfaceC1765840vwZ cameraController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        this.LIZ = context;
        this.LIZIZ = rootView;
        this.LIZJ = cameraController;
        this.LIZLLL = AFLambdaS333S0000000_35.get$arr$(54);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 179));
        this.LJI = new ImageView(context);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 178));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 180));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 181));
    }
}
