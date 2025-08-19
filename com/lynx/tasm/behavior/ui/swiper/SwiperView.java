package com.lynx.tasm.behavior.ui.swiper;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.utils.PixelUtils;
import defpackage.v2;

/* loaded from: classes46.dex */
public class SwiperView extends FrameLayout implements IDrawChildHook.IDrawChildHookBinding {
    public IDrawChildHook mDrawChildHook;
    public final int mIndicatorSize;
    public final LinearLayout mIndicators;
    public int mOrientation;
    public int mSelectedColor;
    public int mSelectedIndex;
    public int mUnselectedColor;
    public final ViewPager mViewPager;

    public boolean com_lynx_tasm_behavior_ui_swiper_SwiperView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_swiper_SwiperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public ViewPager getViewPager() {
        return this.mViewPager;
    }

    public void removeIndicator() {
        if (this.mIndicators.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.mIndicators, 0);
            setSelected(this.mSelectedIndex);
        }
    }

    private void setSelectedInternal() {
        for (int childCount = this.mIndicators.getChildCount() - 1; childCount > -1; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mIndicators, childCount);
            if (childCount == this.mSelectedIndex) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(createIndicatorDrawable(this.mSelectedColor));
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(createIndicatorDrawable(this.mUnselectedColor));
            }
        }
    }

    public void addIndicator() {
        View view = new View(getContext());
        view.setClickable(false);
        int i = this.mIndicatorSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        if (this.mOrientation == 1) {
            int i2 = this.mIndicatorSize / 2;
            layoutParams.bottomMargin = i2;
            layoutParams.topMargin = i2;
        } else {
            int i3 = this.mIndicatorSize / 2;
            layoutParams.rightMargin = i3;
            layoutParams.leftMargin = i3;
        }
        this.mIndicators.addView(view, layoutParams);
        int childCount = this.mIndicators.getChildCount();
        int i4 = this.mSelectedColor;
        if (childCount == i4) {
            view.setBackground(createIndicatorDrawable(i4));
        } else {
            view.setBackground(createIndicatorDrawable(this.mUnselectedColor));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.IDrawChildHook.IDrawChildHookBinding
    public void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
        this.mDrawChildHook = iDrawChildHook;
    }

    public SwiperView(Context context) {
        this(context, null);
    }

    public void setSelected(int i) {
        this.mSelectedIndex = i;
        setSelectedInternal();
    }

    private GradientDrawable createIndicatorDrawable(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.mDrawChildHook.beforeDispatchDraw(canvas);
        super.dispatchDraw(canvas);
    }

    public void enableIndicator(boolean z) {
        int i;
        LinearLayout linearLayout = this.mIndicators;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    public void setIsRtl(boolean z) {
        if (z) {
            ViewCompat.setLayoutDirection(this.mIndicators, 1);
        } else {
            ViewCompat.setLayoutDirection(this.mIndicators, 0);
        }
        this.mViewPager.setIsRTL(z);
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
        LinearLayout linearLayout = this.mIndicators;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, linearLayout);
            updateIndicators(i);
        }
        getViewPager().setOrientation(i);
    }

    public void setSelectedColor(int i) {
        this.mSelectedColor = i;
        for (int childCount = this.mIndicators.getChildCount() - 1; childCount > -1; childCount--) {
            if (childCount == this.mSelectedIndex) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mIndicators, childCount).setBackground(createIndicatorDrawable(this.mSelectedColor));
                return;
            }
        }
    }

    public void setUnSelectedColor(int i) {
        this.mUnselectedColor = i;
        for (int childCount = this.mIndicators.getChildCount() - 1; childCount > -1; childCount--) {
            if (childCount != this.mSelectedIndex) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mIndicators, childCount).setBackground(createIndicatorDrawable(this.mUnselectedColor));
            }
        }
    }

    private void updateIndicators(int i) {
        FrameLayout.LayoutParams layoutParams;
        if (i == 1) {
            this.mIndicators.setGravity(16);
            this.mIndicators.setOrientation(1);
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
            layoutParams.rightMargin = (int) PixelUtils.dipToPx(10.0f);
            layoutParams.gravity = 8388629;
        } else {
            this.mIndicators.setGravity(17);
            this.mIndicators.setOrientation(0);
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = (int) PixelUtils.dipToPx(10.0f);
            layoutParams.gravity = 81;
        }
        addView(this.mIndicators, layoutParams);
        int childCount = this.mIndicators.getChildCount();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mIndicators);
        for (int i2 = 0; i2 < childCount; i2++) {
            addIndicator();
        }
        setSelectedInternal();
    }

    public SwiperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSelectedColor = XSwiperUI.SELECTED_COLOR;
        this.mUnselectedColor = XSwiperUI.UNSELECTED_COLOR;
        this.mIndicatorSize = (int) PixelUtils.dipToPx(7.0f);
        ViewPager viewPager = new ViewPager(context);
        this.mViewPager = viewPager;
        addView(viewPager, new FrameLayout.LayoutParams(-1, -1));
        this.mIndicators = new LinearLayout(context);
        updateIndicators(0);
    }

    public static boolean com_lynx_tasm_behavior_ui_swiper_SwiperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwiperView swiperView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swiperView.com_lynx_tasm_behavior_ui_swiper_SwiperView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swiperView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
