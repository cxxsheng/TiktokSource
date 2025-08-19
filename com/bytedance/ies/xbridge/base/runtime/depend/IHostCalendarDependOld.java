package com.bytedance.ies.xbridge.base.runtime.depend;

import X.C21311818Lp;
import android.content.Context;

/* loaded from: classes40.dex */
public interface IHostCalendarDependOld {
    void deleteEvent(Context context, String str, IHostCalendarEventCallback iHostCalendarEventCallback);

    void insertOrUpdate(Context context, C21311818Lp c21311818Lp, IHostCalendarEventCallback iHostCalendarEventCallback);

    C21311818Lp readEvent(Context context, String str);
}
