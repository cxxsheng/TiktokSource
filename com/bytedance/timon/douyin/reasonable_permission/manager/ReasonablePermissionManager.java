package com.bytedance.timon.douyin.reasonable_permission.manager;

import X.C1249090iV6;
import X.C1249100iV7;
import X.C1249110iV8;
import X.C1249150iVC;
import android.app.Application;
import com.bytedance.timon.douyin.reasonable_permission.util.ReasonablePermissionUtil;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ReasonablePermissionManager {
    public static boolean LIZ;
    public static C1249100iV7 LIZIZ;
    public static final Map<String, C1249110iV8> LIZJ;
    public static final Map<String, C1249150iVC> LIZLLL;

    static {
        Map<String, C1249110iV8> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap, "Collections.synchronizedMap(mutableMapOf())");
        LIZJ = mapSynchronizedMap;
        Map<String, C1249150iVC> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap2, "Collections.synchronizedMap(mutableMapOf())");
        LIZLLL = mapSynchronizedMap2;
    }

    public static void LIZ(Application application) {
        MonitorBusinessServiceImpl.LIZ().LJJJ(AFLambdaS385S0000000_27.get$arr$(14));
        application.registerActivityLifecycleCallbacks(C1249090iV6.LIZIZ);
        ReasonablePermissionUtil.LIZ.getValue();
        LIZ = true;
    }
}
