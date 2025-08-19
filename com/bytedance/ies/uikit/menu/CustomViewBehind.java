package com.bytedance.ies.uikit.menu;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.menu.SlidingMenu;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes46.dex */
public class CustomViewBehind extends ViewGroup {
    public boolean mChildrenEnabled;
    public View mContent;
    public float mFadeDegree;
    public boolean mFadeEnabled;
    public final Paint mFadePaint;
    public int mMarginThreshold;
    public int mMode;
    public float mScrollScale;
    public View mSecondaryContent;
    public Drawable mSecondaryShadowDrawable;
    public int mSecondaryWidthOffset;
    public View mSelectedView;
    public Bitmap mSelectorDrawable;
    public boolean mSelectorEnabled;
    public Drawable mShadowDrawable;
    public int mShadowWidth;
    public int mTouchMode;
    public SlidingMenu.CanvasTransformer mTransformer;
    public CustomViewAbove mViewAbove;
    public int mWidthOffset;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_menu_CustomViewBehind_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_menu_CustomViewBehind_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public View getContent() {
        return this.mContent;
    }

    public int getMode() {
        return this.mMode;
    }

    public float getScrollScale() {
        return this.mScrollScale;
    }

    public View getSecondaryContent() {
        return this.mSecondaryContent;
    }

    public int getBehindWidth() {
        return this.mContent.getWidth();
    }

    public int getSecondaryBehindWidth() {
        return this.mSecondaryContent.getWidth();
    }

    private int getSelectorTop() {
        return this.mSelectedView.getTop() + ((this.mSelectedView.getHeight() - this.mSelectorDrawable.getHeight()) / 2);
    }

    public void setCanvasTransformer(SlidingMenu.CanvasTransformer canvasTransformer) {
        this.mTransformer = canvasTransformer;
    }

    public void setChildrenEnabled(boolean z) {
        this.mChildrenEnabled = z;
    }

    public void setCustomViewAbove(CustomViewAbove customViewAbove) {
        this.mViewAbove = customViewAbove;
    }

    public void setFadeEnabled(boolean z) {
        this.mFadeEnabled = z;
    }

    public void setScrollScale(float f) {
        this.mScrollScale = f;
    }

    public void setSelectorEnabled(boolean z) {
        this.mSelectorEnabled = z;
    }

    public void setTouchMode(int i) {
        this.mTouchMode = i;
    }

    public CustomViewBehind(Context context) {
        this(context, null);
    }

    public boolean com_bytedance_ies_uikit_menu_CustomViewBehind__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        return !this.mChildrenEnabled;
    }

    public boolean com_bytedance_ies_uikit_menu_CustomViewBehind__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return !this.mChildrenEnabled;
    }

    public void setSecondaryShadowDrawable(Drawable drawable) {
        this.mSecondaryShadowDrawable = drawable;
        invalidate();
    }

    public void setSecondaryWidthOffset(int i) {
        this.mSecondaryWidthOffset = i;
        requestLayout();
    }

    public void setSelectorBitmap(Bitmap bitmap) {
        this.mSelectorDrawable = bitmap;
        refreshDrawableState();
    }

    public void setShadowDrawable(Drawable drawable) {
        this.mShadowDrawable = drawable;
        invalidate();
    }

    public void setShadowWidth(int i) {
        this.mShadowWidth = i;
        invalidate();
    }

    public void setWidthOffset(int i) {
        this.mWidthOffset = i;
        requestLayout();
    }

    public void setContent(View view) {
        View view2 = this.mContent;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
        }
        this.mContent = view;
        addView(view);
    }

    public void setSecondaryContent(View view) {
        View view2 = this.mSecondaryContent;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
        }
        this.mSecondaryContent = view;
        addView(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.mTransformer != null) {
            canvas.save();
            this.mTransformer.transformCanvas(canvas, this.mViewAbove.getPercentOpen());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    public int getAbsLeftBound(View view) {
        int i = this.mMode;
        if (i != 0 && i != 2) {
            if (i == 1) {
                return view.getLeft();
            }
            return 0;
        }
        return view.getLeft() - getBehindWidth();
    }

    public int getAbsRightBound(View view) {
        int i = this.mMode;
        if (i == 0) {
            return view.getLeft();
        }
        if (i != 1 && i != 2) {
            return 0;
        }
        return view.getLeft() + getSecondaryBehindWidth();
    }

    public int getMenuPage(int i) {
        if (i > 1) {
            i = 2;
        } else if (i < 1) {
            i = 0;
        }
        int i2 = this.mMode;
        if (i2 == 0) {
            if (i > 1) {
                return 0;
            }
        } else if (i2 == 1 && i < 1) {
            return 2;
        }
        return i;
    }

    public boolean menuClosedSlideAllowed(float f) {
        int i = this.mMode;
        if (i == 0) {
            if (f <= 0.0f) {
                return false;
            }
            return true;
        }
        if (i == 1) {
            if (f >= 0.0f) {
                return false;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        return true;
    }

    public boolean menuOpenSlideAllowed(float f) {
        int i = this.mMode;
        if (i == 0) {
            if (f >= 0.0f) {
                return false;
            }
            return true;
        }
        if (i == 1) {
            if (f <= 0.0f) {
                return false;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        return true;
    }

    public void setFadeDegree(float f) {
        if (f <= 1.0f && f >= 0.0f) {
            this.mFadeDegree = f;
            return;
        }
        throw new IllegalStateException("The BehindFadeDegree must be between 0.0f and 1.0f");
    }

    public void setMode(int i) {
        if (i == 0 || i == 1) {
            View view = this.mContent;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.mSecondaryContent;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        }
        this.mMode = i;
    }

    public void setSelectedView(View view) {
        View view2 = this.mSelectedView;
        if (view2 != null) {
            view2.setTag(R.id.xqg, null);
            this.mSelectedView = null;
        }
        if (view != null && view.getParent() != null) {
            this.mSelectedView = view;
            view.setTag(R.id.xqg, "CustomViewBehindSelectedView");
            invalidate();
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        if (this.mTransformer != null) {
            invalidate();
        }
    }

    public CustomViewBehind(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFadePaint = new Paint();
        this.mSelectorEnabled = true;
        this.mMarginThreshold = (int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics());
    }

    public static boolean com_bytedance_ies_uikit_menu_CustomViewBehind_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(CustomViewBehind customViewBehind, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(customViewBehind.com_bytedance_ies_uikit_menu_CustomViewBehind__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, customViewBehind);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.men.CustomViewBehind", "com_bytedance_ies_uikit_menu_CustomViewBehind_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_ies_uikit_menu_CustomViewBehind_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CustomViewBehind customViewBehind, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(customViewBehind.com_bytedance_ies_uikit_menu_CustomViewBehind__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, customViewBehind);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.men.CustomViewBehind", "com_bytedance_ies_uikit_menu_CustomViewBehind_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean marginTouchAllowed(View view, int i) {
        int left = view.getLeft();
        int right = view.getRight();
        int i2 = this.mMode;
        if (i2 == 0) {
            if (i < left || i > this.mMarginThreshold + left) {
                return false;
            }
            return true;
        }
        if (i2 == 1) {
            if (i > right || i < right - this.mMarginThreshold) {
                return false;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if ((i < left || i > this.mMarginThreshold + left) && (i > right || i < right - this.mMarginThreshold)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = ViewGroup.getDefaultSize(0, i);
        int defaultSize2 = ViewGroup.getDefaultSize(0, i2);
        setMeasuredDimension(defaultSize, defaultSize2);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, 0, defaultSize - this.mWidthOffset);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, 0, defaultSize2);
        this.mContent.measure(childMeasureSpec, childMeasureSpec2);
        if (this.mSecondaryContent != null) {
            this.mSecondaryContent.measure(ViewGroup.getChildMeasureSpec(i, 0, defaultSize - this.mSecondaryWidthOffset), childMeasureSpec2);
        }
    }

    public void drawShadow(View view, Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.mShadowDrawable != null && this.mShadowWidth > 0) {
            int i2 = this.mMode;
            if (i2 == 0) {
                left = view.getLeft();
                i = this.mShadowWidth;
            } else {
                if (i2 == 1) {
                    right = view.getRight();
                } else if (i2 == 2) {
                    if (this.mSecondaryShadowDrawable != null) {
                        int right2 = view.getRight();
                        this.mSecondaryShadowDrawable.setBounds(right2, 0, this.mShadowWidth + right2, getHeight());
                        this.mSecondaryShadowDrawable.draw(canvas);
                    }
                    left = view.getLeft();
                    i = this.mShadowWidth;
                } else {
                    right = 0;
                }
                this.mShadowDrawable.setBounds(right, 0, this.mShadowWidth + right, getHeight());
                this.mShadowDrawable.draw(canvas);
            }
            right = left - i;
            this.mShadowDrawable.setBounds(right, 0, this.mShadowWidth + right, getHeight());
            this.mShadowDrawable.draw(canvas);
        }
    }

    public int getMenuLeft(View view, int i) {
        int i2 = this.mMode;
        if (i2 == 0) {
            if (i != 0) {
                if (i == 2) {
                    return view.getLeft();
                }
            } else {
                return view.getLeft() - getBehindWidth();
            }
        } else if (i2 == 1) {
            if (i != 0) {
                if (i == 2) {
                    return view.getLeft() + getSecondaryBehindWidth();
                }
            } else {
                return view.getLeft();
            }
        } else if (i2 == 2) {
            if (i != 0) {
                if (i == 2) {
                    return view.getLeft() + getSecondaryBehindWidth();
                }
            } else {
                return view.getLeft() - getBehindWidth();
            }
        }
        return view.getLeft();
    }

    public boolean menuOpenTouchAllowed(View view, int i, float f) {
        int i2 = this.mTouchMode;
        if (i2 != 0) {
            if (i2 == 1) {
                return true;
            }
            return false;
        }
        return menuTouchInQuickReturn(view, i, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
    
        if (r6 == 2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
    
        if (r6 == 0) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean menuTouchInQuickReturn(android.view.View r5, int r6, float r7) {
        /*
            r4 = this;
            int r3 = r4.mMode
            r2 = 1
            r1 = 0
            if (r3 == 0) goto Lb
            r0 = 2
            if (r3 != r0) goto L16
            if (r6 != 0) goto L1a
        Lb:
            int r0 = r5.getLeft()
            float r0 = (float) r0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            r2 = 0
        L15:
            return r2
        L16:
            if (r3 == r2) goto L1c
            if (r3 != r0) goto L27
        L1a:
            if (r6 != r0) goto L27
        L1c:
            int r0 = r5.getRight()
            float r0 = (float) r0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L26
            r2 = 0
        L26:
            return r2
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.menu.CustomViewBehind.menuTouchInQuickReturn(android.view.View, int, float):boolean");
    }

    public void drawFade(View view, Canvas canvas, float f) {
        int left;
        int right;
        int secondaryBehindWidth;
        if (!this.mFadeEnabled) {
            return;
        }
        int right2 = 0;
        this.mFadePaint.setColor(Color.argb((int) (this.mFadeDegree * 255.0f * Math.abs(1.0f - f)), 0, 0, 0));
        int i = this.mMode;
        if (i == 0) {
            right2 = view.getLeft() - getBehindWidth();
            left = view.getLeft();
        } else {
            if (i == 1) {
                right2 = view.getRight();
                right = view.getRight();
                secondaryBehindWidth = getSecondaryBehindWidth();
            } else if (i == 2) {
                canvas.drawRect(view.getLeft() - getSecondaryBehindWidth(), 0.0f, view.getLeft(), getHeight(), this.mFadePaint);
                right2 = view.getRight();
                right = view.getRight();
                secondaryBehindWidth = getSecondaryBehindWidth();
            } else {
                left = 0;
            }
            left = right + secondaryBehindWidth;
        }
        canvas.drawRect(right2, 0.0f, left, getHeight(), this.mFadePaint);
    }

    public void drawSelector(View view, Canvas canvas, float f) {
        View view2;
        if (this.mSelectorEnabled && this.mSelectorDrawable != null && (view2 = this.mSelectedView) != null && ((String) view2.getTag(R.id.xqg)).equals("CustomViewBehindSelectedView")) {
            canvas.save();
            int width = (int) (this.mSelectorDrawable.getWidth() * f);
            int i = this.mMode;
            if (i == 0) {
                int left = view.getLeft();
                int i2 = left - width;
                canvas.clipRect(i2, 0, left, getHeight());
                canvas.drawBitmap(this.mSelectorDrawable, i2, getSelectorTop(), (Paint) null);
            } else if (i == 1) {
                int right = view.getRight();
                canvas.clipRect(right, 0, width + right, getHeight());
                canvas.drawBitmap(this.mSelectorDrawable, r5 - r2.getWidth(), getSelectorTop(), (Paint) null);
            }
            canvas.restore();
        }
    }

    public void scrollBehindTo(View view, int i, int i2) {
        int i3;
        int i4;
        int i5 = this.mMode;
        int i6 = 4;
        int i7 = 0;
        if (i5 == 0) {
            if (i < view.getLeft()) {
                i6 = 0;
            }
            scrollTo((int) ((i + getBehindWidth()) * this.mScrollScale), i2);
        } else if (i5 == 1) {
            if (i > view.getLeft()) {
                i6 = 0;
            }
            scrollTo((int) ((getSecondaryBehindWidth() - getWidth()) + ((i - getSecondaryBehindWidth()) * this.mScrollScale)), i2);
        } else {
            if (i5 == 2) {
                View view2 = this.mContent;
                if (i >= view.getLeft()) {
                    i3 = 4;
                } else {
                    i3 = 0;
                }
                view2.setVisibility(i3);
                View view3 = this.mSecondaryContent;
                if (i <= view.getLeft()) {
                    i4 = 4;
                } else {
                    i4 = 0;
                }
                view3.setVisibility(i4);
                if (i != 0) {
                    i6 = 0;
                }
                if (i <= view.getLeft()) {
                    scrollTo((int) ((i + getBehindWidth()) * this.mScrollScale), i2);
                } else {
                    scrollTo((int) ((getSecondaryBehindWidth() - getWidth()) + ((i - getSecondaryBehindWidth()) * this.mScrollScale)), i2);
                }
            }
            setVisibility(i7);
        }
        i7 = i6;
        setVisibility(i7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.mContent.layout(0, 0, i5 - this.mWidthOffset, i6);
        View view = this.mSecondaryContent;
        if (view != null) {
            view.layout(0, 0, i5 - this.mSecondaryWidthOffset, i6);
        }
    }
}
