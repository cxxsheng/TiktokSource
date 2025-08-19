package com.bytedance.photodraweeview.gestures;

import X.C1HID;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.photodraweeview.ZoomableControllerImp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class DefaultGestureHandler extends GestureDetector.SimpleOnGestureListener {
    public final PointF a;
    public C1HID b;
    public boolean c;
    public final ZoomableControllerImp d;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLongPress(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return super.onSingleTapConfirmed(e);
    }

    public DefaultGestureHandler(ZoomableControllerImp zoomableControllerImp) {
        Intrinsics.checkNotNullParameter(zoomableControllerImp, "zoomableControllerImp");
        this.d = zoomableControllerImp;
        this.a = new PointF();
        this.c = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        C1HID c1hid;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.c || (c1hid = this.b) == null) {
            return false;
        }
        ZoomableControllerImp zoomableControllerImp = this.d;
        PointF pointF = new PointF(e.getX(), e.getY());
        int actionMasked = e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                zoomableControllerImp.zoomToPoint(c1hid.nextFactor(zoomableControllerImp.getScaleFactor()), pointF, null, null);
            }
            return true;
        }
        this.a.set(pointF);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        ZoomableControllerImp zoomableControllerImp = this.d;
        if (zoomableControllerImp.getScaleFactor() > zoomableControllerImp.getMinScaleFactor()) {
            int i = (int) f;
            int i2 = (int) f2;
            if (!zoomableControllerImp.f8099t.isRunning() && zoomableControllerImp.isTranslationEnabled()) {
                if (zoomableControllerImp.w.computeScrollOffset() && zoomableControllerImp.w.computeScrollOffset()) {
                    zoomableControllerImp.w.forceFinished(true);
                }
                zoomableControllerImp.w.fling(0, 0, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                zoomableControllerImp.r.set(zoomableControllerImp.getActiveTransform());
                zoomableControllerImp.setTransform(zoomableControllerImp.getActiveTransform());
                return false;
            }
            return false;
        }
        return false;
    }
}
