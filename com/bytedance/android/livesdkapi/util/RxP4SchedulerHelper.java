package com.bytedance.android.livesdkapi.util;

import X.C1637570sbg;
import X.C945060aaj;
import X.C945080aal;
import X.InterfaceC1631540sRx;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;

/* loaded from: classes16.dex */
public class RxP4SchedulerHelper {
    public static <T> InterfaceC1631540sRx<T> rxP4SchedulerHelper() {
        if (WidgetFrameworkOptHelper.LIZJ()) {
            return new C945060aaj();
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return new C945080aal();
    }
}
