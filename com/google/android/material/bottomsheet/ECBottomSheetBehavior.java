package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECBottomSheetBehavior extends BottomSheetBehavior<View> {
    public static final Companion Companion = new Companion(null);
    public int curY;
    public View currentChildView;
    public RecyclerView currentRecyclerView;
    public int currentState;
    public int downY;
    public boolean enablePullToFull;

    public final int getCurY() {
        return this.curY;
    }

    public final View getCurrentChildView() {
        return this.currentChildView;
    }

    public final RecyclerView getCurrentRecyclerView() {
        return this.currentRecyclerView;
    }

    public final int getCurrentState() {
        return this.currentState;
    }

    public final int getDownY() {
        return this.downY;
    }

    public final boolean getEnablePullToFull() {
        return this.enablePullToFull;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final <V extends View> ECBottomSheetBehavior from(V v) {
            Intrinsics.checkNotNull(v);
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                if (behavior instanceof ECBottomSheetBehavior) {
                    return (ECBottomSheetBehavior) behavior;
                }
                throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
            }
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
    }

    public final void setCurY(int i) {
        this.curY = i;
    }

    public final void setCurrentChildView(View view) {
        this.currentChildView = view;
    }

    public final void setCurrentRecyclerView(RecyclerView recyclerView) {
        this.currentRecyclerView = recyclerView;
    }

    public final void setCurrentState(int i) {
        this.currentState = i;
    }

    public final void setDownY(int i) {
        this.downY = i;
    }

    public final void setEnablePullToFull(boolean z) {
        this.enablePullToFull = z;
    }

    public ECBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentState = 4;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, View child, MotionEvent event) {
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(child, R.id.kk9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(child, R.id.y0c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(child, R.id._0u__res_0x7f0aaece);
        int[] iArr = new int[2];
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, iArr);
        }
        int i = iArr[1];
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        int i2 = i + measuredHeight;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredHeight2 = 0;
        }
        int i3 = i2 + measuredHeight2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            measuredHeight3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredHeight();
        } else {
            measuredHeight3 = 0;
        }
        int i4 = i3 + measuredHeight3;
        if (!this.enablePullToFull) {
            if (super.onInterceptTouchEvent(parent, child, event) && ((int) event.getRawY()) <= i4) {
                return true;
            }
            return false;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 2) {
                this.curY = (int) event.getRawY();
            }
        } else {
            this.downY = (int) event.getRawY();
            this.curY = (int) event.getRawY();
        }
        if (this.currentState == 4 && this.curY - this.downY < -3) {
            return true;
        }
        if (super.onInterceptTouchEvent(parent, child, event) && ((int) event.getRawY()) <= i4) {
            return true;
        }
        return false;
    }
}
