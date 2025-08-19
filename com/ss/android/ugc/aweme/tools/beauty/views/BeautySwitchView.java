package com.ss.android.ugc.aweme.tools.beauty.views;

import X.C839210WpI;
import X.InterfaceC839220WpJ;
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
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySwitchView;

/* loaded from: classes14.dex */
public class BeautySwitchView extends View {

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f13070t = {R.attr.__res_0x7f040d31};
    public static final C839210WpI u;
    public Drawable a;
    public float b;
    public int c;
    public int d;
    public int e;
    public Rect f;
    public final RectF g;
    public boolean h;
    public ColorStateList i;
    public ObjectAnimator j;
    public final Paint k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC839220WpJ f13071m;
    public final int n;
    public final VelocityTracker o;
    public int p;
    public float q;
    public float r;
    public boolean s;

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
        return this.i;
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

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0WpI] */
    static {
        final Class<Float> cls = Float.class;
        u = new Property<BeautySwitchView, Float>(cls) { // from class: X.0WpI
            @Override // android.util.Property
            public final Float get(BeautySwitchView beautySwitchView) {
                return Float.valueOf(beautySwitchView.b);
            }

            @Override // android.util.Property
            public final void set(BeautySwitchView beautySwitchView, Float f) {
                beautySwitchView.setThumbPosition(f.floatValue());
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
        this.s = z;
    }

    public void setOnCheckedChangeListener(InterfaceC839220WpJ interfaceC839220WpJ) {
        this.f13071m = interfaceC839220WpJ;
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
        this.i = colorStateList;
    }

    public void setThumbPosition(float f) {
        this.b = f;
        invalidate();
    }

    @Override // android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.h) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f13070t);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int[] drawableState = getDrawableState();
        ColorStateList colorStateList = this.i;
        if (colorStateList != null) {
            this.k.setColor(colorStateList.getColorForState(drawableState, -65536));
        }
        RectF rectF = this.g;
        rectF.left = 0.0f;
        rectF.right = getMeasuredWidth();
        RectF rectF2 = this.g;
        rectF2.top = this.d;
        rectF2.bottom = getMeasuredHeight() - this.d;
        RectF rectF3 = this.g;
        int i = this.e;
        canvas.drawRoundRect(rectF3, i, i, this.k);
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
        if (this.h != z) {
            this.h = z;
            InterfaceC839220WpJ interfaceC839220WpJ = this.f13071m;
            if (interfaceC839220WpJ != null) {
                interfaceC839220WpJ.onCheckedChanged(z);
            }
        }
        refreshDrawableState();
        float f = 1.0f;
        if (getWindowToken() != null && ViewCompat.isLaidOut(this)) {
            if (!z) {
                f = 0.0f;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, u, f);
            this.j = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(250L);
            this.j.setAutoCancel(true);
            this.j.start();
            return;
        }
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!z) {
            f = 0.0f;
        }
        setThumbPosition(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.views.BeautySwitchView.onTouchEvent(android.view.MotionEvent):boolean");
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

    public BeautySwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.k = paint;
        this.o = VelocityTracker.obtain();
        this.s = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04015e, R.attr.__res_0x7f04015f, R.attr.__res_0x7f040160, R.attr.__res_0x7f040161, R.attr.__res_0x7f0401e6, R.attr.__res_0x7f0401e7, R.attr.__res_0x7f0401e8, R.attr.__res_0x7f0401e9});
        this.a = typedArrayObtainStyledAttributes.getDrawable(4);
        this.i = typedArrayObtainStyledAttributes.getColorStateList(7);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
        typedArrayObtainStyledAttributes.recycle();
        paint.setAntiAlias(true);
        this.f = new Rect();
        this.g = new RectF();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.l = viewConfiguration.getScaledTouchSlop();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
    }
}
