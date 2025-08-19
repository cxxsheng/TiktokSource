package com.bytedance.bdp.bdpplatform.service.ui.picker.wheel;

import X.C1IX9;
import X.InterfaceC2388841IWp;
import X.InterfaceC2388851IWq;
import android.app.Activity;

/* loaded from: classes50.dex */
public class TimePicker extends DateTimePicker {

    public interface OnTimePickListener {
        void onTimePicked(String str, String str2);
    }

    public interface OnWheelListener {
        void onHourWheeled(int i, String str);

        void onMinuteWheeled(int i, String str);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setOnDateTimePickListener(InterfaceC2388851IWq interfaceC2388851IWq) {
        super.setOnDateTimePickListener(interfaceC2388851IWq);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setOnWheelListener(C1IX9 c1ix9) {
        super.setOnWheelListener(c1ix9);
    }

    public TimePicker(Activity activity) {
        this(activity, 3);
    }

    public void setOnTimePickListener(final OnTimePickListener onTimePickListener) {
        if (onTimePickListener == null) {
            return;
        }
        super.setOnDateTimePickListener(new InterfaceC2388841IWp() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.TimePicker.2
            @Override // X.InterfaceC2388841IWp
            public void onDateTimePicked(String str, String str2) {
                onTimePickListener.onTimePicked(str, str2);
            }
        });
    }

    public void setOnWheelListener(final OnWheelListener onWheelListener) {
        if (onWheelListener == null) {
            return;
        }
        super.setOnWheelListener(new C1IX9() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.TimePicker.1
            @Override // X.C1IX9
            public void onDayWheeled(int i, String str) {
            }

            @Override // X.C1IX9
            public void onMonthWheeled(int i, String str) {
            }

            @Override // X.C1IX9
            public void onYearWheeled(int i, String str) {
            }

            @Override // X.C1IX9
            public void onHourWheeled(int i, String str) {
                onWheelListener.onHourWheeled(i, str);
            }

            @Override // X.C1IX9
            public void onMinuteWheeled(int i, String str) {
                onWheelListener.onMinuteWheeled(i, str);
            }
        });
    }

    public void setRangeEnd(int i, int i2) {
        super.setTimeRangeEnd(i, i2);
    }

    public void setRangeStart(int i, int i2) {
        super.setTimeRangeStart(i, i2);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public void setTimeRangeEnd(int i, int i2) {
        super.setTimeRangeEnd(i, i2);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public void setTimeRangeStart(int i, int i2) {
        super.setTimeRangeStart(i, i2);
    }

    public TimePicker(Activity activity, int i) {
        super(activity, -1, i);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeEnd(int i, int i2) {
        throw new UnsupportedOperationException("Data range nonsupport");
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeStart(int i, int i2) {
        throw new UnsupportedOperationException("Date range nonsupport");
    }

    public void setLabel(String str, String str2) {
        super.setLabel("", "", "", str, str2);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public void setRange(int i, int i2) {
        super.setTimeRangeStart(i, 0);
        super.setTimeRangeEnd(i2, 59);
    }

    public void setSelectedItem(int i, int i2) {
        super.setSelectedItem(0, 0, i, i2);
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeEnd(int i, int i2, int i3) {
        throw new UnsupportedOperationException("Date range nonsupport");
    }

    @Override // com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.DateTimePicker
    public final void setDateRangeStart(int i, int i2, int i3) {
        throw new UnsupportedOperationException("Date range nonsupport");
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
