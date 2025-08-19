package com.ss.android.ugc.aweme.commerce.sdk.widget;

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
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.font.FontLoadHelper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Lazy;

/* loaded from: classes45.dex */
public class PriceTextView extends LinearLayout {
    public int a;
    public int b;
    public float c;
    public float d;
    public float e;
    public DmtTextView f;
    public DmtTextView g;
    public DmtTextView h;
    public String i;
    public String j;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f = new DmtTextView(getContext());
        this.g = new DmtTextView(getContext());
        this.h = new DmtTextView(getContext());
        addView(this.f);
        addView(this.g);
        addView(this.h);
        setOrientation(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.pri49", "com_ss_android_ugc_aweme_commerce_sdk_widget_PriceTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PriceTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = "";
        this.j = "";
    }

    public final void LIZ(int i, int i2) {
        this.b = i2;
        this.a = i;
        this.c = 13.0f;
        this.d = 18.0f;
        this.e = 13.0f;
        this.f.setTextColor(i2);
        this.g.setTextColor(this.b);
        this.h.setTextColor(this.b);
        this.f.setTextSize(1, this.c);
        this.g.setTextSize(1, this.d);
        this.h.setTextSize(1, this.e);
        this.f.setIncludeFontPadding(false);
        this.g.setIncludeFontPadding(false);
        this.h.setIncludeFontPadding(false);
        DmtTextView dmtTextView = this.f;
        Lazy lazy = FontLoadHelper.LIZ;
        dmtTextView.setTypeface(FontLoadHelper.LIZ(LivePhotoEditExperiments.DEFAULT, false));
        this.g.setTypeface(FontLoadHelper.LIZ(LivePhotoEditExperiments.DEFAULT, false));
        this.h.setTypeface(FontLoadHelper.LIZ(LivePhotoEditExperiments.DEFAULT, false));
        try {
            String[] strArrSplit = getContext().getString(R.string.__res_0x7f1117d1, Float.valueOf(this.a / 100.0f)).split("[.]");
            this.i = strArrSplit[0];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(".");
            sb.append(strArrSplit[1]);
            this.j = StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.pri49", "ge", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.f.setText(getContext().getString(R.string.__res_0x7f11136b));
        this.f.setPadding(0, 0, (int) UIUtils.dip2Px(getContext(), 4.0f), 0);
        this.g.setText(this.i);
        this.f.setTypeface(Typeface.defaultFromStyle(1));
        this.g.setTypeface(Typeface.defaultFromStyle(1));
        this.h.setText(this.j);
        this.h.setTypeface(Typeface.defaultFromStyle(1));
        if (TextUtils.equals(this.j, ".00")) {
            this.h.setVisibility(8);
        } else if (this.j.endsWith("0")) {
            this.h.setVisibility(0);
            this.g.setVisibility(0);
            this.h.setText(this.j.substring(0, 2));
        } else {
            this.h.setVisibility(0);
            this.g.setVisibility(0);
        }
        requestLayout();
    }
}
