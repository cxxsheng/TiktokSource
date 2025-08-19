package com.bytedance.android.ui.ec.widget.photodraweeview;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DragActionHelper {
    public final int HALF_SCREEN_HEIGHT;
    public final Context context;
    public final TransformGestureDetector detector;
    public float maxDragTransitionFactor;

    public final Context getContext() {
        return this.context;
    }

    public final TransformGestureDetector getDetector() {
        return this.detector;
    }

    public final float getMaxDragTransitionFactor() {
        return this.maxDragTransitionFactor;
    }

    public final float getDragFactor() {
        return this.detector.getTranslationY() / this.HALF_SCREEN_HEIGHT;
    }

    public final boolean isDragOutSatisfied() {
        if (getDragFactor() > this.maxDragTransitionFactor) {
            return true;
        }
        return false;
    }

    public final float getScaleFactorWhenDragState() {
        float dragFactor = 1 - getDragFactor();
        if (dragFactor > 1.0f) {
            return 1.0f;
        }
        if (dragFactor < 0.3f) {
            return 0.3f;
        }
        return dragFactor;
    }

    public final void setMaxDragTransitionFactor(float f) {
        this.maxDragTransitionFactor = f;
    }

    private final int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    private final int getStatusBarHeight(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public DragActionHelper(Context context, TransformGestureDetector detector) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.context = context;
        this.detector = detector;
        this.HALF_SCREEN_HEIGHT = (getScreenHeight(context) + getStatusBarHeight(context)) / 2;
        this.maxDragTransitionFactor = 0.4f;
    }
}
