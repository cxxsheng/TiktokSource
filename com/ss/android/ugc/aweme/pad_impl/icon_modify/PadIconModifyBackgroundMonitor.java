package com.ss.android.ugc.aweme.pad_impl.icon_modify;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class PadIconModifyBackgroundMonitor {
    public static final PadIconModifyBackgroundMonitor LIZ = new PadIconModifyBackgroundMonitor();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(444));

    public static boolean LIZ() {
        AppMonitorProcessHelper processHelper = AppMonitor.INSTANCE.getProcessHelper();
        if (((Number) LIZIZ.getValue()).intValue() == 1 && processHelper != null) {
            if (!processHelper.LJI()) {
                return true;
            }
            return false;
        }
        return ActivityStack.isAppBackGround();
    }
}
