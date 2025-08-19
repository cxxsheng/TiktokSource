package com.ss.android.ugc.aweme.commerce.sdk.collection.view;

import X.C0XNL;
import X.InterfaceC1323950kRq;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MaxHeightRecyclerView extends RecyclerView implements InterfaceC1323950kRq {
    public int a;
    public int b;
    public boolean c;

    public final int getMaxHeight() {
        return this.a;
    }

    public final boolean getParentIsTop() {
        return this.c;
    }

    public final int getScrollDy() {
        return this.b;
    }

    @Override // X.InterfaceC1323950kRq
    public final boolean isTop() {
        if (this.b <= 0 && this.c) {
            return true;
        }
        return false;
    }

    public final void setParentIsTop(boolean z) {
        this.c = z;
    }

    public final void setScrollDy(int i) {
        this.b = i;
    }

    public final void setMaxHeight(int i) {
        if (this.a != i) {
            requestLayout();
        }
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.v.MaxHeightRecyclerView", "com_ss_android_ugc_aweme_commerce_sdk_collection_view_MaxHeightRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.a;
        if (i3 > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        addOnScrollListener(new ASListenerS3S0100000_7(this, 38));
    }
}
