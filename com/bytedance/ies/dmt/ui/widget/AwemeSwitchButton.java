package com.bytedance.ies.dmt.ui.widget;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.InterfaceC835360Wj5;
import X.ViewOnClickListenerC303160Bnj;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.Checkable;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.AwemeSwitchButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;

/* loaded from: classes14.dex */
public class AwemeSwitchButton extends View implements Checkable {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f7581J;
    public InterfaceC835360Wj5 K;
    public final AccelerateInterpolator a;
    public final Paint b;
    public final Path c;
    public final Path d;
    public final RectF e;
    public float f;
    public float g;
    public RadialGradient h;
    public final float i;
    public final float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7582m;
    public View.OnClickListener n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7583t;
    public boolean u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.u;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setOpened(!this.u);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.u;
        return savedState;
    }

    public static final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3d
            @Override // android.os.Parcelable.Creator
            public final AwemeSwitchButton.SavedState[] newArray(int i) {
                return new AwemeSwitchButton.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final AwemeSwitchButton.SavedState createFromParcel(Parcel parcel) {
                return new AwemeSwitchButton.SavedState(parcel);
            }
        };
        public boolean a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = 1 == parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a ? 1 : 0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        LIZIZ(z);
    }

    public void setShadow(boolean z) {
        this.f7583t = z;
        invalidate();
    }

    public void setOnStateChangedListener(InterfaceC835360Wj5 interfaceC835360Wj5) {
        if (interfaceC835360Wj5 != null) {
            this.K = interfaceC835360Wj5;
            return;
        }
        throw new IllegalArgumentException("empty listener");
    }

    public void setOpened(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 1;
        }
        if (i == this.k) {
            return;
        }
        LIZ(i);
    }

    public final void LIZ(int i) {
        if (!this.u) {
            if (i == 4) {
                this.u = true;
            }
        } else if (i == 1) {
            this.u = false;
        }
        this.l = this.k;
        this.k = i;
        postInvalidate();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        boolean z = savedState.a;
        this.u = z;
        if (z) {
            i = 4;
        } else {
            i = 1;
        }
        this.k = i;
        invalidate();
    }

    public final void LIZIZ(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 1;
        }
        int i2 = this.k;
        if (i == i2) {
            return;
        }
        if (i != 4 ? !(i != 1 || (i2 != 4 && i2 != 3)) : !(i2 != 1 && i2 != 2)) {
            this.f = 1.0f;
        }
        this.g = 1.0f;
        LIZ(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = this.k;
        boolean zOnTouchEvent = true;
        if ((i == 4 || i == 1) && this.f * this.g == 0.0f) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    int i2 = this.k;
                    this.l = i2;
                    this.g = 1.0f;
                    if (i2 == 1) {
                        LIZ(2);
                        this.K.LIZIZ(this);
                    } else if (i2 == 4) {
                        LIZ(3);
                        this.K.LIZ(this);
                    }
                    View.OnClickListener onClickListener = this.n;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                }
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.awe134", "com_bytedance_ies_dmt_ui_widget_AwemeSwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener viewOnClickListenerC303160Bnj;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC303160Bnj = new C0E4J(this, onClickListener);
        } else {
            viewOnClickListenerC303160Bnj = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC303160Bnj = new OnClickListenerDelegate(this, viewOnClickListenerC303160Bnj);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC303160Bnj = new AdViewOnClickDelegate(viewOnClickListenerC303160Bnj);
        } else {
            if (viewOnClickListenerC303160Bnj != null) {
            }
            super.setOnClickListener(viewOnClickListenerC303160Bnj);
            this.n = onClickListener;
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC303160Bnj = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC303160Bnj);
        }
        super.setOnClickListener(viewOnClickListenerC303160Bnj);
        this.n = onClickListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01be  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.dmt.ui.widget.AwemeSwitchButton.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (mode != 1073741824) {
            int paddingLeft = ((int) ((getResources().getDisplayMetrics().density * 70.0f) + 0.5f)) + getPaddingLeft() + getPaddingRight();
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(paddingLeft, size);
            } else {
                size = paddingLeft;
            }
        }
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != 1073741824) {
            int paddingTop = ((int) (size * this.i)) + getPaddingTop() + getPaddingBottom();
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(paddingTop, size2);
            } else {
                size2 = paddingTop;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public AwemeSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new AccelerateInterpolator(2.0f);
        this.b = new Paint();
        this.c = new Path();
        this.d = new Path();
        this.e = new RectF();
        this.i = 0.5f;
        this.j = 0.1f;
        this.f7582m = false;
        this.K = new InterfaceC835360Wj5() { // from class: X.0Wj4
            @Override // X.InterfaceC835360Wj5
            public final void LIZ(AwemeSwitchButton awemeSwitchButton) {
                this.LIZ.LIZIZ(false);
            }

            @Override // X.InterfaceC835360Wj5
            public final void LIZIZ(AwemeSwitchButton awemeSwitchButton) {
                this.LIZ.LIZIZ(true);
            }
        };
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040634, R.attr.__res_0x7f040769, R.attr.__res_0x7f04096a, R.attr.__res_0x7f04096b, R.attr.__res_0x7f040a20, R.attr.__res_0x7f040a21, R.attr.__res_0x7f040ab0, R.attr.__res_0x7f040c12});
        int color = typedArrayObtainStyledAttributes.getColor(4, -11806877);
        this.o = color;
        int color2 = typedArrayObtainStyledAttributes.getColor(5, -12925358);
        this.p = color2;
        this.q = typedArrayObtainStyledAttributes.getColor(2, -1842205);
        this.r = typedArrayObtainStyledAttributes.getColor(3, -4210753);
        this.s = typedArrayObtainStyledAttributes.getColor(7, -13421773);
        this.i = typedArrayObtainStyledAttributes.getFloat(6, 0.5f);
        this.f7583t = typedArrayObtainStyledAttributes.getBoolean(0, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.u = z;
        int i = z ? 4 : 1;
        this.k = i;
        this.l = i;
        typedArrayObtainStyledAttributes.recycle();
        if (color == -11806877 && color2 == -12925358) {
            try {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorPrimary, typedValue, true);
                int i2 = typedValue.data;
                if (i2 > 0) {
                    this.o = i2;
                }
                TypedValue typedValue2 = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorPrimaryDark, typedValue2, true);
                int i3 = typedValue2.data;
                if (i3 > 0) {
                    this.p = i3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.awe134", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        int paddingLeft;
        int width;
        int paddingTop;
        int height;
        super.onSizeChanged(i, i2, i3, i4);
        if (i > getPaddingLeft() + getPaddingRight() && i2 > getPaddingTop() + getPaddingBottom()) {
            z = true;
        } else {
            z = false;
        }
        this.f7582m = z;
        if (z) {
            int paddingLeft2 = (i - getPaddingLeft()) - getPaddingRight();
            int paddingTop2 = (i2 - getPaddingTop()) - getPaddingBottom();
            float f = paddingLeft2;
            float f2 = this.i;
            float f3 = paddingTop2;
            if (f * f2 < f3) {
                paddingLeft = getPaddingLeft();
                width = i - getPaddingRight();
                int i5 = ((int) (f3 - (f * this.i))) / 2;
                paddingTop = getPaddingTop() + i5;
                height = (getHeight() - getPaddingBottom()) - i5;
            } else {
                int i6 = ((int) (f - (f3 / f2))) / 2;
                paddingLeft = getPaddingLeft() + i6;
                width = (getWidth() - getPaddingRight()) - i6;
                paddingTop = getPaddingTop();
                height = getHeight() - getPaddingBottom();
            }
            float f4 = (int) ((height - paddingTop) * 0.07f);
            this.f7581J = f4;
            float f5 = paddingLeft;
            float f6 = paddingTop + f4;
            float f7 = width;
            this.v = f7;
            float f8 = height - f4;
            float f9 = f8 - f6;
            this.w = (f7 + f5) / 2.0f;
            float f10 = (f8 + f6) / 2.0f;
            this.x = f10;
            this.D = f5;
            this.C = f9;
            this.E = f5 + f9;
            float f11 = f9 / 2.0f;
            float f12 = 0.95f * f11;
            this.A = f12;
            float f13 = 0.2f * f12;
            this.z = f13;
            float f14 = (f11 - f12) * 2.0f;
            this.B = f14;
            float f15 = f7 - f9;
            this.F = f15;
            this.G = f15 - f13;
            this.I = f5;
            this.H = f13 + f5;
            this.y = 1.0f - (f14 / f9);
            this.c.reset();
            RectF rectF = new RectF();
            rectF.top = f6;
            rectF.bottom = f8;
            rectF.left = f5;
            rectF.right = f5 + f9;
            this.c.arcTo(rectF, 90.0f, 180.0f);
            float f16 = this.v;
            rectF.left = f16 - f9;
            rectF.right = f16;
            this.c.arcTo(rectF, 270.0f, 180.0f);
            this.c.close();
            RectF rectF2 = this.e;
            float f17 = this.D;
            rectF2.left = f17;
            float f18 = this.E;
            rectF2.right = f18;
            float f19 = this.B;
            rectF2.top = f6 + (f19 / 2.0f);
            rectF2.bottom = f8 - (f19 / 2.0f);
            float f20 = (f18 + f17) / 2.0f;
            int i7 = this.s;
            int i8 = (i7 >> 16) & 255;
            int i9 = (i7 >> 8) & 255;
            int i10 = i7 & 255;
            this.h = new RadialGradient(f20, f10, this.A, Color.argb(CameraPositionSearchWaitTime.DEFAULT, i8, i9, i10), Color.argb(25, i8, i9, i10), Shader.TileMode.CLAMP);
        }
    }
}
