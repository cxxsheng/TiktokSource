package com.tt.miniapp.view;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.HashMap;

/* loaded from: classes43.dex */
public class ScreenVisibilityDetector {
    public static final Rect RECT = new Rect();
    public OnScreenVisibilityChangedListener mListener;
    public HashMap<View, Boolean> mMap = new HashMap<>();
    public ViewGroup mViewContainer;

    public interface OnScreenVisibilityChangedListener {
        void onScreenVisibilityChanged(View view, boolean z);
    }

    public void detect() {
        ViewGroup viewGroup = this.mViewContainer;
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            detect(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mViewContainer, i));
        }
    }

    public void setOnVisibilityChangedListener(OnScreenVisibilityChangedListener onScreenVisibilityChangedListener) {
        this.mListener = onScreenVisibilityChangedListener;
    }

    public ScreenVisibilityDetector(ViewGroup viewGroup) {
        this.mViewContainer = viewGroup;
    }

    public static boolean isShowInScreen(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return view.getLocalVisibleRect(RECT);
    }

    public void onViewAdded(final View view) {
        if (view == null) {
            return;
        }
        boolean zIsShowInScreen = isShowInScreen(view);
        this.mMap.put(view, Boolean.valueOf(zIsShowInScreen));
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tt.miniapp.view.ScreenVisibilityDetector.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ScreenVisibilityDetector.this.detect(view);
            }
        });
        OnScreenVisibilityChangedListener onScreenVisibilityChangedListener = this.mListener;
        if (onScreenVisibilityChangedListener != null) {
            onScreenVisibilityChangedListener.onScreenVisibilityChanged(view, zIsShowInScreen);
        }
    }

    public void onViewRemoved(View view) {
        Boolean boolRemove;
        OnScreenVisibilityChangedListener onScreenVisibilityChangedListener;
        if (view != null && (boolRemove = this.mMap.remove(view)) != null && boolRemove.booleanValue() && (onScreenVisibilityChangedListener = this.mListener) != null) {
            onScreenVisibilityChangedListener.onScreenVisibilityChanged(view, false);
        }
    }

    public void detect(View view) {
        Boolean bool;
        boolean zIsShowInScreen;
        if (view != null && (bool = this.mMap.get(view)) != null && (zIsShowInScreen = isShowInScreen(view)) != bool.booleanValue()) {
            this.mMap.put(view, Boolean.valueOf(zIsShowInScreen));
            OnScreenVisibilityChangedListener onScreenVisibilityChangedListener = this.mListener;
            if (onScreenVisibilityChangedListener != null) {
                onScreenVisibilityChangedListener.onScreenVisibilityChanged(view, zIsShowInScreen);
            }
        }
    }
}
