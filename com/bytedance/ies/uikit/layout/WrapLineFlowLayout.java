package com.bytedance.ies.uikit.layout;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class WrapLineFlowLayout extends ViewGroup {
    public final boolean mAlignCenter;
    public int mHSpacing;
    public final ArrayList<LayoutParams> mTmpRow;
    public int mVSpacing;

    public boolean com_bytedance_ies_uikit_layout_WrapLineFlowLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_layout_WrapLineFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public WrapLineFlowLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int x;
        public int y;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }
    }

    public WrapLineFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_bytedance_ies_uikit_layout_WrapLineFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(WrapLineFlowLayout wrapLineFlowLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(wrapLineFlowLayout.com_bytedance_ies_uikit_layout_WrapLineFlowLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, wrapLineFlowLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.WrapLineFlowLayout", "com_bytedance_ies_uikit_layout_WrapLineFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int i3 = 0;
        if (mode == 0) {
            size = 0;
        }
        int paddingLeft2 = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        this.mTmpRow.clear();
        int i4 = paddingLeft2;
        int i5 = paddingLeft;
        int measuredHeight = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (paddingLeft2 <= 0) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                layoutParams.x = i5;
                layoutParams.y = paddingTop;
            } else {
                int i7 = ((ViewGroup.LayoutParams) layoutParams).width;
                if (i7 == -2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft2, Integer.MIN_VALUE);
                } else if (i7 == -1) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                } else {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                }
                int i8 = ((ViewGroup.LayoutParams) layoutParams).height;
                if (i8 == -2) {
                    i3 = 0;
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                } else {
                    i3 = 0;
                    if (i8 == -1) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                    } else {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    }
                }
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                if (childAt.getMeasuredWidth() > i4) {
                    if (measuredHeight > 0) {
                        paddingTop += measuredHeight + this.mVSpacing;
                    }
                    if (this.mAlignCenter && i4 > 1 && !this.mTmpRow.isEmpty()) {
                        int i9 = i4 / 2;
                        Iterator<LayoutParams> it = this.mTmpRow.iterator();
                        while (it.hasNext()) {
                            it.next().x += i9;
                        }
                    }
                    this.mTmpRow.clear();
                    measuredHeight = 0;
                    i5 = paddingLeft;
                    i4 = paddingLeft2;
                }
                layoutParams.x = i5;
                layoutParams.y = paddingTop;
                if (this.mAlignCenter) {
                    this.mTmpRow.add(layoutParams);
                }
                int measuredWidth = childAt.getMeasuredWidth() + this.mHSpacing;
                i5 += measuredWidth;
                i4 -= measuredWidth;
                if (childAt.getMeasuredHeight() > measuredHeight) {
                    measuredHeight = childAt.getMeasuredHeight();
                }
            }
        }
        if (this.mAlignCenter && i4 > 1 && !this.mTmpRow.isEmpty()) {
            int i10 = i4 / 2;
            Iterator<LayoutParams> it2 = this.mTmpRow.iterator();
            while (it2.hasNext()) {
                it2.next().x += i10;
            }
        }
        if (measuredHeight > 0) {
            paddingTop += measuredHeight;
        }
        if (mode2 == 0) {
            size2 = paddingTop + getPaddingBottom();
        } else if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, paddingTop + getPaddingBottom());
        }
        setMeasuredDimension(size, size2);
    }

    public WrapLineFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTmpRow = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040117, R.attr.__res_0x7f04062b, R.attr.__res_0x7f040ee5}, i, 0);
        this.mHSpacing = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.mVSpacing = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.mAlignCenter = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.mHSpacing < 0) {
            this.mHSpacing = 0;
        }
        if (this.mVSpacing < 0) {
            this.mVSpacing = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i6 = layoutParams.x;
            childAt.layout(i6, layoutParams.y, childAt.getMeasuredWidth() + i6, layoutParams.y + childAt.getMeasuredHeight());
        }
    }
}
