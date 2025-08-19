package com.bytedance.bdp.bdpplatform.service.ui.picker.wheel;

import X.AbstractC2295951En8;
import X.C1IX1;
import X.C1IX2;
import X.C1IX3;
import X.C1IX9;
import X.InterfaceC2388841IWp;
import X.InterfaceC2388851IWq;
import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DateUtils;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.WheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes50.dex */
public class DateTimePicker extends AbstractC2295951En8 {
    public static final int HOUR = 4;
    public static final int HOUR_OF_DAY = 3;
    public int dateMode;
    public final ArrayList<String> days;
    public InterfaceC2388851IWq f;
    public final int g;
    public int h;
    public final ArrayList<String> hours;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7441m;
    public final ArrayList<String> minutes;
    public final ArrayList<String> months;
    public int n;
    public int o;
    public C1IX9 onWheelListener;
    public int p;
    public int q;
    public final List<WeakReference<WheelView>> r;
    public boolean resetWhileWheel;
    public int selectedDayIndex;
    public String selectedHour;
    public String selectedMinute;
    public int selectedMonthIndex;
    public int selectedYearIndex;
    public final ArrayList<String> years;

    public int getAdapterIndex(int i, int i2) {
        return i >= i2 ? i2 - 1 : i;
    }

    public void setLabel(String str, String str2, String str3, String str4, String str5) {
    }

    public String getSelectedHour() {
        if (this.g != -1) {
            return this.selectedHour;
        }
        return "";
    }

    public String getSelectedMinute() {
        if (this.g != -1) {
            return this.selectedMinute;
        }
        return "";
    }

    public String getSelectedDay() {
        int i = this.dateMode;
        if (i != 0 && i != 2) {
            return "";
        }
        if (this.days.size() <= this.selectedDayIndex) {
            this.selectedDayIndex = this.days.size() - 1;
        }
        return this.days.get(this.selectedDayIndex);
    }

    public String getSelectedMonth() {
        if (this.dateMode != -1) {
            if (this.months.size() <= this.selectedMonthIndex) {
                this.selectedMonthIndex = this.months.size() - 1;
            }
            return this.months.get(this.selectedMonthIndex);
        }
        return "";
    }

    public String getSelectedYear() {
        int i = this.dateMode;
        if (i != 0 && i != 1 && i != 5) {
            return "";
        }
        if (this.years.size() <= this.selectedYearIndex) {
            this.selectedYearIndex = this.years.size() - 1;
        }
        return this.years.get(this.selectedYearIndex);
    }

    public final void LIZIZ() {
        int i;
        this.hours.clear();
        if (!this.resetWhileWheel) {
            if (this.g == 3) {
                i = Calendar.getInstance().get(11);
            } else {
                i = Calendar.getInstance().get(10);
            }
        } else {
            i = 0;
        }
        for (int i2 = this.n; i2 <= this.p; i2++) {
            String strFillZero = DateUtils.fillZero(i2);
            if (!this.resetWhileWheel && i2 == i) {
                this.selectedHour = strFillZero;
            }
            this.hours.add(strFillZero);
        }
        if (this.hours.indexOf(this.selectedHour) == -1) {
            this.selectedHour = this.hours.get(0);
        }
        if (!this.resetWhileWheel) {
            this.selectedMinute = DateUtils.fillZero(Calendar.getInstance().get(12));
        }
    }

    public final void LIZJ() {
        this.years.clear();
        int i = this.h;
        int i2 = this.k;
        if (i == i2) {
            this.years.add(String.valueOf(i));
        } else if (i < i2) {
            while (i <= this.k) {
                this.years.add(String.valueOf(i));
                i++;
            }
        } else {
            while (i >= this.k) {
                this.years.add(String.valueOf(i));
                i--;
            }
        }
        if (!this.resetWhileWheel) {
            int i3 = this.dateMode;
            if (i3 == 0 || i3 == 1) {
                int iIndexOf = this.years.indexOf(DateUtils.fillZero(Calendar.getInstance().get(1)));
                if (iIndexOf == -1) {
                    this.selectedYearIndex = 0;
                } else {
                    this.selectedYearIndex = iIndexOf;
                }
            }
        }
    }

    @Override // X.C1ESQ
    public void onSubmit() {
        if (this.f == null) {
            return;
        }
        ((ArrayList) this.r).clear();
        String selectedYear = getSelectedYear();
        String selectedMonth = getSelectedMonth();
        String selectedDay = getSelectedDay();
        String selectedHour = getSelectedHour();
        String selectedMinute = getSelectedMinute();
        int i = this.dateMode;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 5) {
                            ((C1IX3) this.f).onDateTimePicked(selectedYear, selectedMonth, selectedDay, selectedHour, selectedMinute);
                            return;
                        }
                        return;
                    }
                    ((C1IX2) this.f).onDateTimePicked(selectedMonth, selectedDay, selectedHour, selectedMinute);
                    return;
                }
                ((C1IX1) this.f).onDateTimePicked(selectedYear, selectedMonth, selectedHour, selectedMinute);
                return;
            }
            ((C1IX3) this.f).onDateTimePicked(selectedYear, selectedMonth, selectedDay, selectedHour, selectedMinute);
            return;
        }
        ((InterfaceC2388841IWp) this.f).onDateTimePicked(selectedHour, selectedMinute);
    }

    @Override // X.C1ESQ
    public View makeCenterView() {
        int iTrimZero;
        int i = this.dateMode;
        if ((i == 0 || i == 1 || i == 5) && this.years.size() == 0) {
            LIZJ();
        }
        int i2 = this.dateMode;
        if (i2 == 0 || (i2 == 1 && this.months.size() == 0)) {
            changeMonthData(DateUtils.trimZero(getSelectedYear()));
        }
        int i3 = this.dateMode;
        if ((i3 == 0 || i3 == 2) && this.days.size() == 0) {
            if (this.dateMode == 0) {
                iTrimZero = DateUtils.trimZero(getSelectedYear());
            } else {
                iTrimZero = Calendar.getInstance(Locale.getDefault()).get(1);
            }
            changeDayData(iTrimZero, DateUtils.trimZero(getSelectedMonth()));
        }
        if (this.g != -1 && this.hours.size() == 0) {
            LIZIZ();
        }
        if (this.g != -1 && this.minutes.size() == 0) {
            changeMinuteData(DateUtils.trimZero(this.selectedHour));
        }
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        WheelView wheelViewCreateWheelView = createWheelView();
        final WheelView wheelViewCreateWheelView2 = createWheelView();
        final WheelView wheelViewCreateWheelView3 = createWheelView();
        WheelView wheelViewCreateWheelView4 = createWheelView();
        final WheelView wheelViewCreateWheelView5 = createWheelView();
        ((ArrayList) this.r).add(new WeakReference(wheelViewCreateWheelView));
        ((ArrayList) this.r).add(new WeakReference(wheelViewCreateWheelView2));
        ((ArrayList) this.r).add(new WeakReference(wheelViewCreateWheelView3));
        ((ArrayList) this.r).add(new WeakReference(wheelViewCreateWheelView4));
        ((ArrayList) this.r).add(new WeakReference(wheelViewCreateWheelView5));
        int i4 = this.dateMode;
        if (i4 == 0 || i4 == 1 || i4 == 5) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelViewCreateWheelView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            wheelViewCreateWheelView.setItems(this.years, this.selectedYearIndex);
            wheelViewCreateWheelView.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: X.1IX5
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                public final void onSelected(int i5) {
                    DateTimePicker dateTimePicker = this.LIZJ;
                    dateTimePicker.selectedYearIndex = i5;
                    String str = dateTimePicker.years.get(i5);
                    DateTimePicker dateTimePicker2 = this.LIZJ;
                    C1IX9 c1ix9 = dateTimePicker2.onWheelListener;
                    if (c1ix9 != null) {
                        c1ix9.onYearWheeled(dateTimePicker2.selectedYearIndex, str);
                    }
                    DateTimePicker dateTimePicker3 = this.LIZJ;
                    if (dateTimePicker3.resetWhileWheel) {
                        dateTimePicker3.selectedMonthIndex = 0;
                        dateTimePicker3.selectedDayIndex = 0;
                    }
                    int iTrimZero2 = DateUtils.trimZero(str);
                    this.LIZJ.changeMonthData(iTrimZero2);
                    WheelView wheelView = wheelViewCreateWheelView2;
                    DateTimePicker dateTimePicker4 = this.LIZJ;
                    wheelView.setItems(dateTimePicker4.months, dateTimePicker4.selectedMonthIndex);
                    DateTimePicker dateTimePicker5 = this.LIZJ;
                    C1IX9 c1ix92 = dateTimePicker5.onWheelListener;
                    if (c1ix92 != null) {
                        int i6 = dateTimePicker5.selectedMonthIndex;
                        c1ix92.onMonthWheeled(i6, dateTimePicker5.months.get(i6));
                    }
                    DateTimePicker dateTimePicker6 = this.LIZJ;
                    dateTimePicker6.changeDayData(iTrimZero2, DateUtils.trimZero(dateTimePicker6.months.get(dateTimePicker6.selectedMonthIndex)));
                    WheelView wheelView2 = wheelViewCreateWheelView3;
                    DateTimePicker dateTimePicker7 = this.LIZJ;
                    wheelView2.setItems(dateTimePicker7.days, dateTimePicker7.selectedDayIndex);
                    DateTimePicker dateTimePicker8 = this.LIZJ;
                    C1IX9 c1ix93 = dateTimePicker8.onWheelListener;
                    if (c1ix93 != null) {
                        int i7 = dateTimePicker8.selectedDayIndex;
                        c1ix93.onDayWheeled(i7, dateTimePicker8.days.get(i7));
                    }
                }
            });
            linearLayout.addView(wheelViewCreateWheelView);
        }
        int i5 = this.dateMode;
        if (i5 == 0 || i5 == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelViewCreateWheelView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            wheelViewCreateWheelView2.setItems(this.months, this.selectedMonthIndex);
            wheelViewCreateWheelView2.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: X.1IX4
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                public final void onSelected(int i6) {
                    int iTrimZero2;
                    DateTimePicker dateTimePicker = this.LIZIZ;
                    int adapterIndex = dateTimePicker.getAdapterIndex(i6, dateTimePicker.months.size());
                    if (adapterIndex < 0) {
                        return;
                    }
                    DateTimePicker dateTimePicker2 = this.LIZIZ;
                    dateTimePicker2.selectedMonthIndex = adapterIndex;
                    String str = dateTimePicker2.months.get(adapterIndex);
                    DateTimePicker dateTimePicker3 = this.LIZIZ;
                    C1IX9 c1ix9 = dateTimePicker3.onWheelListener;
                    if (c1ix9 != null) {
                        c1ix9.onMonthWheeled(dateTimePicker3.selectedMonthIndex, str);
                    }
                    DateTimePicker dateTimePicker4 = this.LIZIZ;
                    int i7 = dateTimePicker4.dateMode;
                    if (i7 == 0 || i7 == 2) {
                        if (dateTimePicker4.resetWhileWheel) {
                            dateTimePicker4.selectedDayIndex = 0;
                        }
                        if (i7 == 0) {
                            iTrimZero2 = DateUtils.trimZero(dateTimePicker4.getSelectedYear());
                        } else {
                            iTrimZero2 = Calendar.getInstance(Locale.getDefault()).get(1);
                        }
                        this.LIZIZ.changeDayData(iTrimZero2, DateUtils.trimZero(str));
                        WheelView wheelView = wheelViewCreateWheelView3;
                        DateTimePicker dateTimePicker5 = this.LIZIZ;
                        wheelView.setItems(dateTimePicker5.days, dateTimePicker5.selectedDayIndex);
                        DateTimePicker dateTimePicker6 = this.LIZIZ;
                        C1IX9 c1ix92 = dateTimePicker6.onWheelListener;
                        if (c1ix92 != null) {
                            int i8 = dateTimePicker6.selectedDayIndex;
                            c1ix92.onDayWheeled(i8, dateTimePicker6.days.get(i8));
                        }
                    }
                }
            });
            linearLayout.addView(wheelViewCreateWheelView2);
        }
        if (this.dateMode == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelViewCreateWheelView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            wheelViewCreateWheelView3.setItems(this.days, this.selectedDayIndex);
            wheelViewCreateWheelView3.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: X.1IX7
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                public final void onSelected(int i6) {
                    DateTimePicker dateTimePicker = this.LIZ;
                    int adapterIndex = dateTimePicker.getAdapterIndex(i6, dateTimePicker.days.size());
                    if (adapterIndex < 0) {
                        return;
                    }
                    DateTimePicker dateTimePicker2 = this.LIZ;
                    dateTimePicker2.selectedDayIndex = adapterIndex;
                    C1IX9 c1ix9 = dateTimePicker2.onWheelListener;
                    if (c1ix9 != null) {
                        c1ix9.onDayWheeled(adapterIndex, dateTimePicker2.days.get(adapterIndex));
                    }
                }
            });
            linearLayout.addView(wheelViewCreateWheelView3);
        }
        if (this.g != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelViewCreateWheelView4, new LinearLayout.LayoutParams(0, -2, 1.0f));
            wheelViewCreateWheelView4.setItems(this.hours, this.selectedHour);
            wheelViewCreateWheelView4.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: X.1IX6
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                public final void onSelected(int i6) {
                    DateTimePicker dateTimePicker = this.LIZIZ;
                    dateTimePicker.selectedHour = dateTimePicker.hours.get(i6);
                    DateTimePicker dateTimePicker2 = this.LIZIZ;
                    C1IX9 c1ix9 = dateTimePicker2.onWheelListener;
                    if (c1ix9 != null) {
                        c1ix9.onHourWheeled(i6, dateTimePicker2.selectedHour);
                    }
                    DateTimePicker dateTimePicker3 = this.LIZIZ;
                    dateTimePicker3.changeMinuteData(DateUtils.trimZero(dateTimePicker3.selectedHour));
                    WheelView wheelView = wheelViewCreateWheelView5;
                    DateTimePicker dateTimePicker4 = this.LIZIZ;
                    wheelView.setItems(dateTimePicker4.minutes, dateTimePicker4.selectedMinute);
                }
            });
            linearLayout.addView(wheelViewCreateWheelView4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelViewCreateWheelView5, new LinearLayout.LayoutParams(0, -2, 1.0f));
            wheelViewCreateWheelView5.setItems(this.minutes, this.selectedMinute);
            wheelViewCreateWheelView5.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: X.1IX8
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                public final void onSelected(int i6) {
                    DateTimePicker dateTimePicker = this.LIZ;
                    int adapterIndex = dateTimePicker.getAdapterIndex(i6, dateTimePicker.minutes.size());
                    if (adapterIndex < 0) {
                        return;
                    }
                    DateTimePicker dateTimePicker2 = this.LIZ;
                    dateTimePicker2.selectedMinute = dateTimePicker2.minutes.get(adapterIndex);
                    DateTimePicker dateTimePicker3 = this.LIZ;
                    C1IX9 c1ix9 = dateTimePicker3.onWheelListener;
                    if (c1ix9 != null) {
                        c1ix9.onMinuteWheeled(adapterIndex, dateTimePicker3.selectedMinute);
                    }
                }
            });
            linearLayout.addView(wheelViewCreateWheelView5);
        }
        return linearLayout;
    }

    public void setOnDateTimePickListener(InterfaceC2388851IWq interfaceC2388851IWq) {
        this.f = interfaceC2388851IWq;
    }

    public void setOnWheelListener(C1IX9 c1ix9) {
        this.onWheelListener = c1ix9;
    }

    public void setResetWhileWheel(boolean z) {
        this.resetWhileWheel = z;
    }

    public void changeMinuteData(int i) {
        this.minutes.clear();
        int i2 = this.n;
        int i3 = this.p;
        if (i2 == i3) {
            int i4 = this.o;
            int i5 = this.q;
            if (i4 > i5) {
                this.o = i5;
                this.q = i4;
            }
            for (int i6 = this.o; i6 <= this.q; i6++) {
                this.minutes.add(DateUtils.fillZero(i6));
            }
        } else if (i == i2) {
            for (int i7 = this.o; i7 <= 59; i7++) {
                this.minutes.add(DateUtils.fillZero(i7));
            }
        } else if (i == i3) {
            for (int i8 = 0; i8 <= this.q; i8++) {
                this.minutes.add(DateUtils.fillZero(i8));
            }
        } else {
            int i9 = 0;
            do {
                this.minutes.add(DateUtils.fillZero(i9));
                i9++;
            } while (i9 <= 59);
        }
        if (this.minutes.indexOf(this.selectedMinute) == -1) {
            this.selectedMinute = this.minutes.get(0);
        }
    }

    public void changeMonthData(int i) {
        String strFillZero;
        int i2;
        int i3 = 1;
        if (!this.resetWhileWheel) {
            int size = this.months.size();
            int i4 = this.selectedMonthIndex;
            if (size > i4) {
                strFillZero = this.months.get(i4);
            } else {
                strFillZero = DateUtils.fillZero(Calendar.getInstance().get(2) + 1);
            }
        } else {
            strFillZero = "";
        }
        this.months.clear();
        int i5 = this.i;
        if (i5 >= 1 && (i2 = this.l) >= 1 && i5 <= 12 && i2 <= 12) {
            int i6 = this.h;
            int i7 = this.k;
            if (i6 == i7) {
                if (i5 > i2) {
                    while (i2 >= this.i) {
                        this.months.add(DateUtils.fillZero(i2));
                        i2--;
                    }
                } else {
                    while (i5 <= this.l) {
                        this.months.add(DateUtils.fillZero(i5));
                        i5++;
                    }
                }
            } else if (i != i6) {
                if (i == i7) {
                    while (i3 <= this.l) {
                        this.months.add(DateUtils.fillZero(i3));
                        i3++;
                    }
                } else {
                    do {
                        this.months.add(DateUtils.fillZero(i3));
                        i3++;
                    } while (i3 <= 12);
                }
            } else {
                do {
                    this.months.add(DateUtils.fillZero(i5));
                    i5++;
                } while (i5 <= 12);
            }
            if (!this.resetWhileWheel) {
                int iIndexOf = this.months.indexOf(strFillZero);
                if (iIndexOf == -1) {
                    iIndexOf = 0;
                }
                this.selectedMonthIndex = iIndexOf;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Month out of range [1-12]");
    }

    public DateTimePicker(Activity activity, int i) {
        this(activity, 0, i);
    }

    public static int LIZ(int i, ArrayList arrayList) {
        int iBinarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i), new Comparator<Object>() { // from class: X.02DP
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                String string = obj.toString();
                String string2 = obj2.toString();
                if (string.startsWith("0")) {
                    string = string.substring(1);
                }
                if (string2.startsWith("0")) {
                    string2 = string2.substring(1);
                }
                try {
                    return Integer.parseInt(string) - Integer.parseInt(string2);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.ui.pic.wheel.DateTimePicker$6", "com13", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return 0;
                }
            }
        });
        if (iBinarySearch < 0) {
            return 0;
        }
        return iBinarySearch;
    }

    public void setRange(int i, int i2) {
        if (this.dateMode != -1) {
            this.h = i;
            this.k = i2;
            LIZJ();
            return;
        }
        throw new IllegalArgumentException("Date mode invalid");
    }

    public void setDateRangeEnd(int i, int i2) {
        int i3 = this.dateMode;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 == 1) {
                    this.k = i;
                    this.l = i2;
                } else if (i3 == 2) {
                    this.l = i;
                    this.f7441m = i2;
                }
                LIZJ();
                return;
            }
            throw new IllegalArgumentException("Not support year/month/day mode");
        }
        throw new IllegalArgumentException("Date mode invalid");
    }

    public void setDateRangeStart(int i, int i2) {
        int i3 = this.dateMode;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 == 1) {
                    this.h = i;
                    this.i = i2;
                } else if (i3 == 2) {
                    int i4 = Calendar.getInstance(Locale.getDefault()).get(1);
                    this.k = i4;
                    this.h = i4;
                    this.i = i;
                    this.j = i2;
                }
                LIZJ();
                return;
            }
            throw new IllegalArgumentException("Not support year/month/day mode");
        }
        throw new IllegalArgumentException("Date mode invalid");
    }

    public void setTimeRangeEnd(int i, int i2) {
        int i3 = this.g;
        if (i3 != -1) {
            int i4 = 59;
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 > 59) {
                i2 = 59;
            }
            if (i3 == 4) {
                if (i <= 0) {
                    i = 1;
                } else if (i > 12) {
                    i = 12;
                }
                i4 = i2;
            } else if (i3 == 3) {
                if (i < 0) {
                    i4 = i2;
                    i = 0;
                } else if (i < 24) {
                    i4 = i2;
                } else {
                    i = 23;
                }
            } else {
                i4 = i2;
                i = 12;
            }
            this.p = i;
            this.q = i4;
            LIZIZ();
            return;
        }
        throw new IllegalArgumentException("Time mode invalid");
    }

    public void setTimeRangeStart(int i, int i2) {
        boolean z;
        int i3 = this.g;
        if (i3 != -1) {
            if (i >= 0 && i2 >= 0 && i2 <= 59) {
                z = false;
            } else {
                z = true;
            }
            if (i3 != 4 ? i3 != 3 || i < 24 : i != 0 && i <= 12) {
                if (!z) {
                    this.n = i;
                    this.o = i2;
                    LIZIZ();
                    return;
                }
            }
            throw new IllegalArgumentException("Time out of range");
        }
        throw new IllegalArgumentException("Time mode invalid");
    }

    public void changeDayData(int i, int i2) {
        String strFillZero;
        int iCalculateDaysInMonth = DateUtils.calculateDaysInMonth(i, i2);
        if (!this.resetWhileWheel) {
            if (this.selectedDayIndex >= iCalculateDaysInMonth) {
                this.selectedDayIndex = iCalculateDaysInMonth - 1;
            }
            int size = this.days.size();
            int i3 = this.selectedDayIndex;
            if (size > i3) {
                strFillZero = this.days.get(i3);
            } else {
                strFillZero = DateUtils.fillZero(Calendar.getInstance().get(5));
            }
        } else {
            strFillZero = "";
        }
        this.days.clear();
        int i4 = this.h;
        if (i == i4 && i2 == this.i && i == this.k && i2 == this.l) {
            for (int i5 = this.j; i5 <= this.f7441m; i5++) {
                this.days.add(DateUtils.fillZero(i5));
            }
        } else if (i == i4 && i2 == this.i) {
            for (int i6 = this.j; i6 <= iCalculateDaysInMonth; i6++) {
                this.days.add(DateUtils.fillZero(i6));
            }
        } else {
            int i7 = 1;
            if (i == this.k && i2 == this.l) {
                while (i7 <= this.f7441m) {
                    this.days.add(DateUtils.fillZero(i7));
                    i7++;
                }
            } else {
                while (i7 <= iCalculateDaysInMonth) {
                    this.days.add(DateUtils.fillZero(i7));
                    i7++;
                }
            }
        }
        if (!this.resetWhileWheel) {
            int iIndexOf = this.days.indexOf(strFillZero);
            if (iIndexOf == -1) {
                iIndexOf = 0;
            }
            this.selectedDayIndex = iIndexOf;
        }
    }

    public void setDateRangeEnd(int i, int i2, int i3) {
        if (this.dateMode != -1) {
            this.k = i;
            this.l = i2;
            this.f7441m = i3;
            LIZJ();
            return;
        }
        throw new IllegalArgumentException("Date mode invalid");
    }

    public void setDateRangeStart(int i, int i2, int i3) {
        if (this.dateMode != -1) {
            this.h = i;
            this.i = i2;
            this.j = i3;
            LIZJ();
            return;
        }
        throw new IllegalArgumentException("Date mode invalid");
    }

    public DateTimePicker(Activity activity, int i, int i2) {
        super(activity);
        this.years = new ArrayList<>();
        this.months = new ArrayList<>();
        this.days = new ArrayList<>();
        this.hours = new ArrayList<>();
        this.minutes = new ArrayList<>();
        this.selectedYearIndex = 0;
        this.selectedMonthIndex = 0;
        this.selectedDayIndex = 0;
        this.selectedHour = "";
        this.selectedMinute = "";
        this.dateMode = 0;
        this.g = 3;
        this.h = 2010;
        this.i = 1;
        this.j = 1;
        this.k = 2020;
        this.l = 12;
        this.f7441m = 31;
        this.o = 0;
        this.q = 59;
        this.resetWhileWheel = true;
        this.r = new ArrayList(5);
        activity.getString(R.string.__res_0x7f110c84);
        activity.getString(R.string.__res_0x7f110c7d);
        activity.getString(R.string.__res_0x7f110c76);
        activity.getString(R.string.__res_0x7f110c7b);
        activity.getString(R.string.__res_0x7f110c7c);
        if (i == -1 && i2 == -1) {
            throw new IllegalArgumentException("The modes are NONE at the same time");
        }
        this.dateMode = i;
        if (i2 == 4) {
            this.n = 1;
            this.p = 12;
        } else {
            this.n = 0;
            this.p = 23;
        }
        this.g = i2;
    }

    public void setSelectedItem(int i, int i2, int i3, int i4) {
        int i5 = this.dateMode;
        if (i5 != 0) {
            if (i5 == 2) {
                int i6 = Calendar.getInstance(Locale.getDefault()).get(1);
                this.k = i6;
                this.h = i6;
                changeMonthData(i6);
                changeDayData(i6, i);
                this.selectedMonthIndex = LIZ(i, this.months);
                this.selectedDayIndex = LIZ(i2, this.days);
            } else if (i5 == 1) {
                changeMonthData(i);
                this.selectedYearIndex = LIZ(i, this.years);
                this.selectedMonthIndex = LIZ(i2, this.months);
            }
            if (this.g != -1) {
                this.selectedHour = DateUtils.fillZero(i3);
                this.selectedMinute = DateUtils.fillZero(i4);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Date mode invalid");
    }

    public void setSelectedItem(int i, int i2, int i3, int i4, int i5) {
        changeMonthData(i);
        changeDayData(i, i2);
        this.selectedYearIndex = LIZ(i, this.years);
        this.selectedMonthIndex = LIZ(i2, this.months);
        this.selectedDayIndex = LIZ(i3, this.days);
        if (this.g != -1) {
            this.selectedHour = DateUtils.fillZero(i4);
            this.selectedMinute = DateUtils.fillZero(i5);
        }
    }
}
