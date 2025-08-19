package com.bytedance.ies.dmt.ui.widget.setting.checkable;

import X.C840000WqZ;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class DmtSettingSwitch extends View {
    public static final int[] v = {R.attr.__res_0x7f040d31};
    public static final C840000WqZ w;
    public Drawable a;
    public float b;
    public int c;
    public int d;
    public int e;
    public Rect f;
    public final RectF g;
    public ColorStateList h;
    public ObjectAnimator i;
    public boolean isChecked;
    public final Paint j;
    public final int k;
    public OnCheckedChangeListener l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7586m;
    public final VelocityTracker n;
    public int o;
    public float p;
    public float q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7587t;
    public boolean u;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch, boolean z);
    }

    public DmtSettingSwitch() {
        throw null;
    }

    public Drawable getThumbDrawable() {
        return this.a;
    }

    public Rect getThumbRect() {
        return this.f;
    }

    public int getTrackPadding() {
        return this.d;
    }

    public int getTrackRadius() {
        return this.e;
    }

    public ColorStateList getTrackTintList() {
        return this.h;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    private int getThumbScrollRange() {
        return getMeasuredWidth() - this.c;
    }

    private boolean getTargetCheckedState() {
        if (this.b > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0WqZ] */
    static {
        final Class<Float> cls = Float.class;
        w = new Property<DmtSettingSwitch, Float>(cls) { // from class: X.0WqZ
            @Override // android.util.Property
            public final Float get(DmtSettingSwitch dmtSettingSwitch) {
                return Float.valueOf(dmtSettingSwitch.b);
            }

            @Override // android.util.Property
            public final void set(DmtSettingSwitch dmtSettingSwitch, Float f) {
                dmtSettingSwitch.setThumbPosition(f.floatValue());
            }
        };
    }

    private int getThumbOffset() {
        float f;
        if (ViewCompat.getLayoutDirection(this) == 1) {
            f = 1.0f - this.b;
        } else {
            f = this.b;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    public void setEnableTouch(boolean z) {
        this.f7587t = z;
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.l = onCheckedChangeListener;
    }

    public void setThumbDrawable(Drawable drawable) {
        this.a = drawable;
    }

    public void setThumbRect(Rect rect) {
        this.f = rect;
    }

    public void setTrackPadding(int i) {
        this.d = i;
    }

    public void setTrackRadius(int i) {
        this.e = i;
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.h = colorStateList;
    }

    public void setThumbPosition(float f) {
        this.b = f;
        invalidate();
    }

    @Override // android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.isChecked) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String str;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            str = this.r;
        } else {
            str = this.s;
        }
        if (str != null) {
            accessibilityEvent.getText().add(str);
        }
    }

    public void setCheckedWithoutAnimator(boolean z) {
        float f;
        if (this.isChecked != z) {
            this.isChecked = z;
            OnCheckedChangeListener onCheckedChangeListener = this.l;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
        refreshDrawableState();
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        setThumbPosition(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int[] drawableState = getDrawableState();
        ColorStateList colorStateList = this.h;
        if (colorStateList != null) {
            this.j.setColor(colorStateList.getColorForState(drawableState, -65536));
        }
        RectF rectF = this.g;
        rectF.left = 0.0f;
        rectF.right = getMeasuredWidth();
        RectF rectF2 = this.g;
        rectF2.top = this.d;
        rectF2.bottom = getMeasuredHeight() - this.d;
        RectF rectF3 = this.g;
        int i = this.e;
        canvas.drawRoundRect(rectF3, i, i, this.j);
        this.f.left = getThumbOffset();
        Rect rect = this.f;
        rect.right = rect.left + this.c;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
            this.a.setState(drawableState);
            this.a.draw(canvas);
        }
    }

    public void setChecked(boolean z) {
        if (this.isChecked != z) {
            this.isChecked = z;
            OnCheckedChangeListener onCheckedChangeListener = this.l;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
        refreshDrawableState();
        float f = 1.0f;
        if (getWindowToken() != null && ViewCompat.isLaidOut(this)) {
            if (!z) {
                f = 0.0f;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, w, f);
            this.i = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(250L);
            this.i.setAutoCancel(true);
            this.i.start();
            return;
        }
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!z) {
            f = 0.0f;
        }
        setThumbPosition(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Drawable drawable = this.a;
        if (drawable == null) {
            super.onMeasure(i, i2);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = this.a.getIntrinsicHeight();
        Rect rect = this.f;
        rect.left = 0;
        rect.top = 0;
        rect.right = intrinsicWidth;
        this.c = intrinsicWidth;
        rect.bottom = intrinsicHeight;
        this.a.setBounds(rect);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            setMeasuredDimension(size, intrinsicHeight);
        } else {
            setMeasuredDimension(intrinsicWidth * 2, intrinsicHeight);
        }
    }

    public DmtSettingSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.j = paint;
        this.n = VelocityTracker.obtain();
        this.f7587t = true;
        this.u = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040dc0, R.attr.__res_0x7f040e20, R.attr.__res_0x7f040e21, R.attr.__res_0x7f040e22});
        this.a = typedArrayObtainStyledAttributes.getDrawable(0);
        this.h = typedArrayObtainStyledAttributes.getColorStateList(3);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.r = context.getString(R.string.__res_0x7f111ef3);
        this.s = context.getString(R.string.__res_0x7f111ef2);
        typedArrayObtainStyledAttributes.recycle();
        paint.setAntiAlias(true);
        this.f = new Rect();
        this.g = new RectF();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.k = viewConfiguration.getScaledTouchSlop();
        this.f7586m = viewConfiguration.getScaledMinimumFlingVelocity();
    }
}
