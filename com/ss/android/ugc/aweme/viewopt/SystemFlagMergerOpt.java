package com.ss.android.ugc.aweme.viewopt;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("system_flag_merger_opt")
/* loaded from: classes.dex */
public final class SystemFlagMergerOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SystemFlagMergerOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.viewopt.SystemFlagMergerOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "system_flag_merger_opt", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie21.SystemFlagMergerOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SystemFlagMergerOpt.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Number) LIZ.getValue()).intValue() == 1 && (context instanceof Activity)) {
            Lazy lazy = SystemFlagMergerActivityList.LIZ;
            String simpleName = context.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return ((List) SystemFlagMergerActivityList.LIZIZ.getValue()).contains(simpleName);
        }
        return false;
    }
}
