package com.bytedance.ies.uikit.scrollview;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Locale;

/* loaded from: classes14.dex */
public class PagerSlidingTabStrip extends HorizontalScrollView {
    public static final int[] ATTRS = {R.attr.textSize, R.attr.textColor};
    public int currentPosition;
    public float currentPositionOffset;
    public LinearLayout.LayoutParams defaultTabLayoutParams;
    public ViewPager.OnPageChangeListener delegatePageListener;
    public int dividerColor;
    public int dividerPadding;
    public Paint dividerPaint;
    public int dividerWidth;
    public LinearLayout.LayoutParams expandedTabLayoutParams;
    public int indicatorColor;
    public int indicatorHeight;
    public int lastScrollX;
    public Locale locale;
    public boolean mHighlightTitle;
    public boolean overlayIndicator;
    public final PageListener pageListener;
    public ViewPager pager;
    public Paint rectPaint;
    public int scrollOffset;
    public boolean shouldExpand;
    public int tabBackgroundResId;
    public int tabCount;
    public int tabPadding;
    public int tabTextColor;
    public int tabTextSize;
    public Typeface tabTypeface;
    public int tabTypefaceStyle;
    public LinearLayout tabsContainer;
    public boolean textAllCaps;
    public int underlineColor;
    public int underlineHeight;

    public interface IconTabProvider {
        int getPageIconResId(int i);
    }

    /* loaded from: classes52.dex */
    public interface TextTabProvider {
        View getTextTabView(int i, ViewGroup viewGroup);

        TextView getTextViewInTab(View view);

        void onTabClick(int i);
    }

    public boolean com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getDividerColor() {
        return this.dividerColor;
    }

    public int getDividerPadding() {
        return this.dividerPadding;
    }

    public boolean getHighlightTitle() {
        return this.mHighlightTitle;
    }

    public int getIndicatorColor() {
        return this.indicatorColor;
    }

    public int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public int getScrollOffset() {
        return this.scrollOffset;
    }

    public boolean getShouldExpand() {
        return this.shouldExpand;
    }

    public int getTabBackground() {
        return this.tabBackgroundResId;
    }

    public int getTabPaddingLeftRight() {
        return this.tabPadding;
    }

    public int getTextColor() {
        return this.tabTextColor;
    }

    public int getTextSize() {
        return this.tabTextSize;
    }

    public int getUnderlineColor() {
        return this.underlineColor;
    }

    public int getUnderlineHeight() {
        return this.underlineHeight;
    }

    public boolean isTextAllCaps() {
        return this.textAllCaps;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPosition = this.currentPosition;
        return savedState;
    }

    private void updateTabStyles() {
        TextView textViewInTab;
        int currentItem = this.pager.getCurrentItem();
        for (int i = 0; i < this.tabCount; i++) {
            View childAt = this.tabsContainer.getChildAt(i);
            childAt.setBackgroundResource(this.tabBackgroundResId);
            if (((this.pager.getAdapter() instanceof TextTabProvider) && (textViewInTab = ((TextTabProvider) this.pager.getAdapter()).getTextViewInTab(childAt)) != null) || ((childAt instanceof TextView) && (textViewInTab = (TextView) childAt) != null)) {
                textViewInTab.setTextSize(0, this.tabTextSize);
                textViewInTab.setTypeface(this.tabTypeface, this.tabTypefaceStyle);
                if (currentItem == i && this.mHighlightTitle) {
                    textViewInTab.setTextColor(this.indicatorColor);
                } else {
                    textViewInTab.setTextColor(this.tabTextColor);
                }
                if (this.textAllCaps) {
                    textViewInTab.setAllCaps(true);
                }
            }
        }
    }

    public void notifyDataSetChanged() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.tabsContainer);
        this.tabCount = this.pager.getAdapter().getCount();
        for (int i = 0; i < this.tabCount; i++) {
            if (this.pager.getAdapter() instanceof IconTabProvider) {
                addIconTab(i, ((IconTabProvider) this.pager.getAdapter()).getPageIconResId(i));
            } else {
                addTextTab(i, this.pager.getAdapter().getPageTitle(i).toString());
            }
        }
        updateTabStyles();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.ies.uikit.scrollview.PagerSlidingTabStrip.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(PagerSlidingTabStrip.this.getViewTreeObserver(), this);
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.currentPosition = pagerSlidingTabStrip.pager.getCurrentItem();
                PagerSlidingTabStrip pagerSlidingTabStrip2 = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip2.scrollToChild(pagerSlidingTabStrip2.currentPosition, 0);
            }
        });
    }

    public void updateTabTitleColor() {
        TextView textViewInTab;
        int currentItem = this.pager.getCurrentItem();
        for (int i = 0; i < this.tabCount; i++) {
            View childAt = this.tabsContainer.getChildAt(i);
            if (((this.pager.getAdapter() instanceof TextTabProvider) && (textViewInTab = ((TextTabProvider) this.pager.getAdapter()).getTextViewInTab(childAt)) != null) || ((childAt instanceof TextView) && (textViewInTab = (TextView) childAt) != null)) {
                if (currentItem == i && this.mHighlightTitle) {
                    textViewInTab.setTextColor(this.indicatorColor);
                } else {
                    textViewInTab.setTextColor(this.tabTextColor);
                }
            }
        }
    }

    public void setAllCaps(boolean z) {
        this.textAllCaps = z;
    }

    public void setHighlightTitle(boolean z) {
        this.mHighlightTitle = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.delegatePageListener = onPageChangeListener;
    }

    public void setOverlayIndicator(boolean z) {
        this.overlayIndicator = z;
    }

    public void setTabBackground(int i) {
        this.tabBackgroundResId = i;
    }

    public class PageListener implements ViewPager.OnPageChangeListener {
        public PageListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                pagerSlidingTabStrip.scrollToChild(pagerSlidingTabStrip.pager.getCurrentItem(), 0);
            }
            ViewPager.OnPageChangeListener onPageChangeListener = PagerSlidingTabStrip.this.delegatePageListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            if (pagerSlidingTabStrip.mHighlightTitle) {
                pagerSlidingTabStrip.updateTabTitleColor();
            }
            ViewPager.OnPageChangeListener onPageChangeListener = PagerSlidingTabStrip.this.delegatePageListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.currentPosition = i;
            pagerSlidingTabStrip.currentPositionOffset = f;
            pagerSlidingTabStrip.scrollToChild(i, (int) (pagerSlidingTabStrip.tabsContainer.getChildAt(i).getWidth() * f));
            PagerSlidingTabStrip.this.invalidate();
            ViewPager.OnPageChangeListener onPageChangeListener = PagerSlidingTabStrip.this.delegatePageListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrolled(i, f, i2);
            }
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.bytedance.ies.uikit.scrollview.PagerSlidingTabStrip.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };
        public int currentPosition;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.currentPosition = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.currentPosition);
        }
    }

    public PagerSlidingTabStrip(Context context) {
        this(context, null);
    }

    public void setDividerColor(int i) {
        this.dividerColor = i;
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.dividerPadding = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.indicatorColor = i;
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.indicatorHeight = i;
        invalidate();
    }

    public void setScrollOffset(int i) {
        this.scrollOffset = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.shouldExpand = z;
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.tabPadding = i;
        updateTabStyles();
    }

    public void setTextColor(int i) {
        this.tabTextColor = i;
        updateTabStyles();
    }

    public void setTextSize(int i) {
        this.tabTextSize = i;
        updateTabStyles();
    }

    public void setUnderlineColor(int i) {
        this.underlineColor = i;
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.underlineHeight = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.indicatorColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setTextColorResource(int i) {
        this.tabTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        updateTabStyles();
    }

    public void setUnderlineColorResource(int i) {
        this.underlineColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.currentPosition = savedState.currentPosition;
        requestLayout();
    }

    public void setViewPager(ViewPager viewPager) {
        this.pager = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.setOnPageChangeListener(this.pageListener);
            notifyDataSetChanged();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (!isInEditMode() && this.tabCount != 0) {
            int height = getHeight();
            if (this.overlayIndicator) {
                this.rectPaint.setColor(this.underlineColor);
                canvas.drawRect(0.0f, height - this.underlineHeight, this.tabsContainer.getWidth(), height, this.rectPaint);
            }
            this.rectPaint.setColor(this.indicatorColor);
            View childAt = this.tabsContainer.getChildAt(this.currentPosition);
            float left = childAt.getLeft();
            float right = childAt.getRight();
            if (this.currentPositionOffset > 0.0f && (i = this.currentPosition) < this.tabCount - 1) {
                View childAt2 = this.tabsContainer.getChildAt(i + 1);
                float left2 = childAt2.getLeft();
                float right2 = childAt2.getRight();
                float f = this.currentPositionOffset;
                left = (left2 * f) + ((1.0f - f) * left);
                right = (right2 * f) + ((1.0f - f) * right);
            }
            float f2 = height;
            canvas.drawRect(left, height - this.indicatorHeight, right, f2, this.rectPaint);
            if (!this.overlayIndicator) {
                this.rectPaint.setColor(this.underlineColor);
                canvas.drawRect(0.0f, height - this.underlineHeight, this.tabsContainer.getWidth(), f2, this.rectPaint);
            }
            this.dividerPaint.setColor(this.dividerColor);
            for (int i2 = 0; i2 < this.tabCount - 1; i2++) {
                View childAt3 = this.tabsContainer.getChildAt(i2);
                canvas.drawLine(childAt3.getRight(), this.dividerPadding, childAt3.getRight(), height - this.dividerPadding, this.dividerPaint);
            }
        }
    }

    public void setTypeface(Typeface typeface, int i) {
        this.tabTypeface = typeface;
        this.tabTypefaceStyle = i;
        updateTabStyles();
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void addIconTab(int i, int i2) {
        ImageButton imageButton = new ImageButton(getContext());
        imageButton.setImageResource(i2);
        addTab(i, imageButton);
    }

    private void addTab(final int i, View view) {
        LinearLayout.LayoutParams layoutParams;
        view.setFocusable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.ies.uikit.scrollview.PagerSlidingTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) throws Resources.NotFoundException {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2__onClick$___twin___(View view2) throws Resources.NotFoundException {
                if ((PagerSlidingTabStrip.this.pager.getAdapter() instanceof TextTabProvider) && PagerSlidingTabStrip.this.pager.getCurrentItem() == i) {
                    ((TextTabProvider) PagerSlidingTabStrip.this.pager.getAdapter()).onTabClick(i);
                } else {
                    PagerSlidingTabStrip.this.pager.setCurrentItem(i);
                }
            }

            public static void com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) throws Resources.NotFoundException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                    com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                }
            }

            public static void com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) throws Resources.NotFoundException {
                String simpleName;
                anonymousClass2.com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.uik.scrollview.PagerSlidingTabStrip$2", "com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        int i2 = this.tabPadding;
        view.setPadding(i2, 0, i2, 0);
        LinearLayout linearLayout = this.tabsContainer;
        if (this.shouldExpand) {
            layoutParams = this.expandedTabLayoutParams;
        } else {
            layoutParams = this.defaultTabLayoutParams;
        }
        linearLayout.addView(view, i, layoutParams);
    }

    private void addTextTab(int i, String str) {
        TextView textView;
        View textTabView;
        TextTabProvider textTabProvider;
        if (!(this.pager.getAdapter() instanceof TextTabProvider) || (textTabView = (textTabProvider = (TextTabProvider) this.pager.getAdapter()).getTextTabView(i, this.tabsContainer)) == null || (textView = textTabProvider.getTextViewInTab(textTabView)) == null) {
            textView = new TextView(getContext());
            textTabView = textView;
        }
        textView.setText(str);
        textView.setGravity(17);
        textView.setSingleLine();
        addTab(i, textTabView);
    }

    public static boolean com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PagerSlidingTabStrip pagerSlidingTabStrip, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(pagerSlidingTabStrip.com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, pagerSlidingTabStrip);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.scrollview.PagerSlidingTabStrip", "com_bytedance_ies_uikit_scrollview_PagerSlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void scrollToChild(int i, int i2) {
        if (this.tabCount == 0) {
            return;
        }
        int left = this.tabsContainer.getChildAt(i).getLeft() + i2;
        if (i > 0 || i2 > 0) {
            left -= this.scrollOffset;
        }
        if (left != this.lastScrollX) {
            this.lastScrollX = left;
            scrollTo(left, 0);
        }
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pageListener = new PageListener();
        this.currentPosition = 0;
        this.currentPositionOffset = 0.0f;
        this.indicatorColor = -10066330;
        this.underlineColor = 436207616;
        this.dividerColor = 436207616;
        this.shouldExpand = false;
        this.textAllCaps = true;
        this.mHighlightTitle = false;
        this.overlayIndicator = false;
        this.scrollOffset = 52;
        this.indicatorHeight = 8;
        this.underlineHeight = 2;
        this.dividerPadding = 12;
        this.tabPadding = 24;
        this.dividerWidth = 1;
        this.tabTextSize = 12;
        this.tabTextColor = -10066330;
        this.tabTypeface = null;
        this.tabTypefaceStyle = 0;
        this.lastScrollX = 0;
        this.tabBackgroundResId = com.ss.android.ugc.aweme.R.drawable.__res_0x7f080997;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.tabsContainer = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.tabsContainer, new FrameLayout.LayoutParams(-1, -1));
        addView(this.tabsContainer);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.scrollOffset = (int) TypedValue.applyDimension(1, this.scrollOffset, displayMetrics);
        this.indicatorHeight = (int) TypedValue.applyDimension(1, this.indicatorHeight, displayMetrics);
        this.underlineHeight = (int) TypedValue.applyDimension(1, this.underlineHeight, displayMetrics);
        this.dividerPadding = (int) TypedValue.applyDimension(1, this.dividerPadding, displayMetrics);
        this.tabPadding = (int) TypedValue.applyDimension(1, this.tabPadding, displayMetrics);
        this.dividerWidth = (int) TypedValue.applyDimension(1, this.dividerWidth, displayMetrics);
        this.tabTextSize = (int) TypedValue.applyDimension(2, this.tabTextSize, displayMetrics);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ATTRS);
        this.tabTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.tabTextSize);
        this.tabTextColor = typedArrayObtainStyledAttributes.getColor(1, this.tabTextColor);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040775, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a52, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a53, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a54, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a55, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a56, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a57, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a58, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a59, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a5a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a5b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a5c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a5d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a5e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d35});
        this.indicatorColor = typedArrayObtainStyledAttributes2.getColor(3, this.indicatorColor);
        this.underlineColor = typedArrayObtainStyledAttributes2.getColor(12, this.underlineColor);
        this.dividerColor = typedArrayObtainStyledAttributes2.getColor(1, this.dividerColor);
        this.indicatorHeight = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.indicatorHeight);
        this.underlineHeight = typedArrayObtainStyledAttributes2.getDimensionPixelSize(13, this.underlineHeight);
        this.dividerPadding = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.dividerPadding);
        this.tabPadding = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.tabPadding);
        this.tabBackgroundResId = typedArrayObtainStyledAttributes2.getResourceId(8, this.tabBackgroundResId);
        this.shouldExpand = typedArrayObtainStyledAttributes2.getBoolean(7, this.shouldExpand);
        this.scrollOffset = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, this.scrollOffset);
        this.textAllCaps = typedArrayObtainStyledAttributes2.getBoolean(11, this.textAllCaps);
        typedArrayObtainStyledAttributes2.recycle();
        Paint paint = new Paint();
        this.rectPaint = paint;
        paint.setAntiAlias(true);
        this.rectPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.dividerPaint = paint2;
        paint2.setAntiAlias(true);
        this.dividerPaint.setStrokeWidth(this.dividerWidth);
        this.defaultTabLayoutParams = new LinearLayout.LayoutParams(-2, -1);
        this.expandedTabLayoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.locale == null) {
            this.locale = getResources().getConfiguration().locale;
        }
    }
}
