package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.productnoticepicker;

import X.C0XNL;
import X.C677850Qbc;
import X.InterfaceC2235231CTu;
import X.InterfaceC683340QkT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDNumberPicker;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import defpackage.v2;
import java.util.Calendar;
import java.util.GregorianCalendar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BuyInDatePicker extends LinearLayout {
    public Calendar a;
    public LiveCDNumberPicker b;
    public LiveCDNumberPicker c;
    public LiveCDNumberPicker d;
    public final LayoutInflater e;
    public final InterfaceC683340QkT f;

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

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f.show();
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.liv570.productnoticepicker.BuyInDatePicker", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_BuyInDatePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.liv570.productnoticepicker.BuyInDatePicker", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_BuyInDatePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectTimeMiles(long j) {
        boolean z;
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
        if (f2 % 1 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        int i3 = (int) f2;
        if (!z) {
            i3++;
        }
        int i4 = i + ((int) (((((int) ((nowCalendar.get(12) + i3) / 60.0f)) + i2) + nowCalendar.get(11)) / 24.0f));
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        LiveCDNumberPicker liveCDNumberPicker2 = this.b;
        if (liveCDNumberPicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
            liveCDNumberPicker2 = null;
        }
        liveCDNumberPicker2.LJII(i4);
        LiveCDNumberPicker liveCDNumberPicker3 = this.c;
        if (liveCDNumberPicker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker3 = null;
        }
        liveCDNumberPicker3.LJII(gregorianCalendar.get(11));
        LiveCDNumberPicker liveCDNumberPicker4 = this.d;
        if (liveCDNumberPicker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker4 = null;
        }
        liveCDNumberPicker4.LJII(gregorianCalendar.get(12));
        LiveCDNumberPicker liveCDNumberPicker5 = this.c;
        if (liveCDNumberPicker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker5 = null;
        }
        liveCDNumberPicker5.setMinValue(0);
        LiveCDNumberPicker liveCDNumberPicker6 = this.c;
        if (liveCDNumberPicker6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker6 = null;
        }
        liveCDNumberPicker6.setMaxValue(23);
        LiveCDNumberPicker liveCDNumberPicker7 = this.c;
        if (liveCDNumberPicker7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker7 = null;
        }
        if (liveCDNumberPicker7.getCurrentPosition() < 0) {
            LiveCDNumberPicker liveCDNumberPicker8 = this.c;
            if (liveCDNumberPicker8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker8 = null;
            }
            liveCDNumberPicker8.LJII(0);
        }
        LiveCDNumberPicker liveCDNumberPicker9 = this.c;
        if (liveCDNumberPicker9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker9 = null;
        }
        if (liveCDNumberPicker9.getCurrentPosition() > 23) {
            LiveCDNumberPicker liveCDNumberPicker10 = this.c;
            if (liveCDNumberPicker10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker10 = null;
            }
            liveCDNumberPicker10.LJII(23);
        }
        LiveCDNumberPicker liveCDNumberPicker11 = this.c;
        if (liveCDNumberPicker11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
            liveCDNumberPicker11 = null;
        }
        liveCDNumberPicker11.requestLayout();
        LiveCDNumberPicker liveCDNumberPicker12 = this.d;
        if (liveCDNumberPicker12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker12 = null;
        }
        liveCDNumberPicker12.setMinValue(0);
        LiveCDNumberPicker liveCDNumberPicker13 = this.d;
        if (liveCDNumberPicker13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker13 = null;
        }
        liveCDNumberPicker13.setMaxValue(59);
        LiveCDNumberPicker liveCDNumberPicker14 = this.d;
        if (liveCDNumberPicker14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker14 = null;
        }
        if (liveCDNumberPicker14.getCurrentPosition() < 0) {
            LiveCDNumberPicker liveCDNumberPicker15 = this.d;
            if (liveCDNumberPicker15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker15 = null;
            }
            liveCDNumberPicker15.LJII(0);
        }
        LiveCDNumberPicker liveCDNumberPicker16 = this.d;
        if (liveCDNumberPicker16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            liveCDNumberPicker16 = null;
        }
        if (liveCDNumberPicker16.getCurrentPosition() > 59) {
            LiveCDNumberPicker liveCDNumberPicker17 = this.d;
            if (liveCDNumberPicker17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker17 = null;
            }
            liveCDNumberPicker17.LJII(59);
        }
        LiveCDNumberPicker liveCDNumberPicker18 = this.d;
        if (liveCDNumberPicker18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
        } else {
            liveCDNumberPicker = liveCDNumberPicker18;
        }
        liveCDNumberPicker.requestLayout();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyInDatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.e = (LayoutInflater) systemService;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = "预告时间已关联百应端，暂时不支持修改";
        this.f = CreativeStyleToastFactory.LIZ(context, c677850Qbc);
    }
}
