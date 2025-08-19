package com.ss.android.ugc.asve.recorder.view;

import X.C0RAN;
import X.C0RAV;
import X.C1099304Bo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.BuiltInCameraFunctionImpl;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.builtin.IBuiltInCameraFunctionApi;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class CameraViewHelper {
    public final Context LIZ;
    public final C0RAN LIZIZ;
    public final IBuiltInCameraFunctionApi LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final ImageView LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final Lazy LJIILL;

    public final C1099304Bo LIZIZ() {
        return (C1099304Bo) this.LJI.getValue();
    }

    public final C0RAV LIZJ() {
        return (C0RAV) this.LJIILL.getValue();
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
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.asve.recorder.view.CameraViewHelper$getAlphaDisappearAnimation$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS541S0200000_16(this.a, view, 7));
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        return animatorSet;
    }

    public CameraViewHelper(AppCompatActivity context, C0RAN rootView, BuiltInCameraFunctionImpl builtinApi, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(builtinApi, "builtinApi");
        this.LIZ = context;
        this.LIZIZ = rootView;
        this.LIZJ = builtinApi;
        this.LIZLLL = i;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 79));
        this.LJII = new ImageView(context);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 78));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 80));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 81));
        this.LJIILJJIL = true;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 84));
        Lazy lazy = SCreationConfig.LIZ;
        if (!((Boolean) SCreationConfig.LJJIII.getValue()).booleanValue()) {
            LIZIZ();
        }
    }
}
