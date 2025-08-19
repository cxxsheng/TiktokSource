package com.bytedance.android.shopping.anchorv4.productlist.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductListContainer extends LinearLayout {
    public View a;
    public RecyclerView b;
    public View c;
    public Integer d;
    public final Lazy e;

    private final Paint getPaint() {
        return (Paint) this.e.getValue();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob1);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wpd);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        View view = this.a;
        if (view != null && view.getVisibility() == 0 && (recyclerView = this.b) != null) {
            canvas.drawLine(recyclerView.getLeft(), recyclerView.getTop(), recyclerView.getRight(), recyclerView.getTop(), getPaint());
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.w.ProductListContainer", "com_bytedance_android_shopping_anchorv4_productlist_widget_ProductListContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductListContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(26));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer numValueOf;
        View view;
        super.onLayout(z, i, i2, i3, i4);
        Integer num = this.d;
        if (num != null && num.intValue() == 8 && (view = this.a) != null && view.getVisibility() == 0) {
            RecyclerView recyclerView = this.b;
            View view2 = this.c;
            if (recyclerView != null && view2 != null) {
                recyclerView.scrollBy(0, recyclerView.getTop() - view2.getBottom());
            }
        }
        View view3 = this.a;
        if (view3 != null) {
            numValueOf = Integer.valueOf(view3.getVisibility());
        } else {
            numValueOf = null;
        }
        this.d = numValueOf;
    }
}
