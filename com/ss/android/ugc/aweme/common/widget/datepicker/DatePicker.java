package com.ss.android.ugc.aweme.common.widget.datepicker;

import X.C0HHR;
import X.C0T9N;
import X.C0X4M;
import X.C0XNL;
import X.C1463605hP;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker;
import defpackage.v2;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes14.dex */
public class DatePicker extends LinearLayout implements C0X4M {
    public static final /* synthetic */ int g = 0;
    public NumberPicker a;
    public NumberPicker b;
    public NumberPicker c;
    public Calendar d;
    public Calendar e;
    public Calendar f;

    public int getDayOfMonth() {
        return this.d.get(5);
    }

    public int getYear() {
        return this.d.get(1);
    }

    public int getMonth() {
        return this.d.get(2) + 1;
    }

    public void setStartYear(int i) {
        this.a.LJII(i);
    }

    @Override // android.view.View
    public void setSoundEffectsEnabled(boolean z) {
        super.setSoundEffectsEnabled(z);
        this.a.setSoundEffectsEnabled(z);
        this.b.setSoundEffectsEnabled(z);
        this.c.setSoundEffectsEnabled(z);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.dat58.DatePicker", "com_ss_android_ugc_aweme_common_widget_datepicker_DatePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Date date) {
        if (this.d == null) {
            this.d = Calendar.getInstance();
        }
        this.d.setTime(date);
        this.a.LJFF(this.d.get(1));
        if (this.d.get(1) == Calendar.getInstance().get(1)) {
            this.b.LJI(Calendar.getInstance().get(2) + 1);
        } else {
            this.b.LJI(this.d.getActualMaximum(2) + 1);
        }
        this.b.LJFF(this.d.get(2) + 1);
        this.c.LJI(this.d.getActualMaximum(5));
        this.c.LJFF(this.d.get(5));
    }

    public void setLowerBoundDate(Calendar calendar) {
        this.f = calendar;
        if (calendar != null) {
            this.a.LJII(calendar.get(1));
            if (this.d.get(1) == this.f.get(1)) {
                this.b.LJII(this.f.get(2) + 1);
                if (this.d.get(2) == this.f.get(2)) {
                    this.c.LJII(this.f.get(5));
                }
            }
        }
    }

    public void setUpperBoundDate(Calendar calendar) {
        this.e = calendar;
        if (calendar != null) {
            this.a.LJI(calendar.get(1));
            if (this.d.get(1) == this.e.get(1)) {
                this.b.LJI(this.e.get(2) + 1);
                if (this.d.get(2) == this.e.get(2)) {
                    this.c.LJI(this.e.get(5));
                }
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.a.setEnabled(z);
        this.b.setEnabled(z);
        this.c.setEnabled(z);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.LineReverse2);
        if (!z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = Color.argb((int) (Color.alpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) * 0.34f), Color.red(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Color.green(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Color.blue(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = Color.argb((int) (Color.alpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22) * 0.34f), Color.red(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), Color.green(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), Color.blue(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
        }
        NumberPicker numberPicker = this.a;
        numberPicker.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker.LIZJ();
        numberPicker.invalidate();
        NumberPicker numberPicker2 = this.b;
        numberPicker2.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker2.LIZJ();
        numberPicker2.invalidate();
        NumberPicker numberPicker3 = this.c;
        numberPicker3.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker3.LIZJ();
        numberPicker3.invalidate();
        NumberPicker numberPicker4 = this.a;
        numberPicker4.u = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker4.LIZJ();
        numberPicker4.invalidate();
        NumberPicker numberPicker5 = this.b;
        numberPicker5.u = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker5.LIZJ();
        numberPicker5.invalidate();
        NumberPicker numberPicker6 = this.c;
        numberPicker6.u = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        numberPicker6.LIZJ();
        numberPicker6.invalidate();
        NumberPicker numberPicker7 = this.a;
        numberPicker7.l = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        numberPicker7.LIZJ();
        numberPicker7.invalidate();
        NumberPicker numberPicker8 = this.b;
        numberPicker8.l = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        numberPicker8.LIZJ();
        numberPicker8.invalidate();
        NumberPicker numberPicker9 = this.c;
        numberPicker9.l = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        numberPicker9.LIZJ();
        numberPicker9.invalidate();
    }

    public DatePicker(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) context.getSystemService("layout_inflater"), R.layout.__res_0x7f0d2179, this, true);
        this.a = (NumberPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2iq_res_0x7f0ab96a);
        this.b = (NumberPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o7__res_0x7f0a652b);
        NumberPicker numberPicker = (NumberPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ef3);
        this.c = numberPicker;
        this.a.P = this;
        this.b.P = this;
        numberPicker.P = this;
        if (!getResources().getConfiguration().locale.getCountry().equals("CN") && !getResources().getConfiguration().locale.getCountry().equals("TW")) {
            String[] stringArray = getResources().getStringArray(R.array.__res_0x7f03002b);
            NumberPicker numberPicker2 = this.b;
            numberPicker2.T = stringArray;
            numberPicker2.LJIIIIZZ();
            numberPicker2.invalidate();
        }
        Calendar calendar = Calendar.getInstance();
        this.d = calendar;
        LIZIZ(calendar.getTime());
        C0HHR.LJ(this.a, new C0T9N() { // from class: X.0X4C
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                DatePicker datePicker = this.LIZ;
                datePicker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(datePicker.a.p);
                sb.append("年，单指双击并按住后上下拖动切换数值");
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
            }
        });
        C0HHR.LJ(this.b, new C0T9N() { // from class: X.0X4D
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                DatePicker datePicker = this.LIZ;
                datePicker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(datePicker.b.p);
                sb.append("月，单指双击并按住后上下拖动切换数值");
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
            }
        });
        C0HHR.LJ(this.c, new C0T9N() { // from class: X.0X4E
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                DatePicker datePicker = this.LIZ;
                datePicker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(datePicker.c.p);
                sb.append("日，单指双击并按住后上下拖动切换数值");
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.C0X4M
    public final void LIZ(NumberPicker numberPicker, int i, int i2) {
        int i3;
        int i4;
        if (numberPicker == this.a) {
            int i5 = this.d.get(5);
            int i6 = this.d.get(2);
            Calendar calendar = this.f;
            if (calendar != null && i2 == calendar.get(1)) {
                if (i6 < this.f.get(2)) {
                    i6 = this.f.get(2);
                }
                this.b.LJII(this.f.get(2) + 1);
            } else {
                this.b.LJII(this.d.getActualMinimum(2) + 1);
            }
            Calendar calendar2 = this.e;
            if (calendar2 != null && i2 == calendar2.get(1)) {
                if (i6 > this.e.get(2)) {
                    i6 = this.e.get(2);
                }
                this.b.LJI(this.e.get(2) + 1);
            } else {
                this.b.LJI(this.d.getActualMaximum(2) + 1);
            }
            this.d.set(i2, i6, 1);
            int actualMaximum = this.d.getActualMaximum(5);
            Calendar calendar3 = this.f;
            if (calendar3 != null && i2 == calendar3.get(1) && i6 == this.f.get(2)) {
                i4 = this.f.get(5);
            } else {
                i4 = 1;
            }
            if (i5 < i4) {
                i5 = i4;
            }
            this.c.LJII(i4);
            Calendar calendar4 = this.e;
            if (calendar4 != null && i2 == calendar4.get(1) && i6 == this.e.get(2)) {
                actualMaximum = this.e.get(5);
            }
            if (i5 > actualMaximum) {
                i5 = actualMaximum;
            }
            this.d.set(5, i5);
            this.c.LJI(actualMaximum);
            NumberPicker numberPicker2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("年");
            C1463605hP.LIZ(numberPicker2, StringBuilderCache.release(sb));
            return;
        }
        if (numberPicker == this.b) {
            int i7 = this.d.get(5);
            Calendar calendar5 = this.d;
            int i8 = i2 - 1;
            calendar5.set(calendar5.get(1), i8, 1);
            int actualMaximum2 = this.d.getActualMaximum(5);
            if (this.f != null && this.d.get(1) == this.f.get(1) && i8 == this.f.get(2)) {
                i3 = this.f.get(5);
            } else {
                i3 = 1;
            }
            if (i7 < i3) {
                i7 = i3;
            }
            this.c.LJII(i3);
            if (this.e != null && this.d.get(1) == this.e.get(1) && i8 == this.e.get(2)) {
                actualMaximum2 = this.e.get(5);
            }
            if (i7 > actualMaximum2) {
                i7 = actualMaximum2;
            }
            this.d.set(5, i7);
            this.c.LJI(actualMaximum2);
            NumberPicker numberPicker3 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("月");
            numberPicker3.announceForAccessibility(StringBuilderCache.release(sb2));
            return;
        }
        if (numberPicker != this.c) {
            return;
        }
        this.d.set(5, i2);
        NumberPicker numberPicker4 = this.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i2);
        sb3.append("日");
        numberPicker4.announceForAccessibility(StringBuilderCache.release(sb3));
    }
}
