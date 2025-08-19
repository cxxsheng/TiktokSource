package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream;

import X.C01G4;
import X.C1899550zQE;
import X.InterfaceC1725780utx;
import Y.AUListenerS227S0200000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StreamDotSpanAppender {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public Animator LIZJ;

    public final C1899550zQE LIZ() {
        return (C1899550zQE) this.LIZIZ.getValue();
    }

    public final void LIZLLL() {
        ValueAnimator valueAnimator;
        Animator animator;
        if (ImFixLeakSetting.LIZ() && (animator = this.LIZJ) != null) {
            animator.removeAllListeners();
        }
        if (C01G4.LIZ(4)) {
            Animator animator2 = this.LIZJ;
            if ((animator2 instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animator2) != null) {
                valueAnimator.removeAllUpdateListeners();
            }
        }
        Animator animator3 = this.LIZJ;
        if (animator3 != null) {
            animator3.cancel();
        }
    }

    public StreamDotSpanAppender(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 527));
    }

    public final CharSequence LIZIZ(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        int spanStart = spannableStringBuilder.getSpanStart(LIZ());
        int spanEnd = spannableStringBuilder.getSpanEnd(LIZ());
        if (spanEnd > spanStart && spanEnd != 0 && spanStart != 0) {
            spannableStringBuilder.removeSpan(LIZ());
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void LIZJ(InterfaceC1725780utx interfaceC1725780utx) {
        if (interfaceC1725780utx == null) {
            return;
        }
        Animator animator = this.LIZJ;
        if (animator != null && animator.isRunning()) {
            LIZLLL();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.3f, 0.8f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS227S0200000_34(this, interfaceC1725780utx, 0));
        valueAnimatorOfFloat.start();
        this.LIZJ = valueAnimatorOfFloat;
    }
}
