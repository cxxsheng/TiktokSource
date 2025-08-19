package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_poi_enter_from")
/* loaded from: classes.dex */
public final class PoiSearchStyleExpenrment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PoiSearchStyleExpenrment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.discover.absettings.PoiSearchStyleExpenrment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "fix_poi_enter_from", 31744, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.PoiSearchStyleExpenrment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                intValue = 0;
            }
            return Integer.valueOf(intValue);
        }
    });
}
