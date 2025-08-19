package com.ss.android.ugc.aweme.familiar.performance.view;

import X.C1179530ggu;
import X.C20290614Kv;
import X.C673850QOm;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import com.ss.android.ugc.aweme.experiment.StrongGcInflaterGcTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedFamiliarAsyncInflater extends StrongGcAsyncInflater {
    public boolean g;

    @Override // com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJIIJ() {
        if (!this.g) {
            C673850QOm c673850QOmLJ = LJ();
            for (int i : C20290614Kv.LIZ()) {
                c673850QOmLJ.LIZ(i, 1);
            }
            c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
            this.g = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFamiliarAsyncInflater(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (StrongGcInflaterGcTime.LIZ() < 0) {
            this.c = Long.MAX_VALUE;
        } else {
            this.c = StrongGcInflaterGcTime.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater, X.C1180380giH, X.AbstractC673860QOn
    public final void LIZLLL(C673850QOm target, long j) {
        Intrinsics.checkNotNullParameter(target, "target");
        final ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this, target, 30);
        if (j > 0) {
            C1179530ggu.LIZ.postDelayed(new Runnable(aLambdaS541S0200000_16) { // from class: X.0UVv
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS541S0200000_16, "function");
                    this.a = aLambdaS541S0200000_16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        } else {
            C1179530ggu.LIZ.post(new Runnable(aLambdaS541S0200000_16) { // from class: X.0UVv
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS541S0200000_16, "function");
                    this.a = aLambdaS541S0200000_16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        LJIIIZ(target);
    }
}
