package com.bytedance.dux.push;

import X.C0E5I;
import X.C0E5J;
import X.C0QIH;
import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NotificationLabel extends CardView {
    public final String a;
    public ViewGroup b;
    public ViewDragHelper c;
    public boolean d;
    public boolean e;
    public View.OnClickListener f;
    public final C0E5I g;
    public boolean h;
    public final ArrayList<C0E5J> i;

    public final boolean getDismissSettling() {
        return this.d;
    }

    public final boolean getInterceptingEvents() {
        return this.h;
    }

    public final boolean getOpenSettling() {
        return this.e;
    }

    @Override // android.view.View, android.view.ViewParent
    public final ViewGroup getParent() {
        return this.b;
    }

    public final String getTAG() {
        return this.a;
    }

    public final ViewDragHelper getViewDragHelper() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void computeScroll() {
        ViewDragHelper viewDragHelper = this.c;
        if (viewDragHelper != null) {
            Intrinsics.checkNotNull(viewDragHelper);
            if (viewDragHelper.continueSettling(true)) {
                invalidate();
                return;
            }
            if (this.d) {
                this.d = false;
                Iterator<C0E5J> it = this.i.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                return;
            }
            if (!this.e) {
                return;
            }
            this.e = false;
            Iterator<C0E5J> it2 = this.i.iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ();
            }
        }
    }

    public final void setDismissSettling(boolean z) {
        this.d = z;
    }

    public final void setInterceptingEvents(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f = onClickListener;
    }

    public final void setOpenSettling(boolean z) {
        this.e = z;
    }

    public final void setViewDragHelper(ViewDragHelper viewDragHelper) {
        this.c = viewDragHelper;
    }

    public final void setParent(ViewGroup viewGroup) {
        this.b = viewGroup;
        if (this.c == null && viewGroup != null) {
            this.c = ViewDragHelper.create(viewGroup, 1.0f, this.g);
        }
    }

    @Override // androidx.cardview.widget.CardView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewDragHelper viewDragHelper = this.c;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(event);
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.pus.NotificationLabel", "com_bytedance_dux_push_NotificationLabel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zContains = this.h;
        int actionMasked = event.getActionMasked();
        boolean zShouldInterceptTouchEvent = false;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.h = false;
            }
        } else {
            int x = (int) event.getX();
            int y = (int) event.getY();
            Rect rect = new Rect();
            C0QIH.LIZ(this.b, this, rect);
            zContains = rect.contains(x, y);
            this.h = zContains;
        }
        if (zContains) {
            ViewGroup viewGroup = this.b;
            if (this.c == null && viewGroup != null) {
                this.c = ViewDragHelper.create(viewGroup, 1.0f, this.g);
            }
            ViewDragHelper viewDragHelper = this.c;
            Intrinsics.checkNotNull(viewDragHelper);
            zShouldInterceptTouchEvent = viewDragHelper.shouldInterceptTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zShouldInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.pus.NotificationLabel", "com_bytedance_dux_push_NotificationLabel_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotificationLabel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0E5I] */
    public NotificationLabel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "NotificationLabel";
        this.g = new ViewDragHelper.Callback() { // from class: X.0E5I
            public final int LIZ = -1;
            public int LIZIZ = -1;
            public int LIZJ;
            public int LIZLLL;
            public long LJ;

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewCaptured(View capturedChild, int i2) {
                Intrinsics.checkNotNullParameter(capturedChild, "capturedChild");
                this.LIZIZ = i2;
                this.LIZLLL = capturedChild.getTop();
                this.LIZJ = capturedChild.getLeft();
                this.LJ = System.currentTimeMillis();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                int i3 = this.LIZIZ;
                if (i3 != this.LIZ && i2 != i3) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i2, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i2, int i3) {
                float f;
                Intrinsics.checkNotNullParameter(child, "child");
                float top = child.getTop();
                float f2 = i3;
                if (i3 < 0) {
                    f = 2.0f;
                } else {
                    f = 10.0f;
                }
                return (int) (top + (f2 / f));
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0125  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x012d  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0139  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r10, float r11, float r12) {
                /*
                    Method dump skipped, instructions count: 349
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0E5I.onViewReleased(android.view.View, float, float):void");
            }
        };
        this.i = new ArrayList<>();
    }
}
