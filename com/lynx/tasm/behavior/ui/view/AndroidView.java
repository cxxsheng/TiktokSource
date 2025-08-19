package com.lynx.tasm.behavior.ui.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.utils.BlurUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class AndroidView extends ViewGroup implements IDrawChildHook.IDrawChildHookBinding {
    public Bitmap mBlurBitmap;
    public Canvas mBlurCanvas;
    public float mBlurRadius;
    public int mBlurSampling;
    public boolean mConsumeHoverEvent;
    public IDrawChildHook mDrawChildHook;
    public WeakReference<GestureArenaManager> mGestureArenaManager;
    public String mImpressionId;
    public Boolean mInterceptGesture;
    public boolean mIsAttachToWindow;
    public boolean mNeedUsePreDrawListener;
    public final ViewTreeObserver.OnPreDrawListener mPreDrawListener;
    public boolean mPreDrawListenerAdded;
    public boolean nativeInteractionEnabled;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_view_AndroidView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_view_AndroidView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public IDrawChildHook getDrawChildHook() {
        return this.mDrawChildHook;
    }

    public String getImpressionId() {
        return this.mImpressionId;
    }

    private boolean isInterceptGestureNotNull() {
        if (this.mInterceptGesture != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$0() throws Throwable {
        updateBlur();
        return true;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        IDrawChildHook iDrawChildHook = this.mDrawChildHook;
        if (iDrawChildHook != null) {
            return iDrawChildHook.hasOverlappingRendering();
        }
        return super.hasOverlappingRendering();
    }

    private boolean isNeedInterceptGesture() {
        if (isInterceptGestureNotNull() && this.mInterceptGesture.booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        GestureArenaManager gestureArenaManager;
        super.computeScroll();
        WeakReference<GestureArenaManager> weakReference = this.mGestureArenaManager;
        if (weakReference != null && (gestureArenaManager = weakReference.get()) != null) {
            gestureArenaManager.computeScroll();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsAttachToWindow = true;
        if (this.mNeedUsePreDrawListener && !this.mPreDrawListenerAdded) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this.mPreDrawListener);
            this.mPreDrawListenerAdded = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsAttachToWindow = false;
        if (this.mPreDrawListenerAdded) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), this.mPreDrawListener);
            this.mPreDrawListenerAdded = false;
        }
    }

    public void removeBlur() {
        this.mBlurRadius = 0.0f;
        if (BlurUtils.removeEffect(this)) {
            return;
        }
        this.mNeedUsePreDrawListener = false;
        if (this.mPreDrawListenerAdded) {
            if (this.mIsAttachToWindow) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), this.mPreDrawListener);
                this.mPreDrawListenerAdded = false;
            }
            this.mBlurBitmap = null;
            this.mBlurCanvas = null;
        }
    }

    private void updateBlur() throws Throwable {
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            Bitmap bitmap = this.mBlurBitmap;
            if (bitmap == null || bitmap.getWidth() != width || this.mBlurBitmap.getHeight() != height) {
                this.mBlurBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.mBlurCanvas = new Canvas(this.mBlurBitmap);
            }
            this.mBlurBitmap.eraseColor(0);
            this.mBlurCanvas.save();
            super.draw(this.mBlurCanvas);
            this.mBlurCanvas.restore();
            Bitmap bitmapBlur = BlurUtils.blur(getContext(), this.mBlurBitmap, width, height, this.mBlurRadius, this.mBlurSampling);
            this.mBlurBitmap = bitmapBlur;
            this.mBlurCanvas.setBitmap(bitmapBlur);
            return;
        }
        this.mBlurBitmap = null;
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        this.mDrawChildHook = iDrawChildHook;
    }

    public void setBlurSampling(int i) {
        this.mBlurSampling = i;
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    public void setConsumeHoverEvent(boolean z) {
        this.mConsumeHoverEvent = z;
    }

    public void setImpressionId(String str) {
        this.mImpressionId = str;
    }

    public void setNativeInteractionEnabled(boolean z) {
        this.nativeInteractionEnabled = z;
    }

    public void interceptGesture(boolean z) {
        this.mInterceptGesture = Boolean.valueOf(z);
    }

    public void setGestureManager(GestureArenaManager gestureArenaManager) {
        this.mGestureArenaManager = new WeakReference<>(gestureArenaManager);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (!super.onHoverEvent(motionEvent) && !this.mConsumeHoverEvent) {
            return false;
        }
        return true;
    }

    public AndroidView(Context context) {
        super(context);
        this.mBlurSampling = 1;
        this.mPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.1Ebj
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.a.lambda$new$0();
            }
        };
        this.mConsumeHoverEvent = false;
        this.nativeInteractionEnabled = false;
    }

    public boolean com_lynx_tasm_behavior_ui_view_AndroidView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (isNeedInterceptGesture()) {
            return this.mInterceptGesture.booleanValue();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        IDrawChildHook iDrawChildHook = this.mDrawChildHook;
        if (iDrawChildHook != null) {
            iDrawChildHook.beforeDispatchDraw(canvas);
        }
        super.dispatchDraw(canvas);
        IDrawChildHook iDrawChildHook2 = this.mDrawChildHook;
        if (iDrawChildHook2 != null) {
            iDrawChildHook2.afterDispatchDraw(canvas);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Bitmap bitmap;
        IDrawChildHook iDrawChildHook = this.mDrawChildHook;
        if (iDrawChildHook != null) {
            iDrawChildHook.beforeDraw(canvas);
        }
        if (this.mBlurRadius != 0.0f && (bitmap = this.mBlurBitmap) != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            super.draw(canvas);
        }
        IDrawChildHook iDrawChildHook2 = this.mDrawChildHook;
        if (iDrawChildHook2 != null) {
            iDrawChildHook2.afterDraw(canvas);
        }
    }

    public void setBlur(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.mBlurRadius = f;
        if (BlurUtils.createEffect(this, f)) {
            return;
        }
        if (f == 0.0f) {
            removeBlur();
            return;
        }
        this.mNeedUsePreDrawListener = true;
        if (this.mIsAttachToWindow && !this.mPreDrawListenerAdded) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this.mPreDrawListener);
            setBackgroundColor(0);
            this.mPreDrawListenerAdded = true;
        }
    }

    public boolean com_lynx_tasm_behavior_ui_view_AndroidView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.nativeInteractionEnabled) {
            return true;
        }
        if (isInterceptGestureNotNull()) {
            if (motionEvent.getActionMasked() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (motionEvent.getActionMasked() == 2) {
                getParent().requestDisallowInterceptTouchEvent(this.mInterceptGesture.booleanValue());
                boolean zBooleanValue = this.mInterceptGesture.booleanValue();
                if (!this.mInterceptGesture.booleanValue()) {
                    return super.onTouchEvent(motionEvent);
                }
                return zBooleanValue;
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.mInterceptGesture = null;
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        IDrawChildHook iDrawChildHook = this.mDrawChildHook;
        if (iDrawChildHook != null) {
            return iDrawChildHook.getChildDrawingOrder(i, i2);
        }
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        IDrawChildHook iDrawChildHook;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (!getRootView().isLayoutRequested() && (iDrawChildHook = this.mDrawChildHook) != null) {
            iDrawChildHook.performMeasureChildrenUI();
        }
    }

    public static boolean com_lynx_tasm_behavior_ui_view_AndroidView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(AndroidView androidView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(androidView.com_lynx_tasm_behavior_ui_view_AndroidView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, androidView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_view_AndroidView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AndroidView androidView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(androidView.com_lynx_tasm_behavior_ui_view_AndroidView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, androidView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild;
        Rect rectBeforeDrawChild;
        IDrawChildHook iDrawChildHook = this.mDrawChildHook;
        if (iDrawChildHook != null && (rectBeforeDrawChild = iDrawChildHook.beforeDrawChild(canvas, view, j)) != null) {
            canvas.save();
            canvas.clipRect(rectBeforeDrawChild);
            zDrawChild = super.drawChild(canvas, view, j);
            canvas.restore();
        } else {
            zDrawChild = super.drawChild(canvas, view, j);
        }
        IDrawChildHook iDrawChildHook2 = this.mDrawChildHook;
        if (iDrawChildHook2 != null) {
            iDrawChildHook2.afterDrawChild(canvas, view, j);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        IDrawChildHook iDrawChildHook;
        if (!getRootView().isLayoutRequested() && (iDrawChildHook = this.mDrawChildHook) != null) {
            iDrawChildHook.performLayoutChildrenUI();
        }
    }
}
