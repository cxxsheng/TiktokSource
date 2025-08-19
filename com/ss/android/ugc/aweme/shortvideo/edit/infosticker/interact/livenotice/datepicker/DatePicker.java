package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker;

import X.C0XNL;
import X.C2235221CTt;
import X.InterfaceC2235231CTu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DatePicker extends LinearLayout {
    public Calendar a;
    public LiveCDNumberPicker b;
    public LiveCDNumberPicker c;
    public LiveCDNumberPicker d;
    public final LayoutInflater e;

    public final void setDateChangedListener(InterfaceC2235231CTu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final int getDayOfMonth() {
        Calendar calendar = this.a;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
            calendar = null;
        }
        return calendar.get(5);
    }

    public final int getYear() {
        Calendar calendar = this.a;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
            calendar = null;
        }
        return calendar.get(1);
    }

    public final int getMonth() {
        Calendar calendar = this.a;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
            calendar = null;
        }
        return calendar.get(2) + 1;
    }

    public final void LIZIZ() {
        C2235221CTt c2235221CTt;
        LiveCDNumberPicker liveCDNumberPicker = this.b;
        LiveCDNumberPicker liveCDNumberPicker2 = null;
        if (liveCDNumberPicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
            liveCDNumberPicker = null;
        }
        int currentPosition = liveCDNumberPicker.getCurrentPosition();
        LiveCDNumberPicker liveCDNumberPicker3 = this.c;
        if (liveCDNumberPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker3 = null;
        }
        int currentPosition2 = liveCDNumberPicker3.getCurrentPosition();
        Calendar nowCalendar = this.a;
        if (nowCalendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
            nowCalendar = null;
        }
        Intrinsics.checkNotNullParameter(nowCalendar, "nowCalendar");
        int i = nowCalendar.get(11);
        int i2 = nowCalendar.get(12);
        int i3 = 0;
        if (currentPosition != 0) {
            if (currentPosition != 6) {
                c2235221CTt = new C2235221CTt(0, 0, 50);
            } else {
                c2235221CTt = new C2235221CTt(0, 0, 50);
            }
        } else {
            if (currentPosition2 <= i) {
                if (i2 % 10 != 0) {
                    i2 = ((i2 / 10) * 10) + 10;
                }
                i3 = i2;
            }
            c2235221CTt = new C2235221CTt(i, i3, 50);
        }
        LiveCDNumberPicker liveCDNumberPicker4 = this.c;
        if (liveCDNumberPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker4 = null;
        }
        liveCDNumberPicker4.setMinValue(c2235221CTt.LIZ);
        LiveCDNumberPicker liveCDNumberPicker5 = this.c;
        if (liveCDNumberPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker5 = null;
        }
        liveCDNumberPicker5.setMaxValue(23);
        LiveCDNumberPicker liveCDNumberPicker6 = this.c;
        if (liveCDNumberPicker6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker6 = null;
        }
        if (liveCDNumberPicker6.getCurrentPosition() < c2235221CTt.LIZ) {
            LiveCDNumberPicker liveCDNumberPicker7 = this.c;
            if (liveCDNumberPicker7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker7 = null;
            }
            liveCDNumberPicker7.LJII(c2235221CTt.LIZ);
        }
        LiveCDNumberPicker liveCDNumberPicker8 = this.c;
        if (liveCDNumberPicker8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker8 = null;
        }
        if (liveCDNumberPicker8.getCurrentPosition() > 23) {
            LiveCDNumberPicker liveCDNumberPicker9 = this.c;
            if (liveCDNumberPicker9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker9 = null;
            }
            liveCDNumberPicker9.LJII(23);
        }
        LiveCDNumberPicker liveCDNumberPicker10 = this.c;
        if (liveCDNumberPicker10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker10 = null;
        }
        liveCDNumberPicker10.requestLayout();
        LiveCDNumberPicker liveCDNumberPicker11 = this.d;
        if (liveCDNumberPicker11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker11 = null;
        }
        liveCDNumberPicker11.setMinValue(c2235221CTt.LIZIZ / 10);
        LiveCDNumberPicker liveCDNumberPicker12 = this.d;
        if (liveCDNumberPicker12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker12 = null;
        }
        liveCDNumberPicker12.setMaxValue(c2235221CTt.LIZJ / 10);
        LiveCDNumberPicker liveCDNumberPicker13 = this.d;
        if (liveCDNumberPicker13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker13 = null;
        }
        if (liveCDNumberPicker13.getCurrentPosition() * 10 < c2235221CTt.LIZIZ) {
            LiveCDNumberPicker liveCDNumberPicker14 = this.d;
            if (liveCDNumberPicker14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker14 = null;
            }
            liveCDNumberPicker14.LJII(c2235221CTt.LIZIZ / 10);
        }
        LiveCDNumberPicker liveCDNumberPicker15 = this.d;
        if (liveCDNumberPicker15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker15 = null;
        }
        if (liveCDNumberPicker15.getCurrentPosition() * 10 > c2235221CTt.LIZJ) {
            LiveCDNumberPicker liveCDNumberPicker16 = this.d;
            if (liveCDNumberPicker16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker16 = null;
            }
            liveCDNumberPicker16.LJII(c2235221CTt.LIZJ / 10);
        }
        LiveCDNumberPicker liveCDNumberPicker17 = this.d;
        if (liveCDNumberPicker17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
        } else {
            liveCDNumberPicker2 = liveCDNumberPicker17;
        }
        liveCDNumberPicker2.requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.liv570.dat58.DatePicker", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_datepicker_DatePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectTimeMiles(long j) {
        Calendar calendar = this.a;
        LiveCDNumberPicker liveCDNumberPicker = null;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
            calendar = null;
        }
        long timeInMillis = j - calendar.getTimeInMillis();
        Calendar nowCalendar = this.a;
        if (nowCalendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
            nowCalendar = null;
        }
        Intrinsics.checkNotNullParameter(nowCalendar, "nowCalendar");
        float f = timeInMillis;
        int i = (int) (f / 8.64E7f);
        int i2 = (int) (((int) (f - (i * 8.64E7f))) / 3600000.0f);
        float f2 = ((int) (r2 - (i2 * 3600000.0f))) / 60000.0f;
        boolean z = true;
        if (f2 % 1 != 0.0f) {
            z = false;
        }
        int i3 = (int) f2;
        if (!z) {
            i3++;
        }
        int i4 = nowCalendar.get(12);
        int i5 = nowCalendar.get(11);
        float f3 = i4 + i3;
        int i6 = (int) ((f3 % 60.0f) / 10);
        float f4 = ((int) (f3 / 60.0f)) + i2 + i5;
        int i7 = (int) (f4 % 24.0f);
        int i8 = i + ((int) (f4 / 24.0f));
        LiveCDNumberPicker liveCDNumberPicker2 = this.b;
        if (liveCDNumberPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
            liveCDNumberPicker2 = null;
        }
        liveCDNumberPicker2.LJII(i8);
        LiveCDNumberPicker liveCDNumberPicker3 = this.c;
        if (liveCDNumberPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker3 = null;
        }
        liveCDNumberPicker3.LJII(i7);
        LiveCDNumberPicker liveCDNumberPicker4 = this.d;
        if (liveCDNumberPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
        } else {
            liveCDNumberPicker = liveCDNumberPicker4;
        }
        liveCDNumberPicker.LJII(i6);
        LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.e = (LayoutInflater) systemService;
    }

    public static void LIZ(int i, LiveCDNumberPicker liveCDNumberPicker) {
        liveCDNumberPicker.setMinValue(0);
        liveCDNumberPicker.setMaxValue(i);
        liveCDNumberPicker.setPickerItemCount(5);
        liveCDNumberPicker.setWrapSelectorWheel(false);
        liveCDNumberPicker.setSelectedTextColor(R.color.__res_0x7f061c13);
        liveCDNumberPicker.setUnselectedTextColor(R.color.__res_0x7f061c15);
        liveCDNumberPicker.LJI();
    }
}
