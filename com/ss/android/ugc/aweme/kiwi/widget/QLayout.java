package com.ss.android.ugc.aweme.kiwi.widget;

import X.C0WOT;
import X.C0XNL;
import X.C818160VwR;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class QLayout extends RelativeLayout {
    public RelativeLayout a;
    public RelativeLayout b;
    public LinearLayout c;
    public LinearLayout d;
    public LinearLayout e;
    public LinearLayout f;
    public LinearLayout g;
    public LinearLayout h;

    public QLayout(Context context) {
        this(context, null, 6);
    }

    public QLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    private final int getNormalIndex() {
        int childCount = getChildCount();
        if (this.a != null) {
            childCount--;
        }
        if (this.d != null) {
            childCount--;
        }
        if (this.g != null) {
            return childCount - 1;
        }
        return childCount;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new C0WOT(-2, -2);
        }
        return new C0WOT(layoutParams.width, layoutParams.height);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0WOT(context, attrs);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.w.QLayout", "com_ss_android_ugc_aweme_kiwi_widget_QLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, generateDefaultLayoutParams());
        }
        RelativeLayout relativeLayout2 = this.b;
        if (relativeLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, generateDefaultLayoutParams());
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, generateDefaultLayoutParams());
        }
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, generateDefaultLayoutParams());
        }
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, generateDefaultLayoutParams());
        }
        LinearLayout linearLayout4 = this.f;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, generateDefaultLayoutParams());
        }
        LinearLayout linearLayout5 = this.g;
        if (linearLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout5, generateDefaultLayoutParams());
        }
        LinearLayout linearLayout6 = this.h;
        if (linearLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout6, generateDefaultLayoutParams());
        }
    }

    public QLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0);
        new ArrayList();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C0WOT c0wot;
        if (view == null) {
            return;
        }
        if (!(layoutParams instanceof C0WOT) || (c0wot = (C0WOT) layoutParams) == null) {
            ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            Intrinsics.checkNotNull(layoutParamsGenerateDefaultLayoutParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.widget.QLayout.LayoutParams");
            c0wot = (C0WOT) layoutParamsGenerateDefaultLayoutParams;
        }
        if (c0wot.LIZ == 0) {
            int i2 = c0wot.LIZJ;
            if (i2 != 0) {
                if (i2 != 2) {
                    if (this.a == null) {
                        RelativeLayout relativeLayout = new RelativeLayout(getContext());
                        this.a = relativeLayout;
                        super.addView(relativeLayout, -1, generateDefaultLayoutParams());
                    }
                    RelativeLayout relativeLayout2 = this.b;
                    Intrinsics.checkNotNull(relativeLayout2);
                    relativeLayout2.addView(view, c0wot);
                    return;
                }
                if (this.b == null) {
                    RelativeLayout relativeLayout3 = new RelativeLayout(getContext());
                    this.b = relativeLayout3;
                    super.addView(relativeLayout3, 0, generateDefaultLayoutParams());
                }
                RelativeLayout relativeLayout4 = this.b;
                Intrinsics.checkNotNull(relativeLayout4);
                relativeLayout4.addView(view, c0wot);
                return;
            }
            super.addView(view, getNormalIndex(), c0wot);
            return;
        }
        if (c0wot.LIZIZ == 0) {
            int i3 = c0wot.LIZJ;
            if (i3 != 0) {
                if (i3 != 2) {
                    if (this.d == null) {
                        LinearLayout linearLayout = new LinearLayout(getContext());
                        this.d = linearLayout;
                        Intrinsics.checkNotNull(linearLayout);
                        linearLayout.setOrientation(0);
                        super.addView(this.d, -1, generateDefaultLayoutParams());
                    }
                    LinearLayout linearLayout2 = this.d;
                    Intrinsics.checkNotNull(linearLayout2);
                    linearLayout2.addView(view, c0wot);
                    return;
                }
                if (this.e == null) {
                    LinearLayout linearLayout3 = new LinearLayout(getContext());
                    this.e = linearLayout3;
                    Intrinsics.checkNotNull(linearLayout3);
                    linearLayout3.setOrientation(0);
                    super.addView(this.e, 0, generateDefaultLayoutParams());
                }
                LinearLayout linearLayout4 = this.e;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.addView(view, c0wot);
                return;
            }
            if (this.c == null) {
                LinearLayout linearLayout5 = new LinearLayout(getContext());
                this.c = linearLayout5;
                Intrinsics.checkNotNull(linearLayout5);
                linearLayout5.setOrientation(0);
                super.addView(this.c, getNormalIndex(), generateDefaultLayoutParams());
            }
            LinearLayout linearLayout6 = this.c;
            Intrinsics.checkNotNull(linearLayout6);
            linearLayout6.addView(view, c0wot);
            return;
        }
        int i4 = c0wot.LIZJ;
        if (i4 != 0) {
            if (i4 != 2) {
                if (this.g == null) {
                    LinearLayout linearLayout7 = new LinearLayout(getContext());
                    this.g = linearLayout7;
                    Intrinsics.checkNotNull(linearLayout7);
                    linearLayout7.setOrientation(1);
                    super.addView(this.g, -1, generateDefaultLayoutParams());
                }
                LinearLayout linearLayout8 = this.g;
                Intrinsics.checkNotNull(linearLayout8);
                linearLayout8.addView(view, c0wot);
                return;
            }
            if (this.h == null) {
                LinearLayout linearLayout9 = new LinearLayout(getContext());
                this.h = linearLayout9;
                Intrinsics.checkNotNull(linearLayout9);
                linearLayout9.setOrientation(1);
                super.addView(this.h, 0, generateDefaultLayoutParams());
            }
            LinearLayout linearLayout10 = this.h;
            Intrinsics.checkNotNull(linearLayout10);
            linearLayout10.addView(view, c0wot);
            return;
        }
        if (this.f == null) {
            LinearLayout linearLayout11 = new LinearLayout(getContext());
            this.f = linearLayout11;
            Intrinsics.checkNotNull(linearLayout11);
            linearLayout11.setOrientation(1);
            super.addView(this.f, getNormalIndex(), generateDefaultLayoutParams());
        }
        LinearLayout linearLayout12 = this.f;
        Intrinsics.checkNotNull(linearLayout12);
        linearLayout12.addView(view, c0wot);
    }
}
