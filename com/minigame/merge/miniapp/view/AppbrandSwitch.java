package com.minigame.merge.miniapp.view;

import X.InterfaceC494830JLy;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.CompoundButton;
import com.bytedance.minigame.merge.appbase.util.ResUtils;

/* loaded from: classes14.dex */
public class AppbrandSwitch extends CompoundButton {

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f8314t = {R.attr.state_checked};
    public Drawable a;
    public Drawable b;
    public final int c;
    public int d;
    public int e;
    public final int f;
    public float g;
    public float h;
    public final VelocityTracker i;
    public final int j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8315m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public final Rect s;

    public void setToggleInterceptor(InterfaceC494830JLy interfaceC494830JLy) {
    }

    public Drawable getThumbDrawable() {
        return this.a;
    }

    public Drawable getTrackDrawable() {
        return this.b;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        super.toggle();
    }

    private boolean getTargetCheckedState() {
        if (this.k >= getThumbScrollRange() / 2) {
            return true;
        }
        return false;
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return 0;
        }
        drawable.getPadding(this.s);
        int i = this.l - this.n;
        Rect rect = this.s;
        return (i - rect.left) - rect.right;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setState(drawableState);
        }
        Drawable drawable2 = this.b;
        if (drawable2 != null) {
            drawable2.setState(drawableState);
        }
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.l;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.d;
        }
        return compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.l;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.d;
        }
        return compoundPaddingRight;
    }

    public void setSwitchPadding(int i) {
        this.d = i;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        this.a = drawable;
        requestLayout();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(ResUtils.getDrawable(i));
    }

    public void setTrackDrawable(Drawable drawable) {
        this.b = drawable;
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(ResUtils.getDrawable(i));
    }

    private void setThumbPosition(boolean z) {
        float thumbScrollRange;
        if (z) {
            thumbScrollRange = getThumbScrollRange();
        } else {
            thumbScrollRange = 0.0f;
        }
        this.k = thumbScrollRange;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        setThumbPosition(isChecked());
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(iArrOnCreateDrawableState, f8314t);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a && drawable != this.b) {
            return false;
        }
        return true;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.o;
        int i2 = this.p;
        int i3 = this.q;
        int i4 = this.r;
        this.b.setBounds(i, i2, i3, i4);
        this.b.draw(canvas);
        canvas.save();
        this.b.getPadding(this.s);
        Rect rect = this.s;
        int i5 = i + rect.left;
        canvas.clipRect(i5, i2, i3 - rect.right, i4);
        this.a.getPadding(this.s);
        int i6 = (int) (this.k + 0.5f);
        Rect rect2 = this.s;
        this.a.setBounds((i5 - rect2.left) + i6, i2, i5 + i6 + this.n + rect2.right, i4);
        this.a.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.view.AppbrandSwitch.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public AppbrandSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.i = VelocityTracker.obtain();
        this.s = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040141, com.ss.android.ugc.aweme.R.attr.__res_0x7f040142, com.ss.android.ugc.aweme.R.attr.__res_0x7f040143, com.ss.android.ugc.aweme.R.attr.__res_0x7f040144}, 0, 0);
        this.a = typedArrayObtainStyledAttributes.getDrawable(2);
        this.b = typedArrayObtainStyledAttributes.getDrawable(3);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f = viewConfiguration.getScaledTouchSlop();
        this.j = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.a == null) {
            this.a = ResUtils.getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f0847fb);
        }
        if (this.b == null) {
            this.b = ResUtils.getDrawable(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08486a);
        }
        Drawable drawable = this.b;
        if (drawable != null && this.a != null) {
            int iMax = Math.max(this.c, drawable.getIntrinsicWidth());
            int intrinsicHeight = this.b.getIntrinsicHeight();
            this.n = this.a.getIntrinsicWidth();
            this.l = iMax;
            this.f8315m = intrinsicHeight;
            setMeasuredDimension(iMax, intrinsicHeight);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        setThumbPosition(isChecked());
        int width = getWidth() - getPaddingRight();
        int i6 = width - this.l;
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 48) {
                if (gravity != 80) {
                    paddingTop = 0;
                    height = 0;
                } else {
                    height = getHeight() - getPaddingBottom();
                    paddingTop = height - this.f8315m;
                }
                this.o = i6;
                this.p = paddingTop;
                this.r = height;
                this.q = width;
            }
            paddingTop = getPaddingTop();
            i5 = this.f8315m;
        } else {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i5 = this.f8315m;
            paddingTop = paddingTop2 - (i5 / 2);
        }
        height = i5 + paddingTop;
        this.o = i6;
        this.p = paddingTop;
        this.r = height;
        this.q = width;
    }
}
