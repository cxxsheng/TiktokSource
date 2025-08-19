package com.ss.android.ugc.aweme.im.business.enterschoolyeardialog;

import X.C0X4M;
import X.C0XNL;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import defpackage.v2;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class YearPicker extends FrameLayout implements C0X4M {
    public final NumberPicker a;
    public Calendar b;
    public Calendar c;

    public final int getYear() {
        Calendar calendar = this.b;
        Intrinsics.checkNotNull(calendar);
        return calendar.get(1);
    }

    @Override // android.view.View
    public void setSoundEffectsEnabled(boolean z) {
        super.setSoundEffectsEnabled(z);
        NumberPicker numberPicker = this.a;
        Intrinsics.checkNotNull(numberPicker);
        numberPicker.setSoundEffectsEnabled(z);
    }

    public final void setStartYear(int i) {
        NumberPicker numberPicker = this.a;
        Intrinsics.checkNotNull(numberPicker);
        numberPicker.LJII(i);
    }

    public final void setUpperBoundDate(Calendar calendar) {
        this.c = calendar;
        if (calendar != null) {
            NumberPicker numberPicker = this.a;
            Intrinsics.checkNotNull(numberPicker);
            Calendar calendar2 = this.c;
            Intrinsics.checkNotNull(calendar2);
            numberPicker.LJI(calendar2.get(1));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.enterschoolyeardialog.YearPicker", "com_ss_android_ugc_aweme_im_business_enterschoolyeardialog_YearPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Date date) {
        if (this.b == null) {
            this.b = Calendar.getInstance();
        }
        Calendar calendar = this.b;
        Intrinsics.checkNotNull(calendar);
        calendar.setTime(date);
        Calendar calendar2 = this.b;
        Intrinsics.checkNotNull(calendar2);
        int i = calendar2.get(1);
        NumberPicker numberPicker = this.a;
        Intrinsics.checkNotNull(numberPicker);
        numberPicker.LJFF(i);
        NumberPicker numberPicker2 = this.a;
        Intrinsics.checkNotNull(numberPicker2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append((char) 24180);
        numberPicker2.setContentDescription(StringBuilderCache.release(sb));
        Calendar calendar3 = this.b;
        Intrinsics.checkNotNull(calendar3);
        calendar3.get(2);
        Calendar calendar4 = this.b;
        Intrinsics.checkNotNull(calendar4);
        calendar4.get(5);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        NumberPicker numberPicker = this.a;
        Intrinsics.checkNotNull(numberPicker);
        numberPicker.setEnabled(z);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.LineReverse2);
        if (!z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = Color.argb(((Integer) Float.valueOf(Color.alpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) * 0.34f)).intValue(), Color.red(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Color.green(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Color.blue(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = Color.argb(((Integer) Float.valueOf(Color.alpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22) * 0.34f)).intValue(), Color.red(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), Color.green(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), Color.blue(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
        }
        NumberPicker numberPicker2 = this.a;
        Intrinsics.checkNotNull(numberPicker2);
        numberPicker2.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker2.LIZJ();
        numberPicker2.invalidate();
        NumberPicker numberPicker3 = this.a;
        Intrinsics.checkNotNull(numberPicker3);
        numberPicker3.u = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker3.LIZJ();
        numberPicker3.invalidate();
        NumberPicker numberPicker4 = this.a;
        Intrinsics.checkNotNull(numberPicker4);
        numberPicker4.l = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        numberPicker4.LIZJ();
        numberPicker4.invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YearPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1d17, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tcr);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker");
        NumberPicker numberPicker = (NumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = numberPicker;
        Intrinsics.checkNotNull(numberPicker);
        numberPicker.P = this;
        Calendar calendar = Calendar.getInstance();
        this.b = calendar;
        Intrinsics.checkNotNull(calendar);
        LIZIZ(calendar.getTime());
    }

    @Override // X.C0X4M
    public final void LIZ(NumberPicker picker, int i, int i2) {
        Intrinsics.checkNotNullParameter(picker, "picker");
        if (picker == this.a) {
            Calendar calendar = this.b;
            Intrinsics.checkNotNull(calendar);
            int i3 = calendar.get(5);
            Calendar calendar2 = this.b;
            Intrinsics.checkNotNull(calendar2);
            int i4 = calendar2.get(2);
            Calendar calendar3 = this.c;
            if (calendar3 != null) {
                Intrinsics.checkNotNull(calendar3);
                if (i2 == calendar3.get(1)) {
                    Calendar calendar4 = this.c;
                    Intrinsics.checkNotNull(calendar4);
                    if (i4 > calendar4.get(2)) {
                        Calendar calendar5 = this.c;
                        Intrinsics.checkNotNull(calendar5);
                        i4 = calendar5.get(2);
                    }
                }
            }
            Calendar calendar6 = this.b;
            Intrinsics.checkNotNull(calendar6);
            calendar6.set(i2, i4, 1);
            Calendar calendar7 = this.b;
            Intrinsics.checkNotNull(calendar7);
            int actualMaximum = calendar7.getActualMaximum(5);
            Calendar calendar8 = this.c;
            if (calendar8 != null) {
                Intrinsics.checkNotNull(calendar8);
                if (i2 == calendar8.get(1)) {
                    Calendar calendar9 = this.c;
                    Intrinsics.checkNotNull(calendar9);
                    if (i4 == calendar9.get(2)) {
                        Calendar calendar10 = this.c;
                        Intrinsics.checkNotNull(calendar10);
                        actualMaximum = calendar10.get(5);
                    }
                }
            }
            if (i3 > actualMaximum) {
                i3 = actualMaximum;
            }
            Calendar calendar11 = this.b;
            Intrinsics.checkNotNull(calendar11);
            calendar11.set(5, i3);
            NumberPicker numberPicker = this.a;
            Intrinsics.checkNotNull(numberPicker);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append((char) 24180);
            numberPicker.setContentDescription(StringBuilderCache.release(sb));
            NumberPicker numberPicker2 = this.a;
            Intrinsics.checkNotNull(numberPicker2);
            numberPicker2.sendAccessibilityEvent(4);
        }
    }
}
