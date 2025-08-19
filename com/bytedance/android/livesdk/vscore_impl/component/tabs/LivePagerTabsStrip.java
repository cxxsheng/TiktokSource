package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.C049O;
import X.C0XNL;
import X.C1621630sBy;
import X.C1639130seC;
import X.C1886407Kh;
import X.C1887807Kv;
import X.C1889407Ll;
import X.InterfaceC1888107Ky;
import X.ViewOnClickListenerC1887907Kw;
import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LivePagerTabsStrip;
import com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes34.dex */
public class LivePagerTabsStrip extends HorizontalScrollView {

    /* renamed from: O, reason: collision with root package name */
    public static final int[] f6921O = {R.attr.textSize, R.attr.textColor};
    public int A;
    public int B;
    public final ColorStateList C;
    public int D;
    public final ColorStateList E;
    public int F;
    public int G;
    public final Locale H;
    public final SparseArray<String> I;

    /* renamed from: J, reason: collision with root package name */
    public final SparseArray<String> f6922J;
    public InterfaceC1888107Ky K;
    public int L;
    public boolean M;
    public int N;
    public final LinearLayout.LayoutParams a;
    public final LinearLayout.LayoutParams b;
    public final LinearLayout.LayoutParams c;
    public final HashMap<String, C1887807Kv> d;
    public final C1889407Ll e;
    public ViewPager.OnPageChangeListener f;
    public boolean g;
    public final LinearLayout h;
    public ViewPager i;
    public int j;
    public HashMap<String, Animator> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6923m;
    public float n;
    public final Paint o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6924t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    public void setIconResId(int i) {
    }

    public void setTextSelectedStyle(int i) {
    }

    public int getCurrentPosition() {
        return this.l;
    }

    public int getDividerColor() {
        return this.f6924t;
    }

    public int getDividerPadding() {
        return this.z;
    }

    public int getIndicatorColor() {
        return this.r;
    }

    public int getIndicatorHeight() {
        return this.x;
    }

    public int getIndicatorWidth() {
        return this.p;
    }

    public ViewPager getPager() {
        return this.i;
    }

    public int getScrollOffset() {
        return this.w;
    }

    public boolean getShouldExpand() {
        return this.u;
    }

    public int getTabBackground() {
        return this.G;
    }

    public int getTabPaddingLeftRight() {
        return this.A;
    }

    public ColorStateList getTextColor() {
        return this.C;
    }

    public int getTextSize() {
        return this.B;
    }

    public int getUnderlineColor() {
        return this.s;
    }

    public int getUnderlineHeight() {
        return this.y;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.l;
        return savedState;
    }

    public final void LIZIZ() {
        C1887807Kv c1887807Kv;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.h);
        if (this.i.getAdapter() != null) {
            this.j = this.i.getAdapter().getCount();
            for (final int i = 0; i < this.j; i++) {
                if (this.i.getAdapter() instanceof C1886407Kh) {
                    LiveFragmentStatePagerAdapter liveFragmentStatePagerAdapter = (LiveFragmentStatePagerAdapter) this.i.getAdapter();
                    CharSequence pageTitle = liveFragmentStatePagerAdapter.getPageTitle(i);
                    String strLJJ = liveFragmentStatePagerAdapter.LJJ(i);
                    final String str = (String) pageTitle;
                    str.toString();
                    if (strLJJ.equals(String.valueOf(MultiTabType.CHANNEL_CHAT_TAB.getTabId()))) {
                        c1887807Kv = new C1887807Kv() { // from class: X.07L0
                        };
                    } else {
                        c1887807Kv = new C1887807Kv();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d418a, null, false);
                    c1887807Kv.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.text);
                    c1887807Kv.LIZJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.k1j);
                    c1887807Kv.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.zve);
                    c1887807Kv.LIZ.setText(str);
                    c1887807Kv.LIZ.setMaxLines(1);
                    c1887807Kv.LIZ.setGravity(17);
                    c1887807Kv.LIZJ.setVisibility(8);
                    int count = this.i.getAdapter().getCount();
                    if (i == 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id._384_res_0x7f0ac3e3).setVisibility(0);
                    } else if (i == count - 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id._3_d_res_0x7f0ac418).setVisibility(0);
                    }
                    LiveAccessibilityHelper.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AccessibilityDelegateCompat() { // from class: X.07Ri
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                            boolean z;
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                            accessibilityNodeInfoCompat.setContentDescription(str);
                            accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                            ViewPager viewPager = this.c.i;
                            if (viewPager != null) {
                                if (i == viewPager.getCurrentItem()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                accessibilityNodeInfoCompat.setSelected(z);
                            }
                        }
                    });
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c1887807Kv);
                    this.d.put(strLJJ, c1887807Kv);
                    try {
                        LIZ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, Long.parseLong(((LiveFragmentStatePagerAdapter) this.i.getAdapter()).LJJ(i)));
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv493", "atetab", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        ALogger.d("LiveTabsWidget", "e: Add tab failed!");
                    }
                }
            }
            LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.07Lk
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    TextView textView;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    LivePagerTabsStrip livePagerTabsStrip = this.a;
                    livePagerTabsStrip.l = livePagerTabsStrip.i.getCurrentItem();
                    LivePagerTabsStrip livePagerTabsStrip2 = this.a;
                    int i2 = livePagerTabsStrip2.l;
                    int childCount = livePagerTabsStrip2.h.getChildCount();
                    if (childCount != 0 && i2 >= 0 && i2 < childCount) {
                        View childAt = livePagerTabsStrip2.h.getChildAt(i2);
                        childAt.setSelected(true);
                        Object tag = childAt.getTag();
                        if (tag instanceof C1887807Kv) {
                            C1887807Kv c1887807Kv2 = (C1887807Kv) tag;
                            livePagerTabsStrip2.I.get(i2);
                            if (!TextUtils.isEmpty(livePagerTabsStrip2.f6922J.get(i2)) && c1887807Kv2 != null && (textView = c1887807Kv2.LIZ) != null) {
                                textView.setTextColor(C1621630sBy.LJFF(livePagerTabsStrip2.f6922J.get(i2), livePagerTabsStrip2.r));
                            }
                        }
                    }
                    LivePagerTabsStrip livePagerTabsStrip3 = this.a;
                    livePagerTabsStrip3.LIZJ(livePagerTabsStrip3.l, 0);
                }
            });
        }
    }

    public final void LIZLLL() {
        int i;
        int i2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        String string;
        Animator animator;
        String string2;
        Animator animator2;
        if (this.k == null) {
            this.k = new HashMap<>();
        }
        for (int i3 = 0; i3 < this.j; i3++) {
            View childAt = this.h.getChildAt(i3);
            childAt.setBackgroundResource(this.G);
            Object tag = childAt.getTag();
            if (tag instanceof C1887807Kv) {
                C1887807Kv c1887807Kv = (C1887807Kv) tag;
                TextView textView = c1887807Kv.LIZ;
                if (this.f6923m == i3) {
                    i = this.D;
                } else {
                    i = this.B;
                }
                textView.setTextSize(0, i);
                TextView textView2 = c1887807Kv.LIZ;
                if (this.f6923m == i3) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                textView2.setTypeface(null, i2);
                if (i3 == this.f6923m) {
                    colorStateList = this.E;
                } else {
                    colorStateList = this.C;
                }
                if (VSSettingKeys.LIVE_TAB_TEXT_COLOR_BUGFIX.getValue().booleanValue()) {
                    ColorStateList textColors = c1887807Kv.LIZ.getTextColors();
                    int i4 = this.f6923m;
                    if (i3 == i4) {
                        colorStateList3 = this.E;
                    } else {
                        colorStateList3 = this.C;
                    }
                    if (textColors == colorStateList3 && i3 != i4) {
                        if (this.k.containsKey(c1887807Kv.LIZ.getText().toString()) && (animator2 = this.k.get((string2 = c1887807Kv.LIZ.getText().toString()))) != null) {
                            animator2.removeAllListeners();
                            animator2.cancel();
                            this.k.remove(string2);
                        }
                        c1887807Kv.LIZ.setTextColor(colorStateList);
                    } else {
                        TextView textView3 = c1887807Kv.LIZ;
                        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(textView3, "textColor", textView3.getCurrentTextColor(), colorStateList.getDefaultColor());
                        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                        objectAnimatorOfInt.setDuration(300L);
                        if (this.k.containsKey(c1887807Kv.LIZ.getText().toString()) && (animator = this.k.get((string = c1887807Kv.LIZ.getText().toString()))) != null) {
                            animator.removeAllListeners();
                            animator.cancel();
                            this.k.remove(string);
                        }
                        this.k.put(c1887807Kv.LIZ.getText().toString(), objectAnimatorOfInt);
                        objectAnimatorOfInt.start();
                    }
                } else {
                    ColorStateList textColors2 = c1887807Kv.LIZ.getTextColors();
                    int i5 = this.f6923m;
                    if (i3 == i5) {
                        colorStateList2 = this.E;
                    } else {
                        colorStateList2 = this.C;
                    }
                    if (textColors2 != colorStateList2 || i3 == i5) {
                        TextView textView4 = c1887807Kv.LIZ;
                        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(textView4, "textColor", textView4.getCurrentTextColor(), colorStateList.getDefaultColor());
                        objectAnimatorOfInt2.setEvaluator(new ArgbEvaluator());
                        objectAnimatorOfInt2.setDuration(300L);
                        objectAnimatorOfInt2.start();
                    }
                    c1887807Kv.LIZ.setTextColor(colorStateList);
                }
                if (this.v) {
                    c1887807Kv.LIZ.setAllCaps(true);
                }
            }
        }
    }

    /* loaded from: classes46.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1ED1
            @Override // android.os.Parcelable.Creator
            public final LivePagerTabsStrip.SavedState[] newArray(int i) {
                return new LivePagerTabsStrip.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LivePagerTabsStrip.SavedState createFromParcel(Parcel parcel) {
                return new LivePagerTabsStrip.SavedState(parcel);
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

    public void setAllCaps(boolean z) {
        this.v = z;
    }

    public void setIndicatorBottomMargin(int i) {
        this.L = i;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f = onPageChangeListener;
    }

    public void setOnTabClickListener(InterfaceC1888107Ky interfaceC1888107Ky) {
        this.K = interfaceC1888107Ky;
    }

    public void setTabBackground(int i) {
        this.G = i;
    }

    public void setDividerColor(int i) {
        this.f6924t = i;
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.z = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.r = i;
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.x = i;
        invalidate();
    }

    public void setIndicatorRadius(int i) {
        this.q = i;
        LIZLLL();
    }

    public void setIndicatorWidth(int i) {
        this.p = i;
        LIZLLL();
    }

    public void setScrollOffset(int i) {
        this.w = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.u = z;
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.A = i;
        LIZLLL();
    }

    public void setTabTextSelectSize(int i) {
        this.D = i;
        LIZLLL();
    }

    public void setTextSize(int i) {
        this.B = i;
        LIZLLL();
    }

    public void setUnderlineColor(int i) {
        this.s = i;
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.y = i;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setDividerColorResource(int i) {
        this.f6924t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.l = savedState.a;
        requestLayout();
    }

    public void setViewPager(ViewPager viewPager) {
        this.i = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.setOnPageChangeListener(this.e);
            LIZIZ();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter INSTANCE.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.liv493", "com_bytedance_android_livesdk_vscore_impl_component_tabs_LivePagerTabsStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iLJIIIIZZ;
        int i;
        super.onDraw(canvas);
        if (!isInEditMode() && this.j != 0) {
            int height = getHeight();
            if (!TextUtils.isEmpty(this.f6922J.get(this.l))) {
                this.o.setColor(C1621630sBy.LJFF(this.f6922J.get(this.l), this.r));
            } else {
                this.o.setColor(this.r);
            }
            if (this.g) {
                View childAt = this.h.getChildAt(this.l);
                float left = childAt.getLeft();
                float right = childAt.getRight();
                if (this.n > 0.0f && (i = this.l) < this.j - 1) {
                    View childAt2 = this.h.getChildAt(i + 1);
                    float left2 = childAt2.getLeft();
                    float right2 = childAt2.getRight();
                    float f = this.n;
                    float f2 = 1.0f - f;
                    left = (left * f2) + (left2 * f);
                    right = (right2 * f) + (f2 * right);
                }
                int iLIZJ = C1621630sBy.LIZJ(12.0f) + ((this.j - 1) * this.a.width);
                int iLIZJ2 = C1621630sBy.LIZJ(12.0f);
                int i2 = this.j;
                int i3 = iLIZJ2 + (this.a.width * i2);
                int i4 = this.p;
                if (i4 != 0) {
                    int i5 = this.l;
                    if (i5 == 0) {
                        left += (right - left) - i4;
                    } else if (i5 == i2 - 1) {
                        right -= (right - left) - i4;
                        left = childAt.getLeft();
                    } else {
                        float f3 = ((right - left) - i4) / 2.0f;
                        left += f3;
                        right -= f3;
                    }
                }
                float f4 = iLIZJ;
                if (left > f4) {
                    left = f4;
                }
                float f5 = i3;
                if (right > f5) {
                    right = f5;
                }
                if (left >= 0.0f && right > left && right - left > C1621630sBy.LJIIIIZZ(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070c8c)) {
                    if (PadConfigUtils.LIZJ()) {
                        iLJIIIIZZ = C1621630sBy.LJIIIIZZ(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070c8e);
                    } else {
                        iLJIIIIZZ = C1621630sBy.LJIIIIZZ(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070c8b);
                    }
                    int i6 = ((int) (left + right)) / 2;
                    int i7 = iLJIIIIZZ / 2;
                    left = i6 - i7;
                    right = i6 + i7;
                }
                if (this.q > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("drawRoundRect lineLeft ");
                    sb.append(left);
                    sb.append("   lineRight");
                    sb.append(right);
                    ALogger.d("scrool_tab", StringBuilderCache.release(sb));
                    int i8 = height - this.x;
                    int i9 = this.L;
                    float f6 = this.q;
                    canvas.drawRoundRect(left, i8 - i9, right, height - i9, f6, f6, this.o);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("drawRoundRect lineLeft ");
                    sb2.append(left);
                    ALogger.d("scrool_tab", StringBuilderCache.release(sb2));
                    int i10 = height - this.x;
                    int i11 = this.L;
                    canvas.drawRect(left, i10 - i11, right, height - i11, this.o);
                }
            }
            this.o.setColor(this.s);
            canvas.drawRect(0.0f, height - this.y, this.h.getWidth(), height, this.o);
            if (this.M) {
                Iterator<C1887807Kv> it = this.d.values().iterator();
                while (it.hasNext()) {
                    C049O.LIZ(this, it.next().LIZ);
                }
                this.M = false;
            }
        }
    }

    public final void LIZJ(int i, int i2) {
        View childAt;
        int left;
        if (this.j == 0 || (childAt = this.h.getChildAt(i)) == null) {
            return;
        }
        if (C1639130seC.LIZ(getContext())) {
            left = childAt.getLeft() - i2;
        } else {
            left = childAt.getLeft() + i2;
        }
        if (i > 0 || i2 > 0) {
            left -= this.w;
        }
        if (left != this.F) {
            this.F = left;
            scrollTo(left, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.07Ll] */
    public LivePagerTabsStrip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        this.d = new HashMap<>();
        this.e = new ViewPager.OnPageChangeListener() { // from class: X.07Ll
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    LivePagerTabsStrip livePagerTabsStrip = this.a;
                    livePagerTabsStrip.LIZJ(livePagerTabsStrip.i.getCurrentItem(), 0);
                }
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.f;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.K.LIZIZ(i);
                LivePagerTabsStrip livePagerTabsStrip = this.a;
                livePagerTabsStrip.f6923m = i;
                ViewPager.OnPageChangeListener onPageChangeListener = livePagerTabsStrip.f;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(i);
                }
                this.a.LIZLLL();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                LivePagerTabsStrip livePagerTabsStrip = this.a;
                livePagerTabsStrip.l = i;
                livePagerTabsStrip.n = f;
                livePagerTabsStrip.LIZJ(i, (int) (livePagerTabsStrip.h.getChildAt(i).getWidth() * f));
                this.a.invalidate();
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.f;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(i, f, i2);
                }
            }
        };
        this.g = true;
        this.k = new HashMap<>();
        this.l = 0;
        this.f6923m = 0;
        this.n = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 16737894;
        this.s = 436207616;
        this.f6924t = 436207616;
        this.u = false;
        this.v = false;
        this.w = 52;
        this.x = 8;
        this.y = 2;
        this.z = 12;
        this.A = 0;
        this.B = 15;
        this.C = ColorStateList.valueOf(16737894);
        this.D = 15;
        ColorStateList colorStateList = getResources().getColorStateList(com.ss.android.ugc.aweme.R.color.__res_0x7f061f27);
        this.E = colorStateList;
        this.F = 0;
        this.G = com.ss.android.ugc.aweme.R.drawable.__res_0x7f086003;
        this.I = new SparseArray<>();
        new SparseArray();
        this.f6922J = new SparseArray<>();
        this.L = 0;
        this.M = true;
        this.N = 0;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.w = (int) TypedValue.applyDimension(1, this.w, displayMetrics);
        this.x = (int) TypedValue.applyDimension(1, this.x, displayMetrics);
        this.y = (int) TypedValue.applyDimension(1, this.y, displayMetrics);
        this.z = (int) TypedValue.applyDimension(1, this.z, displayMetrics);
        this.A = (int) TypedValue.applyDimension(1, this.A, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1, displayMetrics);
        this.B = (int) TypedValue.applyDimension(1, this.B, displayMetrics);
        this.D = (int) TypedValue.applyDimension(1, this.D, displayMetrics);
        this.p = (int) TypedValue.applyDimension(1, this.p, displayMetrics);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6921O);
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.B);
        this.C = typedArrayObtainStyledAttributes.getColorStateList(1);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040d3e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d3f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d40, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d41, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d42, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d43, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d44, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d45, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d46, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d47, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d48, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d49, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d50, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d51, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d53, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d54});
        this.r = typedArrayObtainStyledAttributes2.getColor(4, this.r);
        this.s = typedArrayObtainStyledAttributes2.getColor(18, this.s);
        this.f6924t = typedArrayObtainStyledAttributes2.getColor(1, this.f6924t);
        this.x = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, this.x);
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(20, 0);
        this.y = typedArrayObtainStyledAttributes2.getDimensionPixelSize(19, this.y);
        this.z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.z);
        this.A = typedArrayObtainStyledAttributes2.getDimensionPixelSize(10, this.A);
        this.G = typedArrayObtainStyledAttributes2.getResourceId(0, this.G);
        this.u = typedArrayObtainStyledAttributes2.getBoolean(12, this.u);
        this.w = typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, this.w);
        this.v = typedArrayObtainStyledAttributes2.getBoolean(13, this.v);
        this.B = typedArrayObtainStyledAttributes2.getDimensionPixelSize(16, this.B);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes2.getColorStateList(14);
        this.C = colorStateList2;
        this.D = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, this.D);
        this.p = typedArrayObtainStyledAttributes2.getDimensionPixelSize(7, this.p);
        this.q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes2.getInt(17, 1);
        typedArrayObtainStyledAttributes2.recycle();
        Paint paint = new Paint();
        this.o = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(iApplyDimension);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        this.a = layoutParams;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        this.b = layoutParams2;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        this.c = layoutParams3;
        layoutParams.width = dimensionPixelSize;
        layoutParams2.width = dimensionPixelSize;
        layoutParams3.width = dimensionPixelSize;
        if (this.H == null) {
            this.H = getResources().getConfiguration().locale;
        }
        if (colorStateList2 == null) {
            this.C = ColorStateList.valueOf(16737894);
        }
        if (colorStateList == null) {
            this.E = this.C;
        }
    }

    public final void LIZ(int i, View view, long j) {
        LinearLayout.LayoutParams layoutParams;
        boolean z = true;
        view.setFocusable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ViewOnClickListenerC1887907Kw(this, j));
        this.N = Math.max(this.N, view.getWidth());
        int count = this.i.getAdapter().getCount();
        if (i != 0 && i != count - 1) {
            z = false;
        }
        int i2 = this.A;
        view.setPadding(i2, 0, i2, 0);
        if (C1639130seC.LIZ(getContext())) {
            int i3 = this.A;
            view.setPaddingRelative(i3, 0, i3, 0);
        }
        LinearLayout linearLayout = this.h;
        if (z) {
            layoutParams = this.b;
        } else {
            layoutParams = this.a;
        }
        linearLayout.addView(view, i, layoutParams);
        this.u = false;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        Iterator<C1887807Kv> it = this.d.values().iterator();
        while (it.hasNext()) {
            C049O.LIZ(this, it.next().LIZ);
        }
    }
}
