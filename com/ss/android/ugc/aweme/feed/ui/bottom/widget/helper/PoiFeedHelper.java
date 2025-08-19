package com.ss.android.ugc.aweme.feed.ui.bottom.widget.helper;

import X.C16DY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFeedHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(115));

    public static boolean LIZJ(int i) {
        return i == 15;
    }

    public static C16DY LIZIZ(StandardBarInfoStruct standardBarInfo) {
        Intrinsics.checkNotNullParameter(standardBarInfo, "standardBarInfo");
        String str = standardBarInfo.extra;
        if (str != null) {
            try {
                Object objFromJson = ((Gson) LIZ.getValue()).fromJson(str, C16DY.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (C16DY) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.bot.w.h.poi16", "gpoibotbarbarstr5fex", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
        return new C16DY();
    }

    public static int LIZ(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        if (calendar.get(1) == calendar2.get(1)) {
            return calendar.get(6) - calendar2.get(6);
        }
        return -1;
    }
}
