package com.bytedance.android.shopping.anchorv4.productlist.widget;

import X.C0XNL;
import X.C363000E4x;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductListRecyclerView extends RecyclerView {
    public static final float c = DimensUtilKt.getDpFloat(25);
    public final Lazy a;
    public boolean b;

    private final Paint getShadowPaint() {
        return (Paint) this.a.getValue();
    }

    public final void LJIJJLI() {
        int childAdapterPosition;
        boolean z = false;
        View viewLIZJ = C363000E4x.LIZJ(0, this);
        if (viewLIZJ != null && ((childAdapterPosition = getChildAdapterPosition(viewLIZJ)) > 0 || (childAdapterPosition == 0 && viewLIZJ.getTop() < getPaddingTop()))) {
            z = true;
        }
        if (z != this.b) {
            this.b = z;
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.b) {
            float paddingTop = getPaddingTop();
            canvas.drawRect(0.0f, paddingTop, getWidth(), paddingTop + c, getShadowPaint());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.w.ProductListRecyclerView", "com_bytedance_android_shopping_anchorv4_productlist_widget_ProductListRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductListRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 392));
        addOnScrollListener(new ASListenerS3S0100000_7(this, 11));
    }
}
