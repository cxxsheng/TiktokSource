package com.bytedance.android.ui.ec.widget.photodraweeview.gestures;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GestureListenerWrapper extends GestureDetector.SimpleOnGestureListener {
    public final DefaultGestureHandler defaultGestureHandler;
    public GestureDetector.SimpleOnGestureListener listener;

    public final GestureDetector.SimpleOnGestureListener getListener() {
        return this.listener;
    }

    public final void setListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.listener = simpleOnGestureListener;
    }

    public GestureListenerWrapper(DefaultGestureHandler defaultGestureHandler) {
        Intrinsics.checkNotNullParameter(defaultGestureHandler, "defaultGestureHandler");
        this.defaultGestureHandler = defaultGestureHandler;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onDoubleTap(e);
        }
        return this.defaultGestureHandler.onDoubleTap(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onDoubleTapEvent(e);
        }
        return this.defaultGestureHandler.onDoubleTapEvent(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onDown(e);
        }
        return this.defaultGestureHandler.onDown(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onLongPress(e);
        }
        this.defaultGestureHandler.onLongPress(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onShowPress(e);
        }
        this.defaultGestureHandler.onShowPress(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onSingleTapConfirmed(e);
        }
        return this.defaultGestureHandler.onSingleTapConfirmed(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onSingleTapUp(e);
        }
        return this.defaultGestureHandler.onSingleTapUp(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onFling(motionEvent, e2, f, f2);
        }
        return this.defaultGestureHandler.onFling(motionEvent, e2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.listener;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onScroll(motionEvent, e2, f, f2);
        }
        return this.defaultGestureHandler.onScroll(motionEvent, e2, f, f2);
    }
}
