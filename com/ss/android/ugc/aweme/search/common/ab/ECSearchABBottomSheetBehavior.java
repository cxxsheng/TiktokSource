package com.ss.android.ugc.aweme.search.common.ab;

import X.C1227030hvW;
import X.C1227060hvZ;
import X.InterfaceC1227100hvd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchABBottomSheetBehavior<V extends View> extends SearchBottomSheetBehavior<V> {
    public static final /* synthetic */ int F = 0;
    public final C1227060hvZ E;

    public ECSearchABBottomSheetBehavior() {
        this(null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hvZ] */
    public ECSearchABBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E = new InterfaceC1227100hvd() { // from class: X.0hvZ
            @Override // X.InterfaceC1227100hvd
            public final Interpolator create() {
                return new Interpolator() { // from class: X.0hvb
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2 = f - 1.0f;
                        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final ViewDragHelper LJI(CoordinatorLayout parent, ViewDragHelper.Callback callback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return C1227030hvW.LIZ(parent, this.E, callback);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final boolean shouldHide(View view, float f) {
        int top;
        if (this.j) {
            return true;
        }
        float f2 = this.y + ((this.x - r1) / 3.0f);
        if (view != null) {
            top = view.getTop();
        } else {
            top = 0;
        }
        float f3 = top;
        if (f3 >= f2) {
            return true;
        }
        float f4 = f3 + (f * 0.1f);
        int i = this.b;
        if (i == 0) {
            i = this.c;
        }
        if (Math.abs(f4 - this.g) / i > 0.5f) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final void LJIIJ(float f, float f2, final View view) {
        int iLJIIIIZZ;
        int i = this.b;
        if (i == 0) {
            i = this.c;
        }
        final int i2 = 3;
        if (f2 < 0.0f) {
            iLJIIIIZZ = this.f;
        } else if (this.h && shouldHide(view, f2)) {
            iLJIIIIZZ = LJIIIIZZ();
            i2 = 5;
        } else {
            int top = 0;
            if (f2 == 0.0f) {
                if (view != null) {
                    top = view.getTop();
                }
                if ((this.p - i) - top > 200) {
                    iLJIIIIZZ = this.f;
                } else {
                    iLJIIIIZZ = this.g;
                }
            } else {
                iLJIIIIZZ = this.g;
            }
            i2 = 4;
        }
        ViewDragHelper viewDragHelper = this.l;
        if (viewDragHelper != null) {
            Intrinsics.checkNotNull(view);
            if (viewDragHelper.settleCapturedViewAt(view.getLeft(), iLJIIIIZZ)) {
                setStateInternal(2);
                ViewCompat.postOnAnimation(view, new Runnable(this, view, i2) { // from class: X.0hvU
                    public CallbackRunnable _d_p;
                    public final View a;
                    public final int b;
                    public final /* synthetic */ ECSearchABBottomSheetBehavior<V> c;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewDragHelper viewDragHelper2 = this.c.l;
                        if (viewDragHelper2 != null && viewDragHelper2.continueSettling(true)) {
                            ViewCompat.postOnAnimation(this.a, this);
                            if (this.b == 4) {
                                int top2 = this.a.getTop();
                                SearchBottomSheetBehavior searchBottomSheetBehavior = this.c;
                                if (top2 == searchBottomSheetBehavior.g && !searchBottomSheetBehavior.i) {
                                    searchBottomSheetBehavior.i = true;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        this.c.setStateInternal(this.b);
                    }

                    {
                        Intrinsics.checkNotNullParameter(view, "mView");
                        this.c = this;
                        this.a = view;
                        this.b = i2;
                    }
                });
                return;
            }
        }
        setStateInternal(i2);
    }
}
