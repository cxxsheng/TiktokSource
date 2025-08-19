package com.ss.android.ugc.aweme.im.business.readedpage.hades.view;

import X.C02WU;
import X.C02WW;
import X.C02WY;
import X.C0XNL;
import X.C618790O8s;
import X.C618800O8t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public class ImAutoLayerTabLayout extends ViewGroup {
    public final int a;
    public int b;
    public int c;
    public int d;
    public final SparseIntArray e;

    public final int getChildHorizontalSpacing() {
        return this.b;
    }

    public final int getChildVerticalSpacing() {
        return this.a;
    }

    public final int getExpectMaxWidth() {
        return this.c;
    }

    public final int getGravity() {
        return this.d;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C618790O8s(-2, -2);
    }

    public final void setChildHorizontalSpacing(int i) {
        this.b = i;
    }

    public final void setExpectMaxWidth(int i) {
        this.c = i;
    }

    public final void setGravity(int i) {
        this.d = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C618790O8s(context, attributeSet);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.ImAutoLayerTabLayout", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_ImAutoLayerTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImAutoLayerTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) throws Exception {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.e.clear();
        Iterator<View> it = new C02WW(this).iterator();
        int i3 = -1;
        int i4 = 0;
        int iCoerceAtLeast = 0;
        int i5 = 0;
        int iCoerceAtLeast2 = 0;
        while (it.hasNext()) {
            View next = it.next();
            if (next.getVisibility() != 8) {
                measureChild(next, i, i2);
                ViewGroup.LayoutParams layoutParams = next.getLayoutParams();
                if ((layoutParams instanceof C618790O8s) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int measuredWidth = this.b + next.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    int measuredHeight = this.a + next.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    int i6 = this.c;
                    if (i6 > 0) {
                        paddingLeft = i6 - getPaddingLeft();
                    } else {
                        paddingLeft = size - getPaddingLeft();
                    }
                    int i7 = i5 + measuredWidth;
                    if (i7 > paddingLeft - getPaddingRight()) {
                        i3++;
                        i4 += iCoerceAtLeast;
                        int i8 = paddingTop + i4;
                        next.setTag(new C618800O8t(paddingLeft2, i8, paddingLeft2 + next.getMeasuredWidth(), i8 + next.getMeasuredHeight(), i3));
                        iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast2, measuredWidth);
                        this.e.put(i3, next.getMeasuredWidth() + paddingLeft2);
                        iCoerceAtLeast = measuredHeight;
                        i5 = measuredWidth;
                    } else {
                        if (i3 < 0) {
                            i3 = 0;
                        }
                        int i9 = i5 + paddingLeft2;
                        int measuredWidth2 = i9 + next.getMeasuredWidth();
                        int i10 = paddingTop + i4;
                        next.setTag(new C618800O8t(i9, i10, measuredWidth2, i10 + next.getMeasuredHeight(), i3));
                        iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast2, i7);
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, measuredHeight);
                        this.e.put(i3, measuredWidth2);
                        i5 = i7;
                    }
                } else {
                    throw new Exception("the layoutParam of child view in ImHadesGroupView must be AutoLayerTabLayoutParams!");
                }
            }
        }
        int paddingTop2 = i4 + iCoerceAtLeast + ((getPaddingTop() + getPaddingBottom()) - this.a);
        int paddingLeft3 = iCoerceAtLeast2 + ((getPaddingLeft() + getPaddingRight()) - this.b);
        if (mode == 1073741824) {
            paddingLeft3 = size;
        }
        if (mode2 != 1073741824) {
            size2 = paddingTop2;
        }
        setMeasuredDimension(paddingLeft3, size2);
        if (this.d == 1) {
            int measuredWidth3 = getMeasuredWidth();
            Iterator<View> it2 = new C02WY(this).iterator();
            while (it2.hasNext()) {
                Object tag = it2.next().getTag();
                if (tag instanceof C618800O8t) {
                    C618800O8t c618800O8t = (C618800O8t) tag;
                    int i11 = measuredWidth3 - this.e.get(c618800O8t.LJ);
                    c618800O8t.LIZ += i11;
                    c618800O8t.LIZJ += i11;
                } else {
                    throw new Exception("child.Tag in ImAutoLayerTabLayout must be ImAutoLayerTabLayout.Location! when setGravity");
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImAutoLayerTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406e0, R.attr.__res_0x7f0406e1, R.attr.__res_0x7f0406e2});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.e = new SparseIntArray();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Exception {
        Iterator<View> it = new C02WU(this).iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (next.getVisibility() != 8) {
                Object tag = next.getTag();
                if (tag instanceof C618800O8t) {
                    C618800O8t c618800O8t = (C618800O8t) tag;
                    next.layout(c618800O8t.LIZ, c618800O8t.LIZIZ, c618800O8t.LIZJ, c618800O8t.LIZLLL);
                } else {
                    throw new Exception("child.Tag in ImAutoLayerTabLayout must be ImAutoLayerTabLayout.Location!");
                }
            }
        }
    }
}
