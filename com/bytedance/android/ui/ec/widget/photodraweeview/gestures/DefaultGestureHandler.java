package com.bytedance.android.ui.ec.widget.photodraweeview.gestures;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.android.ui.ec.widget.photodraweeview.ScaleFactorRetriever;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class DefaultGestureHandler extends GestureDetector.SimpleOnGestureListener {
    public final PointF doubleTapViewPoint;
    public boolean isDoubleClickScaleEnabled;
    public ScaleFactorRetriever scaleFactorRetriever;
    public final ZoomableControllerImp zoomableControllerImp;

    public final ScaleFactorRetriever getScaleFactorRetriever() {
        return this.scaleFactorRetriever;
    }

    public final boolean isDoubleClickScaleEnabled() {
        return this.isDoubleClickScaleEnabled;
    }

    public final void setDoubleClickScaleEnabled(boolean z) {
        this.isDoubleClickScaleEnabled = z;
    }

    public final void setScaleFactorRetriever(ScaleFactorRetriever scaleFactorRetriever) {
        this.scaleFactorRetriever = scaleFactorRetriever;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e) {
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
        this.zoomableControllerImp = zoomableControllerImp;
        this.doubleTapViewPoint = new PointF();
        this.isDoubleClickScaleEnabled = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e) {
        ScaleFactorRetriever scaleFactorRetriever;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.isDoubleClickScaleEnabled || (scaleFactorRetriever = this.scaleFactorRetriever) == null) {
            return false;
        }
        ZoomableControllerImp zoomableControllerImp = this.zoomableControllerImp;
        PointF pointF = new PointF(e.getX(), e.getY());
        int actionMasked = e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                zoomableControllerImp.zoomToPoint(scaleFactorRetriever.nextFactor(zoomableControllerImp.getScaleFactor()), pointF, null, null);
            }
            return true;
        }
        this.doubleTapViewPoint.set(pointF);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        ZoomableControllerImp zoomableControllerImp = this.zoomableControllerImp;
        if (zoomableControllerImp.getScaleFactor() > zoomableControllerImp.getMinScaleFactor()) {
            zoomableControllerImp.fling((int) f, (int) f2);
            return false;
        }
        return false;
    }
}
