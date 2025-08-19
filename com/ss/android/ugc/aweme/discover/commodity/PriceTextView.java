package com.ss.android.ugc.aweme.discover.commodity;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes45.dex */
public class PriceTextView extends LinearLayout {
    public int a;
    public String b;
    public int c;
    public float d;
    public float e;
    public float f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtTextView i;
    public String j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9346m;
    public boolean n;
    public int o;

    public Typeface getTypeface() {
        return Typeface.DEFAULT_BOLD;
    }

    public DmtTextView getmMiddleView() {
        return this.h;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LIZ();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            return dmtTextView.getBaseline();
        }
        return super.getBaseline();
    }

    public void LIZ() {
        this.g = new DmtTextView(getContext());
        this.h = new DmtTextView(getContext());
        this.i = new DmtTextView(getContext());
        addView(this.g);
        addView(this.h);
        addView(this.i);
        setOrientation(0);
    }

    public float getPriceWidth() {
        float fMeasureText;
        float fMeasureText2 = this.g.getPaint().measureText(this.g.getText().toString());
        float fMeasureText3 = this.h.getPaint().measureText(this.h.getText().toString());
        if (this.i.getVisibility() == 0) {
            fMeasureText = this.i.getPaint().measureText(this.i.getText().toString());
        } else {
            fMeasureText = 0.0f;
        }
        return fMeasureText2 + fMeasureText3 + fMeasureText;
    }

    public final void LIZIZ() {
        if (this.n) {
            setVerticalGravity(16);
        }
        this.g.setTextColor(this.c);
        this.h.setTextColor(this.c);
        this.i.setTextColor(this.c);
        this.g.setTextSize(this.o, this.d);
        this.h.setTextSize(this.o, this.e);
        this.i.setTextSize(this.o, this.f);
        this.g.setTypeface(getTypeface());
        this.h.setTypeface(getTypeface());
        this.i.setTypeface(getTypeface());
        if (this.b != null) {
            this.g.setText(getContext().getString(R.string.__res_0x7f117879));
            if (this.f9346m) {
                this.g.setPadding(0, (int) UIUtils.dip2Px(getContext(), 1.0f), (int) UIUtils.dip2Px(getContext(), this.l), 0);
            } else {
                this.g.setPadding(0, (int) UIUtils.dip2Px(getContext(), 1.0f), 0, 0);
            }
            this.h.setText(this.b);
            this.i.setVisibility(8);
        } else {
            try {
                String[] strArrSplit = getContext().getString(R.string.__res_0x7f11787e, Double.valueOf(this.a / 100.0d)).split("[.]");
                this.j = strArrSplit[0];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(".");
                sb.append(strArrSplit[1]);
                this.k = StringBuilderCache.release(sb);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.pri49", "ge", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.g.setText(getContext().getString(R.string.__res_0x7f117879));
            if (this.f9346m) {
                this.g.setPadding(0, (int) UIUtils.dip2Px(getContext(), 1.0f), (int) UIUtils.dip2Px(getContext(), this.l), 0);
            } else {
                this.g.setPadding(0, (int) UIUtils.dip2Px(getContext(), 1.0f), 0, 0);
            }
            this.h.setText(this.j);
            this.i.setText(this.k);
            if (TextUtils.equals(this.k, ".00")) {
                this.i.setVisibility(8);
            } else if (this.k.endsWith("0")) {
                this.i.setVisibility(0);
                this.h.setVisibility(0);
                this.i.setText(this.k.substring(0, 2));
            } else {
                this.i.setVisibility(0);
                this.h.setVisibility(0);
            }
        }
        requestLayout();
    }

    public void setNeedVerticalCenter(boolean z) {
        this.n = z;
    }

    public void setPricePadding(int i) {
        this.l = i;
    }

    public void setTextSizeUnit(int i) {
        this.o = i;
        this.g.setTextSize(i, this.d);
        this.h.setTextSize(i, this.e);
        this.i.setTextSize(i, this.f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.pri49", "com_ss_android_ugc_aweme_discover_commodity_PriceTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PriceTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = "";
        this.k = "";
        this.l = 4;
        this.f9346m = true;
        this.o = 2;
    }

    public void LIZJ(float f, float f2, int i) {
        this.g.setShadowLayer(f, 0.0f, f2, i);
        this.h.setShadowLayer(f, 0.0f, f2, i);
        this.i.setShadowLayer(f, 0.0f, f2, i);
    }

    public void LIZLLL(float f, float f2, float f3, int i, int i2) {
        this.c = i2;
        this.a = i;
        this.d = f;
        this.e = f2;
        this.f = f3;
        LIZIZ();
    }

    public void LJ(float f, float f2, float f3, int i, int i2, boolean z) {
        this.f9346m = z;
        LIZLLL(f, f2, f3, i, i2);
    }
}
