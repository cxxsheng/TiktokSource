package com.bytedance.commerce.uikit.flowlayout;

import X.C0XNL;
import X.C10816044t;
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
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class FlowLayout extends ViewGroup {
    public static final C10816044t Companion = new Object() { // from class: X.044t
    };
    public HashMap _$_findViewCache;
    public List<List<View>> allViews;
    public int gravity;
    public List<Integer> lineHeight;
    public List<View> lineViews;
    public List<Integer> lineWidth;
    public int maxLine;
    public final int spaceH;
    public final int spaceV;

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public boolean com_bytedance_commerce_uikit_flowlayout_FlowLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_commerce_uikit_flowlayout_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public final void setMaxLine(int i) {
        this.maxLine = i;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public FlowLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_bytedance_commerce_uikit_flowlayout_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FlowLayout flowLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(flowLayout.com_bytedance_commerce_uikit_flowlayout_FlowLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, flowLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com2.uik.flowlayout.FlowLayout", "com_bytedance_commerce_uikit_flowlayout_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View child = getChildAt(i4);
            Intrinsics.checkExpressionValueIsNotNull(child, "child");
            if (child.getVisibility() == 8) {
                if (i4 == childCount - 1) {
                    iMax = Math.max(i5, iMax);
                    i6 += i7;
                }
            } else {
                measureChild(child, i, i2);
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int measuredWidth = child.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    int measuredHeight = child.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    if (i5 + measuredWidth > (size - getPaddingLeft()) - getPaddingRight()) {
                        iMax = Math.max(iMax, i5);
                        i3 = measuredWidth + this.spaceH;
                        i6 += i7;
                        i8++;
                        int i9 = this.maxLine;
                        if (1 <= i9 && i8 > i9) {
                            i7 = measuredHeight;
                            break;
                        }
                    } else {
                        i3 = measuredWidth + this.spaceH + i5;
                        measuredHeight = Math.max(i7, measuredHeight);
                    }
                    if (i4 == childCount - 1) {
                        iMax = Math.max(i3, iMax);
                        i6 += measuredHeight;
                        i7 = measuredHeight;
                    } else {
                        i7 = measuredHeight;
                    }
                    i5 = i3;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            i4++;
        }
        if (i7 > 0) {
            i6 += ((i6 / i7) - 1) * this.spaceV;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + iMax + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i6 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.allViews = new ArrayList();
        this.lineHeight = new ArrayList();
        this.lineWidth = new ArrayList();
        this.lineViews = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04032d, R.attr.__res_0x7f04032e, R.attr.__res_0x7f0403d5, R.attr.__res_0x7f0403ed, R.attr.__res_0x7f0403ee});
        this.gravity = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.spaceH = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.spaceV = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.maxLine = typedArrayObtainStyledAttributes.getInteger(4, 0);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            this.gravity = this.gravity == -1 ? 1 : -1;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        this.allViews.clear();
        this.lineHeight.clear();
        this.lineWidth.clear();
        this.lineViews.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i6 = 1;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        int iMax = 0;
        while (true) {
            i5 = 8;
            if (i8 >= childCount) {
                break;
            }
            View child = getChildAt(i8);
            Intrinsics.checkExpressionValueIsNotNull(child, "child");
            if (child.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int measuredWidth = child.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    int measuredHeight = child.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    if (measuredWidth + i9 > (width - getPaddingLeft()) - getPaddingRight()) {
                        i7++;
                        int i10 = this.maxLine;
                        if (1 <= i10 && i7 > i10) {
                            break;
                        }
                        this.lineHeight.add(Integer.valueOf(iMax));
                        this.allViews.add(this.lineViews);
                        this.lineWidth.add(Integer.valueOf(i9));
                        this.lineViews = new ArrayList();
                        iMax = measuredHeight;
                        i9 = 0;
                    }
                    i9 += measuredWidth + this.spaceH;
                    iMax = Math.max(iMax, measuredHeight);
                    this.lineViews.add(child);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            i8++;
        }
        this.lineHeight.add(Integer.valueOf(iMax));
        this.lineWidth.add(Integer.valueOf(i9));
        this.allViews.add(this.lineViews);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.allViews.size();
        int i11 = 0;
        while (i11 < size) {
            List<View> list = this.allViews.get(i11);
            this.lineViews = list;
            int size2 = list.size();
            int iIntValue = this.lineHeight.get(i11).intValue() + this.spaceV;
            int iIntValue2 = this.lineWidth.get(i11).intValue();
            int i12 = this.gravity;
            if (i12 != -1) {
                if (i12 != 0) {
                    if (i12 == i6) {
                        paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                        CollectionsKt___CollectionsJvmKt.reverse(this.lineViews);
                    }
                } else {
                    paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
                }
            } else {
                paddingLeft = getPaddingLeft();
            }
            int i13 = 0;
            while (i13 < size2) {
                View view = this.lineViews.get(i13);
                if (view != null && view.getVisibility() != i5) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        int i14 = marginLayoutParams2.leftMargin + paddingLeft;
                        int i15 = marginLayoutParams2.topMargin + paddingTop;
                        view.layout(i14, i15, i14 + view.getMeasuredWidth(), view.getMeasuredHeight() + i15);
                        paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.spaceH;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                }
                i13++;
                i5 = 8;
            }
            paddingTop += iIntValue;
            i11++;
            i6 = 1;
        }
    }
}
