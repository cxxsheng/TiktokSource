package com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker;

import X.AbstractC21325818Qz;
import X.C0M4U;
import X.C0XNL;
import X.C1692760u2h;
import X.InterfaceC2235091CTg;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class LiveCDNumberPicker extends View {
    public VelocityTracker A;
    public int B;
    public int C;
    public InterfaceC2235091CTg D;
    public AbstractC21325818Qz E;
    public int F;
    public ArrayList<Integer> a;
    public ArrayList<Boolean> b;
    public int c;
    public int d;
    public Integer e;
    public Integer f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11078m;
    public float n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f11079t;
    public int u;
    public final Paint v;
    public int w;
    public int x;
    public int y;
    public OverScroller z;

    public final int getCurrentPosition() {
        return this.j;
    }

    public final boolean getWrapSelectorPick() {
        return this.k;
    }

    public final String getCurrentItem() {
        return LIZIZ(this.j);
    }

    private final int getItemHeight() {
        return getHeight() / (this.l - 2);
    }

    public final void LJI() {
        Paint paint = this.v;
        synchronized (C1692760u2h.LIZ()) {
        }
        paint.setTypeface(null);
    }

    private final int getGapHeight() {
        int itemHeight = getItemHeight();
        Paint.FontMetricsInt fontMetricsInt = this.v.getFontMetricsInt();
        return itemHeight - Math.abs(fontMetricsInt.bottom + fontMetricsInt.top);
    }

    public final String getMaxValue() {
        AbstractC21325818Qz abstractC21325818Qz = this.E;
        if (abstractC21325818Qz != null) {
            Intrinsics.checkNotNull(abstractC21325818Qz);
            return abstractC21325818Qz.LIZLLL(this.d);
        }
        return String.valueOf(this.d);
    }

    public final String getMinValue() {
        AbstractC21325818Qz abstractC21325818Qz = this.E;
        if (abstractC21325818Qz != null) {
            Intrinsics.checkNotNull(abstractC21325818Qz);
            return abstractC21325818Qz.LIZLLL(this.c);
        }
        return String.valueOf(this.c);
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        int suggestedMinimumWidth = super.getSuggestedMinimumWidth();
        if (this.f11078m > 0) {
            return Math.max(suggestedMinimumWidth, ((int) UIUtils.dip2Px(getContext(), 48.0f)) * this.f11078m);
        }
        return suggestedMinimumWidth;
    }

    public final void LIZLLL() {
        this.s = getItemHeight();
        Paint.FontMetricsInt fontMetricsInt = this.v.getFontMetricsInt();
        this.f11079t = Math.abs(fontMetricsInt.bottom + fontMetricsInt.top);
        this.r = getGapHeight();
        int i = this.s;
        int i2 = ((this.h * i) + ((this.f11079t + i) / 2)) - (i * this.g);
        this.q = i2;
        this.p = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r8 = this;
            java.util.ArrayList<java.lang.Integer> r0 = r8.a
            java.lang.String r7 = "selectorItemIndices"
            r6 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r6
        Lb:
            r0.clear()
            java.util.ArrayList<java.lang.Boolean> r0 = r8.b
            java.lang.String r5 = "selectorItemValidStatus"
            if (r0 != 0) goto L18
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r6
        L18:
            r0.clear()
            java.lang.Integer r0 = r8.f
            r4 = 0
            if (r0 == 0) goto L79
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.intValue()
            int r0 = r8.c
            if (r1 < r0) goto L79
            java.lang.Integer r0 = r8.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 <= 0) goto L7d
            java.lang.Integer r0 = r8.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
        L3f:
            r8.j = r0
            int r3 = r8.l
        L43:
            if (r4 >= r3) goto L7f
            int r2 = r8.j
            int r0 = r8.g
            int r0 = r4 - r0
            int r2 = r2 + r0
            boolean r0 = r8.k
            if (r0 == 0) goto L54
            int r2 = r8.LIZJ(r2)
        L54:
            java.util.ArrayList<java.lang.Integer> r1 = r8.a
            if (r1 != 0) goto L5c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r1 = r6
        L5c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.add(r0)
            java.util.ArrayList<java.lang.Boolean> r1 = r8.b
            if (r1 != 0) goto L6b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r1 = r6
        L6b:
            boolean r0 = r8.LJFF(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.add(r0)
            int r4 = r4 + 1
            goto L43
        L79:
            int r0 = r8.c
            if (r0 > 0) goto L3f
        L7d:
            r0 = 0
            goto L3f
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker.LJ():void");
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        OverScroller overScroller = this.z;
        Intrinsics.checkNotNull(overScroller);
        if (overScroller.computeScrollOffset()) {
            OverScroller overScroller2 = this.z;
            Intrinsics.checkNotNull(overScroller2);
            int currX = overScroller2.getCurrX();
            OverScroller overScroller3 = this.z;
            Intrinsics.checkNotNull(overScroller3);
            int currY = overScroller3.getCurrY();
            if (this.u == 0) {
                OverScroller overScroller4 = this.z;
                Intrinsics.checkNotNull(overScroller4);
                this.u = overScroller4.getStartY();
            }
            scrollBy(currX, currY - this.u);
            this.u = currY;
            invalidate();
            return;
        }
        if (this.o) {
            return;
        }
        this.u = 0;
        int i = this.q - this.p;
        int iAbs = Math.abs(i);
        int i2 = this.s;
        if (iAbs > i2 / 2) {
            if (i > 0) {
                i2 = -i2;
            }
            i += i2;
        }
        if (i == 0) {
            return;
        }
        OverScroller overScroller5 = this.z;
        Intrinsics.checkNotNull(overScroller5);
        overScroller5.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, i, 800);
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        int iMeasureText;
        int suggestedMinimumHeight = super.getSuggestedMinimumHeight();
        if (this.f11078m > 0) {
            this.v.setTextSize(this.y * 1.3f);
            if (this.E != null) {
                iMeasureText = this.i;
            } else {
                iMeasureText = (int) this.v.measureText(String.valueOf(this.c));
                int iMeasureText2 = (int) this.v.measureText(String.valueOf(this.d));
                this.v.setTextSize(this.y * 1.0f);
                if (iMeasureText <= iMeasureText2) {
                    iMeasureText = iMeasureText2;
                }
            }
            return Math.max(suggestedMinimumHeight, iMeasureText);
        }
        return suggestedMinimumHeight;
    }

    public final void setMaxValidValue(Integer num) {
        this.e = num;
    }

    public final void setMaxValue(int i) {
        this.d = i;
    }

    public final void setMaxWidth(int i) {
        this.i = i;
    }

    public final void setMinValidValue(Integer num) {
        this.f = num;
    }

    public final void setMinValue(int i) {
        this.c = i;
    }

    public final void setMultiply(int i) {
        this.F = i;
    }

    public final void setUnselectedTextColor(int i) {
        this.x = i;
    }

    public final void setOnValueChangedListener(InterfaceC2235091CTg onValueChangeListener) {
        Intrinsics.checkNotNullParameter(onValueChangeListener, "onValueChangeListener");
        this.D = onValueChangeListener;
    }

    public final void setWrapSelectorWheel(boolean z) {
        this.k = z;
        invalidate();
    }

    public final void setSelectedTextColor(int i) {
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
        invalidate();
    }

    public final void setTextAlign(Paint.Align align) {
        Intrinsics.checkNotNullParameter(align, "align");
        this.v.setTextAlign(align);
    }

    public final void setTypeface(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.v.setTypeface(typeface);
    }

    public final int LIZJ(int i) {
        int i2 = this.d;
        if (i > i2) {
            int i3 = this.c;
            return (i3 + ((i - i2) % ((i2 - i3) + 1))) - 1;
        }
        int i4 = this.c;
        if (i < i4) {
            return (i2 - ((i4 - i) % ((i2 - i4) + 1))) + 1;
        }
        return i;
    }

    public final boolean LJFF(int i) {
        Integer num = this.f;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (i < num.intValue()) {
                return false;
            }
        }
        Integer num2 = this.e;
        if (num2 != null) {
            Intrinsics.checkNotNull(num2);
            if (i > num2.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final String LIZIZ(int i) {
        AbstractC21325818Qz abstractC21325818Qz = this.E;
        if (abstractC21325818Qz != null) {
            Intrinsics.checkNotNull(abstractC21325818Qz);
            return abstractC21325818Qz.LIZLLL(i);
        }
        if (!this.k) {
            if (i > this.d || i < this.c) {
                return "";
            }
            return C0M4U.LJ(i * this.F);
        }
        return C0M4U.LJ(LIZJ(i));
    }

    public final void LJII(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        ArrayList<Integer> arrayList = this.a;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectorItemIndices");
            arrayList = null;
        }
        arrayList.clear();
        int i2 = this.l;
        for (int i3 = 0; i3 < i2; i3++) {
            int iLIZJ = this.j + (i3 - this.g);
            if (this.k) {
                iLIZJ = LIZJ(iLIZJ);
            }
            ArrayList<Integer> arrayList2 = this.a;
            if (arrayList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectorItemIndices");
                arrayList2 = null;
            }
            arrayList2.add(Integer.valueOf(iLIZJ));
        }
        invalidate();
    }

    public final void setPickerItemCount(int i) {
        int i2 = i + 2;
        this.l = i2;
        this.g = (i2 - 1) / 2;
        int i3 = i2 - 2;
        this.f11078m = i3;
        this.h = (i3 - 1) / 2;
        this.a = new ArrayList<>(this.l);
        this.b = new ArrayList<>(this.l);
        LJ();
        LIZLLL();
        invalidate();
        invalidate();
    }

    public final void setValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC21325818Qz abstractC21325818Qz = this.E;
        int iLJIIIZ = 0;
        if (abstractC21325818Qz != null) {
            Intrinsics.checkNotNull(abstractC21325818Qz);
            abstractC21325818Qz.LIZJ(value);
            iLJIIIZ = LJIIIZ(0);
        } else {
            try {
                iLJIIIZ = LJIIIZ(Integer.parseInt(value));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.dat58.liv571", "gpos", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        LJII(iLJIIIZ);
    }

    public final int LJIIIZ(int i) {
        if (!this.k) {
            Integer num = this.e;
            if (num == null) {
                int i2 = this.d;
                if (i > i2) {
                    return i2;
                }
            } else {
                Intrinsics.checkNotNull(num);
                if (i > num.intValue()) {
                    Integer num2 = this.e;
                    Intrinsics.checkNotNull(num2);
                    return num2.intValue();
                }
            }
            Integer num3 = this.f;
            if (num3 == null) {
                int i3 = this.c;
                if (i < i3) {
                    return i3;
                }
            } else {
                Intrinsics.checkNotNull(num3);
                if (i < num3.intValue()) {
                    Integer num4 = this.f;
                    Intrinsics.checkNotNull(num4);
                    return num4.intValue();
                }
            }
            return i;
        }
        return LIZJ(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r9) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.A;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            Integer numValueOf = null;
            int iIntValue = 0;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        if (this.o) {
                            this.o = false;
                        }
                        VelocityTracker velocityTracker2 = this.A;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                        }
                        this.A = null;
                    }
                } else {
                    float y = event.getY() - this.n;
                    if (!this.o && Math.abs(y) > this.B) {
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        if (y > 0.0f) {
                            y -= this.B;
                        } else {
                            y += this.B;
                        }
                        this.o = true;
                    }
                    if (this.o) {
                        scrollBy(0, (int) y);
                        invalidate();
                        this.n = event.getY();
                    }
                }
            } else if (this.o) {
                this.o = false;
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker3 = this.A;
                if (velocityTracker3 != null) {
                    velocityTracker3.computeCurrentVelocity(1000, this.C);
                }
                VelocityTracker velocityTracker4 = this.A;
                if (velocityTracker4 != null) {
                    numValueOf = Integer.valueOf((int) velocityTracker4.getYVelocity());
                }
                this.u = 0;
                OverScroller overScroller = this.z;
                if (overScroller != null) {
                    int scrollX = getScrollX();
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                    overScroller.fling(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, iIntValue, 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, (int) (getItemHeight() * 0.7d));
                }
                postInvalidateOnAnimation();
                VelocityTracker velocityTracker5 = this.A;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                }
                this.A = null;
            } else {
                int y2 = (((int) event.getY()) / this.s) - this.h;
                this.u = 0;
                OverScroller overScroller2 = this.z;
                Intrinsics.checkNotNull(overScroller2);
                overScroller2.startScroll(0, 0, 0, (-this.s) * y2, 300);
                invalidate();
            }
        } else {
            OverScroller overScroller3 = this.z;
            Intrinsics.checkNotNull(overScroller3);
            if (!overScroller3.isFinished()) {
                OverScroller overScroller4 = this.z;
                Intrinsics.checkNotNull(overScroller4);
                overScroller4.forceFinished(true);
            }
            this.n = event.getY();
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.dat58.liv571", "com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDNumberPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJIIIIZZ(LiveCDNumberPicker liveCDNumberPicker, AbstractC21325818Qz abstractC21325818Qz) {
        liveCDNumberPicker.E = abstractC21325818Qz;
        Intrinsics.checkNotNull(abstractC21325818Qz);
        liveCDNumberPicker.e = abstractC21325818Qz.LIZ();
        liveCDNumberPicker.f = abstractC21325818Qz.LIZIZ();
        liveCDNumberPicker.LJ();
        liveCDNumberPicker.invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        setMeasuredDimension(LIZ(getSuggestedMinimumWidth(), layoutParams.width, i) + getPaddingLeft() + getPaddingRight(), LIZ(getSuggestedMinimumHeight(), layoutParams.height, i2) + getPaddingTop() + getPaddingBottom());
    }

    public LiveCDNumberPicker(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        int i;
        int i2;
        super(context, attributeSet);
        this.q = Integer.MIN_VALUE;
        Paint paint = new Paint();
        this.v = paint;
        this.F = 1;
        boolean z = false;
        if (context != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408d4, R.attr.__res_0x7f0408e4, R.attr.__res_0x7f040910, R.attr.__res_0x7f040913, R.attr.__res_0x7f040c04, R.attr.__res_0x7f040d81, R.attr.__res_0x7f040da4, R.attr.__res_0x7f040f16, R.attr.__res_0x7f040f42}, 0, 0);
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        int i3 = (typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getInt(7, 5) : 5) + 2;
        this.l = i3;
        this.g = (i3 - 1) / 2;
        int i4 = i3 - 2;
        this.f11078m = i4;
        this.h = (i4 - 1) / 2;
        this.a = new ArrayList<>(this.l);
        this.b = new ArrayList<>(this.l);
        if (typedArrayObtainStyledAttributes != null) {
            i = typedArrayObtainStyledAttributes.getInt(2, Integer.MIN_VALUE);
        } else {
            i = 0;
        }
        this.c = i;
        if (typedArrayObtainStyledAttributes != null) {
            i2 = typedArrayObtainStyledAttributes.getInt(0, UserPublishActiveness.INVALID_VALUE);
        } else {
            i2 = 0;
        }
        this.d = i2;
        if (typedArrayObtainStyledAttributes != null) {
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.e = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, 0));
            }
            if (typedArrayObtainStyledAttributes != null) {
                if (typedArrayObtainStyledAttributes.hasValue(3)) {
                    this.f = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(3, 0));
                }
                z = typedArrayObtainStyledAttributes.getBoolean(8, false);
            }
        }
        this.k = z;
        this.z = new OverScroller(context, new DecelerateInterpolator(2.5f));
        Intrinsics.checkNotNull(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.B = viewConfiguration.getScaledTouchSlop();
        this.C = viewConfiguration.getScaledMaximumFlingVelocity() / 4;
        viewConfiguration.getScaledMinimumFlingVelocity();
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c13);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c15);
        this.y = (int) UIUtils.dip2Px(context, 15.0f);
        paint.setAntiAlias(true);
        paint.setAntiAlias(true);
        paint.setTextSize(this.y);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setTextAlign(Paint.Align.CENTER);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        LJ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r1 <= r0.intValue()) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        if (r1 >= r0.intValue()) goto L44;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void scrollBy(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker.scrollBy(int, int):void");
    }

    public static int LIZ(int i, int i2, int i3) {
        int size = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(View.MeasureSpec.getMode(i3));
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                return size;
            }
            if (i2 != -2 && i2 != -1) {
                return i2;
            }
            return i;
        }
        if (i2 != -2) {
            if (i2 == -1) {
                return size;
            }
            return RangesKt___RangesKt.coerceAtMost(i2, size);
        }
        return RangesKt___RangesKt.coerceAtMost(i, size);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            LIZLLL();
        }
    }
}
