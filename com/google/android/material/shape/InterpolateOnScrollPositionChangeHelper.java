package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.GlobalProxyLancet;

/* loaded from: classes43.dex */
public class InterpolateOnScrollPositionChangeHelper {
    public ScrollView containingScrollView;
    public MaterialShapeDrawable materialShapeDrawable;
    public View shapedView;
    public final int[] scrollLocation = new int[2];
    public final int[] containerLocation = new int[2];
    public final ViewTreeObserver.OnScrollChangedListener scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            InterpolateOnScrollPositionChangeHelper.this.updateInterpolationForScreenPosition();
        }
    };

    public void updateInterpolationForScreenPosition() {
        ScrollView scrollView = this.containingScrollView;
        if (scrollView == null) {
            return;
        }
        if (scrollView.getChildCount() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.containingScrollView, this.scrollLocation);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.containingScrollView.getChildAt(0), this.containerLocation);
            int top = (this.shapedView.getTop() - this.scrollLocation[1]) + this.containerLocation[1];
            int height = this.shapedView.getHeight();
            int height2 = this.containingScrollView.getHeight();
            if (top < 0) {
                this.materialShapeDrawable.setInterpolation(Math.max(0.0f, Math.min(1.0f, (top / height) + 1.0f)));
                this.shapedView.invalidate();
                return;
            }
            if (top + height > height2) {
                this.materialShapeDrawable.setInterpolation(Math.max(0.0f, Math.min(1.0f, 1.0f - ((r6 - height2) / height))));
                this.shapedView.invalidate();
                return;
            } else {
                if (this.materialShapeDrawable.getInterpolation() == 1.0f) {
                    return;
                }
                this.materialShapeDrawable.setInterpolation(1.0f);
                this.shapedView.invalidate();
                return;
            }
        }
        throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
    }

    public void setContainingScrollView(ScrollView scrollView) {
        this.containingScrollView = scrollView;
    }

    public void setMaterialShapeDrawable(MaterialShapeDrawable materialShapeDrawable) {
        this.materialShapeDrawable = materialShapeDrawable;
    }

    public void startListeningForScrollChanges(ViewTreeObserver viewTreeObserver) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, this.scrollChangedListener);
    }

    public void stopListeningForScrollChanges(ViewTreeObserver viewTreeObserver) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.scrollChangedListener);
    }

    public InterpolateOnScrollPositionChangeHelper(View view, MaterialShapeDrawable materialShapeDrawable, ScrollView scrollView) {
        this.shapedView = view;
        this.materialShapeDrawable = materialShapeDrawable;
        this.containingScrollView = scrollView;
    }
}
