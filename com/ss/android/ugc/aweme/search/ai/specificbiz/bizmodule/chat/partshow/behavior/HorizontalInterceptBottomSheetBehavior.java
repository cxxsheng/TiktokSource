package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.behavior;

import X.C0XN7;
import X.C812680Vnb;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HorizontalInterceptBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
    public View a;
    public float b;
    public float c;
    public C0XN7 d;
    public boolean e;
    public boolean f;

    public HorizontalInterceptBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.d != null) {
            int action = event.getAction();
            if (action != 1) {
                if (action == 2 && this.e) {
                    C0XN7 c0xn7 = this.d;
                    if (c0xn7 != null) {
                        c0xn7.LIZIZ(event.getX() - this.b, event.getY() - this.c);
                    }
                    return true;
                }
            } else if (this.e) {
                C0XN7 c0xn72 = this.d;
                if (c0xn72 != null) {
                    float x = event.getX() - this.b;
                    event.getY();
                    c0xn72.LIZ(x);
                }
                return true;
            }
        }
        return super.onTouchEvent(parent, child, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        C0XN7 c0xn7;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a == null) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        if (event.getAction() == 0) {
            Rect rect = new Rect();
            View view = this.a;
            Intrinsics.checkNotNull(view);
            view.getGlobalVisibleRect(rect);
            this.f = rect.contains((int) event.getRawX(), (int) event.getRawY());
        }
        if (this.f) {
            return super.onInterceptTouchEvent(parent, child, event);
        }
        if (this.d != null) {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float x = event.getX() - this.b;
                        if (Math.abs(x) > Math.abs(event.getY() - this.c) || this.e) {
                            Float fValueOf2 = Float.valueOf(Math.abs(x));
                            C0XN7 c0xn72 = this.d;
                            if (c0xn72 != null) {
                                c0xn72.LIZJ();
                                fValueOf = Float.valueOf(100.0f);
                            } else {
                                fValueOf = null;
                            }
                            if (C812680Vnb.LIZ(fValueOf2, fValueOf) && !this.e) {
                                this.e = true;
                                return true;
                            }
                        }
                    }
                } else {
                    float x2 = event.getX() - this.b;
                    if (Math.abs(x2) > Math.abs(event.getY() - this.c) && this.e && (c0xn7 = this.d) != null) {
                        c0xn7.LIZ(x2);
                        return false;
                    }
                }
            } else {
                this.b = event.getX();
                this.c = event.getY();
                this.e = false;
            }
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(coordinatorLayout, child, target, i);
        this.f = false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f) {
            return super.onNestedPreFling(coordinatorLayout, child, target, f, f2);
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (this.f) {
            super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
        }
    }
}
