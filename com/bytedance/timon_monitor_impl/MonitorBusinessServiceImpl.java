package com.bytedance.timon_monitor_impl;

import X.C1243720iMR;
import X.C1244800iOB;
import X.C1244820iOD;
import X.C1245800iPn;
import X.C833420Wfx;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission_keeper.timon_system.PermissionStatusSystem;
import com.bytedance.timon_monitor_api.IMonitorBusinessService;
import com.bytedance.timon_monitor_impl.pipeline.AsyncReportPipeline;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MonitorBusinessServiceImpl implements IMonitorBusinessService {
    public static volatile MonitorBusinessServiceImpl LIZJ;
    public final List<Function1<TimonPipeline, Unit>> LIZ = new ArrayList();
    public final List<Function1<TimonPipeline, Unit>> LIZIZ = new ArrayList();

    public static MonitorBusinessServiceImpl LJIIJJI() {
        if (LIZJ == null) {
            synchronized (MonitorBusinessServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new MonitorBusinessServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static IMonitorBusinessService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMonitorBusinessService.class, false);
        if (serviceFromMap != null) {
            return (IMonitorBusinessService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorBusinessService
    public final void LJIL() throws JSONException {
        int iIntValue;
        if (!C1244820iOD.LIZJ) {
            C1244800iOB c1244800iOBLIZIZ = C1244820iOD.LIZIZ();
            String strOptString = null;
            C1244820iOD.LIZIZ = null;
            C1244820iOD.LIZ.clear();
            if (c1244800iOBLIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("There is local report data when cold launch, report it first, localReportData=");
                JSONObject jSONObject = c1244800iOBLIZIZ.LIZIZ;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("id");
                }
                sb.append(strOptString);
                C1243720iMR.LJ("PermissionAppLog", StringBuilderCache.release(sb));
                TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                JSONObject jSONObject2 = c1244800iOBLIZIZ.LIZIZ;
                boolean z = c1244800iOBLIZIZ.LIZJ;
                Map<String, String> map = c1244800iOBLIZIZ.LIZLLL;
                Integer num = c1244800iOBLIZIZ.LJ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                String str = c1244800iOBLIZIZ.LJFF;
                if (str == null) {
                    str = "";
                }
                tMDataCollector.reportAppLog("timon_privacy_action_data_log", jSONObject2, z, map, false, iIntValue, str);
            }
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorBusinessService
    public final void execute() {
        synchronized (this.LIZ) {
            for (Function1<TimonPipeline, Unit> function1 : this.LIZ) {
                if (function1 != null) {
                    function1.invoke(C1245800iPn.LIZ);
                }
            }
            ((ArrayList) this.LIZ).clear();
        }
        synchronized (this.LIZIZ) {
            for (Function1<TimonPipeline, Unit> function12 : this.LIZIZ) {
                if (function12 != null) {
                    function12.invoke(AsyncReportPipeline.LIZIZ);
                }
            }
            ((ArrayList) this.LIZIZ).clear();
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorBusinessService
    public final void LJIIL(boolean z) {
        AsyncReportPipeline.LIZIZ.getClass();
        AsyncReportPipeline.LIZ = z;
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorBusinessService
    public final void LJIJI(Function1<? super TimonPipeline, Unit> function1) {
        synchronized (this.LIZIZ) {
            ((ArrayList) this.LIZIZ).add(function1);
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorBusinessService
    public final void LJJJ(Function1<? super TimonPipeline, Unit> function1) {
        synchronized (this.LIZ) {
            ((ArrayList) this.LIZ).add(function1);
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorBusinessService
    public final void LJJJI(PermissionStatusSystem permissionStatusSystem, boolean z) {
        synchronized (C833420Wfx.LIZJ) {
            C833420Wfx.LIZ(permissionStatusSystem, z);
        }
    }
}
