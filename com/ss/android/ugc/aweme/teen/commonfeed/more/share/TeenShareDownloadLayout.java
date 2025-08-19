package com.ss.android.ugc.aweme.teen.commonfeed.more.share;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.math.BigInteger;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenShareDownloadLayout extends FrameLayout {
    public static final BigInteger i;
    public final FrameLayout a;
    public final TeenDownloadProgressBar b;
    public final DmtTextView c;
    public final DmtTextView d;
    public String e;
    public String f;
    public boolean g;
    public boolean h;

    public final String getCurState() {
        return this.e;
    }

    public final String getCurType() {
        return this.f;
    }

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        i = bigIntegerValueOf.multiply(bigIntegerValueOf);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZIZ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UnitUtils.dp2px(8.0d));
        String str = this.e;
        switch (str.hashCode()) {
            case -1867169789:
                if (str.equals("success")) {
                    if (this.h) {
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
                        this.d.setVisibility(0);
                        this.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(R.drawable.__res_0x7f085dde), (Drawable) null);
                        this.d.setText(getResources().getString(R.string.__res_0x7f1188b5));
                        this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
                        this.a.setVisibility(8);
                        setClickable(true);
                        setEnabled(true);
                        break;
                    } else {
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
                        this.d.setVisibility(0);
                        this.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                        this.d.setText(getResources().getString(R.string.__res_0x7f1188b9));
                        this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
                        this.a.setVisibility(8);
                        break;
                    }
                }
                break;
            case -1211129254:
                if (str.equals("downloading")) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGInputReverse));
                    this.a.setVisibility(0);
                    this.d.setVisibility(8);
                    setClickable(true);
                    setEnabled(true);
                    break;
                }
                break;
            case -733902135:
                if (str.equals("available")) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
                    this.d.setVisibility(0);
                    LIZLLL(true);
                    this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
                    setClickable(true);
                    setEnabled(true);
                    break;
                }
                break;
            case 3135262:
                if (str.equals("fail")) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGInputReverse));
                    this.d.setVisibility(0);
                    this.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                    this.d.setText(getResources().getString(R.string.__res_0x7f118882));
                    this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse3));
                    this.a.setVisibility(8);
                    setClickable(false);
                    setEnabled(false);
                    break;
                }
                break;
            case 1959784951:
                if (str.equals("invalid")) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26161823"));
                    this.d.setVisibility(0);
                    LIZLLL(false);
                    this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    this.a.setVisibility(8);
                    setClickable(true);
                    setEnabled(true);
                    break;
                }
                break;
        }
        setBackgroundDrawable(gradientDrawable);
    }

    public final void LIZJ(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(this.e, state)) {
            return;
        }
        this.e = state;
        LIZIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.mor.sha.TeenShareDownloadLayout", "com_ss_android_ugc_aweme_teen_commonfeed_more_share_TeenShareDownloadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(boolean z) {
        if (Intrinsics.areEqual(this.f, "type_video")) {
            if (z) {
                this.d.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.__res_0x7f085de1), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.d.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.__res_0x7f085de2), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.d.setText(getResources().getString(R.string.__res_0x7f1188b4));
            return;
        }
        if (!Intrinsics.areEqual(this.f, "type_photo")) {
            return;
        }
        if (z) {
            this.d.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.__res_0x7f085de0), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.d.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.__res_0x7f085ddf), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.d.setText(getResources().getString(R.string.__res_0x7f1188ba));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenShareDownloadLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = "available";
        this.f = "type_video";
        this.h = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3664, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TeenDownloadProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x4m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = dmtTextView;
        dmtTextView.setCompoundDrawablePadding(UnitUtils.dp2px(6.0d));
        LIZIZ();
    }

    public final String LIZ(int i2, long j) throws Resources.NotFoundException {
        BigInteger bigInteger = BigInteger.ZERO;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        if (Intrinsics.areEqual(bigInteger, bigIntegerValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            String string = getContext().getResources().getString(R.string.__res_0x7f118884);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append('%');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String string2 = getContext().getResources().getString(R.string.__res_0x7f1188c3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(j / i.doubleValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format(string2, Arrays.copyOf(new Object[]{str2, Integer.valueOf(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb2.append(str3);
        sb2.append('%');
        return StringBuilderCache.release(sb2);
    }
}
