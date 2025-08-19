package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class WrapFlowLayout extends ViewGroup {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final List<Float> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Integer> f12250m;
    public final List<Integer> n;
    public final List<Integer> o;

    public int getChildSpacing() {
        return this.b;
    }

    public int getChildSpacingForLastRow() {
        return this.d;
    }

    public int getMaxRows() {
        return this.h;
    }

    public int getMinChildSpacing() {
        return this.c;
    }

    public float getRowSpacing() {
        return this.e;
    }

    public int getRowsCount() {
        return ((ArrayList) this.o).size();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setChildSpacing(int i) {
        this.b = i;
        requestLayout();
    }

    public void setChildSpacingForLastRow(int i) {
        this.d = i;
        requestLayout();
    }

    public void setFlow(boolean z) {
        this.a = z;
        requestLayout();
    }

    public void setMaxRows(int i) {
        this.h = i;
        requestLayout();
    }

    public void setMinChildSpacing(int i) {
        this.c = i;
        requestLayout();
    }

    public void setRowSpacing(float f) {
        this.e = f;
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.g = z;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public void setGravity(int i) {
        if (this.i != i) {
            this.i = i;
            requestLayout();
        }
    }

    public void setRowVerticalGravity(int i) {
        if (this.j != i) {
            this.j = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.cus2.WrapFlowLayout", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_custom_WrapFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public WrapFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.d = -65538;
        this.h = UserPublishActiveness.INVALID_VALUE;
        this.i = -1;
        this.j = -65536;
        this.l = new ArrayList();
        this.f12250m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f08, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f09, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f0a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f0b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f0c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f0d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f0e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f0f}, 0, 0);
        try {
            this.a = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.b = LIZ(typedArrayObtainStyledAttributes, 1, (int) TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()));
            this.c = LIZ(typedArrayObtainStyledAttributes, 5, (int) TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()));
            this.d = LIZ(typedArrayObtainStyledAttributes, 2, -65538);
            this.e = LIZ(typedArrayObtainStyledAttributes, 6, (int) TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics()));
            this.h = typedArrayObtainStyledAttributes.getInt(4, UserPublishActiveness.INVALID_VALUE);
            this.g = typedArrayObtainStyledAttributes.getBoolean(8, false);
            this.i = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.j = typedArrayObtainStyledAttributes.getInt(7, -65536);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ff  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.WrapFlowLayout.onMeasure(int, int):void");
    }

    public static int LIZ(TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        if (typedValue.type == 5) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        return typedArray.getInt(i, i2);
    }

    public static float LIZJ(int i, int i2, int i3, int i4) {
        if (i == -65536) {
            if (i4 > 1) {
                return (i2 - i3) / (i4 - 1);
            }
            return 0.0f;
        }
        return i;
    }

    public final int LIZIZ(int i, int i2, int i3, int i4) {
        if (this.b == -65536 || i4 >= ((ArrayList) this.n).size() || i4 >= ((ArrayList) this.o).size() || ((Integer) ((ArrayList) this.o).get(i4)).intValue() <= 0) {
            return 0;
        }
        if (i != 1) {
            if (i != 5) {
                return 0;
            }
            return (i2 - i3) - ((Integer) ((ArrayList) this.n).get(i4)).intValue();
        }
        return ((i2 - i3) - ((Integer) ((ArrayList) this.n).get(i4)).intValue()) / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0143  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.WrapFlowLayout.onLayout(boolean, int, int, int, int):void");
    }
}
