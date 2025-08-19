package com.ixigua.create.publish.video.coverpick.other;

import X.AbstractC839740Wq9;
import X.C0BIG;
import X.C0XNL;
import X.C427150GiE;
import X.C839700Wq5;
import X.C839720Wq7;
import X.C839730Wq8;
import Y.ACListenerS10S0101000_6;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.textview.TextDrawable;
import com.ixigua.create.publish.video.coverpick.other.CategoryTabStrip;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class CategoryTabStrip extends HorizontalScrollView {
    public final LinearLayout.LayoutParams a;
    public final C839700Wq5 b;
    public final LinearLayout c;
    public ViewPager d;
    public Style e;
    public int f;
    public int g;
    public float h;
    public final Paint i;
    public final Rect j;
    public final Rect k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8206m;
    public boolean n;
    public C0BIG o;
    public final LayoutInflater p;
    public final TextDrawable[] q;
    public final AbstractC839740Wq9 r;

    public enum Style {
        XiGuaVideoPickCover,
        TouTiaoVideoPickCover
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.g;
        return savedState;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        return Math.max(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getWidth() - (((getWidth() - getPaddingLeft()) - getPaddingRight()) - this.c.getPaddingRight()));
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3e
            @Override // android.os.Parcelable.Creator
            public final CategoryTabStrip.SavedState[] newArray(int i) {
                return new CategoryTabStrip.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CategoryTabStrip.SavedState createFromParcel(Parcel parcel) {
                return new CategoryTabStrip.SavedState(parcel);
            }
        };
        public int a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    public void setOnTabClickListener(C0BIG c0big) {
        this.o = c0big;
    }

    public static TextView LIZ(View view) {
        C839730Wq8 c839730Wq8;
        if (view == null || !(view.getTag() instanceof C839730Wq8) || (c839730Wq8 = (C839730Wq8) view.getTag()) == null) {
            return null;
        }
        return c839730Wq8.LIZIZ;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.g = savedState.a;
        requestLayout();
    }

    public void setCurrentTab(int i) {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        if (i >= 0 && i < childCount) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i).performClick();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStyle(Style style) {
        this.e = style;
        int i = C839720Wq7.LIZ[style.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Paint paint = this.i;
                AbstractC839740Wq9 abstractC839740Wq9 = this.r;
                getContext();
                paint.setColor(abstractC839740Wq9.LIZ());
            } else {
                return;
            }
        } else {
            this.i.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06091a));
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            int paddingLeft = linearLayout.getPaddingLeft();
            int paddingTop = linearLayout.getPaddingTop();
            int paddingRight = linearLayout.getPaddingRight();
            int paddingBottom = linearLayout.getPaddingBottom();
            if (paddingLeft != 0 || paddingRight != 0) {
                linearLayout.setPadding(0, paddingTop, 0, paddingBottom);
            }
        }
        for (int i2 = 0; i2 < this.f; i2++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i2);
        }
        invalidate();
    }

    public final void LIZIZ(int i) {
        int i2;
        if (this.f == 0) {
            return;
        }
        if (this.n && i != this.d.getCurrentItem()) {
            return;
        }
        Rect rect = this.j;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, this.g);
        TextView textViewLIZ = LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        if (textViewLIZ != null && textViewLIZ.getWidth() != 0) {
            float left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + textViewLIZ.getLeft();
            float width = textViewLIZ.getWidth() + left;
            if (this.h > 0.0f && (i2 = this.g) < this.f - 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i2 + 1);
                TextView textViewLIZ2 = LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                if (textViewLIZ2 != null) {
                    float left2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() + textViewLIZ2.getLeft();
                    float f = this.h;
                    float f2 = 1.0f - f;
                    left = (left * f2) + (left2 * f);
                    width = ((textViewLIZ2.getWidth() + left2) * f) + (f2 * width);
                    rect.set(((int) left) + getPaddingLeft(), getPaddingTop() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + textViewLIZ.getTop(), ((int) width) + getPaddingLeft(), getPaddingTop() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + textViewLIZ.getTop() + textViewLIZ.getHeight());
                }
            } else {
                rect.set(((int) left) + getPaddingLeft(), getPaddingTop() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + textViewLIZ.getTop(), ((int) width) + getPaddingLeft(), getPaddingTop() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + textViewLIZ.getTop() + textViewLIZ.getHeight());
            }
        }
        int width2 = this.f8206m;
        int i3 = this.j.left;
        int scrollX = getScrollX();
        int i4 = this.l;
        if (i3 < scrollX + i4) {
            width2 = this.j.left - i4;
        } else if (this.j.right > (getScrollX() + (getWidth() - this.c.getPaddingRight())) - this.l) {
            width2 = (this.j.right - (getWidth() - this.c.getPaddingRight())) + this.l;
        }
        if (width2 != this.f8206m) {
            scrollTo(width2, 0);
            this.f8206m = width2;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        TextView textViewLIZ;
        super.draw(canvas);
        for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
            int i3 = this.g;
            if (i2 >= i3 - 1 && i2 <= i3 + 1 && (textViewLIZ = LIZ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i2)))) != null) {
                TextDrawable textDrawable = this.q[(i2 - this.g) + 1];
                int iSave = canvas.save();
                canvas.clipRect(this.j);
                textDrawable.setTextSize(0, textViewLIZ.getTextSize());
                textDrawable.setTypeface(textViewLIZ.getTypeface());
                textDrawable.setText(textViewLIZ.getText());
                Style style = this.e;
                if (style == Style.XiGuaVideoPickCover) {
                    textDrawable.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06091a));
                    textDrawable.setTypeface(Typeface.defaultFromStyle(1));
                } else if (style == Style.TouTiaoVideoPickCover) {
                    AbstractC839740Wq9 abstractC839740Wq9 = this.r;
                    getContext();
                    textDrawable.setTextColor(abstractC839740Wq9.LIZIZ());
                    textDrawable.setTypeface(Typeface.defaultFromStyle(0));
                }
                int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + textViewLIZ.getLeft() + ((textViewLIZ.getWidth() - textDrawable.getIntrinsicWidth()) / 2) + getPaddingLeft();
                int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + textViewLIZ.getTop() + ((textViewLIZ.getHeight() - textDrawable.getIntrinsicHeight()) / 2) + getPaddingTop();
                this.k.set(left, top, textDrawable.getIntrinsicWidth() + left, textDrawable.getIntrinsicHeight() + top);
                textDrawable.setBounds(this.k);
                textDrawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null && linearLayout.getChildCount() > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, this.g) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, this.g);
            float left2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft();
            float right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight();
            if (this.h > 0.0f && (i = this.g) < this.f - 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i + 1);
                float left3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getLeft();
                float right2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getRight();
                float f = this.h;
                float f2 = 1.0f - f;
                left2 = (left2 * f2) + (left3 * f);
                right = (right2 * f) + (f2 * right);
            }
            float f3 = right - left2;
            Style style2 = this.e;
            if (style2 == Style.TouTiaoVideoPickCover) {
                float fDip2Px = (f3 - UIUtils.dip2Px(getContext(), 32.0f)) / 2.0f;
                canvas.drawRect(left2 + fDip2Px, getHeight() - UIUtils.dip2Px(getContext(), 3.0f), right - fDip2Px, getHeight(), this.i);
            } else {
                if (style2 != Style.XiGuaVideoPickCover) {
                    return;
                }
                float fDip2Px2 = (f3 - UIUtils.dip2Px(getContext(), 16.0f)) / 2.0f;
                canvas.drawRoundRect(left2 + fDip2Px2, getHeight() - UIUtils.dip2Px(getContext(), 7.0f), right - fDip2Px2, getHeight() - UIUtils.dip2Px(getContext(), 5.0f), UIUtils.dip2Px(getContext(), 1.0f), UIUtils.dip2Px(getContext(), 1.0f), this.i);
            }
        }
    }

    public void setViewPager(ViewPager viewPager) throws Throwable {
        boolean z;
        this.d = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.addOnPageChangeListener(this.b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
            this.f = this.d.getAdapter().getCount();
            PagerAdapter adapter = this.d.getAdapter();
            int i = this.f;
            Paint paint = new Paint();
            paint.setTextSize(UIUtils.sp2px(getContext(), 17.0f));
            int iDip2Px = ((int) UIUtils.dip2Px(getContext(), 10.0f)) * 2;
            int screenWidth = UIUtils.getScreenWidth(getContext());
            float f = 0.0f;
            for (int i2 = 0; i2 < i; i2++) {
                CharSequence pageTitle = adapter.getPageTitle(i2);
                if (!TextUtils.isEmpty(pageTitle)) {
                    float fMeasureText = paint.measureText(pageTitle.toString());
                    if (fMeasureText > f) {
                        f = fMeasureText;
                    }
                }
            }
            if (screenWidth >= (iDip2Px + f) * i) {
                z = true;
            } else {
                z = false;
            }
            for (int i3 = 0; i3 < this.f; i3++) {
                Style style = this.e;
                Style style2 = Style.XiGuaVideoPickCover;
                if (style == style2 || style == Style.TouTiaoVideoPickCover) {
                    CharSequence pageTitle2 = adapter.getPageTitle(i3);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.p, R.layout.__res_0x7f0d4508, this, false);
                    C839730Wq8 c839730Wq8 = new C839730Wq8();
                    c839730Wq8.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c8g);
                    c839730Wq8.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c8p);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c839730Wq8);
                    TextView textView = c839730Wq8.LIZIZ;
                    textView.setText(pageTitle2);
                    textView.setGravity(17);
                    textView.setSingleLine();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setFocusable(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS10S0101000_6(this, i3, 10));
                    Style style3 = this.e;
                    if ((style3 == style2 || style3 == Style.TouTiaoVideoPickCover) && z) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
                        layoutParams.weight = 1.0f;
                        this.c.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3, layoutParams);
                    } else {
                        this.c.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3, this.a);
                    }
                    Style style4 = this.e;
                    if (style4 == style2) {
                        c839730Wq8.LIZIZ.setTextSize(15.0f);
                        c839730Wq8.LIZIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06091b));
                        c839730Wq8.LIZIZ.setTypeface(Typeface.defaultFromStyle(0));
                        UIUtils.updateLayoutMargin(c839730Wq8.LIZIZ, 0, C427150GiE.LIZ(11.0d), 0, 0);
                    } else if (style4 == Style.TouTiaoVideoPickCover) {
                        c839730Wq8.LIZIZ.setTextSize(16.0f);
                        TextView textView2 = c839730Wq8.LIZIZ;
                        AbstractC839740Wq9 abstractC839740Wq9 = this.r;
                        getContext();
                        textView2.setTextColor(abstractC839740Wq9.LIZIZ());
                        c839730Wq8.LIZIZ.setTypeface(Typeface.defaultFromStyle(0));
                        UIUtils.updateLayoutMargin(c839730Wq8.LIZIZ, 0, C427150GiE.LIZ(12.0d), 0, 0);
                    }
                }
            }
            for (int i4 = 0; i4 < this.f; i4++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, i4);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Wq6
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    CategoryTabStrip categoryTabStrip = this.a;
                    categoryTabStrip.g = categoryTabStrip.d.getCurrentItem();
                    CategoryTabStrip categoryTabStrip2 = this.a;
                    categoryTabStrip2.LIZIZ(categoryTabStrip2.g);
                }
            });
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Wq5] */
    public CategoryTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i = 0;
        this.b = new ViewPager.OnPageChangeListener() { // from class: X.0Wq5
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
                if (i2 == 0) {
                    CategoryTabStrip categoryTabStrip = this.a;
                    categoryTabStrip.n = false;
                    if (categoryTabStrip.d.getCurrentItem() == 0) {
                        this.a.scrollTo(0, 0);
                        return;
                    }
                    int currentItem = this.a.d.getCurrentItem();
                    CategoryTabStrip categoryTabStrip2 = this.a;
                    if (currentItem == categoryTabStrip2.f - 1) {
                        categoryTabStrip2.scrollTo(categoryTabStrip2.getScrollRange(), 0);
                    } else {
                        categoryTabStrip2.LIZIZ(categoryTabStrip2.d.getCurrentItem());
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
                CategoryTabStrip categoryTabStrip = this.a;
                categoryTabStrip.g = i2;
                categoryTabStrip.h = f;
                LinearLayout linearLayout = categoryTabStrip.c;
                if (linearLayout != null && linearLayout.getChildCount() > i2) {
                    this.a.LIZIZ(i2);
                    this.a.invalidate();
                }
            }
        };
        this.e = Style.XiGuaVideoPickCover;
        this.g = 0;
        this.h = 0.0f;
        this.j = new Rect();
        this.k = new Rect();
        this.l = 10;
        this.f8206m = 0;
        this.q = new TextDrawable[3];
        if (AbstractC839740Wq9.LIZ == null) {
            try {
                AbstractC839740Wq9.LIZ = (AbstractC839740Wq9) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ixigua.create.build.XGResDiff").newInstance();
            } catch (Throwable unused) {
            }
        }
        this.r = AbstractC839740Wq9.LIZ;
        this.p = LayoutInflater.from(context);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(linearLayout);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.l = (int) TypedValue.applyDimension(1, this.l, displayMetrics);
        TypedValue.applyDimension(1, 3.0f, displayMetrics);
        Paint paint = new Paint();
        this.i = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.a = new LinearLayout.LayoutParams(-2, -1);
        while (true) {
            TextDrawable[] textDrawableArr = this.q;
            if (i < textDrawableArr.length) {
                textDrawableArr[i] = new TextDrawable(getContext());
                i++;
            } else {
                setStyle(Style.XiGuaVideoPickCover);
                return;
            }
        }
    }
}
