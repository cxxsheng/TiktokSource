package com.bytedance.android.shopping.orderlist.common.monitor.error;

import X.InterfaceC359500DwP;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonErrorMonitorKt {
    public static final void LJ(Function0<Unit> block) throws Exception {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.mon.er.ord18", "ordrusaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (!ECAppInfoService.INSTANCE.isLocalTest()) {
                ECExceptionMonitor.ensureNotReachHere(e);
                return;
            }
            throw e;
        }
    }

    public static final <T> T LIZLLL(T t2, Function0<? extends T> block) throws Exception {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            t2 = block.invoke();
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.mon.er.ord18", "ordrusaf1", "java/lang/Exception", ProfileManager.VERSION);
            if (!ECAppInfoService.INSTANCE.isLocalTest()) {
                ECExceptionMonitor.ensureNotReachHere(e);
                return t2;
            }
            throw e;
        }
    }

    public static final void LIZJ(InterfaceC359500DwP interfaceC359500DwP, String errorTag, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        Intrinsics.checkNotNullParameter(task, "task");
        OrderCommonErrorUtils.LIZIZ(interfaceC359500DwP, errorTag, task, AFLambdaS303S0000000_7.get$arr$(485));
    }

    public static final void LIZ(InterfaceC359500DwP interfaceC359500DwP, String str, String str2, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        OrderCommonErrorUtils.LIZ(interfaceC359500DwP, str, str2, params);
    }
}
