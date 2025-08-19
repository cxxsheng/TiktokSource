package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior;

import X.C1226940hvN;
import X.C1227030hvW;
import X.InterfaceC1227100hvd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.ViewDragHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KiwiFruitBehavior<V extends View> extends KiwiFruitBasicBehavior<V> {
    public static final /* synthetic */ int M = 0;
    public boolean K;
    public final C1226940hvN L;

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBasicBehavior
    public final int LJI(CoordinatorLayout parent) {
        float height;
        float f;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.c) {
            if (this.K) {
                height = parent.getHeight();
                f = 0.6f;
            } else {
                height = parent.getHeight();
                f = 0.75f;
            }
        } else {
            height = parent.getHeight();
            f = 0.5f;
        }
        return (int) (height * f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hvN] */
    public KiwiFruitBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.L = new InterfaceC1227100hvd() { // from class: X.0hvN
            @Override // X.InterfaceC1227100hvd
            public final Interpolator create() {
                return new Interpolator() { // from class: X.0hvQ
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2 = f - 1.0f;
                        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBasicBehavior
    public final ViewDragHelper LJFF(ViewGroup forParent, ViewDragHelper.Callback cb) {
        Intrinsics.checkNotNullParameter(forParent, "forParent");
        Intrinsics.checkNotNullParameter(cb, "cb");
        return C1227030hvW.LIZ(forParent, this.L, cb);
    }
}
