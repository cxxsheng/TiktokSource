package com.bytedance.photodraweeview.gestures;

import android.view.MotionEvent;
import com.bytedance.photodraweeview.transition.TransitionZoomableControllerImp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TransitionGestureHandler extends DefaultGestureHandler {
    public final TransitionZoomableControllerImp e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionGestureHandler(TransitionZoomableControllerImp transitionZoomableControllerImp) {
        super(transitionZoomableControllerImp);
        Intrinsics.checkNotNullParameter(transitionZoomableControllerImp, "transitionZoomableControllerImp");
        this.e = transitionZoomableControllerImp;
    }

    @Override // com.bytedance.photodraweeview.gestures.DefaultGestureHandler, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.e.isSingleTagDismissEnabled()) {
            this.e.dismissAnimated();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.photodraweeview.gestures.DefaultGestureHandler, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (this.e.A != 3) {
            super.onFling(e1, e2, f, f2);
        }
        return false;
    }
}
