package com.bytedance.locallife.aweme.groupon.basic.ui;

import X.InterfaceC1001020c2z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.SimpleOnGestureListenerProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AppCompatAppBarBehavior extends AppBarLayout.Behavior {
    public final int a;
    public final GestureDetector b;
    public boolean c;
    public final List<InterfaceC1001020c2z> d;

    public AppCompatAppBarBehavior() {
        this.d = new ArrayList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAppBarBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.d = new ArrayList();
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.b = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.0c2y
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return super.onScroll(motionEvent, e2, f, f2);
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float y = e2.getY() - motionEvent.getY();
                float x = e2.getX() - motionEvent.getX();
                if (y > this.a.a && Math.abs(x) / y < 1.0f) {
                    Iterator<InterfaceC1001020c2z> it = this.a.d.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(Math.abs(y), 0);
                    }
                } else if (Math.abs(y) > this.a.a && Math.abs(x) / Math.abs(y) < 1.0f) {
                    Iterator<InterfaceC1001020c2z> it2 = this.a.d.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZJ(Math.abs(y), 1);
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }

    @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, View child, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(ev, "ev");
        GestureDetector gestureDetector = this.b;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(ev);
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(parent, child, ev);
        if (zOnInterceptTouchEvent && !this.c) {
            this.c = true;
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                ((InterfaceC1001020c2z) it.next()).LIZ(true);
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, View child, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(ev, "ev");
        GestureDetector gestureDetector = this.b;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(ev);
        }
        if (this.c && (ev.getAction() == 1 || ev.getAction() == 3)) {
            this.c = false;
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                ((InterfaceC1001020c2z) it.next()).LIZ(false);
            }
        }
        return super.onTouchEvent(parent, child, ev);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(coordinatorLayout, abl, target, i);
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC1001020c2z) it.next()).LIZIZ(coordinatorLayout, abl, target);
        }
    }
}
