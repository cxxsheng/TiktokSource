package com.lynx.tasm.animation.layout;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.event.LynxCustomEvent;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class LayoutAnimationManager {
    public int mBorderBottomWidth;
    public int mBorderLeftWidth;
    public int mBorderRightWidth;
    public int mBorderTopWidth;
    public Rect mBound;
    public int mHeight;
    public AbstractLayoutAnimation mLayoutCreateAnimation;
    public AbstractLayoutAnimation mLayoutDeleteAnimation;
    public AbstractLayoutAnimation mLayoutUpdateAnimation;
    public int mMarginBottom;
    public int mMarginLeft;
    public int mMarginRight;
    public int mMarginTop;
    public LynxOnAttachStateChangeListener mOnAttachStateChangeListener;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public WeakReference<LynxUI> mUI;
    public int mWidth;
    public int mX;
    public int mY;
    public final SparseArray<LayoutHandlingAnimation> mLayoutHandlers = new SparseArray<>(0);
    public float mOriginAlpha = -1.0f;
    public boolean mLayerTypeChanged = false;

    public SparseArray<LayoutHandlingAnimation> getLayoutHandlers() {
        return this.mLayoutHandlers;
    }

    /* loaded from: classes32.dex */
    public static class LayoutAnimationListenerUtils {
        public static Map<String, Object> sEventParams;

        static {
            HashMap map = new HashMap();
            sEventParams = map;
            map.put("animation_type", "");
        }

        public static void sendAnimationEvent(LynxUI lynxUI, String str, String str2) {
            if (lynxUI != null && lynxUI.getEvents() != null && lynxUI.getEvents().containsKey(str)) {
                sEventParams.put("animation_type", str2);
                lynxUI.getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(lynxUI.getSign(), str, sEventParams));
            }
        }
    }

    public AbstractLayoutAnimation getLayoutCreateAnimation() {
        if (this.mLayoutCreateAnimation == null) {
            this.mLayoutCreateAnimation = new LayoutCreateAnimation();
        }
        return this.mLayoutCreateAnimation;
    }

    public AbstractLayoutAnimation getLayoutDeleteAnimation() {
        if (this.mLayoutDeleteAnimation == null) {
            this.mLayoutDeleteAnimation = new LayoutDeleteAnimation();
        }
        return this.mLayoutDeleteAnimation;
    }

    public AbstractLayoutAnimation getLayoutUpdateAnimation() {
        if (this.mLayoutUpdateAnimation == null) {
            this.mLayoutUpdateAnimation = new LayoutUpdateAnimation();
        }
        return this.mLayoutUpdateAnimation;
    }

    public LynxUI getUI() {
        WeakReference<LynxUI> weakReference = this.mUI;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean isValid() {
        AbstractLayoutAnimation abstractLayoutAnimation = this.mLayoutCreateAnimation;
        if (abstractLayoutAnimation == null || !abstractLayoutAnimation.isValid()) {
            AbstractLayoutAnimation abstractLayoutAnimation2 = this.mLayoutDeleteAnimation;
            if (abstractLayoutAnimation2 == null || !abstractLayoutAnimation2.isValid()) {
                AbstractLayoutAnimation abstractLayoutAnimation3 = this.mLayoutUpdateAnimation;
                if (abstractLayoutAnimation3 != null && abstractLayoutAnimation3.isValid()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public void applyLatestLayoutInfoToUI() {
        WeakReference<LynxUI> weakReference = this.mUI;
        if (weakReference != null && weakReference.get() != null) {
            this.mUI.get().updateLayout(this.mX, this.mY, this.mWidth, this.mHeight, this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mMarginLeft, this.mMarginTop, this.mMarginRight, this.mMarginBottom, this.mBorderLeftWidth, this.mBorderTopWidth, this.mBorderRightWidth, this.mBorderBottomWidth, this.mBound);
        }
    }

    public void updateAlpha(float f) {
        this.mOriginAlpha = f;
    }

    public static class LynxOnAttachStateChangeListener implements View.OnAttachStateChangeListener {
        public String mLayoutAnimationType;
        public WeakReference<LayoutAnimationManager> mManagerRef;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            LayoutAnimationManager layoutAnimationManager = this.mManagerRef.get();
            if (layoutAnimationManager != null) {
                layoutAnimationManager.onAnimationEnd(this.mLayoutAnimationType);
            }
        }

        public LynxOnAttachStateChangeListener(LayoutAnimationManager layoutAnimationManager, String str) {
            this.mManagerRef = new WeakReference<>(layoutAnimationManager);
            this.mLayoutAnimationType = str;
        }
    }

    public void onAnimationEnd(String str) {
        LynxUI ui = getUI();
        if (ui == null) {
            return;
        }
        View view = ui.getView();
        LynxOnAttachStateChangeListener lynxOnAttachStateChangeListener = this.mOnAttachStateChangeListener;
        if (lynxOnAttachStateChangeListener != null) {
            if (view != null) {
                view.removeOnAttachStateChangeListener(lynxOnAttachStateChangeListener);
            }
            this.mOnAttachStateChangeListener = null;
        }
        applyLatestLayoutInfoToUI();
        LayoutAnimationListenerUtils.sendAnimationEvent(ui, "animationend", str);
    }

    public void setLayoutAnimationCreateDuration(double d) {
        getLayoutCreateAnimation().setDuration((long) d);
        if (!getLayoutCreateAnimation().isValid()) {
            endAnimation("layout-animation-create");
        }
    }

    public void setLayoutAnimationDeleteDuration(double d) {
        getLayoutDeleteAnimation().setDuration((long) d);
        if (!getLayoutDeleteAnimation().isValid()) {
            endAnimation("layout-animation-delete");
        }
    }

    public void setLayoutAnimationUpdateDuration(double d) {
        getLayoutUpdateAnimation().setDuration((long) d);
        if (!getLayoutUpdateAnimation().isValid()) {
            endAnimation("layout-animation-update");
        }
    }

    private void endAnimation(String str) {
        WeakReference<LynxUI> weakReference;
        View view;
        LynxOnAttachStateChangeListener lynxOnAttachStateChangeListener = this.mOnAttachStateChangeListener;
        if (lynxOnAttachStateChangeListener != null && lynxOnAttachStateChangeListener.mLayoutAnimationType.equals(str) && (weakReference = this.mUI) != null && weakReference.get() != null && (view = this.mUI.get().getView()) != null && view.getAnimation() != null) {
            view.clearAnimation();
            applyLatestLayoutInfoToUI();
        }
    }

    public static class LayoutAnimationListener implements Animation.AnimationListener {
        public String mLayoutAnimationType;
        public WeakReference<LayoutAnimationManager> mManagerRef;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            LynxUI ui;
            LayoutAnimationManager layoutAnimationManager = this.mManagerRef.get();
            if (layoutAnimationManager == null || (ui = layoutAnimationManager.getUI()) == null) {
                return;
            }
            View view = ui.getView();
            layoutAnimationManager.onAnimationEnd(this.mLayoutAnimationType);
            String str = this.mLayoutAnimationType;
            if (str != "layout-animation-create" && str != "layout-animation-update") {
                if (str == "layout-animation-delete") {
                    if ((animation instanceof OpacityAnimation) && layoutAnimationManager.mLayerTypeChanged) {
                        view.setLayerType(0, null);
                        layoutAnimationManager.mLayerTypeChanged = false;
                    }
                    ui.updateLayout(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Rect());
                    return;
                }
                return;
            }
            if (animation instanceof LayoutHandlingAnimation) {
                layoutAnimationManager.getLayoutHandlers().remove(ui.getSign());
            } else {
                if (!(animation instanceof OpacityAnimation) || !layoutAnimationManager.mLayerTypeChanged) {
                    return;
                }
                if (view != null) {
                    view.setLayerType(0, null);
                }
                layoutAnimationManager.mLayerTypeChanged = false;
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            LynxUI ui;
            LayoutAnimationManager layoutAnimationManager = this.mManagerRef.get();
            if (layoutAnimationManager == null || (ui = layoutAnimationManager.getUI()) == null) {
                return;
            }
            View view = ui.getView();
            LayoutAnimationListenerUtils.sendAnimationEvent(ui, "animationstart", this.mLayoutAnimationType);
            String str = this.mLayoutAnimationType;
            if (str != "layout-animation-create" && str != "layout-animation-update") {
                if (str == "layout-animation-delete" && (animation instanceof OpacityAnimation) && view.getLayerType() == 0) {
                    layoutAnimationManager.mLayerTypeChanged = true;
                    view.setLayerType(2, null);
                    return;
                }
                return;
            }
            if (animation instanceof LayoutHandlingAnimation) {
                layoutAnimationManager.getLayoutHandlers().put(ui.getSign(), animation);
            } else {
                if (!(animation instanceof OpacityAnimation) || view.getLayerType() != 0) {
                    return;
                }
                layoutAnimationManager.mLayerTypeChanged = true;
                view.setLayerType(2, null);
            }
        }

        public LayoutAnimationListener(LayoutAnimationManager layoutAnimationManager, String str) {
            this.mManagerRef = new WeakReference<>(layoutAnimationManager);
            this.mLayoutAnimationType = str;
        }
    }

    public void deleteView(LynxUI lynxUI) {
        View view = lynxUI.getView();
        if (view == null) {
            return;
        }
        this.mUI = new WeakReference<>(lynxUI);
        Animation animationCreateAnimation = this.mLayoutDeleteAnimation.createAnimation(lynxUI, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Rect(), this.mOriginAlpha);
        if (animationCreateAnimation == null) {
            lynxUI.updateLayout(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new Rect());
            return;
        }
        animationCreateAnimation.setAnimationListener(new LayoutAnimationListener(this, "layout-animation-delete"));
        addOnAttachStateChangeListenerToView(view, "layout-animation-delete");
        view.startAnimation(animationCreateAnimation);
    }

    private void addOnAttachStateChangeListenerToView(View view, String str) {
        if (getUI() == null) {
            return;
        }
        LynxOnAttachStateChangeListener lynxOnAttachStateChangeListener = this.mOnAttachStateChangeListener;
        if (lynxOnAttachStateChangeListener != null && lynxOnAttachStateChangeListener.mLayoutAnimationType.equals(str)) {
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.mOnAttachStateChangeListener;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        LynxOnAttachStateChangeListener lynxOnAttachStateChangeListener2 = new LynxOnAttachStateChangeListener(this, str);
        this.mOnAttachStateChangeListener = lynxOnAttachStateChangeListener2;
        view.addOnAttachStateChangeListener(lynxOnAttachStateChangeListener2);
    }

    public void updateLatestLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.mX = i;
        this.mY = i2;
        this.mWidth = i3;
        this.mHeight = i4;
        this.mPaddingLeft = i5;
        this.mPaddingTop = i6;
        this.mPaddingRight = i7;
        this.mPaddingBottom = i8;
        this.mMarginLeft = i9;
        this.mMarginTop = i10;
        this.mMarginRight = i11;
        this.mMarginBottom = i12;
        this.mBorderLeftWidth = i13;
        this.mBorderTopWidth = i14;
        this.mBorderRightWidth = i15;
        this.mBorderBottomWidth = i16;
        this.mBound = rect;
    }

    public void applyLayoutUpdate(LynxUI lynxUI, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        AbstractLayoutAnimation abstractLayoutAnimation;
        Animation animationCreateAnimation;
        View view = lynxUI.getView();
        this.mUI = new WeakReference<>(lynxUI);
        updateLatestLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        if (this.mOriginAlpha == -1.0f && view != null) {
            this.mOriginAlpha = view.getAlpha();
        }
        int sign = lynxUI.getSign();
        LayoutHandlingAnimation layoutHandlingAnimation = this.mLayoutHandlers.get(sign);
        if (layoutHandlingAnimation != null) {
            if (view != null && view.getAnimation() != null) {
                layoutHandlingAnimation.onLayoutUpdate(i, i2, i3, i4);
                return;
            }
            this.mLayoutHandlers.remove(sign);
        }
        if (lynxUI.getWidth() == 0 && lynxUI.getHeight() == 0) {
            abstractLayoutAnimation = this.mLayoutCreateAnimation;
        } else {
            abstractLayoutAnimation = this.mLayoutUpdateAnimation;
        }
        AbstractLayoutAnimation abstractLayoutAnimation2 = this.mLayoutDeleteAnimation;
        if (abstractLayoutAnimation2 != null && abstractLayoutAnimation2.isValid() && i3 == 0 && i4 == 0) {
            deleteView(lynxUI);
            return;
        }
        AbstractLayoutAnimation abstractLayoutAnimation3 = this.mLayoutDeleteAnimation;
        if ((abstractLayoutAnimation3 == null || !abstractLayoutAnimation3.isValid()) && i3 == 0 && i4 == 0) {
            lynxUI.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        if (abstractLayoutAnimation != null) {
            animationCreateAnimation = abstractLayoutAnimation.createAnimation(lynxUI, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect, this.mOriginAlpha);
        } else {
            animationCreateAnimation = null;
        }
        if ((animationCreateAnimation instanceof TranslateAnimation) && (lynxUI.getParent() instanceof UIShadowProxy)) {
            view = ((LynxUI) lynxUI.getParent()).getView();
        }
        if (animationCreateAnimation == null) {
            float f = this.mOriginAlpha;
            if (f != -1.0f) {
                view.setAlpha(f);
            }
            WeakReference<LynxUI> weakReference = this.mUI;
            if (weakReference != null) {
                weakReference.clear();
            }
            lynxUI.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
            return;
        }
        if (lynxUI.getWidth() == 0 && lynxUI.getHeight() == 0) {
            animationCreateAnimation.setAnimationListener(new LayoutAnimationListener(this, "layout-animation-create"));
            addOnAttachStateChangeListenerToView(view, "layout-animation-create");
        } else {
            animationCreateAnimation.setAnimationListener(new LayoutAnimationListener(this, "layout-animation-update"));
            addOnAttachStateChangeListenerToView(view, "layout-animation-update");
        }
        if (animationCreateAnimation instanceof LayoutHandlingAnimation) {
            lynxUI.requestLayout();
        } else {
            lynxUI.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        }
        lynxUI.onBeforeAnimation(i, i2, i3, i4, i5, i6, i7, i8);
        view.startAnimation(animationCreateAnimation);
    }
}
