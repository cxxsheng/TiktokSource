package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0X4K;
import X.C0X4L;
import X.C0X4M;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HalfTimePicker extends LinearLayout implements C0X4M, C0X4L {
    public Map<Integer, View> a;
    public int b;
    public int c;
    public C0X4K d;

    public final C0X4K getOnTimeValueChangeListener() {
        return this.d;
    }

    public final void setOnTimeValueChangeListener(C0X4K c0x4k) {
        this.d = c0x4k;
    }

    @Override // X.C0X4L
    public final void LLLL(int i) {
        C0X4K c0x4k = this.d;
        if (c0x4k != null) {
            c0x4k.LIZ(this, i);
        }
    }

    public final View LIZIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.HalfTimePicker", "com_ss_android_ugc_aweme_setting_theme_views_HalfTimePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i, int i2) {
        this.b = i;
        this.c = i2;
        ((NumberPicker) LIZIZ(R.id.kvm)).LJFF(i);
        ((NumberPicker) LIZIZ(R.id.rco)).LJFF(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfTimePicker(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d3331, this, true);
        ((NumberPicker) LIZIZ(R.id.kvm)).setNumberFormat("%02d");
        ((NumberPicker) LIZIZ(R.id.rco)).setNumberFormat("%02d");
        ((NumberPicker) LIZIZ(R.id.kvm)).P = this;
        ((NumberPicker) LIZIZ(R.id.rco)).P = this;
        ((NumberPicker) LIZIZ(R.id.kvm)).f9225O = this;
        ((NumberPicker) LIZIZ(R.id.rco)).f9225O = this;
        ((NumberPicker) LIZIZ(R.id.kvm)).LJFF(this.b);
        ((NumberPicker) LIZIZ(R.id.rco)).LJFF(this.c);
    }

    @Override // X.C0X4M
    public final void LIZ(NumberPicker numberPicker, int i, int i2) {
        int currentNumber = 0;
        if (Intrinsics.areEqual(numberPicker, LIZIZ(R.id.kvm))) {
            if (numberPicker != null) {
                currentNumber = numberPicker.getCurrentNumber();
            }
            this.b = currentNumber;
        } else if (Intrinsics.areEqual(numberPicker, LIZIZ(R.id.rco))) {
            if (numberPicker != null) {
                currentNumber = numberPicker.getCurrentNumber();
            }
            this.c = currentNumber;
        }
        C0X4K c0x4k = this.d;
        if (c0x4k != null) {
            c0x4k.LIZIZ(this, this.b, this.c);
        }
    }
}
