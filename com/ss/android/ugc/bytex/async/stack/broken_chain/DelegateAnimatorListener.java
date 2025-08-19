package com.ss.android.ugc.bytex.async.stack.broken_chain;

import android.animation.Animator;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes16.dex */
public final class DelegateAnimatorListener implements Animator.AnimatorListener {
    public final AsyncContext asyncContext = CallbackContextCarrier.INSTANCE.capture();
    public final Animator.AnimatorListener origin;

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.origin.onAnimationCancel(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.origin.onAnimationRepeat(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.origin.onAnimationStart(animator);
    }

    public DelegateAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.origin = animatorListener;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        boolean zReplay = CallbackContextCarrier.replay(this.asyncContext);
        this.origin.onAnimationEnd(animator);
        CallbackContextCarrier.restore(zReplay);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this.asyncContext);
        this.origin.onAnimationEnd(animator, z);
        CallbackContextCarrier.restore(zReplay);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z) {
        this.origin.onAnimationStart(animator, z);
    }
}
