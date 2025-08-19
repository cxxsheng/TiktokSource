package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream;

import X.C01G4;
import X.InterfaceC1725800utz;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogStreamDotSpanProvider {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public Animator LIZJ;
    public final Set<InterfaceC1725800utz> LIZLLL;

    public final void LIZ() {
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
        this.LIZLLL.clear();
    }

    public PlogStreamDotSpanProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 526));
        this.LIZLLL = new LinkedHashSet();
    }
}
