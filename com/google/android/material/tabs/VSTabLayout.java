package com.google.android.material.tabs;

import X.C0HK7;
import X.C0XNL;
import X.C1049403wn;
import X.C2201701AzV;
import X.C292320BRb;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.util.Pools;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

@ViewPager.DecorView
/* loaded from: classes43.dex */
public class VSTabLayout extends HorizontalScrollView {
    public static Pools.Pool<Tab> sTabPool = new Pools.SynchronizedPool(16);
    public float currentOffset;
    public int currentScrollPos;
    public int initialPosition;
    public boolean isFirstExposed;
    public AdapterChangeListener mAdapterChangeListener;
    public boolean mCanTabClick;
    public int mContentInsetStart;
    public OnTabSelectedListener mCurrentVpSelectedListener;
    public int mMode;
    public TabLayoutOnPageChangeListener mPageChangeListener;
    public PagerAdapter mPagerAdapter;
    public DataSetObserver mPagerAdapterObserver;
    public final int mRequestedTabMaxWidth;
    public final int mRequestedTabMinWidth;
    public ValueAnimator mScrollAnimator;
    public final int mScrollableTabMinWidth;
    public OnTabSelectedListener mSelectedListener;
    public final ArrayList<OnTabSelectedListener> mSelectedListeners;
    public Tab mSelectedTab;
    public boolean mSetupViewPagerImplicitly;
    public final int mTabBackgroundResId;
    public int mTabGravity;
    public int mTabMaxWidth;
    public int mTabPaddingBottom;
    public int mTabPaddingEnd;
    public int mTabPaddingStart;
    public int mTabPaddingTop;
    public final SlidingTabStrip mTabStrip;
    public int mTabTextAppearance;
    public ColorStateList mTabTextColors;
    public float mTabTextMultiLineSize;
    public float mTabTextSize;
    public final boolean mTabUnderWidthEqualTitle;
    public final Pools.Pool<TabView> mTabViewPool;
    public final ArrayList<Tab> mTabs;
    public ViewPager mViewPager;
    public int screenWidth;
    public Runnable scrollerTask;

    public interface OnTabSelectedListener {
        void onTabReselected(Tab tab);

        void onTabSelected(Tab tab);

        void onTabUnselected(Tab tab);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_google_android_material_tabs_VSTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class Tab {
        public CharSequence mContentDesc;
        public View mCustomView;
        public Drawable mIcon;
        public VSTabLayout mParent;
        public int mPosition = -1;
        public Object mTag;
        public CharSequence mText;
        public TabView mView;

        public CharSequence getContentDescription() {
            return this.mContentDesc;
        }

        public View getCustomView() {
            return this.mCustomView;
        }

        public Drawable getIcon() {
            return this.mIcon;
        }

        public int getPosition() {
            return this.mPosition;
        }

        public Object getTag() {
            return this.mTag;
        }

        public CharSequence getText() {
            return this.mText;
        }

        public void updateView() {
            TabView tabView = this.mView;
            if (tabView != null) {
                tabView.update();
            }
        }

        public void select() {
            VSTabLayout vSTabLayout = this.mParent;
            if (vSTabLayout != null) {
                vSTabLayout.selectTab(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public boolean isSelected() {
            VSTabLayout vSTabLayout = this.mParent;
            if (vSTabLayout != null) {
                if (vSTabLayout.getSelectedTabPosition() == this.mPosition) {
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public void reset() {
            this.mParent = null;
            this.mView = null;
            this.mTag = null;
            this.mIcon = null;
            this.mText = null;
            this.mContentDesc = null;
            this.mPosition = -1;
            this.mCustomView = null;
        }

        public void setPosition(int i) {
            this.mPosition = i;
        }

        public Tab setTag(Object obj) {
            this.mTag = obj;
            return this;
        }

        public Tab setContentDescription(CharSequence charSequence) {
            this.mContentDesc = charSequence;
            updateView();
            return this;
        }

        public Tab setCustomView(View view) {
            this.mCustomView = view;
            updateView();
            return this;
        }

        public Tab setIcon(Drawable drawable) {
            this.mIcon = drawable;
            updateView();
            return this;
        }

        public Tab setText(CharSequence charSequence) {
            this.mText = charSequence;
            updateView();
            return this;
        }

        public Tab setContentDescription(int i) {
            VSTabLayout vSTabLayout = this.mParent;
            if (vSTabLayout != null) {
                setContentDescription(vSTabLayout.getResources().getText(i));
                return this;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public Tab setCustomView(int i) {
            setCustomView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.mView.getContext()), i, this.mView, false));
            return this;
        }

        public Tab setIcon(int i) {
            VSTabLayout vSTabLayout = this.mParent;
            if (vSTabLayout != null) {
                setIcon(AppCompatResources.getDrawable(vSTabLayout.getContext(), i));
                return this;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public Tab setText(int i) {
            VSTabLayout vSTabLayout = this.mParent;
            if (vSTabLayout != null) {
                setText(vSTabLayout.getResources().getText(i));
                return this;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
    }

    public class TabView extends LinearLayout {
        public ImageView mCustomIconView;
        public TextView mCustomTextView;
        public View mCustomView;
        public int mDefaultMaxLines;
        public ImageView mIconView;
        public Tab mTab;
        public TextView mTextView;

        public boolean com_google_android_material_tabs_VSTabLayout$TabView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_google_android_material_tabs_VSTabLayout$TabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public Tab getTab() {
            return this.mTab;
        }

        public void reset() {
            setTab(null);
            setSelected(false);
        }

        public final void update() {
            View customView;
            Tab tab = this.mTab;
            if (tab != null && (customView = tab.getCustomView()) != null) {
                ViewParent parent = customView.getParent();
                if (parent != this) {
                    if (parent != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, customView);
                    }
                    addView(customView);
                }
                this.mCustomView = customView;
                TextView textView = this.mTextView;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.mIconView;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.mIconView.setImageDrawable(null);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.text1);
                this.mCustomTextView = textView2;
                if (textView2 != null) {
                    this.mDefaultMaxLines = TextViewCompat.getMaxLines(textView2);
                }
                this.mCustomIconView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.icon);
            } else {
                View view = this.mCustomView;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
                    this.mCustomView = null;
                }
                this.mCustomTextView = null;
                this.mCustomIconView = null;
            }
            boolean z = false;
            if (this.mCustomView == null) {
                if (this.mIconView == null) {
                    ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0aeb, this, false);
                    addView(imageView2, 0);
                    this.mIconView = imageView2;
                }
                if (this.mTextView == null) {
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0aec, this, false);
                    addView(textView3);
                    this.mTextView = textView3;
                    this.mDefaultMaxLines = TextViewCompat.getMaxLines(textView3);
                }
                TextViewCompat.setTextAppearance(this.mTextView, VSTabLayout.this.mTabTextAppearance);
                ColorStateList colorStateList = VSTabLayout.this.mTabTextColors;
                if (colorStateList != null) {
                    this.mTextView.setTextColor(colorStateList);
                }
                updateTextAndIcon(this.mTextView, this.mIconView);
            } else {
                TextView textView4 = this.mCustomTextView;
                if (textView4 != null || this.mCustomIconView != null) {
                    updateTextAndIcon(textView4, this.mCustomIconView);
                }
            }
            if (tab != null && tab.isSelected()) {
                z = true;
            }
            setSelected(z);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
        }

        public void setTab(Tab tab) {
            if (tab != this.mTab) {
                this.mTab = tab;
                update();
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            isSelected();
            super.setSelected(z);
            TextView textView = this.mTextView;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.mIconView;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.mCustomView;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public TabView(Context context) {
            super(context);
            this.mDefaultMaxLines = 2;
            int i = VSTabLayout.this.mTabBackgroundResId;
            if (i != 0) {
                ViewCompat.setBackground(this, AppCompatResources.getDrawable(context, i));
            }
            ViewCompat.setPaddingRelative(this, 0, 0, 0, 0);
            setGravity(17);
            setOrientation(1);
            setClickable(true);
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
        }

        public static boolean com_google_android_material_tabs_VSTabLayout$TabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TabView tabView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(tabView.com_google_android_material_tabs_VSTabLayout$TabView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, tabView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        private void updateTextAndIcon(TextView textView, ImageView imageView) {
            Drawable icon;
            CharSequence text;
            CharSequence contentDescription;
            Tab tab = this.mTab;
            CharSequence charSequence = null;
            if (tab != null) {
                icon = tab.getIcon();
            } else {
                icon = null;
            }
            Tab tab2 = this.mTab;
            if (tab2 != null) {
                text = tab2.getText();
            } else {
                text = null;
            }
            Tab tab3 = this.mTab;
            if (tab3 != null) {
                contentDescription = tab3.getContentDescription();
            } else {
                contentDescription = null;
            }
            int iDpToPx = 0;
            if (imageView != null) {
                if (icon != null) {
                    imageView.setImageDrawable(icon);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
                imageView.setContentDescription(contentDescription);
            }
            boolean z = !TextUtils.isEmpty(text);
            if (textView != null) {
                if (z) {
                    textView.setText(text);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
                textView.setContentDescription(contentDescription);
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (z && imageView.getVisibility() == 0) {
                    iDpToPx = VSTabLayout.this.dpToPx(8);
                }
                if (iDpToPx != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iDpToPx;
                    imageView.requestLayout();
                }
            }
            if (!z) {
                charSequence = contentDescription;
            }
            TooltipCompat.setTooltipText(this, charSequence);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = VSTabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(VSTabLayout.this.mTabMaxWidth, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.mTextView != null) {
                getResources();
                float f = VSTabLayout.this.mTabTextSize;
                int i3 = this.mDefaultMaxLines;
                ImageView imageView = this.mIconView;
                if (imageView != null && imageView.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    TextView textView = this.mTextView;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = VSTabLayout.this.mTabTextMultiLineSize;
                    }
                }
                float textSize = this.mTextView.getTextSize();
                int lineCount = this.mTextView.getLineCount();
                int maxLines = TextViewCompat.getMaxLines(this.mTextView);
                if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                    if (VSTabLayout.this.mMode == 1 && f > textSize && lineCount == 1 && ((layout = this.mTextView.getLayout()) == null || approximateLineWidth(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        return;
                    }
                    this.mTextView.setTextSize(0, f);
                    this.mTextView.setMaxLines(i3);
                    super.onMeasure(i, i2);
                }
            }
        }

        private float approximateLineWidth(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    public int getTabGravity() {
        return this.mTabGravity;
    }

    public ArrayList<Tab> getTabList() {
        return this.mTabs;
    }

    public int getTabMaxWidth() {
        return this.mTabMaxWidth;
    }

    public int getTabMode() {
        return this.mMode;
    }

    public ColorStateList getTabTextColors() {
        return this.mTabTextColors;
    }

    public class PagerAdapterObserver extends DataSetObserver {
        @Override // android.database.DataSetObserver
        public void onChanged() {
            VSTabLayout.this.populateFromPagerAdapter();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VSTabLayout.this.populateFromPagerAdapter();
        }

        public PagerAdapterObserver() {
        }
    }

    public class SlidingTabStrip extends LinearLayout {
        public ValueAnimator mIndicatorAnimator;
        public int mIndicatorLeft;
        public int mIndicatorRight;
        public int mLayoutDirection;
        public int mSelectedIndicatorHeight;
        public final Paint mSelectedIndicatorPaint;
        public int mSelectedPosition;
        public float mSelectionOffset;

        public boolean com_google_android_material_tabs_VSTabLayout$SlidingTabStrip__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_google_android_material_tabs_VSTabLayout$SlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public float getIndicatorPosition() {
            return this.mSelectedPosition + this.mSelectionOffset;
        }

        public boolean childrenNeedLayout() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt.getWidth() <= 0 && childAt.getVisibility() == 0) {
                    return true;
                }
            }
            return false;
        }

        private void updateIndicatorPosition() {
            int left;
            int right;
            int underLineOffset = VSTabLayout.this.getUnderLineOffset(this, this.mSelectedPosition);
            View childAt = getChildAt(this.mSelectedPosition);
            if (childAt != null && childAt.getWidth() > 0) {
                int i = underLineOffset / 2;
                left = childAt.getLeft() + i;
                right = childAt.getRight() - i;
                if (this.mSelectionOffset > 0.0f && this.mSelectedPosition < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.mSelectedPosition + 1);
                    float f = i;
                    float left2 = (this.mSelectionOffset * childAt2.getLeft()) + f;
                    float f2 = this.mSelectionOffset;
                    left = (int) (left2 + ((1.0f - f2) * left));
                    right = (int) (((f2 * childAt2.getRight()) - f) + ((1.0f - this.mSelectionOffset) * right));
                }
            } else {
                left = -1;
                right = -1;
            }
            setIndicatorPosition(left, right, false);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
        }

        public void setSelectedIndicatorHeight(int i) {
            if (this.mSelectedIndicatorHeight != i) {
                this.mSelectedIndicatorHeight = i;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        public void setSelectedIndicatorColor(int i) {
            if (this.mSelectedIndicatorPaint.getColor() != i) {
                this.mSelectedIndicatorPaint.setColor(i);
                this.mSelectedIndicatorPaint.setAntiAlias(true);
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            int i = this.mIndicatorLeft;
            if (i >= 0 && this.mIndicatorRight > i) {
                canvas.drawRoundRect(new RectF(this.mIndicatorLeft, getHeight() - this.mSelectedIndicatorHeight, this.mIndicatorRight, getHeight()), getHeight(), getHeight(), this.mSelectedIndicatorPaint);
            }
        }

        public SlidingTabStrip(Context context) {
            super(context);
            this.mSelectedPosition = -1;
            this.mLayoutDirection = -1;
            this.mIndicatorLeft = -1;
            this.mIndicatorRight = -1;
            setWillNotDraw(false);
            this.mSelectedIndicatorPaint = new Paint();
        }

        public void setIndicatorPositionFromTabPosition(int i, float f) {
            ValueAnimator valueAnimator = this.mIndicatorAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mIndicatorAnimator.cancel();
            }
            this.mSelectedPosition = i;
            this.mSelectionOffset = f;
            updateIndicatorPosition();
        }

        public static boolean com_google_android_material_tabs_VSTabLayout$SlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SlidingTabStrip slidingTabStrip, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(slidingTabStrip.com_google_android_material_tabs_VSTabLayout$SlidingTabStrip__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, slidingTabStrip);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            VSTabLayout vSTabLayout = VSTabLayout.this;
            if (vSTabLayout.mMode == 1 && vSTabLayout.mTabGravity == 1) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (VSTabLayout.this.dpToPx(16) * 2)) {
                    boolean z = false;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = getMeasuredWidth();
                            layoutParams.weight = 0.0f;
                            z = true;
                        }
                    }
                    if (!z) {
                        return;
                    }
                } else {
                    VSTabLayout vSTabLayout2 = VSTabLayout.this;
                    vSTabLayout2.mTabGravity = 0;
                    vSTabLayout2.updateTabViews(false);
                }
                super.onMeasure(i, i2);
            }
        }

        public void animateIndicatorToPosition(final int i, int i2) {
            boolean z;
            final int i3;
            final int i4;
            ValueAnimator valueAnimator = this.mIndicatorAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mIndicatorAnimator.cancel();
            }
            if (ViewCompat.getLayoutDirection(this) == 1) {
                z = true;
            } else {
                z = false;
            }
            View childAt = getChildAt(i);
            if (childAt == null) {
                updateIndicatorPosition();
                return;
            }
            final int left = childAt.getLeft();
            final int right = childAt.getRight();
            if (childAt instanceof TabView) {
                View view = ((TabView) childAt).mCustomView;
                if (view instanceof C1049403wn) {
                    left = left + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gdn).getPaddingLeft() + ((int) C292320BRb.LIZ(getContext(), 22.0f));
                    right = left + ((int) C292320BRb.LIZ(getContext(), 24.0f));
                }
            }
            if (Math.abs(i - this.mSelectedPosition) <= 1) {
                i4 = this.mIndicatorLeft;
                i3 = this.mIndicatorRight;
            } else {
                int iDpToPx = VSTabLayout.this.dpToPx(24);
                if (i >= this.mSelectedPosition ? !z : z) {
                    i3 = left - iDpToPx;
                } else {
                    i3 = iDpToPx + right;
                }
                i4 = i3;
            }
            if (i4 != left || i3 != right) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.mIndicatorAnimator = valueAnimator2;
                valueAnimator2.setInterpolator(C2201701AzV.LIZ);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.VSTabLayout.SlidingTabStrip.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float animatedFraction = valueAnimator3.getAnimatedFraction();
                        SlidingTabStrip slidingTabStrip = SlidingTabStrip.this;
                        int i5 = i4;
                        int i6 = left;
                        FastOutSlowInInterpolator fastOutSlowInInterpolator = C2201701AzV.LIZ;
                        slidingTabStrip.setIndicatorPosition(i5 + Math.round((i6 - i5) * animatedFraction), i3 + Math.round(animatedFraction * (right - r1)), true);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: com.google.android.material.tabs.VSTabLayout.SlidingTabStrip.2
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SlidingTabStrip slidingTabStrip = SlidingTabStrip.this;
                        slidingTabStrip.mSelectedPosition = i;
                        slidingTabStrip.mSelectionOffset = 0.0f;
                    }
                });
                valueAnimator2.start();
            }
        }

        public void setIndicatorPosition(int i, int i2, boolean z) {
            if (i != this.mIndicatorLeft || i2 != this.mIndicatorRight) {
                VSTabLayout vSTabLayout = VSTabLayout.this;
                Tab tabAt = vSTabLayout.getTabAt(vSTabLayout.getSelectedTabPosition());
                if (tabAt != null && tabAt.getCustomView() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabAt.getCustomView(), com.ss.android.ugc.aweme.R.id.gdn) != null && !z) {
                    int paddingLeft = i + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabAt.getCustomView(), com.ss.android.ugc.aweme.R.id.gdn).getPaddingLeft() + ((int) C292320BRb.LIZ(getContext(), 22.0f));
                    this.mIndicatorLeft = paddingLeft;
                    this.mIndicatorRight = paddingLeft + ((int) C292320BRb.LIZ(getContext(), 24.0f));
                } else {
                    this.mIndicatorLeft = i;
                    this.mIndicatorRight = i2;
                }
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.mIndicatorAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mIndicatorAnimator.cancel();
                animateIndicatorToPosition(this.mSelectedPosition, Math.round((1.0f - this.mIndicatorAnimator.getAnimatedFraction()) * this.mIndicatorAnimator.getDuration()));
                return;
            }
            updateIndicatorPosition();
        }
    }

    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
        public int mPreviousScrollState;
        public int mScrollState;
        public final WeakReference<VSTabLayout> mTabLayoutRef;

        public void reset() {
            this.mPreviousScrollState = 0;
            this.mScrollState = 0;
        }

        public TabLayoutOnPageChangeListener(VSTabLayout vSTabLayout) {
            this.mTabLayoutRef = new WeakReference<>(vSTabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.mPreviousScrollState = this.mScrollState;
            this.mScrollState = i;
            this.mTabLayoutRef.get();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            boolean z;
            VSTabLayout vSTabLayout = this.mTabLayoutRef.get();
            if (vSTabLayout != null && vSTabLayout.getSelectedTabPosition() != i && i < vSTabLayout.getTabCount()) {
                int i2 = this.mScrollState;
                if (i2 == 0 || (i2 == 2 && this.mPreviousScrollState == 0)) {
                    z = true;
                } else {
                    z = false;
                }
                vSTabLayout.selectTab(vSTabLayout.getTabAt(i), z);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001a A[PHI: r1
          0x001a: PHI (r1v3 boolean) = (r1v1 boolean), (r1v4 boolean) binds: [B:15:0x0020, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onPageScrolled(int r7, float r8, int r9) {
            /*
                r6 = this;
                java.lang.ref.WeakReference<com.google.android.material.tabs.VSTabLayout> r0 = r6.mTabLayoutRef
                java.lang.Object r5 = r0.get()
                com.google.android.material.tabs.VSTabLayout r5 = (com.google.android.material.tabs.VSTabLayout) r5
                if (r5 == 0) goto L1e
                int r4 = r6.mScrollState
                r3 = 0
                r2 = 2
                r1 = 1
                if (r4 != r2) goto L1f
                int r0 = r6.mPreviousScrollState
                if (r0 == r1) goto L1f
                r1 = 0
            L16:
                int r0 = r6.mPreviousScrollState
                if (r0 == 0) goto L1b
            L1a:
                r3 = 1
            L1b:
                r5.setScrollPosition(r7, r8, r1, r3)
            L1e:
                return
            L1f:
                r1 = 1
                if (r4 != r2) goto L1a
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.VSTabLayout.TabLayoutOnPageChangeListener.onPageScrolled(int, float, int):void");
        }
    }

    private float getScrollPosition() {
        return this.mTabStrip.getIndicatorPosition();
    }

    public void clearOnTabSelectedListeners() {
        this.mSelectedListeners.clear();
    }

    public int getTabCount() {
        return this.mTabs.size();
    }

    private LinearLayout.LayoutParams createLayoutParamsForTabs() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        updateTabViewLayoutParams(layoutParams);
        return layoutParams;
    }

    private int getTabMinWidth() {
        int i = this.mRequestedTabMinWidth;
        if (i != -1) {
            return i;
        }
        if (this.mMode == 0) {
            return this.mScrollableTabMinWidth;
        }
        return 0;
    }

    public int getSelectedTabPosition() {
        Tab tab = this.mSelectedTab;
        if (tab != null) {
            return tab.getPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mSetupViewPagerImplicitly) {
            setupWithViewPager(null);
            this.mSetupViewPagerImplicitly = false;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.mTabStrip.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void updateAllTabs() {
        int size = this.mTabs.size();
        for (int i = 0; i < size; i++) {
            this.mTabs.get(i).updateView();
        }
    }

    public Tab newTab() {
        Tab tabAcquire = sTabPool.acquire();
        if (tabAcquire == null) {
            tabAcquire = new Tab();
        }
        tabAcquire.mParent = this;
        tabAcquire.mView = createTabView(tabAcquire);
        return tabAcquire;
    }

    public void notifyItemViewExposed() {
        for (int i = 0; i < this.mTabs.size(); i++) {
            View view = this.mTabs.get(i).mCustomView;
            if (view != null) {
                view.getClass();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mViewPager == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                setupWithViewPager((ViewPager) parent, true, true);
            }
        }
    }

    private void applyModeAndGravity() {
        int iMax;
        if (this.mMode == 0) {
            iMax = Math.max(0, this.mContentInsetStart - this.mTabPaddingStart);
        } else {
            iMax = 0;
        }
        ViewCompat.setPaddingRelative(this.mTabStrip, iMax, 0, 0, 0);
        int i = this.mMode;
        if (i != 0) {
            if (i == 1) {
                this.mTabStrip.setGravity(1);
            }
        } else {
            this.mTabStrip.setGravity(8388611);
        }
        updateTabViews(true);
    }

    private void ensureScrollAnimator() {
        if (this.mScrollAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mScrollAnimator = valueAnimator;
            valueAnimator.setInterpolator(C2201701AzV.LIZ);
            this.mScrollAnimator.setDuration(300L);
            this.mScrollAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.VSTabLayout.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    VSTabLayout.this.scrollTo(((Integer) valueAnimator2.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    private int getDefaultHeight() {
        int size = this.mTabs.size();
        for (int i = 0; i < size; i++) {
            Tab tab = this.mTabs.get(i);
            if (tab != null && tab.getIcon() != null && !TextUtils.isEmpty(tab.getText())) {
                return 72;
            }
        }
        return 48;
    }

    public void populateFromPagerAdapter() {
        int currentItem;
        removeAllTabs();
        PagerAdapter pagerAdapter = this.mPagerAdapter;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i = 0; i < count; i++) {
                Tab tabNewTab = newTab();
                tabNewTab.setText(this.mPagerAdapter.getPageTitle(i));
                addTab(tabNewTab, false);
            }
            ViewPager viewPager = this.mViewPager;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                selectTab(getTabAt(currentItem));
            }
        }
    }

    public void removeAllTabs() {
        for (int childCount = this.mTabStrip.getChildCount() - 1; childCount >= 0; childCount--) {
            removeTabViewAt(childCount);
        }
        Iterator<Tab> it = this.mTabs.iterator();
        while (it.hasNext()) {
            Tab next = it.next();
            it.remove();
            next.reset();
            sTabPool.release(next);
        }
        this.mSelectedTab = null;
    }

    public class AdapterChangeListener implements ViewPager.OnAdapterChangeListener {
        public boolean mAutoRefresh;

        public void setAutoRefresh(boolean z) {
            this.mAutoRefresh = z;
        }

        public AdapterChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            VSTabLayout vSTabLayout = VSTabLayout.this;
            if (vSTabLayout.mViewPager == viewPager) {
                vSTabLayout.setPagerAdapter(pagerAdapter2, this.mAutoRefresh);
            }
        }
    }

    public void setCanTabClick(boolean z) {
        this.mCanTabClick = z;
    }

    public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {
        public final ViewPager mViewPager;

        @Override // com.google.android.material.tabs.VSTabLayout.OnTabSelectedListener
        public void onTabReselected(Tab tab) {
        }

        @Override // com.google.android.material.tabs.VSTabLayout.OnTabSelectedListener
        public void onTabUnselected(Tab tab) {
        }

        public ViewPagerOnTabSelectedListener(ViewPager viewPager) {
            this.mViewPager = viewPager;
        }

        @Override // com.google.android.material.tabs.VSTabLayout.OnTabSelectedListener
        public void onTabSelected(Tab tab) throws Resources.NotFoundException {
            this.mViewPager.setCurrentItem(tab.getPosition());
        }
    }

    public VSTabLayout(Context context) {
        this(context, null);
    }

    public void removeOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        this.mSelectedListeners.remove(onTabSelectedListener);
    }

    public void selectTab(Tab tab) {
        selectTab(tab, true);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.mTabStrip.setSelectedIndicatorColor(i);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        this.mTabStrip.setSelectedIndicatorHeight(i);
    }

    public void setTabsFromPagerAdapter(PagerAdapter pagerAdapter) {
        setPagerAdapter(pagerAdapter, false);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    /* loaded from: classes45.dex */
    public class OnTabClickListener implements View.OnClickListener {
        public TabView mTabView;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            com_google_android_material_tabs_VSTabLayout$OnTabClickListener_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
        }

        public void com_google_android_material_tabs_VSTabLayout$OnTabClickListener__onClick$___twin___(View view) {
            Tab tab;
            if (VSTabLayout.this.mCanTabClick && (tab = this.mTabView.mTab) != null) {
                tab.select();
            }
        }

        public OnTabClickListener(TabView tabView) {
            this.mTabView = tabView;
        }

        public static void com_google_android_material_tabs_VSTabLayout$OnTabClickListener_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(OnTabClickListener onTabClickListener, View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                com_google_android_material_tabs_VSTabLayout$OnTabClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(onTabClickListener, view);
            } else {
                OperateMonitor.onClick(view, onTabClickListener.getClass().getName());
                com_google_android_material_tabs_VSTabLayout$OnTabClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(onTabClickListener, view);
            }
        }

        public static void com_google_android_material_tabs_VSTabLayout$OnTabClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(OnTabClickListener onTabClickListener, View view) {
            String simpleName;
            onTabClickListener.com_google_android_material_tabs_VSTabLayout$OnTabClickListener__onClick$___twin___(view);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(onTabClickListener.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                }
            } catch (Exception unused) {
            }
        }
    }

    public void addOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        if (!this.mSelectedListeners.contains(onTabSelectedListener)) {
            this.mSelectedListeners.add(onTabSelectedListener);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        OnTabSelectedListener onTabSelectedListener2 = this.mSelectedListener;
        if (onTabSelectedListener2 != null) {
            removeOnTabSelectedListener(onTabSelectedListener2);
        }
        this.mSelectedListener = onTabSelectedListener;
        if (onTabSelectedListener != null) {
            addOnTabSelectedListener(onTabSelectedListener);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        ensureScrollAnimator();
        TimonTransmit.android_animation_Animator_addListener(this.mScrollAnimator, animatorListener);
    }

    public void setTabGravity(int i) {
        if (this.mTabGravity != i) {
            this.mTabGravity = i;
            applyModeAndGravity();
        }
    }

    public void setTabMode(int i) {
        if (i != this.mMode) {
            this.mMode = i;
            applyModeAndGravity();
        }
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.mTabTextColors != colorStateList) {
            this.mTabTextColors = colorStateList;
            updateAllTabs();
        }
    }

    private void addViewInternal(View view) {
        if (view instanceof TabItem) {
            addTabFromItemView((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private TabView createTabView(Tab tab) {
        TabView tabView;
        Pools.Pool<TabView> pool = this.mTabViewPool;
        if (pool == null || (tabView = pool.acquire()) == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(tab);
        tabView.setFocusable(true);
        return tabView;
    }

    private void dispatchTabReselected(Tab tab) {
        for (int size = this.mSelectedListeners.size() - 1; size >= 0; size--) {
            this.mSelectedListeners.get(size).onTabReselected(tab);
        }
    }

    private void dispatchTabSelected(Tab tab) {
        for (int size = this.mSelectedListeners.size() - 1; size >= 0; size--) {
            this.mSelectedListeners.get(size).onTabSelected(tab);
        }
    }

    private void dispatchTabUnselected(Tab tab) {
        for (int size = this.mSelectedListeners.size() - 1; size >= 0; size--) {
            this.mSelectedListeners.get(size).onTabUnselected(tab);
        }
    }

    private void removeTabViewAt(int i) {
        TabView tabView = (TabView) this.mTabStrip.getChildAt(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.mTabStrip, i);
        if (tabView != null) {
            tabView.reset();
            this.mTabViewPool.release(tabView);
        }
        requestLayout();
    }

    private void setSelectedTabView(int i) {
        boolean z;
        int childCount = this.mTabStrip.getChildCount();
        if (i < childCount) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.mTabStrip.getChildAt(i2);
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                childAt.setSelected(z);
            }
        }
    }

    private void updateTabViewLayoutParams(LinearLayout.LayoutParams layoutParams) {
        if (this.mMode == 1 && this.mTabGravity == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        addViewInternal(view);
    }

    public boolean com_google_android_material_tabs_VSTabLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            TimonTransmit.android_view_View_postDelayed(this, this.scrollerTask, 100L);
        }
        return super.onTouchEvent(motionEvent);
    }

    public int dpToPx(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public Tab getTabAt(int i) {
        if (i >= 0 && i < getTabCount()) {
            return this.mTabs.get(i);
        }
        return null;
    }

    public void removeTab(Tab tab) {
        if (tab.mParent == this) {
            removeTabAt(tab.getPosition());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    private void addTabFromItemView(TabItem tabItem) {
        Tab tabNewTab = newTab();
        CharSequence charSequence = tabItem.text;
        if (charSequence != null) {
            tabNewTab.setText(charSequence);
        }
        if (tabItem.text != null) {
            tabNewTab.setIcon(tabItem.icon);
        }
        int i = tabItem.customLayout;
        if (i != 0) {
            tabNewTab.setCustomView(i);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            tabNewTab.setContentDescription(tabItem.getContentDescription());
        }
        addTab(tabNewTab);
    }

    private void addTabView(Tab tab) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TabView tabView = tab.mView;
        View view = tabView.mCustomView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gdn)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new OnTabClickListener(tabView));
        }
        this.mTabStrip.addView(tabView, tab.getPosition(), createLayoutParamsForTabs());
    }

    public void addTab(Tab tab) {
        addTab(tab, this.mTabs.isEmpty());
    }

    public void onScrollEnd(int i) {
        if (i == -2) {
            if (getScrollX() > 0) {
                notifyItemViewExposed();
                return;
            }
            return;
        }
        int i2 = this.currentScrollPos;
        if (i2 == -1) {
            return;
        }
        if (i2 == 1 && this.isFirstExposed) {
            this.isFirstExposed = false;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.google.android.material.tabs.VSTabLayout.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VSTabLayout.this.notifyItemViewExposed();
                }
            });
        } else {
            notifyItemViewExposed();
        }
        this.currentScrollPos = -1;
        this.currentOffset = -1.0f;
    }

    public void updateTabViews(boolean z) {
        for (int i = 0; i < this.mTabStrip.getChildCount(); i++) {
            View childAt = this.mTabStrip.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            updateTabViewLayoutParams((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    private void animateToTab(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null && ViewCompat.isLaidOut(this) && !this.mTabStrip.childrenNeedLayout()) {
            int scrollX = getScrollX();
            int iCalculateScrollXForTab = calculateScrollXForTab(i, 0.0f);
            if (scrollX != iCalculateScrollXForTab) {
                ensureScrollAnimator();
                this.mScrollAnimator.setIntValues(scrollX, iCalculateScrollXForTab);
                this.mScrollAnimator.start();
            }
            this.mTabStrip.animateIndicatorToPosition(i, 300);
            return;
        }
        setScrollPosition(i, 0.0f, true);
    }

    public void removeTabAt(int i) {
        int position;
        Tab tab;
        Tab tab2 = this.mSelectedTab;
        if (tab2 != null) {
            position = tab2.getPosition();
        } else {
            position = 0;
        }
        removeTabViewAt(i);
        Tab tabRemove = this.mTabs.remove(i);
        if (tabRemove != null) {
            tabRemove.reset();
            sTabPool.release(tabRemove);
        }
        int size = this.mTabs.size();
        for (int i2 = i; i2 < size; i2++) {
            this.mTabs.get(i2).setPosition(i2);
        }
        if (position == i) {
            if (this.mTabs.isEmpty()) {
                tab = null;
            } else {
                tab = this.mTabs.get(Math.max(0, i - 1));
            }
            selectTab(tab);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        addViewInternal(view);
    }

    public void setTabTextColors(int i, int i2) {
        setTabTextColors(createColorStateList(i, i2));
    }

    public VSTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void addTab(Tab tab, boolean z) {
        addTab(tab, this.mTabs.size(), z);
    }

    public void setupWithViewPager(ViewPager viewPager, boolean z) {
        setupWithViewPager(viewPager, z, false);
    }

    private void configureTab(Tab tab, int i) {
        tab.setPosition(i);
        this.mTabs.add(i, tab);
        int size = this.mTabs.size();
        while (true) {
            i++;
            if (i < size) {
                this.mTabs.get(i).setPosition(i);
            } else {
                return;
            }
        }
    }

    public static ColorStateList createColorStateList(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    public void addTab(Tab tab, int i) {
        addTab(tab, i, this.mTabs.isEmpty());
    }

    public static boolean com_google_android_material_tabs_VSTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VSTabLayout vSTabLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(vSTabLayout.com_google_android_material_tabs_VSTabLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, vSTabLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public int getUnderLineOffset(ViewGroup viewGroup, int i) {
        if (this.mTabUnderWidthEqualTitle && i != viewGroup.getChildCount() - 1) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i);
            return viewGroup2.getWidth() - viewGroup2.getChildAt(1).getWidth();
        }
        return 0;
    }

    public void setPagerAdapter(PagerAdapter pagerAdapter, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.mPagerAdapter;
        if (pagerAdapter2 != null && (dataSetObserver = this.mPagerAdapterObserver) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.mPagerAdapter = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.mPagerAdapterObserver == null) {
                this.mPagerAdapterObserver = new PagerAdapterObserver();
            }
            pagerAdapter.registerDataSetObserver(this.mPagerAdapterObserver);
        }
        populateFromPagerAdapter();
    }

    private int calculateScrollXForTab(int i, float f) {
        View childAt;
        int width;
        int width2 = 0;
        if (this.mMode != 0) {
            return 0;
        }
        View childAt2 = this.mTabStrip.getChildAt(i);
        int i2 = i + 1;
        if (i2 < this.mTabStrip.getChildCount()) {
            childAt = this.mTabStrip.getChildAt(i2);
        } else {
            childAt = null;
        }
        if (childAt2 != null) {
            width = childAt2.getWidth();
        } else {
            width = 0;
        }
        if (childAt != null) {
            width2 = childAt.getWidth();
        }
        int left = (childAt2.getLeft() + (width / 2)) - (getWidth() / 2);
        int i3 = (int) ((width + width2) * 0.5f * f);
        if (ViewCompat.getLayoutDirection(this) == 0) {
            return left + i3;
        }
        return left - i3;
    }

    public void selectTab(Tab tab, boolean z) {
        int position;
        Tab tab2 = this.mSelectedTab;
        if (tab2 == tab) {
            if (tab2 != null) {
                dispatchTabReselected(tab);
                animateToTab(tab.getPosition());
                return;
            }
            return;
        }
        if (tab != null) {
            position = tab.getPosition();
        } else {
            position = -1;
        }
        if (z) {
            if ((tab2 == null || tab2.getPosition() == -1) && position != -1) {
                setScrollPosition(position, 0.0f, true);
            } else {
                animateToTab(position);
            }
            if (position != -1) {
                setSelectedTabView(position);
            }
        }
        onScrollEnd(-1);
        if (tab2 != null) {
            dispatchTabUnselected(tab2);
        }
        this.mSelectedTab = tab;
        if (tab == null) {
            return;
        }
        dispatchTabSelected(tab);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iDpToPx = dpToPx(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iDpToPx, 1073741824);
            }
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(iDpToPx, View.MeasureSpec.getSize(i2)), 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            if (this.mRequestedTabMaxWidth <= 0) {
                dpToPx(56);
            }
            this.mTabMaxWidth = size;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.mMode;
            if (i3 != 0) {
                if (i3 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    public void setScrollPosition(int i, float f, boolean z) {
        setScrollPosition(i, f, z, true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    private void setupWithViewPager(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.mPageChangeListener;
            if (tabLayoutOnPageChangeListener != null) {
                viewPager2.removeOnPageChangeListener(tabLayoutOnPageChangeListener);
            }
            AdapterChangeListener adapterChangeListener = this.mAdapterChangeListener;
            if (adapterChangeListener != null) {
                this.mViewPager.removeOnAdapterChangeListener(adapterChangeListener);
            }
        }
        OnTabSelectedListener onTabSelectedListener = this.mCurrentVpSelectedListener;
        if (onTabSelectedListener != null) {
            removeOnTabSelectedListener(onTabSelectedListener);
            this.mCurrentVpSelectedListener = null;
        }
        if (viewPager != null) {
            this.mViewPager = viewPager;
            if (this.mPageChangeListener == null) {
                this.mPageChangeListener = new TabLayoutOnPageChangeListener(this);
            }
            this.mPageChangeListener.reset();
            viewPager.addOnPageChangeListener(this.mPageChangeListener);
            ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = new ViewPagerOnTabSelectedListener(viewPager);
            this.mCurrentVpSelectedListener = viewPagerOnTabSelectedListener;
            addOnTabSelectedListener(viewPagerOnTabSelectedListener);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                setPagerAdapter(adapter, z);
            }
            if (this.mAdapterChangeListener == null) {
                this.mAdapterChangeListener = new AdapterChangeListener();
            }
            this.mAdapterChangeListener.setAutoRefresh(z);
            viewPager.addOnAdapterChangeListener(this.mAdapterChangeListener);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.mViewPager = null;
            setPagerAdapter(null, false);
        }
        this.mSetupViewPagerImplicitly = z2;
    }

    public void addTab(Tab tab, int i, boolean z) {
        if (tab.mParent == this) {
            configureTab(tab, i);
            addTabView(tab);
            if (z) {
                tab.select();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public VSTabLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mCanTabClick = true;
        this.mTabs = new ArrayList<>();
        this.mTabMaxWidth = UserPublishActiveness.INVALID_VALUE;
        this.mSelectedListeners = new ArrayList<>();
        this.mTabViewPool = new Pools.SimplePool(12);
        this.currentScrollPos = -1;
        this.currentOffset = -1.0f;
        this.isFirstExposed = true;
        this.screenWidth = C0HK7.LIZIZ(context);
        this.scrollerTask = new Runnable() { // from class: com.google.android.material.tabs.VSTabLayout.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int scrollX = VSTabLayout.this.getScrollX();
                VSTabLayout vSTabLayout = VSTabLayout.this;
                if (vSTabLayout.initialPosition - scrollX == 0) {
                    vSTabLayout.onScrollEnd(-2);
                    return;
                }
                vSTabLayout.initialPosition = vSTabLayout.getScrollX();
                VSTabLayout vSTabLayout2 = VSTabLayout.this;
                TimonTransmit.android_view_View_postDelayed(vSTabLayout2, vSTabLayout2.scrollerTask, 100L);
            }
        };
        setHorizontalScrollBarEnabled(false);
        SlidingTabStrip slidingTabStrip = new SlidingTabStrip(context);
        this.mTabStrip = slidingTabStrip;
        super.addView(slidingTabStrip, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040b0f, com.ss.android.ugc.aweme.R.attr.tabBackground, com.ss.android.ugc.aweme.R.attr.tabIndicatorColor, com.ss.android.ugc.aweme.R.attr.tabIndicatorFullWidth, com.ss.android.ugc.aweme.R.attr.tabIndicatorHeight, com.ss.android.ugc.aweme.R.attr.tabMinWidth, com.ss.android.ugc.aweme.R.attr.tabMode, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b69, com.ss.android.ugc.aweme.R.attr.tabSelectedTextColor, com.ss.android.ugc.aweme.R.attr.tabTextColor, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b96, com.ss.android.ugc.aweme.R.attr.tabPadding, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9d, com.ss.android.ugc.aweme.R.attr.tabGravity, com.ss.android.ugc.aweme.R.attr.tabMaxWidth, com.ss.android.ugc.aweme.R.attr.tabPaddingEnd, com.ss.android.ugc.aweme.R.attr.tabPaddingStart, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c63, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c64, com.ss.android.ugc.aweme.R.attr.__res_0x7f040daf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040db0, com.ss.android.ugc.aweme.R.attr.__res_0x7f040db1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040db2, com.ss.android.ugc.aweme.R.attr.__res_0x7f040db3, com.ss.android.ugc.aweme.R.attr.__res_0x7f040db6}, i, com.ss.android.ugc.aweme.R.style.Widget_Design_TabLayout);
        slidingTabStrip.setSelectedIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0));
        slidingTabStrip.setSelectedIndicatorColor(typedArrayObtainStyledAttributes.getColor(2, 0));
        this.mTabPaddingStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.mTabPaddingTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.mTabPaddingEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.mTabPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.mTabPaddingStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, this.mTabPaddingStart);
        this.mTabPaddingTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(18, this.mTabPaddingTop);
        this.mTabPaddingEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, this.mTabPaddingEnd);
        this.mTabPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, this.mTabPaddingBottom);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, com.ss.android.ugc.aweme.R.style.TextAppearance_Design_Tab);
        this.mTabTextAppearance = resourceId;
        this.mTabUnderWidthEqualTitle = false;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        try {
            this.mTabTextSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            this.mTabTextColors = typedArrayObtainStyledAttributes2.getColorStateList(3);
            typedArrayObtainStyledAttributes2.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(9)) {
                this.mTabTextColors = typedArrayObtainStyledAttributes.getColorStateList(9);
            }
            if (typedArrayObtainStyledAttributes.hasValue(8)) {
                this.mTabTextColors = createColorStateList(this.mTabTextColors.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(8, 0));
            }
            this.mRequestedTabMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            this.mRequestedTabMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, -1);
            this.mTabBackgroundResId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            this.mContentInsetStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0);
            this.mMode = typedArrayObtainStyledAttributes.getInt(6, 1);
            this.mTabGravity = typedArrayObtainStyledAttributes.getInt(13, 0);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.mTabTextMultiLineSize = resources.getDimensionPixelSize(com.ss.android.ugc.aweme.R.dimen.design_tab_text_size_2line);
            this.mScrollableTabMinWidth = resources.getDimensionPixelSize(com.ss.android.ugc.aweme.R.dimen.design_tab_scrollable_min_width);
            applyModeAndGravity();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setScrollPosition(int i, float f, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound >= 0 && iRound < this.mTabStrip.getChildCount()) {
            this.currentScrollPos = i;
            this.currentOffset = f;
            if (z2) {
                this.mTabStrip.setIndicatorPositionFromTabPosition(i, f);
            }
            ValueAnimator valueAnimator = this.mScrollAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mScrollAnimator.cancel();
            }
            scrollTo(calculateScrollXForTab(i, f), 0);
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }
}
