package com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator;

import X.C04EF;
import X.C0O8C;
import X.C0O8D;
import X.C0O8E;
import X.C0O8F;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TeenDetailFeedOftenWatchIndicatorView extends FrameLayout {
    public final LinearLayout a;
    public final FrameLayout b;
    public int c;
    public int d;
    public final int e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12954m;
    public int n;
    public final int o;
    public final List<C04EF> p;

    private final C04EF getViewFromCache() {
        if (((ArrayList) this.p).isEmpty()) {
            return new C04EF(getContext());
        }
        C04EF c04ef = (C04EF) ((ArrayList) this.p).get(0);
        ((ArrayList) this.p).remove(c04ef);
        return c04ef;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.ind1.TeenDetailFeedOftenWatchIndicatorView", "com_ss_android_ugc_aweme_teen_detailfeed_ui_indicator_TeenDetailFeedOftenWatchIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setCurrent(int i) {
        boolean z = false;
        if (i >= 0 && i < this.c) {
            if (this.n == 0) {
                z = true;
            }
            if (z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, this.d);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenDetailFeedDmtGradientDrawableView");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(this.h);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().height = (int) (2 * this.g);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenDetailFeedDmtGradientDrawableView");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setAlpha(this.i);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams().height = (int) this.j;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.requestLayout();
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.b, 1);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.detailfeed.ui.indicator.TeenDetailFeedDmtGradientDrawableView");
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).topMargin = (int) (((this.l - this.k) / (this.c - 1)) * i);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.requestLayout();
            }
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new ChangeBounds());
            transitionSet.setDuration(150L);
            TransitionManager.beginDelayedTransition(this, transitionSet);
            this.d = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenDetailFeedOftenWatchIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.d = -1;
        this.o = 5;
        this.p = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d6d, R.attr.__res_0x7f040d6f, R.attr.__res_0x7f040d70, R.attr.__res_0x7f040d71, R.attr.__res_0x7f040d72, R.attr.__res_0x7f040d73, R.attr.__res_0x7f040d74, R.attr.__res_0x7f040d75, R.attr.__res_0x7f040d79});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.e = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.h = typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
        this.i = typedArrayObtainStyledAttributes.getFloat(2, 1.0f);
        this.f = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.k = typedArrayObtainStyledAttributes.getDimension(8, -1.0f);
        this.l = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        this.f12954m = typedArrayObtainStyledAttributes.getColor(7, 0);
        typedArrayObtainStyledAttributes.recycle();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.a = linearLayout;
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    public final void LIZ(int i, int i2) {
        int i3;
        int i4;
        float f;
        if (i2 < 0) {
            i3 = 0;
        } else if (i2 >= i) {
            i3 = i - 1;
        } else {
            i3 = i2;
        }
        boolean z = true;
        if (i > this.o) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        this.n = i4;
        if (i != this.c) {
            Iterator<View> it = new C0O8C(this.a).iterator();
            while (true) {
                C0O8D c0o8d = (C0O8D) it;
                if (!c0o8d.hasNext()) {
                    break;
                }
                Object next = c0o8d.next();
                if (next instanceof C04EF) {
                    ((ArrayList) this.p).add(next);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            Iterator<View> it2 = new C0O8F(this.b).iterator();
            while (true) {
                C0O8E c0o8e = (C0O8E) it2;
                if (!c0o8e.hasNext()) {
                    break;
                }
                Object next2 = c0o8e.next();
                if (next2 instanceof C04EF) {
                    ((ArrayList) this.p).add(next2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
            if (this.n != 0) {
                z = false;
            }
            if (!z) {
                C04EF viewFromCache = getViewFromCache();
                viewFromCache.setCornerRadius(this.g);
                int i5 = this.e;
                if (i5 != 0) {
                    viewFromCache.setFillColor(i5);
                }
                if (this.f12954m != 0) {
                    viewFromCache.LIZ(UnitUtils.dp2px(1.0d), this.f12954m);
                }
                viewFromCache.setAlpha(this.h);
                this.b.addView(viewFromCache, new FrameLayout.LayoutParams(((int) this.g) * 2, (int) this.l));
                C04EF viewFromCache2 = getViewFromCache();
                viewFromCache2.setCornerRadius(this.g);
                int i6 = this.e;
                if (i6 != 0) {
                    viewFromCache2.setFillColor(i6);
                }
                if (this.f12954m != 0) {
                    viewFromCache2.LIZ(UnitUtils.dp2px(1.0d), this.f12954m);
                }
                viewFromCache2.setAlpha(this.i);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((int) this.g) * 2, (int) this.k);
                layoutParams.topMargin = (int) (((this.l - this.k) / (i - 1)) * i3);
                this.b.addView(viewFromCache2, layoutParams);
            } else {
                for (int i7 = 0; i7 < i; i7++) {
                    C04EF viewFromCache3 = getViewFromCache();
                    viewFromCache3.setCornerRadius(this.g);
                    int i8 = this.e;
                    if (i8 != 0) {
                        viewFromCache3.setFillColor(i8);
                    }
                    if (this.f12954m != 0) {
                        viewFromCache3.LIZ(UnitUtils.dp2px(1.0d), this.f12954m);
                    }
                    if (i7 == i3) {
                        viewFromCache3.setAlpha(this.i);
                    } else {
                        viewFromCache3.setAlpha(this.h);
                    }
                    float f2 = this.g;
                    int i9 = ((int) f2) * 2;
                    if (i7 != i3) {
                        f = 2 * f2;
                    } else {
                        f = this.j;
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i9, (int) f);
                    layoutParams2.topMargin = (int) this.f;
                    this.a.addView(viewFromCache3, layoutParams2);
                }
            }
        } else {
            setCurrent(i2);
        }
        this.c = i;
        this.d = i3;
    }
}
