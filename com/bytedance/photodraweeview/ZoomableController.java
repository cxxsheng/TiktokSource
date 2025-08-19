package com.bytedance.photodraweeview;

import X.InterfaceC2351651Gum;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;

/* loaded from: classes48.dex */
public interface ZoomableController {
    int computeHorizontalScrollExtent();

    int computeHorizontalScrollOffset();

    int computeHorizontalScrollRange();

    void computeScroll();

    int computeVerticalScrollExtent();

    int computeVerticalScrollOffset();

    int computeVerticalScrollRange();

    Matrix getActiveTransform();

    float getScaleFactor();

    boolean isEnabled();

    boolean isIdentity();

    boolean onTouchEvent(MotionEvent motionEvent);

    void setEnabled(boolean z);

    void setImageBounds(RectF rectF);

    void setListener(InterfaceC2351651Gum interfaceC2351651Gum);

    void setViewBounds(RectF rectF);
}
