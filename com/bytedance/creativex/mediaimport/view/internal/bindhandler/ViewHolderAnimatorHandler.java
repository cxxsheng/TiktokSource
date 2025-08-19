package com.bytedance.creativex.mediaimport.view.internal.bindhandler;

import X.C0U20;
import X.C1FV6;
import X.C1FVM;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class ViewHolderAnimatorHandler<DATA> implements C1FV6<DATA, C1FVM>, InterfaceC547080LQx<DATA> {
    public final View a;
    public final Lazy b;
    public final Lazy c;

    public final View LIZLLL() {
        return (View) this.b.getValue();
    }

    public ViewHolderAnimatorHandler(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((ViewHolderAnimatorHandler) this, 75));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((ViewHolderAnimatorHandler) this, 76));
    }

    @Override // X.C1FV6
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public void LIZ(InterfaceC568000M9j interfaceC568000M9j, int i, C1FVM state) {
        float f;
        boolean z;
        float f2;
        Intrinsics.checkNotNullParameter(state, "state");
        float f3 = 1.0f;
        if (state.LIZLLL().isSelected()) {
            f2 = 1.1f;
            z = true;
            f = 1.0f;
        } else {
            if (!state.LJ()) {
                f3 = 0.5f;
            } else {
                f3 = 1.0f;
            }
            f = 0.0f;
            z = false;
            f2 = 1.0f;
        }
        if (LIZLLL().getAlpha() != f3) {
            LIZLLL().setAlpha(f3);
        }
        if (LIZLLL().getScaleX() != f2) {
            if (state.LIZ()) {
                LIZLLL().animate().scaleY(f2).scaleX(f2).setDuration(300L).start();
                final View view = (View) this.c.getValue();
                if (view != null) {
                    if (!z) {
                        C0U20.LIZIZ(view, false);
                    }
                    ViewPropertyAnimator duration = view.animate().alpha(f).setDuration(300L);
                    if (z) {
                        duration.withStartAction(new Runnable() { // from class: X.1FU1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0U20.LIZIZ(view, true);
                            }
                        });
                    }
                    duration.start();
                    return;
                }
                return;
            }
            LIZLLL().setScaleX(f2);
            LIZLLL().setScaleY(f2);
            View view2 = (View) this.c.getValue();
            if (view2 == null) {
                return;
            }
            C0U20.LIZIZ(view2, z);
        }
    }
}
