package com.bytedance.bdp.bdpplatform.service.ui.picker.wheel;

import X.C1IX1;
import X.C1IX2;
import X.C1IX3;
import X.C1IX9;
import X.InterfaceC2388851IWq;
import android.app.Activity;

/* loaded from: classes50.dex */
public class DatePicker extends DateTimePicker {

    public interface OnDatePickListener {
    }

    public interface OnMonthDayPickListener extends OnDatePickListener {
        void onDatePicked(String str, String str2);
    }

    public interface OnWheelListener {
        void onDayWheeled(int i, String str);

        void onMonthWheeled(int i, String str);

        void onYearWheeled(int i, String str);
    }

    public interface OnYearMonthDayPickListener extends OnDatePickListener {
        void onDatePicked(String str, String str2, String str3);
    }

    public interface OnYearMonthPickListener extends OnDatePickListener {
        void onDatePicked(String str, String str2);
    }

    public interface OnYearPickListener extends OnDatePickListener {
        void onDateTimePicked(String str);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setOnDateTimePickListener(InterfaceC2388851IWq interfaceC2388851IWq) {
        super.setOnDateTimePickListener(interfaceC2388851IWq);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setOnWheelListener(C1IX9 c1ix9) {
        super.setOnWheelListener(c1ix9);
    }

    public DatePicker(Activity activity) {
        this(activity, 0);
    }

    public void setOnWheelListener(final OnWheelListener onWheelListener) {
        if (onWheelListener == null) {
            return;
        }
        super.setOnWheelListener(new C1IX9() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.1
            @Override // X.C1IX9
            public void onHourWheeled(int i, String str) {
            }

            @Override // X.C1IX9
            public void onMinuteWheeled(int i, String str) {
            }

            @Override // X.C1IX9
            public void onDayWheeled(int i, String str) {
                onWheelListener.onDayWheeled(i, str);
            }

            @Override // X.C1IX9
            public void onMonthWheeled(int i, String str) {
                onWheelListener.onMonthWheeled(i, str);
            }

            @Override // X.C1IX9
            public void onYearWheeled(int i, String str) {
                onWheelListener.onYearWheeled(i, str);
            }
        });
    }

    public void setOnDatePickListener(final OnDatePickListener onDatePickListener) {
        if (onDatePickListener == null) {
            return;
        }
        if (onDatePickListener instanceof OnYearMonthDayPickListener) {
            super.setOnDateTimePickListener(new C1IX3() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.2
                @Override // X.C1IX3
                public void onDateTimePicked(String str, String str2, String str3, String str4, String str5) {
                    ((OnYearMonthDayPickListener) onDatePickListener).onDatePicked(str, str2, str3);
                }
            });
            return;
        }
        if (onDatePickListener instanceof OnYearMonthPickListener) {
            super.setOnDateTimePickListener(new C1IX1() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.3
                @Override // X.C1IX1
                public void onDateTimePicked(String str, String str2, String str3, String str4) {
                    ((OnYearMonthPickListener) onDatePickListener).onDatePicked(str, str2);
                }
            });
        } else if (onDatePickListener instanceof OnMonthDayPickListener) {
            super.setOnDateTimePickListener(new C1IX2() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.4
                @Override // X.C1IX2
                public void onDateTimePicked(String str, String str2, String str3, String str4) {
                    ((OnMonthDayPickListener) onDatePickListener).onDatePicked(str, str2);
                }
            });
        } else {
            if (!(onDatePickListener instanceof OnYearPickListener)) {
                return;
            }
            super.setOnDateTimePickListener(new C1IX3() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DatePicker.5
                @Override // X.C1IX3
                public void onDateTimePicked(String str, String str2, String str3, String str4, String str5) {
                    ((OnYearPickListener) onDatePickListener).onDateTimePicked(str);
                }
            });
        }
    }

    public void setSelectedItem(int i) {
        super.setSelectedItem(i, 0, 0, 0);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public void setRange(int i, int i2) {
        super.setRange(i, i2);
    }

    public DatePicker(Activity activity, int i) {
        super(activity, i, -1);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeEnd(int i, int i2) {
        super.setDateRangeEnd(i, i2);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeStart(int i, int i2) {
        super.setDateRangeStart(i, i2);
    }

    public void setRangeEnd(int i, int i2) {
        super.setDateRangeEnd(i, i2);
    }

    public void setRangeStart(int i, int i2) {
        super.setDateRangeStart(i, i2);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public void setTimeRangeEnd(int i, int i2) {
        throw new UnsupportedOperationException("Time range nonsupport");
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public void setTimeRangeStart(int i, int i2) {
        throw new UnsupportedOperationException("Time range nonsupport");
    }

    public void setSelectedItem(int i, int i2) {
        super.setSelectedItem(i, i2, 0, 0);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeEnd(int i, int i2, int i3) {
        super.setDateRangeEnd(i, i2, i3);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeStart(int i, int i2, int i3) {
        super.setDateRangeStart(i, i2, i3);
    }

    public void setRangeEnd(int i, int i2, int i3) {
        super.setDateRangeEnd(i, i2, i3);
    }

    public void setRangeStart(int i, int i2, int i3) {
        super.setDateRangeStart(i, i2, i3);
    }

    public void setLabel(String str, String str2, String str3) {
        super.setLabel(str, str2, str3, "", "");
    }

    public void setSelectedItem(int i, int i2, int i3) {
        super.setSelectedItem(i, i2, i3, 0, 0);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setSelectedItem(int i, int i2, int i3, int i4) {
        super.setSelectedItem(i, i2, i3, i4);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setLabel(String str, String str2, String str3, String str4, String str5) {
        super.setLabel(str, str2, str3, str4, str5);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setSelectedItem(int i, int i2, int i3, int i4, int i5) {
        super.setSelectedItem(i, i2, i3, i4, i5);
    }
}
