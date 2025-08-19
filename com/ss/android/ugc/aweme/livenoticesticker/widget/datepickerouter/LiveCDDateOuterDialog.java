package com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter;

import X.AbstractC21325318Qu;
import X.C1109520erz;
import X.InterfaceC1109530es0;
import X.InterfaceC2235131CTk;
import X.InterfaceC2235191CTq;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS62S0100000_25;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDNumberPicker;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveDatePicker;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LiveCDDateOuterDialog extends AppCompatDialog {
    public InterfaceC1109530es0 callback;
    public View content;
    public final long initLiveNoticeTime;
    public final C1109520erz liveDate;
    public final Lazy mLiveDatePickerView$delegate;
    public long selectTime;

    public final InterfaceC1109530es0 getCallback() {
        return this.callback;
    }

    public final C1109520erz getLiveDate() {
        return this.liveDate;
    }

    public final long getSelectTime() {
        return this.selectTime;
    }

    private final LiveDatePicker getMLiveDatePickerView() {
        return (LiveDatePicker) this.mLiveDatePickerView$delegate.getValue();
    }

    private final void initViews() throws Throwable {
        final LiveDatePicker mLiveDatePickerView = getMLiveDatePickerView();
        if (mLiveDatePickerView != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(mLiveDatePickerView.e, R.layout.__res_0x7f0d0341, mLiveDatePickerView, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mLiveDatePickerView, R.id.ri__res_0x7f0a740c);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDNumberPicker");
            mLiveDatePickerView.b = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mLiveDatePickerView, R.id.kvm);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDNumberPicker");
            mLiveDatePickerView.c = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mLiveDatePickerView, R.id.rco);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDNumberPicker");
            mLiveDatePickerView.d = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            mLiveDatePickerView.a = gregorianCalendar;
            gregorianCalendar.setTimeInMillis(jCurrentTimeMillis);
            LiveCDNumberPicker liveCDNumberPicker = mLiveDatePickerView.b;
            LiveCDNumberPicker liveCDNumberPicker2 = null;
            if (liveCDNumberPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker = null;
            }
            final Context context = mLiveDatePickerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final Calendar calendar = mLiveDatePickerView.a;
            if (calendar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
                calendar = null;
            }
            AbstractC21325318Qu abstractC21325318Qu = new AbstractC21325318Qu(context, calendar) { // from class: X.18Qs
                public final Context LIZ;
                public final Calendar LIZIZ;
                public final List<String> LIZJ;

                @Override // X.AbstractC21325318Qu
                public final void LIZ(String vale) {
                    Intrinsics.checkNotNullParameter(vale, "vale");
                }

                @Override // X.AbstractC21325318Qu
                public final String LIZIZ(int i) throws Resources.NotFoundException {
                    if (i > 6 || i < 0) {
                        return "";
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(this.LIZIZ.getTimeInMillis());
                    gregorianCalendar2.add(5, i);
                    if (this.LIZIZ.get(1) == gregorianCalendar2.get(1) && this.LIZIZ.get(2) == gregorianCalendar2.get(2) && this.LIZIZ.get(5) == gregorianCalendar2.get(5)) {
                        String string = this.LIZ.getResources().getString(R.string.__res_0x7f111f5f);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                    int i2 = gregorianCalendar2.get(5);
                    int i3 = gregorianCalendar2.get(2) + 1;
                    int i4 = gregorianCalendar2.get(7);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(i3);
                    sb.append(this.LIZ.getResources().getString(R.string.__res_0x7f111f6e));
                    sb.append(i2);
                    sb.append(this.LIZ.getResources().getString(R.string.__res_0x7f111f6b));
                    sb.append(' ');
                    sb.append(this.LIZJ.get(i4 - 1));
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(calendar, "curCalendar");
                    this.LIZ = context;
                    this.LIZIZ = calendar;
                    this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{context.getResources().getString(R.string.__res_0x7f111f70), context.getResources().getString(R.string.__res_0x7f111f6d), context.getResources().getString(R.string.__res_0x7f111f72), context.getResources().getString(R.string.__res_0x7f111f73), context.getResources().getString(R.string.__res_0x7f111f71), context.getResources().getString(R.string.__res_0x7f111f6c), context.getResources().getString(R.string.__res_0x7f111f6f)});
                }
            };
            liveCDNumberPicker.E = abstractC21325318Qu;
            Intrinsics.checkNotNull(abstractC21325318Qu);
            liveCDNumberPicker.e = 6;
            liveCDNumberPicker.f = 0;
            liveCDNumberPicker.LJ();
            liveCDNumberPicker.invalidate();
            LiveCDNumberPicker liveCDNumberPicker3 = mLiveDatePickerView.b;
            if (liveCDNumberPicker3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker3 = null;
            }
            liveCDNumberPicker3.setTextAlign(Paint.Align.CENTER);
            LiveCDNumberPicker liveCDNumberPicker4 = mLiveDatePickerView.b;
            if (liveCDNumberPicker4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker4 = null;
            }
            Context context2 = mLiveDatePickerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            liveCDNumberPicker4.setMaxWidth((int) ((UIUtils.getScreenWidth(mLiveDatePickerView.getContext()) / 2.0f) - UIUtils.dip2Px(context2, 80.0f)));
            LiveCDNumberPicker liveCDNumberPicker5 = mLiveDatePickerView.c;
            if (liveCDNumberPicker5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker5 = null;
            }
            liveCDNumberPicker5.setTextAlign(Paint.Align.CENTER);
            LiveCDNumberPicker liveCDNumberPicker6 = mLiveDatePickerView.c;
            if (liveCDNumberPicker6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker6 = null;
            }
            liveCDNumberPicker6.setSuffix("时");
            LiveCDNumberPicker liveCDNumberPicker7 = mLiveDatePickerView.d;
            if (liveCDNumberPicker7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker7 = null;
            }
            liveCDNumberPicker7.setTextAlign(Paint.Align.CENTER);
            LiveCDNumberPicker liveCDNumberPicker8 = mLiveDatePickerView.d;
            if (liveCDNumberPicker8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker8 = null;
            }
            liveCDNumberPicker8.setMultiply(10);
            LiveCDNumberPicker liveCDNumberPicker9 = mLiveDatePickerView.d;
            if (liveCDNumberPicker9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker9 = null;
            }
            liveCDNumberPicker9.setSuffix("分");
            LiveCDNumberPicker liveCDNumberPicker10 = mLiveDatePickerView.b;
            if (liveCDNumberPicker10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker10 = null;
            }
            LiveDatePicker.LIZ(6, liveCDNumberPicker10);
            LiveCDNumberPicker liveCDNumberPicker11 = mLiveDatePickerView.c;
            if (liveCDNumberPicker11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker11 = null;
            }
            LiveDatePicker.LIZ(23, liveCDNumberPicker11);
            LiveCDNumberPicker liveCDNumberPicker12 = mLiveDatePickerView.d;
            if (liveCDNumberPicker12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker12 = null;
            }
            LiveDatePicker.LIZ(5, liveCDNumberPicker12);
            LiveCDNumberPicker liveCDNumberPicker13 = mLiveDatePickerView.b;
            if (liveCDNumberPicker13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker13 = null;
            }
            liveCDNumberPicker13.setOnValueChangedListener(new InterfaceC2235131CTk() { // from class: X.1CTm
                @Override // X.InterfaceC2235131CTk
                public final void LIZ(LiveCDNumberPicker picker, String oldVal, String newVal) {
                    C2235161CTn c2235161CTn;
                    Intrinsics.checkNotNullParameter(picker, "picker");
                    Intrinsics.checkNotNullParameter(oldVal, "oldVal");
                    Intrinsics.checkNotNullParameter(newVal, "newVal");
                    mLiveDatePickerView.LIZIZ();
                    LiveDatePicker liveDatePicker = mLiveDatePickerView;
                    LiveCDNumberPicker liveCDNumberPicker14 = liveDatePicker.b;
                    LiveCDNumberPicker liveCDNumberPicker15 = null;
                    if (liveCDNumberPicker14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                        liveCDNumberPicker14 = null;
                    }
                    int currentPosition = liveCDNumberPicker14.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker16 = mLiveDatePickerView.c;
                    if (liveCDNumberPicker16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                        liveCDNumberPicker16 = null;
                    }
                    int currentPosition2 = liveCDNumberPicker16.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker17 = mLiveDatePickerView.d;
                    if (liveCDNumberPicker17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                    } else {
                        liveCDNumberPicker15 = liveCDNumberPicker17;
                    }
                    int currentPosition3 = liveCDNumberPicker15.getCurrentPosition();
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
                    float f = ((((currentPosition * 24.0f) * 60.0f) + (currentPosition2 * 60.0f)) + (currentPosition3 * 10)) - ((gregorianCalendar2.get(11) * 60.0f) + gregorianCalendar2.get(12));
                    if (f > 0.0f) {
                        int i = (int) (f / 1440.0f);
                        float f2 = (int) (f - ((i * 24.0f) * 60.0f));
                        int i2 = (int) (f2 / 60.0f);
                        int i3 = (int) (f2 - (i2 * 60.0f));
                        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                        gregorianCalendar3.setTimeInMillis(gregorianCalendar2.getTimeInMillis());
                        gregorianCalendar3.add(5, i);
                        gregorianCalendar3.add(11, i2);
                        gregorianCalendar3.add(12, i3);
                        c2235161CTn = new C2235161CTn(String.valueOf(i), String.valueOf(i2), String.valueOf(i3), C18R2.LIZ(gregorianCalendar3.getTimeInMillis()));
                    } else {
                        c2235161CTn = new C2235161CTn("0", "0", "0", C18R2.LIZ(gregorianCalendar2.getTimeInMillis()));
                    }
                    InterfaceC2235191CTq interfaceC2235191CTq = liveDatePicker.f;
                    if (interfaceC2235191CTq != null) {
                        interfaceC2235191CTq.LIZ(c2235161CTn.LIZLLL, c2235161CTn.LIZ, c2235161CTn.LIZIZ, c2235161CTn.LIZJ);
                    }
                }
            });
            LiveCDNumberPicker liveCDNumberPicker14 = mLiveDatePickerView.c;
            if (liveCDNumberPicker14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker14 = null;
            }
            liveCDNumberPicker14.setOnValueChangedListener(new InterfaceC2235131CTk() { // from class: X.1CTm
                @Override // X.InterfaceC2235131CTk
                public final void LIZ(LiveCDNumberPicker picker, String oldVal, String newVal) {
                    C2235161CTn c2235161CTn;
                    Intrinsics.checkNotNullParameter(picker, "picker");
                    Intrinsics.checkNotNullParameter(oldVal, "oldVal");
                    Intrinsics.checkNotNullParameter(newVal, "newVal");
                    mLiveDatePickerView.LIZIZ();
                    LiveDatePicker liveDatePicker = mLiveDatePickerView;
                    LiveCDNumberPicker liveCDNumberPicker142 = liveDatePicker.b;
                    LiveCDNumberPicker liveCDNumberPicker15 = null;
                    if (liveCDNumberPicker142 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                        liveCDNumberPicker142 = null;
                    }
                    int currentPosition = liveCDNumberPicker142.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker16 = mLiveDatePickerView.c;
                    if (liveCDNumberPicker16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                        liveCDNumberPicker16 = null;
                    }
                    int currentPosition2 = liveCDNumberPicker16.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker17 = mLiveDatePickerView.d;
                    if (liveCDNumberPicker17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                    } else {
                        liveCDNumberPicker15 = liveCDNumberPicker17;
                    }
                    int currentPosition3 = liveCDNumberPicker15.getCurrentPosition();
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
                    float f = ((((currentPosition * 24.0f) * 60.0f) + (currentPosition2 * 60.0f)) + (currentPosition3 * 10)) - ((gregorianCalendar2.get(11) * 60.0f) + gregorianCalendar2.get(12));
                    if (f > 0.0f) {
                        int i = (int) (f / 1440.0f);
                        float f2 = (int) (f - ((i * 24.0f) * 60.0f));
                        int i2 = (int) (f2 / 60.0f);
                        int i3 = (int) (f2 - (i2 * 60.0f));
                        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                        gregorianCalendar3.setTimeInMillis(gregorianCalendar2.getTimeInMillis());
                        gregorianCalendar3.add(5, i);
                        gregorianCalendar3.add(11, i2);
                        gregorianCalendar3.add(12, i3);
                        c2235161CTn = new C2235161CTn(String.valueOf(i), String.valueOf(i2), String.valueOf(i3), C18R2.LIZ(gregorianCalendar3.getTimeInMillis()));
                    } else {
                        c2235161CTn = new C2235161CTn("0", "0", "0", C18R2.LIZ(gregorianCalendar2.getTimeInMillis()));
                    }
                    InterfaceC2235191CTq interfaceC2235191CTq = liveDatePicker.f;
                    if (interfaceC2235191CTq != null) {
                        interfaceC2235191CTq.LIZ(c2235161CTn.LIZLLL, c2235161CTn.LIZ, c2235161CTn.LIZIZ, c2235161CTn.LIZJ);
                    }
                }
            });
            LiveCDNumberPicker liveCDNumberPicker15 = mLiveDatePickerView.d;
            if (liveCDNumberPicker15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            } else {
                liveCDNumberPicker2 = liveCDNumberPicker15;
            }
            liveCDNumberPicker2.setOnValueChangedListener(new InterfaceC2235131CTk() { // from class: X.1CTm
                @Override // X.InterfaceC2235131CTk
                public final void LIZ(LiveCDNumberPicker picker, String oldVal, String newVal) {
                    C2235161CTn c2235161CTn;
                    Intrinsics.checkNotNullParameter(picker, "picker");
                    Intrinsics.checkNotNullParameter(oldVal, "oldVal");
                    Intrinsics.checkNotNullParameter(newVal, "newVal");
                    mLiveDatePickerView.LIZIZ();
                    LiveDatePicker liveDatePicker = mLiveDatePickerView;
                    LiveCDNumberPicker liveCDNumberPicker142 = liveDatePicker.b;
                    LiveCDNumberPicker liveCDNumberPicker152 = null;
                    if (liveCDNumberPicker142 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                        liveCDNumberPicker142 = null;
                    }
                    int currentPosition = liveCDNumberPicker142.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker16 = mLiveDatePickerView.c;
                    if (liveCDNumberPicker16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                        liveCDNumberPicker16 = null;
                    }
                    int currentPosition2 = liveCDNumberPicker16.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker17 = mLiveDatePickerView.d;
                    if (liveCDNumberPicker17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                    } else {
                        liveCDNumberPicker152 = liveCDNumberPicker17;
                    }
                    int currentPosition3 = liveCDNumberPicker152.getCurrentPosition();
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
                    float f = ((((currentPosition * 24.0f) * 60.0f) + (currentPosition2 * 60.0f)) + (currentPosition3 * 10)) - ((gregorianCalendar2.get(11) * 60.0f) + gregorianCalendar2.get(12));
                    if (f > 0.0f) {
                        int i = (int) (f / 1440.0f);
                        float f2 = (int) (f - ((i * 24.0f) * 60.0f));
                        int i2 = (int) (f2 / 60.0f);
                        int i3 = (int) (f2 - (i2 * 60.0f));
                        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                        gregorianCalendar3.setTimeInMillis(gregorianCalendar2.getTimeInMillis());
                        gregorianCalendar3.add(5, i);
                        gregorianCalendar3.add(11, i2);
                        gregorianCalendar3.add(12, i3);
                        c2235161CTn = new C2235161CTn(String.valueOf(i), String.valueOf(i2), String.valueOf(i3), C18R2.LIZ(gregorianCalendar3.getTimeInMillis()));
                    } else {
                        c2235161CTn = new C2235161CTn("0", "0", "0", C18R2.LIZ(gregorianCalendar2.getTimeInMillis()));
                    }
                    InterfaceC2235191CTq interfaceC2235191CTq = liveDatePicker.f;
                    if (interfaceC2235191CTq != null) {
                        interfaceC2235191CTq.LIZ(c2235161CTn.LIZLLL, c2235161CTn.LIZ, c2235161CTn.LIZIZ, c2235161CTn.LIZJ);
                    }
                }
            });
        }
        LiveDatePicker mLiveDatePickerView2 = getMLiveDatePickerView();
        if (mLiveDatePickerView2 != null) {
            mLiveDatePickerView2.setSelectTimeMiles(this.initLiveNoticeTime);
        }
    }

    public final void setCallback(InterfaceC1109530es0 interfaceC1109530es0) {
        this.callback = interfaceC1109530es0;
    }

    public final void setSelectTime(long j) {
        this.selectTime = j;
    }

    public final void setCallBack(InterfaceC1109530es0 dateCallBack) {
        Intrinsics.checkNotNullParameter(dateCallBack, "dateCallBack");
        this.callback = dateCallBack;
    }

    public final void setDateChangedListener(InterfaceC2235191CTq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LiveDatePicker mLiveDatePickerView = getMLiveDatePickerView();
        if (mLiveDatePickerView != null) {
            mLiveDatePickerView.setDateChangedListener(listener);
        }
    }

    public final void setTime(long j) {
        LiveDatePicker mLiveDatePickerView = getMLiveDatePickerView();
        if (mLiveDatePickerView != null) {
            mLiveDatePickerView.setSelectTimeMiles(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (r1 >= r3.getHeight()) goto L18;
     */
    @Override // android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.getAction()
            r4 = 1
            if (r0 != r4) goto L53
            float r0 = r6.getX()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L49
            float r0 = r6.getY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L49
            float r1 = r6.getX()
            android.view.View r0 = r5.content
            r3 = 0
            java.lang.String r2 = "content"
            if (r0 != 0) goto L2c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L2c:
            int r0 = r0.getWidth()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L49
            float r1 = r6.getY()
            android.view.View r0 = r5.content
            if (r0 != 0) goto L51
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L40:
            int r0 = r3.getHeight()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L53
        L49:
            X.0es0 r0 = r5.callback
            if (r0 == 0) goto L50
            r0.LIZ(r6)
        L50:
            return r4
        L51:
            r3 = r0
            goto L40
        L53:
            boolean r0 = super.dispatchTouchEvent(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDDateOuterDialog.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        IAVPublishService iAVPublishServicePublishService;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0343);
        View viewFindViewById = findViewById(R.id.root);
        Intrinsics.checkNotNull(viewFindViewById);
        this.content = viewFindViewById;
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        initViews();
        View viewFindViewById2 = findViewById(R.id._11i_res_0x7f0ab615);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS41S0100000_3(this, 363));
        }
        View viewFindViewById3 = findViewById(R.id._11j_res_0x7f0ab616);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS62S0100000_25(this, 23));
        }
        setDateChangedListener(new InterfaceC2235191CTq() { // from class: X.1CTo
            @Override // X.InterfaceC2235191CTq
            public final void LIZ(long j, String days, String hours, String minutes) {
                Intrinsics.checkNotNullParameter(days, "days");
                Intrinsics.checkNotNullParameter(hours, "hours");
                Intrinsics.checkNotNullParameter(minutes, "minutes");
                this.LIZ.setSelectTime(j);
            }
        });
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null) {
            iAVPublishServicePublishService.getLiveNoticeSetting();
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i == 4 && isShowing()) {
            InterfaceC1109530es0 interfaceC1109530es0 = this.callback;
            if (interfaceC1109530es0 != null) {
                interfaceC1109530es0.cancel();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i, event);
    }

    public LiveCDDateOuterDialog(Context context, long j) {
        super(context, R.style.__res_0x7f1202f2);
        this.initLiveNoticeTime = j;
        this.mLiveDatePickerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, BuildConfig.VERSION_CODE));
        this.liveDate = new C1109520erz(0L, "");
    }
}
