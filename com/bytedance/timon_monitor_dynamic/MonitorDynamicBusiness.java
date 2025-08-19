package com.bytedance.timon_monitor_dynamic;

import X.C1245810iPo;
import X.C1245820iPp;
import X.C1245830iPq;
import X.C1245840iPr;
import com.bytedance.timon_monitor_api.IMonitorDynamicBusiness;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public final class MonitorDynamicBusiness implements IMonitorDynamicBusiness {
    public static volatile MonitorDynamicBusiness LJ;
    public final List<Function1<TimonPipeline, Unit>> LIZ = new ArrayList();
    public final List<Function1<TimonPipeline, Unit>> LIZIZ = new ArrayList();
    public final List<Function1<TimonPipeline, Unit>> LIZJ = new ArrayList();
    public final List<Function1<TimonPipeline, Unit>> LIZLLL = new ArrayList();

    public static MonitorDynamicBusiness LJIIJJI() {
        if (LJ == null) {
            synchronized (MonitorDynamicBusiness.class) {
                if (LJ == null) {
                    LJ = new MonitorDynamicBusiness();
                }
            }
        }
        return LJ;
    }

    public static IMonitorDynamicBusiness LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMonitorDynamicBusiness.class, false);
        if (serviceFromMap != null) {
            return (IMonitorDynamicBusiness) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorDynamicBusiness
    public final void LJIILLIIL() {
        synchronized (this.LIZJ) {
            for (Function1<TimonPipeline, Unit> function1 : this.LIZJ) {
                if (function1 != null) {
                    function1.invoke(C1245840iPr.LIZ);
                }
            }
            ((ArrayList) this.LIZJ).clear();
        }
        synchronized (this.LIZLLL) {
            for (Function1<TimonPipeline, Unit> function12 : this.LIZLLL) {
                if (function12 != null) {
                    function12.invoke(C1245830iPq.LIZ);
                }
            }
            ((ArrayList) this.LIZLLL).clear();
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorDynamicBusiness
    public final void LJJII() {
        synchronized (this.LIZ) {
            for (Function1<TimonPipeline, Unit> function1 : this.LIZ) {
                if (function1 != null) {
                    function1.invoke(C1245820iPp.LIZ);
                }
            }
            ((ArrayList) this.LIZ).clear();
        }
        synchronized (this.LIZIZ) {
            for (Function1<TimonPipeline, Unit> function12 : this.LIZIZ) {
                if (function12 != null) {
                    function12.invoke(C1245810iPo.LIZ);
                }
            }
            ((ArrayList) this.LIZIZ).clear();
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorDynamicBusiness
    public final void LJFF(Function1<? super TimonPipeline, Unit> function1) {
        synchronized (this.LIZJ) {
            ((ArrayList) this.LIZJ).add(function1);
        }
    }

    @Override // com.bytedance.timon_monitor_api.IMonitorDynamicBusiness
    public final void LJJIII(Function1<? super TimonPipeline, Unit> function1) {
        synchronized (this.LIZ) {
            ((ArrayList) this.LIZ).add(function1);
        }
    }
}
