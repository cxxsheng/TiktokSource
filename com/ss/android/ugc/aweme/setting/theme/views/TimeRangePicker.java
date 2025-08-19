package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0X4K;
import X.C0X4O;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TimeRangePicker extends LinearLayout implements C0X4K {
    public Map<Integer, View> a;
    public C0X4O b;
    public int c;
    public int d;
    public int e;
    public int f;
    public String g;
    public String h;

    public final int getEndHour() {
        return this.e;
    }

    public final int getEndMinute() {
        return this.f;
    }

    public final String getEndTimeFormat() {
        return this.h;
    }

    public final C0X4O getOnTimeRangeChangeListener() {
        return this.b;
    }

    public final int getStartHour() {
        return this.c;
    }

    public final int getStartMinute() {
        return this.d;
    }

    public final String getStartTimeFormat() {
        return this.g;
    }

    public final void setEndHour(int i) {
        this.e = i;
    }

    public final void setEndMinute(int i) {
        this.f = i;
    }

    public final void setEndTimeFormat(String str) {
        this.h = str;
    }

    public final void setOnTimeRangeChangeListener(C0X4O c0x4o) {
        this.b = c0x4o;
    }

    public final void setStartHour(int i) {
        this.c = i;
    }

    public final void setStartMinute(int i) {
        this.d = i;
    }

    public final void setStartTimeFormat(String str) {
        this.g = str;
    }

    public final View LIZJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.TimeRangePicker", "com_ss_android_ugc_aweme_setting_theme_views_TimeRangePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0X4K
    public final void LIZ(HalfTimePicker picker, int i) {
        Intrinsics.checkNotNullParameter(picker, "picker");
        C0X4O c0x4o = this.b;
        if (c0x4o != null) {
            c0x4o.onScrollStateChanged(this, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeRangePicker(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = -1;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d3324, this, true);
        ((HalfTimePicker) LIZJ(R.id.yzb)).setOnTimeValueChangeListener(this);
        ((HalfTimePicker) LIZJ(R.id.hqg)).setOnTimeValueChangeListener(this);
    }

    @Override // X.C0X4K
    public final void LIZIZ(HalfTimePicker picker, int i, int i2) {
        Intrinsics.checkNotNullParameter(picker, "picker");
        if (Intrinsics.areEqual(picker, LIZJ(R.id.yzb))) {
            if (this.g != null) {
                TextView textView = (TextView) LIZJ(R.id.yr8);
                String str = this.g;
                Intrinsics.checkNotNull(str);
                String str2 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView.setText(str2);
            }
            this.c = i;
            this.d = i2;
        } else if (Intrinsics.areEqual(picker, LIZJ(R.id.hqg))) {
            if (this.h != null) {
                TextView textView2 = (TextView) LIZJ(R.id._18z_res_0x7f0ab73e);
                String str3 = this.h;
                Intrinsics.checkNotNull(str3);
                String str4 = String.format(str3, Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                textView2.setText(str4);
            }
            this.e = i;
            this.f = i2;
        }
        C0X4O c0x4o = this.b;
        if (c0x4o != null) {
            c0x4o.onTimeRangeChanged(this, this.c, this.d, this.e, this.f);
        }
    }

    public final void LIZLLL(int i, int i2, int i3, int i4) {
        if (this.c != i || this.d != i2) {
            ((HalfTimePicker) LIZJ(R.id.yzb)).LIZJ(i, i2);
            LIZIZ((HalfTimePicker) LIZJ(R.id.yzb), i, i2);
        }
        if (this.e != i3 || this.f != i4) {
            ((HalfTimePicker) LIZJ(R.id.hqg)).LIZJ(i3, i4);
            LIZIZ((HalfTimePicker) LIZJ(R.id.hqg), i3, i4);
        }
    }
}
