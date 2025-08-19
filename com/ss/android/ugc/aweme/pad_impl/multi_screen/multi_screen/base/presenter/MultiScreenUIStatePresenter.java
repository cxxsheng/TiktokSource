package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter;

import X.C109X;
import X.InterfaceC2385491IJs;
import X.RunnableC2385531IJw;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class MultiScreenUIStatePresenter {
    public final NewPadMultiScreenDrawerLayout LIZ;
    public final InterfaceC2385491IJs LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final RunnableC2385531IJw LJ;

    public final View LIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void LJI() {
        NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = this.LIZ;
        boolean z = newPadMultiScreenDrawerLayout.v;
        boolean z2 = false;
        if (!z) {
            if (!z && newPadMultiScreenDrawerLayout.getOpenState() == 1) {
                z2 = true;
            }
            newPadMultiScreenDrawerLayout.setFullOpened(z2);
            return;
        }
        if (LIZ().getWidth() > 0 && LIZ().getWidth() == this.LIZ.getWidth() && LIZ().getLeft() == 0) {
            z2 = true;
        }
        newPadMultiScreenDrawerLayout.setFullOpened(z2);
    }

    public final void LIZLLL(float f) {
        if (f == this.LIZ.getOnScreenOffset()) {
            return;
        }
        this.LIZ.setOnScreenOffset(f);
        InterfaceC2385491IJs interfaceC2385491IJs = this.LIZIZ;
        if (interfaceC2385491IJs != null) {
            interfaceC2385491IJs.onDrawerSlide(LIZ(), f);
        }
    }

    public final void LIZJ(boolean z) {
        float f;
        this.LIZ.getAnimationPresenter().LIZJ.abortAnimation();
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJ);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float width = LIZ().getWidth();
        this.LIZ.LLLLJI(((int) (this.LIZ.getOnScreenOffset() * width)) - ((int) (width * f)), true);
    }

    public final void LIZIZ(boolean z) {
        int width;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("into openDrawerInternal the animate is ");
        sb.append(z);
        sb.append(" the mFirstLayout is ");
        sb.append(this.LIZ.getMFirstLayout());
        C109X.LIZLLL("MultiScreenUIStatePresenter", StringBuilderCache.release(sb));
        if (this.LIZ.getMFirstLayout()) {
            LIZLLL(1.0f);
            this.LIZ.setOpenState(1);
            LJ(0, true, false);
        } else {
            if (z) {
                NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = this.LIZ;
                newPadMultiScreenDrawerLayout.setOpenState(newPadMultiScreenDrawerLayout.getOpenState() | 2);
                if (this.LIZ.getOnScreenOffset() == 1.0f && this.LIZ.v) {
                    width = 0;
                } else {
                    width = this.LIZ.getWidth() - LIZ().getWidth();
                }
                this.LIZ.LJIIL(0.0f, width, false);
                return;
            }
            LIZJ(true);
            LJ(0, true, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1IJw] */
    public MultiScreenUIStatePresenter(Context context, NewPadMultiScreenDrawerLayout drawerLayout, InterfaceC2385491IJs interfaceC2385491IJs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawerLayout, "drawerLayout");
        this.LIZ = drawerLayout;
        this.LIZIZ = interfaceC2385491IJs;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 171));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 170));
        this.LJ = new Runnable() { // from class: X.1IJw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ(0, false, false);
            }
        };
    }

    public final void LJ(int i, boolean z, boolean z2) {
        int i2;
        InterfaceC2385491IJs interfaceC2385491IJs;
        if (i != this.LIZ.getViewDragState() || z) {
            TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJ);
            this.LIZ.setViewDragState(i);
            if (i == 0) {
                NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = this.LIZ;
                if (newPadMultiScreenDrawerLayout.getOnScreenOffset() > 0.75f) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                newPadMultiScreenDrawerLayout.setOpenState(i2);
                this.LIZ.setDraggingToFull(false);
                if (this.LIZ.getOpenState() == 1) {
                    LJI();
                    InterfaceC2385491IJs interfaceC2385491IJs2 = this.LIZIZ;
                    if (interfaceC2385491IJs2 != null) {
                        interfaceC2385491IJs2.onDrawerOpened(LIZ());
                    }
                    if (this.LIZ.B && (interfaceC2385491IJs = this.LIZIZ) != null) {
                        interfaceC2385491IJs.LJFF(LIZ());
                    }
                } else {
                    NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout2 = this.LIZ;
                    boolean z3 = newPadMultiScreenDrawerLayout2.B;
                    newPadMultiScreenDrawerLayout2.setFullOpened(false);
                    InterfaceC2385491IJs interfaceC2385491IJs3 = this.LIZIZ;
                    if (interfaceC2385491IJs3 != null) {
                        interfaceC2385491IJs3.LIZJ(LIZ(), z3);
                    }
                }
                this.LIZ.LJIILIIL();
                this.LIZ.setTouchDraggingToFull(false);
            } else if (this.LIZ.getOpenState() == 0) {
                this.LIZ.setOpenState(2);
            } else if (this.LIZ.getOpenState() == 1) {
                if (z2) {
                    this.LIZ.setOpenState(2);
                    this.LIZ.setDraggingToFull(true);
                } else {
                    this.LIZ.setOpenState(3);
                }
            }
            InterfaceC2385491IJs interfaceC2385491IJs4 = this.LIZIZ;
            if (interfaceC2385491IJs4 != null) {
                interfaceC2385491IJs4.onDrawerStateChanged(i);
            }
        }
    }
}
