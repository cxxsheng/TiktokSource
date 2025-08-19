package com.ss.android.ugc.aweme.search.vision.result.panel.behavior;

import X.C1226960hvP;
import X.C1227030hvW;
import X.InterfaceC1227100hvd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.ViewDragHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchBottomSheetBehavior<V extends View> extends SearchBottomSheetBehavior<V> {
    public static final /* synthetic */ int F = 0;
    public final C1226960hvP E;

    public PhotoSearchBottomSheetBehavior() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior
    public final boolean LJIIJJI(View view) {
        int top;
        if (view != null) {
            top = view.getTop();
        } else {
            top = 0;
        }
        if (top > this.y + (((this.x - r1) / 4.0f) * 3)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hvP] */
    public PhotoSearchBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E = new InterfaceC1227100hvd() { // from class: X.0hvP
            @Override // X.InterfaceC1227100hvd
            public final Interpolator create() {
                return new Interpolator() { // from class: X.0hvS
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
}
