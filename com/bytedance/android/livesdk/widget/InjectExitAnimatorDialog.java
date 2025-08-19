package com.bytedance.android.livesdk.widget;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class InjectExitAnimatorDialog extends AppCompatDialog {
    public Animator exitAnimator;
    public View targetExitAnimationView;

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.exitAnimator;
        if (animator != null) {
            animator.removeAllListeners();
        }
        Animator animator2 = this.exitAnimator;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.exitAnimator = null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Animator animator = this.exitAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                return;
            }
            Animator animator2 = this.exitAnimator;
            if (animator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.1FWy
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.targetExitAnimationView;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        super/*android.app.Dialog*/.cancel();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.targetExitAnimationView;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        super/*android.app.Dialog*/.cancel();
                    }
                });
            }
            Animator animator3 = this.exitAnimator;
            if (animator3 != null) {
                animator3.start();
                return;
            }
            return;
        }
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Animator animator = this.exitAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                return;
            }
            Animator animator2 = this.exitAnimator;
            if (animator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.1FWz
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.targetExitAnimationView;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.targetExitAnimationView;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        super/*androidx.appcompat.app.AppCompatDialog*/.dismiss();
                    }
                });
            }
            Animator animator3 = this.exitAnimator;
            if (animator3 != null) {
                animator3.start();
                return;
            }
            return;
        }
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InjectExitAnimatorDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void injectExitAnimator(Animator animator, View targetView) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.exitAnimator = animator;
        this.targetExitAnimationView = targetView;
    }
}
