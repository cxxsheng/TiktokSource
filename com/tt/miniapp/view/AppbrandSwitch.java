package com.tt.miniapp.view;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.CompoundButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class AppbrandSwitch extends CompoundButton {
    public static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    public boolean mDisableCustomizeTouchEvent;
    public int mMinFlingVelocity;
    public int mSwitchBottom;
    public int mSwitchHeight;
    public int mSwitchLeft;
    public int mSwitchMinWidth;
    public int mSwitchPadding;
    public int mSwitchRight;
    public int mSwitchTop;
    public int mSwitchWidth;
    public final Rect mTempRect;
    public Drawable mThumbDrawable;
    public float mThumbPosition;
    public int mThumbWidth;
    public int mTouchMode;
    public int mTouchSlop;
    public float mTouchX;
    public float mTouchY;
    public Drawable mTrackDrawable;
    public VelocityTracker mVelocityTracker;
    public ToggleInterceptor toggleInterceptor;

    /* loaded from: classes4.dex */
    public interface ToggleInterceptor {
        boolean intercept();
    }

    public void disableCustomizeTouchEvent() {
        this.mDisableCustomizeTouchEvent = true;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_AppbrandSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public Drawable getThumbDrawable() {
        return this.mThumbDrawable;
    }

    public Drawable getTrackDrawable() {
        return this.mTrackDrawable;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        ToggleInterceptor toggleInterceptor = this.toggleInterceptor;
        if (toggleInterceptor != null && toggleInterceptor.intercept()) {
            return;
        }
        super.toggle();
    }

    private boolean getTargetCheckedState() {
        if (this.mThumbPosition >= getThumbScrollRange() / 2) {
            return true;
        }
        return false;
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.mTrackDrawable;
        if (drawable == null) {
            return 0;
        }
        drawable.getPadding(this.mTempRect);
        int i = this.mSwitchWidth - this.mThumbWidth;
        Rect rect = this.mTempRect;
        return (i - rect.left) - rect.right;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mThumbDrawable;
        if (drawable != null) {
            drawable.setState(drawableState);
        }
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null) {
            drawable2.setState(drawableState);
        }
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.mSwitchWidth;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.mSwitchPadding;
        }
        return compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.mSwitchWidth;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.mSwitchPadding;
        }
        return compoundPaddingRight;
    }

    public void animateThumbToCheckedState(boolean z) {
        setChecked(z);
    }

    public void setToggleInterceptor(ToggleInterceptor toggleInterceptor) {
        this.toggleInterceptor = toggleInterceptor;
    }

    public AppbrandSwitch(Context context) {
        this(context, null);
    }

    public void setSwitchPadding(int i) {
        this.mSwitchPadding = i;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        this.mThumbDrawable = drawable;
        requestLayout();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(ResUtils.getDrawable(i));
    }

    public void setTrackDrawable(Drawable drawable) {
        this.mTrackDrawable = drawable;
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(ResUtils.getDrawable(i));
    }

    private void cancelSuperTouch(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void setThumbPosition(boolean z) {
        float thumbScrollRange;
        if (z) {
            thumbScrollRange = getThumbScrollRange();
        } else {
            thumbScrollRange = 0.0f;
        }
        this.mThumbPosition = thumbScrollRange;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        setThumbPosition(isChecked());
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.mThumbDrawable && drawable != this.mTrackDrawable) {
            return false;
        }
        return true;
    }

    private void stopDrag(MotionEvent motionEvent) {
        boolean z;
        boolean targetCheckedState = false;
        this.mTouchMode = 0;
        if (motionEvent.getAction() == 1 && isEnabled()) {
            z = true;
        } else {
            z = false;
        }
        cancelSuperTouch(motionEvent);
        if (z) {
            this.mVelocityTracker.computeCurrentVelocity(1000);
            float xVelocity = this.mVelocityTracker.getXVelocity();
            if (Math.abs(xVelocity) > this.mMinFlingVelocity) {
                if (xVelocity > 0.0f) {
                    targetCheckedState = true;
                }
            } else {
                targetCheckedState = getTargetCheckedState();
            }
            animateThumbToCheckedState(targetCheckedState);
            return;
        }
        animateThumbToCheckedState(isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.mSwitchLeft;
        int i2 = this.mSwitchTop;
        int i3 = this.mSwitchRight;
        int i4 = this.mSwitchBottom;
        this.mTrackDrawable.setBounds(i, i2, i3, i4);
        this.mTrackDrawable.draw(canvas);
        canvas.save();
        this.mTrackDrawable.getPadding(this.mTempRect);
        Rect rect = this.mTempRect;
        int i5 = i + rect.left;
        canvas.clipRect(i5, i2, i3 - rect.right, i4);
        this.mThumbDrawable.getPadding(this.mTempRect);
        int i6 = (int) (this.mThumbPosition + 0.5f);
        Rect rect2 = this.mTempRect;
        this.mThumbDrawable.setBounds((i5 - rect2.left) + i6, i2, i5 + i6 + this.mThumbWidth + rect2.right, i4);
        this.mThumbDrawable.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_tt_miniapp_view_AppbrandSwitch__onTouchEvent$___twin___(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.mDisableCustomizeTouchEvent
            if (r0 == 0) goto L9
            boolean r0 = super.onTouchEvent(r8)
            return r0
        L9:
            android.view.VelocityTracker r0 = r7.mVelocityTracker
            r0.addMovement(r8)
            int r0 = r8.getActionMasked()
            r4 = 0
            r5 = 3
            r3 = 1
            if (r0 == 0) goto L92
            r2 = 2
            if (r0 == r3) goto L7e
            if (r0 == r2) goto L24
            if (r0 == r5) goto L7e
        L1e:
            int r0 = r7.mTouchMode
            if (r0 == 0) goto L23
            r4 = 1
        L23:
            return r4
        L24:
            int r0 = r7.mTouchMode
            if (r0 == r3) goto L51
            if (r0 != r2) goto L1e
            float r2 = r8.getX()
            float r0 = r7.mTouchX
            float r0 = r2 - r0
            float r1 = r7.mThumbPosition
            float r1 = r1 + r0
            int r0 = r7.getThumbScrollRange()
            float r0 = (float) r0
            float r1 = java.lang.Math.min(r1, r0)
            r0 = 0
            float r1 = java.lang.Math.max(r0, r1)
            float r0 = r7.mThumbPosition
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto L50
            r7.mThumbPosition = r1
            r7.mTouchX = r2
            r7.invalidate()
        L50:
            return r3
        L51:
            float r5 = r8.getX()
            float r6 = r8.getY()
            float r0 = r7.mTouchX
            float r0 = r5 - r0
            float r1 = java.lang.Math.abs(r0)
            int r0 = r7.mTouchSlop
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L77
            float r0 = r7.mTouchY
            float r0 = r6 - r0
            float r1 = java.lang.Math.abs(r0)
            int r0 = r7.mTouchSlop
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1e
        L77:
            r7.mTouchMode = r2
            r7.mTouchX = r5
            r7.mTouchY = r6
            return r3
        L7e:
            int r0 = r7.mTouchMode
            if (r0 != r2) goto L86
            r7.stopDrag(r8)
            return r3
        L86:
            if (r0 == r3) goto Lb8
            if (r0 == r5) goto Lb8
            r7.mTouchMode = r4
            android.view.VelocityTracker r0 = r7.mVelocityTracker
            r0.clear()
            goto L1e
        L92:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            float r2 = r8.getX()
            float r1 = r8.getY()
            boolean r0 = r7.isEnabled()
            if (r0 == 0) goto L1e
            boolean r0 = r7.hitThumb(r2, r1)
            if (r0 == 0) goto Lb5
            r7.mTouchMode = r3
        Laf:
            r7.mTouchX = r2
            r7.mTouchY = r1
            goto L1e
        Lb5:
            r7.mTouchMode = r5
            goto Laf
        Lb8:
            r7.mTouchMode = r4
            android.view.VelocityTracker r0 = r7.mVelocityTracker
            r0.clear()
            r7.toggle()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.AppbrandSwitch.com_tt_miniapp_view_AppbrandSwitch__onTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    public AppbrandSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_tt_miniapp_view_AppbrandSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandSwitch appbrandSwitch, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandSwitch.com_tt_miniapp_view_AppbrandSwitch__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandSwitch);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.AppbrandSwitch", "com_tt_miniapp_view_AppbrandSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private boolean hitThumb(float f, float f2) {
        this.mThumbDrawable.getPadding(this.mTempRect);
        int i = this.mSwitchTop;
        int i2 = this.mTouchSlop;
        int i3 = i - i2;
        int i4 = (this.mSwitchLeft + ((int) (this.mThumbPosition + 0.5f))) - i2;
        int i5 = this.mThumbWidth + i4;
        Rect rect = this.mTempRect;
        int i6 = i5 + rect.left + rect.right + i2;
        int i7 = this.mSwitchBottom + i2;
        if (f > i4 && f < i6 && f2 > i3 && f2 < i7) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Drawable drawable = this.mTrackDrawable;
        if (drawable != null && this.mThumbDrawable != null) {
            int iMax = Math.max(this.mSwitchMinWidth, drawable.getIntrinsicWidth());
            int intrinsicHeight = this.mTrackDrawable.getIntrinsicHeight();
            this.mThumbWidth = this.mThumbDrawable.getIntrinsicWidth();
            this.mSwitchWidth = iMax;
            this.mSwitchHeight = intrinsicHeight;
            setMeasuredDimension(iMax, intrinsicHeight);
        }
    }

    public AppbrandSwitch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mTempRect = new Rect();
        this.mDisableCustomizeTouchEvent = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040141, com.ss.android.ugc.aweme.R.attr.__res_0x7f040142, com.ss.android.ugc.aweme.R.attr.__res_0x7f040143, com.ss.android.ugc.aweme.R.attr.__res_0x7f040144}, i, 0);
        this.mThumbDrawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.mTrackDrawable = typedArrayObtainStyledAttributes.getDrawable(3);
        if (this.mThumbDrawable == null) {
            this.mThumbDrawable = ResUtils.getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0809cb);
        }
        if (this.mTrackDrawable == null) {
            this.mTrackDrawable = ResUtils.getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0846e9);
        }
        this.mSwitchMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mSwitchPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        setThumbPosition(isChecked());
        int width = getWidth() - getPaddingRight();
        int i6 = width - this.mSwitchWidth;
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 48) {
                if (gravity != 80) {
                    paddingTop = 0;
                    height = 0;
                } else {
                    height = getHeight() - getPaddingBottom();
                    paddingTop = height - this.mSwitchHeight;
                }
                this.mSwitchLeft = i6;
                this.mSwitchTop = paddingTop;
                this.mSwitchBottom = height;
                this.mSwitchRight = width;
            }
            paddingTop = getPaddingTop();
            i5 = this.mSwitchHeight;
        } else {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i5 = this.mSwitchHeight;
            paddingTop = paddingTop2 - (i5 / 2);
        }
        height = i5 + paddingTop;
        this.mSwitchLeft = i6;
        this.mSwitchTop = paddingTop;
        this.mSwitchBottom = height;
        this.mSwitchRight = width;
    }
}
