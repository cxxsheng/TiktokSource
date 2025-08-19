package com.bytedance.api_control;

import X.C1243810iMa;
import X.C1243830iMc;
import X.C5780027b;
import android.os.SystemClock;
import com.bytedance.api_control.api.IApiControlBusinessService;
import com.bytedance.api_control.impl.ApiControlPerfMonitor;
import com.bytedance.api_control.impl.BpeaInterceptorImpl;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ApiControlCenter implements IApiControlBusinessService {
    public static volatile ApiControlCenter LIZ;

    public static ApiControlCenter LIZ() {
        if (LIZ == null) {
            synchronized (ApiControlCenter.class) {
                if (LIZ == null) {
                    LIZ = new ApiControlCenter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.api_control.api.IApiControlBusinessService
    public final void init(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z) {
            C1243830iMc.LIZ.add(new ApiControlPerfMonitor());
            return;
        }
        C1243810iMa.LIZ = true;
        C5780027b.LIZ = true;
        C1243830iMc.LIZ.add(new BpeaInterceptorImpl());
        if (TMEnv.LJIILJJIL) {
            MonitorBusinessServiceImpl.LIZ().LJJJ(AFLambdaS378S0000000_20.get$arr$(25));
        } else {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(9));
        }
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        AppLogReportUtil.LJ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
