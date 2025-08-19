package com.bytedance.scene.ui.view;

import X.C0XNL;
import X.RunnableC834550Whm;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ui.view.NavigationBarView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class NavigationBarView extends View {
    public WindowInsetsCompat a;
    public final boolean b;
    public Drawable c;
    public final RunnableC834550Whm d;

    public Drawable getNavigationBarBackgroundDrawable() {
        return this.c;
    }

    public void setNavigationBarBackground(Drawable drawable) {
        this.c = drawable;
        invalidate();
    }

    public void setNavigationBarBackgroundColor(int i) {
        this.c = new ColorDrawable(i);
        invalidate();
    }

    public void setNavigationBarBackground(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = ContextCompat.getDrawable(getContext(), i);
        } else {
            drawable = null;
        }
        this.c = drawable;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        WindowInsetsCompat windowInsetsCompat;
        int systemWindowInsetBottom;
        super.onDraw(canvas);
        if (this.b && this.c != null && (windowInsetsCompat = this.a) != null && (systemWindowInsetBottom = windowInsetsCompat.getSystemWindowInsetBottom()) > 0) {
            this.c.setBounds(0, getHeight() - systemWindowInsetBottom, getWidth(), getHeight());
            this.c.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.sce.ui.v.NavigationBarView", "com_bytedance_scene_ui_view_NavigationBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Whm] */
    public NavigationBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = true;
        this.d = new Runnable() { // from class: X.0Whm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.requestLayout();
            }
        };
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.0Whl
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                if (this.a.getVisibility() == 8) {
                    this.a.a = null;
                    return windowInsetsCompat;
                }
                if (!new WindowInsetsCompat(windowInsetsCompat).equals(this.a.a)) {
                    this.a.a = new WindowInsetsCompat(windowInsetsCompat);
                    NavigationBarView navigationBarView = this.a;
                    TimonTransmit.android_view_View_post(navigationBarView, navigationBarView.d);
                }
                return new WindowInsetsCompat(windowInsetsCompat).replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), 0);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.navigationBarColor});
        try {
            this.c = typedArrayObtainStyledAttributes.getDrawable(0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        WindowInsetsCompat windowInsetsCompat = this.a;
        if (windowInsetsCompat != null) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(windowInsetsCompat.getSystemWindowInsetBottom(), 1073741824);
            int suggestedMinimumWidth = getSuggestedMinimumWidth();
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                if (mode == 1073741824) {
                    suggestedMinimumWidth = size;
                }
            } else {
                suggestedMinimumWidth = Math.min(suggestedMinimumWidth, size);
            }
            int suggestedMinimumHeight = getSuggestedMinimumHeight();
            int mode2 = View.MeasureSpec.getMode(iMakeMeasureSpec);
            int size2 = View.MeasureSpec.getSize(iMakeMeasureSpec);
            if (mode2 != Integer.MIN_VALUE) {
                if (mode2 == 1073741824) {
                    suggestedMinimumHeight = size2;
                }
            } else {
                suggestedMinimumHeight = Math.min(suggestedMinimumHeight, size2);
            }
            setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
            return;
        }
        int suggestedMinimumWidth2 = getSuggestedMinimumWidth();
        int mode3 = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        if (mode3 != Integer.MIN_VALUE) {
            if (mode3 == 1073741824) {
                suggestedMinimumWidth2 = size3;
            }
        } else {
            suggestedMinimumWidth2 = Math.min(suggestedMinimumWidth2, size3);
        }
        int suggestedMinimumHeight2 = getSuggestedMinimumHeight();
        int mode4 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        if (mode4 != Integer.MIN_VALUE) {
            if (mode4 == 1073741824) {
                suggestedMinimumHeight2 = size4;
            }
        } else {
            suggestedMinimumHeight2 = Math.min(suggestedMinimumHeight2, size4);
        }
        setMeasuredDimension(suggestedMinimumWidth2, suggestedMinimumHeight2);
    }
}
