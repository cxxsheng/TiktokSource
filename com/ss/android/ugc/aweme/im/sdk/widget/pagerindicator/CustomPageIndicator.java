package com.ss.android.ugc.aweme.im.sdk.widget.pagerindicator;

import X.C047E;
import X.InterfaceC840330Wr6;
import Y.ACListenerS13S0101000_20;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.widget.pagerindicator.CustomPageIndicator;
import defpackage.v2;

/* loaded from: classes14.dex */
public class CustomPageIndicator extends HorizontalScrollView implements ViewPager.OnPageChangeListener {
    public static final /* synthetic */ int p = 0;
    public final Paint a;
    public ViewPager b;
    public ViewPager.OnPageChangeListener c;
    public int d;
    public int e;
    public float f;
    public int g;
    public final int h;
    public float i;
    public int j;
    public boolean k;
    public final C047E l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10881m;
    public float n;
    public float o;

    public int getSelectedColor() {
        return this.a.getColor();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.e;
        return savedState;
    }

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.l);
        int count = this.b.getAdapter().getCount();
        for (int i = 0; i < count; i++) {
            if (this.b.getAdapter() instanceof InterfaceC840330Wr6) {
                InterfaceC840330Wr6 interfaceC840330Wr6 = (InterfaceC840330Wr6) this.b.getAdapter();
                View viewLJIILLIIL = interfaceC840330Wr6.LJIILLIIL(i, getContext());
                int iLIZJ = interfaceC840330Wr6.LIZJ(getContext());
                int iLJIILJJIL = interfaceC840330Wr6.LJIILJJIL(getContext());
                viewLJIILLIIL.setFocusable(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILLIIL, new ACListenerS13S0101000_20(this, i, 3));
                addView(viewLJIILLIIL, i, new ViewGroup.LayoutParams(iLIZJ, iLJIILJJIL));
            }
        }
        invalidate();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3f
            @Override // android.os.Parcelable.Creator
            public final CustomPageIndicator.SavedState[] newArray(int i) {
                return new CustomPageIndicator.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CustomPageIndicator.SavedState createFromParcel(Parcel parcel) {
                return new CustomPageIndicator.SavedState(parcel);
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

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.c = onPageChangeListener;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.d = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    public void setSelectedColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public final void LIZIZ(int i) {
        if (this.b.getAdapter() instanceof InterfaceC840330Wr6) {
            InterfaceC840330Wr6 interfaceC840330Wr6 = (InterfaceC840330Wr6) this.b.getAdapter();
            interfaceC840330Wr6.LJIIIIZZ(i);
            int i2 = this.g;
            if (i2 != i) {
                interfaceC840330Wr6.LJIL(i2);
                this.g = i;
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (this.d == 0) {
            this.e = i;
            this.f = 0.0f;
            invalidate();
        }
        LIZIZ(i);
        ViewPager.OnPageChangeListener onPageChangeListener = this.c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.e = savedState.a;
        requestLayout();
    }

    public void setCurrentItem(int i) {
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            viewPager.setCurrentItem(i);
            this.e = i;
            invalidate();
            return;
        }
        throw new IllegalStateException("ViewPager has not been bound.");
    }

    public void setViewPager(ViewPager viewPager) {
        if (this.b != viewPager) {
            if (viewPager.getAdapter() != null) {
                this.b = viewPager;
                viewPager.addOnPageChangeListener(this);
                LIZ();
            } else {
                throw new IllegalStateException("ViewPager does not have adapter instance.");
            }
        }
        LIZIZ(0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int count;
        super.onDraw(canvas);
        ViewPager viewPager = this.b;
        if (viewPager == null || (count = viewPager.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.e >= count) {
            setCurrentItem(count - 1);
            return;
        }
        if (!this.f10881m) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        float width = ((getWidth() - paddingLeft) - getPaddingRight()) / (count * 1.0f);
        if (width <= this.n) {
            this.n = width;
        }
        float f = paddingLeft;
        float f2 = this.n;
        float f3 = f + ((width - f2) / 2.0f) + (width * (this.e + this.f));
        float f4 = f3 + f2;
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (this.o > height) {
            this.o = height;
        }
        float height2 = getHeight() - getPaddingBottom();
        canvas.drawRect(f3, height2 - this.o, f4, height2, this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4  */
    @Override // android.widget.HorizontalScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.widget.pagerindicator.CustomPageIndicator.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.047E, android.view.View] */
    public CustomPageIndicator(final Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, -1);
        this.a = new Paint(1);
        this.g = -1;
        this.i = -1.0f;
        this.j = -1;
        if (!isInEditMode()) {
            ?? r2 = new LinearLayout(context) { // from class: X.047E
                public static final int[] f = {R.attr.divider, R.attr.showDividers, R.attr.dividerPadding};
                public Drawable a;
                public int b;
                public int c;
                public final int d;
                public final int e;

                {
                    super(context);
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, f, -1, 0);
                    setDividerDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
                    this.d = typedArrayObtainStyledAttributes.getInteger(1, 0);
                    typedArrayObtainStyledAttributes.recycle();
                }

                public final boolean LIZJ(int i) {
                    if (i == 0 || i == getChildCount() || (this.d & 2) == 0) {
                        return false;
                    }
                    for (int i2 = i - 1; i2 >= 0; i2--) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).getVisibility() != 8) {
                            return true;
                        }
                    }
                    return false;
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.pagerindicator.CustomLinearLayout", "com_ss_android_ugc_aweme_im_sdk_widget_pagerindicator_CustomLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout
                public final void setDividerDrawable(Drawable drawable) {
                    if (drawable == this.a) {
                        return;
                    }
                    this.a = drawable;
                    boolean z = false;
                    if (drawable != null) {
                        this.b = drawable.getIntrinsicWidth();
                        this.c = drawable.getIntrinsicHeight();
                    } else {
                        this.b = 0;
                        this.c = 0;
                        z = true;
                    }
                    setWillNotDraw(z);
                    requestLayout();
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onDraw(Canvas canvas) {
                    int right;
                    int bottom;
                    if (this.a != null) {
                        int i = 0;
                        if (getOrientation() == 1) {
                            int childCount = getChildCount();
                            while (i < childCount) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && LIZJ(i)) {
                                    LIZ(canvas, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() - ((LinearLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).topMargin);
                                }
                                i++;
                            }
                            if (LIZJ(childCount)) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount - 1);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 == null) {
                                    bottom = (getHeight() - getPaddingBottom()) - this.c;
                                } else {
                                    bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getBottom();
                                }
                                LIZ(canvas, bottom);
                            }
                        } else {
                            int childCount2 = getChildCount();
                            while (i < childCount2) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getVisibility() != 8 && LIZJ(i)) {
                                    LIZIZ(canvas, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getLeft() - ((LinearLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getLayoutParams()).leftMargin);
                                }
                                i++;
                            }
                            if (LIZJ(childCount2)) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount2 - 1);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 == null) {
                                    right = (getWidth() - getPaddingRight()) - this.b;
                                } else {
                                    right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getRight();
                                }
                                LIZIZ(canvas, right);
                            }
                        }
                    }
                    super.onDraw(canvas);
                }

                public final void LIZ(Canvas canvas, int i) {
                    this.a.setBounds(getPaddingLeft() + this.e, i, (getWidth() - getPaddingRight()) - this.e, this.c + i);
                    this.a.draw(canvas);
                }

                public final void LIZIZ(Canvas canvas, int i) {
                    this.a.setBounds(i, getPaddingTop() + this.e, this.b + i, (getHeight() - getPaddingBottom()) - this.e);
                    this.a.draw(canvas);
                }

                @Override // android.view.ViewGroup
                public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
                    int iIndexOfChild = indexOfChild(view);
                    int orientation = getOrientation();
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    if (LIZJ(iIndexOfChild)) {
                        if (orientation == 1) {
                            layoutParams.topMargin = this.c;
                        } else {
                            layoutParams.leftMargin = this.b;
                        }
                    }
                    int childCount = getChildCount();
                    if (iIndexOfChild == childCount - 1 && LIZJ(childCount)) {
                        if (orientation == 1) {
                            layoutParams.bottomMargin = this.c;
                        } else {
                            layoutParams.rightMargin = this.b;
                        }
                    }
                    super.measureChildWithMargins(view, i, i2, i3, i4);
                }
            };
            this.l = r2;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            addView((View) r2, layoutParams);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), com.ss.android.ugc.aweme.R.color.TextPrimary);
            float fDip2Px = UIUtils.dip2Px(context, 56.0f);
            float fDip2Px2 = UIUtils.dip2Px(context, 2.0f);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.background, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c4a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ece, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ecf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ed0}, -1, 0);
            this.f10881m = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.n = typedArrayObtainStyledAttributes.getDimension(4, fDip2Px);
            this.o = typedArrayObtainStyledAttributes.getDimension(3, fDip2Px2);
            setSelectedColor(typedArrayObtainStyledAttributes.getColor(2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                setBackgroundDrawable(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
            this.h = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        this.e = i;
        this.f = f;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.c;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
    }
}
