package com.bytedance.timon_monitor_dynamic;

import X.C1243510iM6;
import X.C1244880iOJ;
import X.C1245670iPa;
import X.C1245810iPo;
import X.C1245820iPp;
import X.C1245830iPq;
import X.C1245840iPr;
import X.C1246070iQE;
import X.C1246820iRR;
import X.C1246890iRY;
import X.C833420Wfx;
import X.C833450Wg0;
import android.app.Application;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon_monitor_impl.pipeline.ApmReportSystem;
import com.bytedance.timon_monitor_impl.pipeline.DelayActionSystem;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public final class MonitorDynamicLifecycle implements ITMLifecycleService {
    public static volatile MonitorDynamicLifecycle LIZ;

    public static MonitorDynamicLifecycle LIZIZ() {
        if (LIZ == null) {
            synchronized (MonitorDynamicLifecycle.class) {
                if (LIZ == null) {
                    LIZ = new MonitorDynamicLifecycle();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "monitor_dynamic";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return C833450Wg0.LIZ(this);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        C1246070iQE.LIZJ.LIZ();
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        C1246070iQE.LIZJ.LIZ();
        if (!C1246070iQE.LIZ.LIZ()) {
            return;
        }
        C1245820iPp c1245820iPp = C1245820iPp.LIZ;
        TimonPipeline.addSystem$default((TimonPipeline) c1245820iPp, CollectionsKt__CollectionsKt.listOf((Object[]) new TimonSystem[]{C833420Wfx.LIZJ, new DelayActionSystem()}), (String) null, false, (Function0) null, 14, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) c1245820iPp, (TimonSystem) new C1246890iRY(), "FastPassSystem", false, (Function0) null, 12, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) c1245820iPp, (TimonSystem) new C1246820iRR(), "ShieldFilter", false, (Function0) null, 12, (Object) null);
        TimonPipeline.addSystem$default((TimonPipeline) c1245820iPp, (TimonSystem) new C1245670iPa(), "MakePrivacyEvent", false, (Function0) null, 12, (Object) null);
        C1245810iPo c1245810iPo = C1245810iPo.LIZ;
        TimonPipeline.addSystem$default((TimonPipeline) c1245820iPp, (TimonSystem) c1245810iPo, "SamplerSystem", false, (Function0) null, 12, (Object) null);
        MonitorDynamicBusiness.LIZ().LJJII();
        c1245820iPp.markInitialed();
        TimonPipeline.addSystem$default((TimonPipeline) c1245810iPo, (TimonSystem) new C1244880iOJ(application), (String) null, false, (Function0) null, 14, (Object) null);
        c1245810iPo.markInitialed();
        C1245840iPr c1245840iPr = C1245840iPr.LIZ;
        TimonPipeline.addSystem$default((TimonPipeline) c1245840iPr, (TimonSystem) new ApmReportSystem(), (String) null, false, (Function0) null, 14, (Object) null);
        MonitorDynamicBusiness.LIZ().LJIILLIIL();
        c1245840iPr.markInitialed();
        C1245830iPq.LIZ.markInitialed();
    }
}
