package com.ss.android.ugc.aweme.widget.flowlayout;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.text.TextUtilsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes12.dex */
public class FlowLayout extends ViewGroup {
    public final List<List<View>> a;
    public final List<Integer> b;
    public final List<Integer> c;
    public final int d;
    public List<View> e;
    public int f;
    public int g;
    public int h;
    public final boolean i;
    public final int j;

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public int getVisibleViewCount() {
        Iterator it = ((ArrayList) this.a).iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) it.next()).size();
        }
        return size;
    }

    public void setMaxLine(int i) {
        this.h = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.flowlayout.FlowLayout", "com_ss_android_ugc_aweme_widget_flowlayout_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int i5 = 0;
        int i6 = 1;
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 8) {
                if (i7 == childCount - 1) {
                    iMax2 = Math.max(i4, iMax2);
                    i5 += iMax;
                }
            } else {
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i4 + measuredWidth > (size - getPaddingLeft()) - getPaddingRight()) {
                    int paddingLeft = (((size - getPaddingLeft()) - getPaddingRight()) - i4) - this.g;
                    if (this.i && paddingLeft >= this.j) {
                        marginLayoutParams.width = paddingLeft;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, marginLayoutParams);
                        int i8 = i4 + paddingLeft + this.g;
                        int iMax3 = Math.max(iMax, measuredHeight);
                        iMax2 = Math.max(iMax2, i8);
                        i5 += iMax3;
                        iMax = 0;
                        i3 = 0;
                    } else {
                        iMax2 = Math.max(iMax2, i4);
                        i3 = measuredWidth + this.g;
                        i5 += iMax;
                        iMax = measuredHeight;
                    }
                    i6++;
                    int i9 = this.h;
                    if (i9 > 0 && i6 > i9) {
                        break;
                    } else {
                        i4 = i3;
                    }
                } else {
                    i4 += measuredWidth + this.g;
                    iMax = Math.max(iMax, measuredHeight);
                }
                if (i7 == childCount - 1) {
                    iMax2 = Math.max(i4, iMax2);
                    i5 += iMax;
                }
            }
        }
        if (iMax > 0) {
            i5 += ((i5 / iMax) - 1) * this.f;
        }
        if (mode != 1073741824) {
            size2 = getPaddingBottom() + i5 + getPaddingTop();
        }
        setMeasuredDimension(size, size2);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = new ArrayList();
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = false;
        this.j = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408ef, R.attr.__res_0x7f040d5c, R.attr.__res_0x7f040d5d, R.attr.__res_0x7f040d60, R.attr.__res_0x7f040d61, R.attr.__res_0x7f040d64, R.attr.__res_0x7f040d67});
        int i2 = typedArrayObtainStyledAttributes.getInt(2, -1);
        this.d = i2;
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        this.h = typedArrayObtainStyledAttributes.getInteger(4, 0);
        this.i = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            if (i2 == -1) {
                this.d = 1;
            } else {
                this.d = -1;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.b).clear();
        ((ArrayList) this.c).clear();
        this.e.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i5 = 1;
        int i6 = 1;
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (measuredWidth + i7 > (width - getPaddingLeft()) - getPaddingRight()) {
                    i6++;
                    int i9 = this.h;
                    if (i9 > 0 && i6 > i9) {
                        break;
                    }
                    ((ArrayList) this.b).add(Integer.valueOf(iMax));
                    ((ArrayList) this.a).add(this.e);
                    ((ArrayList) this.c).add(Integer.valueOf(i7));
                    this.e = new ArrayList();
                    iMax = measuredHeight;
                    i7 = 0;
                }
                i7 += measuredWidth + this.g;
                iMax = Math.max(iMax, measuredHeight);
                this.e.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        ((ArrayList) this.b).add(Integer.valueOf(iMax));
        ((ArrayList) this.c).add(Integer.valueOf(i7));
        ((ArrayList) this.a).add(this.e);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = ((ArrayList) this.a).size();
        int i10 = 0;
        while (i10 < size) {
            List<View> list = (List) ((ArrayList) this.a).get(i10);
            this.e = list;
            int size2 = list.size();
            int iIntValue = ((Integer) ((ArrayList) this.b).get(i10)).intValue() + this.f;
            int iIntValue2 = ((Integer) ((ArrayList) this.c).get(i10)).intValue();
            int i11 = this.d;
            if (i11 != -1) {
                if (i11 != 0) {
                    if (i11 == i5) {
                        paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                        Collections.reverse(this.e);
                    }
                } else {
                    paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
                }
            } else {
                paddingLeft = getPaddingLeft();
            }
            for (int i12 = 0; i12 < size2; i12++) {
                View view = this.e.get(i12);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i13 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i14 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i13, i14, i13 + view.getMeasuredWidth(), view.getMeasuredHeight() + i14);
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.g;
                }
            }
            paddingTop += iIntValue;
            i10++;
            i5 = 1;
        }
    }
}
