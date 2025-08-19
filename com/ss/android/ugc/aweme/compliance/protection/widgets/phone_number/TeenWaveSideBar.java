package com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number;

import X.C0XNL;
import X.C1692760u2h;
import X.InterfaceC811290VlM;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TeenWaveSideBar extends View {
    public static final String[] r = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
    public String[] a;
    public int b;
    public float c;
    public Paint d;
    public int e;
    public float f;
    public float g;
    public float h;
    public final RectF i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9257m;
    public int n;
    public int o;
    public InterfaceC811290VlM p;
    public float q;

    public final String[] getDefaultIndexItems() {
        return r;
    }

    public final void setLazyRespond(boolean z) {
        this.f9257m = z;
    }

    public final void setOnSelectIndexItemListener(InterfaceC811290VlM interfaceC811290VlM) {
        this.p = interfaceC811290VlM;
    }

    public final void setMaxOffset(int i) {
        this.h = i;
        invalidate();
    }

    public final void setTextColor(int i) {
        this.e = i;
        Paint paint = this.d;
        Intrinsics.checkNotNull(paint);
        paint.setColor(i);
        invalidate();
    }

    public final void setPosition(int i) {
        if (i != 0 && i != 1) {
            "the position must be POSITION_RIGHT or POSITION_LEFT".toString();
            throw new IllegalArgumentException("the position must be POSITION_RIGHT or POSITION_LEFT");
        }
        this.n = i;
        requestLayout();
    }

    public final void setTextSize(float f) {
        if (this.f == f) {
            return;
        }
        this.f = f;
        Paint paint = this.d;
        Intrinsics.checkNotNull(paint);
        paint.setTextSize(f);
        invalidate();
    }

    public final void setIndexItems(String... indexItems) {
        Intrinsics.checkNotNullParameter(indexItems, "indexItems");
        ArrayList arrayList = new ArrayList();
        for (String str : indexItems) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        this.a = (String[]) arrayList.toArray(new String[0]);
        requestLayout();
    }

    public final void setTextAlign(int i) {
        if (this.o == i) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Paint paint = this.d;
                    Intrinsics.checkNotNull(paint);
                    paint.setTextAlign(Paint.Align.RIGHT);
                } else {
                    throw new IllegalArgumentException("the alignment must be TEXT_ALIGN_CENTER, TEXT_ALIGN_LEFT or TEXT_ALIGN_RIGHT");
                }
            } else {
                Paint paint2 = this.d;
                Intrinsics.checkNotNull(paint2);
                paint2.setTextAlign(Paint.Align.LEFT);
            }
        } else {
            Paint paint3 = this.d;
            Intrinsics.checkNotNull(paint3);
            paint3.setTextAlign(Paint.Align.CENTER);
        }
        this.o = i;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMax;
        float width;
        float f;
        float paddingLeft;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int length = this.a.length;
        int i = 0;
        while (true) {
            int i2 = 255;
            if (i < length) {
                float f3 = this.q + (this.g * i);
                float paddingLeft2 = 0.0f;
                if (this.b != -1) {
                    float fAbs = (float) (Math.abs(this.c - ((r2 * r3) + (r3 / 2))) / this.g);
                    fMax = Math.max(1 - ((fAbs * fAbs) / 16), 0.0f);
                } else {
                    fMax = 0.0f;
                }
                if (i != this.b) {
                    i2 = (int) (255 * (1 - fMax));
                }
                Paint paint = this.d;
                Intrinsics.checkNotNull(paint);
                paint.setAlpha(i2);
                Paint paint2 = this.d;
                Intrinsics.checkNotNull(paint2);
                float f4 = this.f;
                paint2.setTextSize(f4 + (f4 * fMax));
                if (this.n == 1) {
                    int i3 = this.o;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                paddingLeft2 = getPaddingLeft() + this.k + (this.h * fMax);
                            }
                        } else {
                            paddingLeft = getPaddingLeft();
                            f2 = this.h;
                        }
                    } else {
                        paddingLeft = getPaddingLeft() + (this.k / 2);
                        f2 = this.h;
                    }
                    paddingLeft2 = paddingLeft + (f2 * fMax);
                } else {
                    int i4 = this.o;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                width = getWidth() - getPaddingRight();
                                f = this.h;
                            }
                        } else {
                            width = (getWidth() - getPaddingRight()) - this.k;
                            f = this.h;
                        }
                    } else {
                        width = (getWidth() - getPaddingRight()) - (this.k / 2);
                        f = this.h;
                    }
                    paddingLeft2 = width - (f * fMax);
                }
                String str = this.a[i];
                Paint paint3 = this.d;
                Intrinsics.checkNotNull(paint3);
                canvas.drawText(str, paddingLeft2, f3, paint3);
                i++;
            } else {
                Paint paint4 = this.d;
                Intrinsics.checkNotNull(paint4);
                paint4.setAlpha(255);
                Paint paint5 = this.d;
                Intrinsics.checkNotNull(paint5);
                paint5.setTextSize(this.f);
                return;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        int length;
        boolean zOnTouchEvent;
        InterfaceC811290VlM interfaceC811290VlM;
        InterfaceC811290VlM interfaceC811290VlM2;
        InterfaceC811290VlM interfaceC811290VlM3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.length == 0) {
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            float y = event.getY();
            float x = event.getX();
            float height = y - ((getHeight() / 2) - (this.j / 2));
            this.c = height;
            if (height <= 0.0f) {
                length = 0;
            } else {
                length = (int) (height / this.g);
                String[] strArr = this.a;
                if (length >= strArr.length) {
                    length = strArr.length - 1;
                }
            }
            this.b = length;
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            zOnTouchEvent = super.onTouchEvent(event);
                        }
                        if (this.f9257m) {
                            Intrinsics.checkNotNull(interfaceC811290VlM2);
                            interfaceC811290VlM2.LIZ(this.a[this.b]);
                        }
                        this.b = -1;
                        this.l = false;
                        invalidate();
                        zOnTouchEvent = true;
                    } else {
                        if (this.l && !this.f9257m && (interfaceC811290VlM3 = this.p) != null) {
                            Intrinsics.checkNotNull(interfaceC811290VlM3);
                            interfaceC811290VlM3.LIZ(this.a[this.b]);
                        }
                        invalidate();
                        zOnTouchEvent = true;
                    }
                } else {
                    if (this.f9257m && (interfaceC811290VlM2 = this.p) != null) {
                        Intrinsics.checkNotNull(interfaceC811290VlM2);
                        interfaceC811290VlM2.LIZ(this.a[this.b]);
                    }
                    this.b = -1;
                    this.l = false;
                    invalidate();
                    zOnTouchEvent = true;
                }
            } else if (this.i.contains(x, y)) {
                this.l = true;
                if (!this.f9257m && (interfaceC811290VlM = this.p) != null) {
                    Intrinsics.checkNotNull(interfaceC811290VlM);
                    interfaceC811290VlM.LIZ(this.a[this.b]);
                }
                invalidate();
                zOnTouchEvent = true;
            } else {
                this.b = -1;
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.pho54.TeenWaveSideBar", "com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenWaveSideBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenWaveSideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.c = -1.0f;
        this.i = new RectF();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400df, R.attr.__res_0x7f0400e0, R.attr.__res_0x7f0400e1, R.attr.__res_0x7f0400e2, R.attr.__res_0x7f0400e3, R.attr.__res_0x7f0400e4});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f9257m = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.e = typedArrayObtainStyledAttributes.getColor(4, -7829368);
        this.f = typedArrayObtainStyledAttributes.getDimension(5, TypedValue.applyDimension(2, 14, displayMetrics));
        this.h = typedArrayObtainStyledAttributes.getDimension(1, TypedValue.applyDimension(1, 80, displayMetrics));
        this.n = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.o = typedArrayObtainStyledAttributes.getInt(3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.a = getDefaultIndexItems();
        Paint paint = new Paint();
        this.d = paint;
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        Paint paint2 = this.d;
        Intrinsics.checkNotNull(paint2);
        paint2.setColor(this.e);
        Paint paint3 = this.d;
        Intrinsics.checkNotNull(paint3);
        paint3.setTextSize(this.f);
        Paint paint4 = this.d;
        Intrinsics.checkNotNull(paint4);
        synchronized (C1692760u2h.LIZ()) {
        }
        paint4.setTypeface(null);
        int i = this.o;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Paint paint5 = this.d;
                    Intrinsics.checkNotNull(paint5);
                    paint5.setTextAlign(Paint.Align.RIGHT);
                    return;
                }
                return;
            }
            Paint paint6 = this.d;
            Intrinsics.checkNotNull(paint6);
            paint6.setTextAlign(Paint.Align.LEFT);
            return;
        }
        Paint paint7 = this.d;
        Intrinsics.checkNotNull(paint7);
        paint7.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float paddingRight;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        Paint paint = this.d;
        Intrinsics.checkNotNull(paint);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        this.g = f;
        String[] strArr = this.a;
        this.j = strArr.length * f;
        for (String str : strArr) {
            float f2 = this.k;
            Paint paint2 = this.d;
            Intrinsics.checkNotNull(paint2);
            this.k = Math.max(f2, paint2.measureText(str));
        }
        if (this.n == 1) {
            paddingRight = 0.0f;
        } else {
            paddingRight = (size2 - this.k) - getPaddingRight();
        }
        float paddingLeft = this.n == 1 ? getPaddingLeft() + paddingRight + this.k : size2;
        float f3 = size / 2;
        float f4 = this.j;
        float f5 = 2;
        float f6 = f3 - (f4 / f5);
        this.i.set(paddingRight, f6, paddingLeft, f4 + f6);
        float length = this.a.length;
        float f7 = this.g;
        float f8 = f3 - ((length * f7) / f5);
        float f9 = fontMetrics.descent;
        float f10 = fontMetrics.ascent;
        this.q = (f8 + ((f7 / f5) - ((f9 - f10) / f5))) - f10;
    }
}
