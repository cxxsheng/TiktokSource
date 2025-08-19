package com.bytedance.android.shopping.store.recommend.widget;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FixedItemSizeLinearLayout extends LinearLayout {
    public static final int c = C357840Dtj.LIZIZ(9);
    public int a;
    public int b;

    public final int getItemCount() {
        return this.a;
    }

    public final void setItemCount(int i) {
        if (i != this.a && i > 0) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(final View view) {
        if (this.b != 0) {
            int i = this.b;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
            layoutParams.rightMargin = c;
            addView(view, layoutParams);
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03zj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.addView(view);
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.rec2.w.FixedItemSizeLinearLayout", "com_bytedance_android_shopping_store_recommend_widget_FixedItemSizeLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedItemSizeLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setOrientation(0);
        this.a = 3;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size == 0) {
            super.onMeasure(i, i2);
            return;
        }
        int i3 = this.a;
        int i4 = (size - ((i3 - 1) * c)) / i3;
        this.b = i4;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i4, View.MeasureSpec.getMode(i2)));
    }
}
