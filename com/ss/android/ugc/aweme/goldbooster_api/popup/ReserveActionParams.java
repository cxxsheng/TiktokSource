package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1144960fn9;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes19.dex */
public final class ReserveActionParams extends C1144960fn9 {

    @SerializedName("calendar")
    public final List<CalendarData> calendar;

    @SerializedName("toast_text")
    public final String toastText;

    @SerializedName("toast_type")
    public final int toastType;

    public final List<CalendarData> getCalendar() {
        return this.calendar;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final int getToastType() {
        return this.toastType;
    }

    public ReserveActionParams() {
        this(null, null, 0);
    }

    public ReserveActionParams(List<CalendarData> list, String str, int i) {
        this.calendar = list;
        this.toastText = str;
        this.toastType = i;
    }
}
