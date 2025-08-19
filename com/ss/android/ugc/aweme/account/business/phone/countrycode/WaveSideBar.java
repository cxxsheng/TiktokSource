package com.ss.android.ugc.aweme.account.business.phone.countrycode;

import X.C0XNL;
import X.C1692760u2h;
import X.InterfaceC811260VlJ;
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
import java.util.Arrays;

/* loaded from: classes30.dex */
public class WaveSideBar extends View {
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
    public boolean f8407m;
    public int n;
    public int o;
    public InterfaceC811260VlJ p;
    public float q;

    public String[] getDefaultIndexItems() {
        return r;
    }

    public void setLazyRespond(boolean z) {
        this.f8407m = z;
    }

    public void setOnSelectIndexItemListener(InterfaceC811260VlJ interfaceC811260VlJ) {
        this.p = interfaceC811260VlJ;
    }

    public void setMaxOffset(int i) {
        this.h = i;
        invalidate();
    }

    public void setIndexItems(String... strArr) {
        this.a = (String[]) Arrays.copyOf(strArr, strArr.length);
        requestLayout();
    }

    public void setTextColor(int i) {
        this.e = i;
        this.d.setColor(i);
        invalidate();
    }

    public void setPosition(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("the position must be POSITION_RIGHT or POSITION_LEFT");
        }
        this.n = i;
        requestLayout();
    }

    public void setTextSize(float f) {
        if (this.f == f) {
            return;
        }
        this.f = f;
        this.d.setTextSize(f);
        invalidate();
    }

    public void setTextAlign(int i) {
        if (this.o == i) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.d.setTextAlign(Paint.Align.RIGHT);
                } else {
                    throw new IllegalArgumentException("the alignment must be TEXT_ALIGN_CENTER, TEXT_ALIGN_LEFT or TEXT_ALIGN_RIGHT");
                }
            } else {
                this.d.setTextAlign(Paint.Align.LEFT);
            }
        } else {
            this.d.setTextAlign(Paint.Align.CENTER);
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
        super.onDraw(canvas);
        int length = this.a.length;
        int i = 0;
        while (true) {
            int i2 = 255;
            if (i < length) {
                float f3 = this.q;
                float f4 = this.g;
                float f5 = i;
                float f6 = f3 + (f4 * f5);
                float f7 = 0.0f;
                if (this.b != -1) {
                    float fAbs = Math.abs(this.c - ((f5 * f4) + (f4 / 2.0f))) / this.g;
                    fMax = Math.max(1.0f - ((fAbs * fAbs) / 16.0f), 0.0f);
                } else {
                    fMax = 0.0f;
                }
                if (i != this.b) {
                    i2 = (int) ((1.0f - fMax) * 255.0f);
                }
                this.d.setAlpha(i2);
                Paint paint = this.d;
                float f8 = this.f;
                paint.setTextSize(f8 + (f8 * fMax));
                if (this.n == 1) {
                    int i3 = this.o;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                paddingLeft = getPaddingLeft() + this.k;
                                f2 = this.h;
                            }
                        } else {
                            paddingLeft = getPaddingLeft();
                            f2 = this.h;
                        }
                    } else {
                        paddingLeft = getPaddingLeft() + (this.k / 2.0f);
                        f2 = this.h;
                    }
                    f7 = paddingLeft + (f2 * fMax);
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
                        width = (getWidth() - getPaddingRight()) - (this.k / 2.0f);
                        f = this.h;
                    }
                    f7 = width - (f * fMax);
                }
                canvas.drawText(this.a[i], f7, f6, this.d);
                i++;
            } else {
                this.d.setAlpha(255);
                this.d.setTextSize(this.f);
                return;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int length;
        boolean zOnTouchEvent;
        InterfaceC811260VlJ interfaceC811260VlJ;
        InterfaceC811260VlJ interfaceC811260VlJ2;
        InterfaceC811260VlJ interfaceC811260VlJ3;
        if (this.a.length == 0) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            float y = motionEvent.getY();
            float x = motionEvent.getX();
            float height = y - ((getHeight() / 2) - (this.j / 2.0f));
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
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            zOnTouchEvent = super.onTouchEvent(motionEvent);
                        }
                        if (this.f8407m) {
                            interfaceC811260VlJ2.LIZ(this.a[this.b]);
                        }
                        this.b = -1;
                        this.l = false;
                        invalidate();
                        zOnTouchEvent = true;
                    } else {
                        if (this.l && !this.f8407m && (interfaceC811260VlJ3 = this.p) != null) {
                            interfaceC811260VlJ3.LIZ(this.a[this.b]);
                        }
                        invalidate();
                        zOnTouchEvent = true;
                    }
                } else {
                    if (this.f8407m && (interfaceC811260VlJ2 = this.p) != null) {
                        interfaceC811260VlJ2.LIZ(this.a[this.b]);
                    }
                    this.b = -1;
                    this.l = false;
                    invalidate();
                    zOnTouchEvent = true;
                }
            } else if (this.i.contains(x, y)) {
                this.l = true;
                if (!this.f8407m && (interfaceC811260VlJ = this.p) != null) {
                    interfaceC811260VlJ.LIZ(this.a[this.b]);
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
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.countrycode.WaveSideBar", "com_ss_android_ugc_aweme_account_business_phone_countrycode_WaveSideBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float paddingRight;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        Paint.FontMetrics fontMetrics = this.d.getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        this.g = f;
        String[] strArr = this.a;
        this.j = strArr.length * f;
        for (String str : strArr) {
            this.k = Math.max(this.k, this.d.measureText(str));
        }
        if (this.n == 1) {
            paddingRight = 0.0f;
        } else {
            paddingRight = (size2 - this.k) - getPaddingRight();
        }
        float paddingLeft = this.n == 1 ? getPaddingLeft() + paddingRight + this.k : size2;
        float f2 = size / 2;
        float f3 = this.j;
        float f4 = f2 - (f3 / 2.0f);
        this.i.set(paddingRight, f4, paddingLeft, f3 + f4);
        float length = this.a.length;
        float f5 = this.g;
        float f6 = f2 - ((length * f5) / 2.0f);
        float f7 = fontMetrics.descent;
        float f8 = fontMetrics.ascent;
        this.q = (f6 + ((f5 / 2.0f) - ((f7 - f8) / 2.0f))) - f8;
    }

    public WaveSideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = -1;
        this.c = -1.0f;
        this.i = new RectF();
        this.l = false;
        this.f8407m = false;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c50, R.attr.__res_0x7f040c51, R.attr.__res_0x7f040c52, R.attr.__res_0x7f040c53, R.attr.__res_0x7f040c54, R.attr.__res_0x7f040c55});
        this.f8407m = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.e = typedArrayObtainStyledAttributes.getColor(4, -7829368);
        this.f = typedArrayObtainStyledAttributes.getDimension(5, TypedValue.applyDimension(2, 14, displayMetrics));
        this.h = typedArrayObtainStyledAttributes.getDimension(1, TypedValue.applyDimension(1, 80, displayMetrics));
        this.n = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.o = typedArrayObtainStyledAttributes.getInt(3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.a = getDefaultIndexItems();
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        this.d.setColor(this.e);
        this.d.setTextSize(this.f);
        Paint paint2 = this.d;
        synchronized (C1692760u2h.LIZ()) {
        }
        paint2.setTypeface(null);
        int i = this.o;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.d.setTextAlign(Paint.Align.RIGHT);
                    return;
                }
                return;
            }
            this.d.setTextAlign(Paint.Align.LEFT);
            return;
        }
        this.d.setTextAlign(Paint.Align.CENTER);
    }
}
