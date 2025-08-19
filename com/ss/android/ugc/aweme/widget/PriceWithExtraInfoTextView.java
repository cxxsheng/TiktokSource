package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PriceWithExtraInfoTextView extends PriceTextView {
    public DmtTextView p;
    public DmtTextView q;
    public Typeface r;
    public Typeface s;

    /* renamed from: t, reason: collision with root package name */
    public float f13713t;
    public float u;

    public final Typeface getExtraTypeFace() {
        return this.s;
    }

    public final Typeface getTypeFace() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public Typeface getTypeface() {
        return this.r;
    }

    public final Float getSuffixWidth() {
        DmtTextView dmtTextView = this.q;
        if (dmtTextView != null) {
            return Float.valueOf(dmtTextView.getPaint().measureText(dmtTextView.getText().toString()));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public final void LIZ() {
        DmtTextView dmtTextView = new DmtTextView(getContext());
        dmtTextView.setTypeface(this.r);
        this.p = dmtTextView;
        addView(dmtTextView);
        super.LIZ();
        DmtTextView dmtTextView2 = new DmtTextView(getContext());
        dmtTextView2.setTypeface(this.r);
        this.q = dmtTextView2;
        addView(dmtTextView2);
    }

    public final void setTextTypeFace(Typeface typeface) {
        if (typeface != null) {
            setTypeFace(typeface);
        }
    }

    public final void setTypeFace(Typeface value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.r = value;
    }

    public final void setExtraTypeFace(Typeface value) {
        Intrinsics.checkNotNullParameter(value, "value");
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            dmtTextView.setTypeface(value);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            dmtTextView2.setTypeface(value);
        }
        this.s = value;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public void setTextSizeUnit(int i) {
        super.setTextSizeUnit(i);
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(i, this.f13713t);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(i, this.u);
        }
    }

    public final void LJFF(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            ViewGroup.LayoutParams layoutParams3 = dmtTextView.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.bottomMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams3);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            ViewGroup.LayoutParams layoutParams4 = dmtTextView2.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.bottomMargin = i;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams4);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.PriceWithExtraInfoTextView", "com_ss_android_ugc_aweme_widget_PriceWithExtraInfoTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(int i, int i2) {
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(i);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(i2);
        }
    }

    public final void LJIIIIZZ(float f, float f2) {
        this.f13713t = f;
        this.u = f2;
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(this.o, f);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(this.o, f2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceWithExtraInfoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface DEFAULT_BOLD = Typeface.DEFAULT_BOLD;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD, "DEFAULT_BOLD");
        this.r = DEFAULT_BOLD;
        Typeface DEFAULT_BOLD2 = Typeface.DEFAULT_BOLD;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD2, "DEFAULT_BOLD");
        this.s = DEFAULT_BOLD2;
        this.f13713t = 13.0f;
        this.u = 13.0f;
        UIUtils.dip2Px(2.0f);
    }

    public final void LJI(String str, String str2) {
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            if (str != null && str.length() != 0) {
                dmtTextView.setVisibility(0);
                dmtTextView.setText(str);
            } else {
                dmtTextView.setVisibility(8);
            }
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            if (str2 != null && str2.length() != 0) {
                dmtTextView2.setVisibility(0);
                dmtTextView2.setText(str2);
            } else {
                dmtTextView2.setVisibility(8);
            }
        }
    }

    public final void LJIIIZ(int i, int i2) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            ViewGroup.LayoutParams layoutParams3 = dmtTextView.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.rightMargin = i;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams3);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            ViewGroup.LayoutParams layoutParams4 = dmtTextView2.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.leftMargin = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams4);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public final void LIZJ(float f, float f2, int i) {
        super.LIZJ(f, f2, i);
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(f, 0.0f, f2, i);
        }
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            dmtTextView2.setShadowLayer(f, 0.0f, f2, i);
        }
    }
}
