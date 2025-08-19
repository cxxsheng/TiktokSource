package com.ss.android.ugc.aweme.plugin.autodownload.v2.control;

import X.AbstractC2318991FjC;
import X.AbstractC2319571Fk8;
import X.C2319001FjD;
import X.C2319611FkC;
import X.C2319621FkD;
import X.C2319631FkE;
import X.C2320111Fl0;
import X.C458010Hqu;
import X.C781702ui;
import X.InterfaceC2318981FjB;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PluginPreInstall implements LegoTask {
    public final InterfaceC2318981FjB<AbstractC2319571Fk8> a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        return -10000;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public PluginPreInstall() {
        PluginTraceService.TraceRecorder traceRecorder = (PluginTraceService.TraceRecorder) AbstractC2318991FjC.LIZIZ(new C2319001FjD("PluginPreInstall"));
        traceRecorder.LIZIZ(new C2319621FkD(), false);
        this.a = traceRecorder;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        this.a.LIZIZ(new C2319631FkE(), false);
        List<Plugin> listLJI = C458010Hqu.LIZIZ().LJI();
        Intrinsics.checkNotNullExpressionValue(listLJI, "listPluginConfigs(...)");
        Iterator it = ((ArrayList) listLJI).iterator();
        while (it.hasNext()) {
            Plugin plugin = (Plugin) it.next();
            if (plugin.LJIILLIIL() && !plugin.LJIILL()) {
                PluginStateRegistry pluginStateRegistry = PluginStateRegistry.LIZ;
                InterfaceC2318981FjB<AbstractC2319571Fk8> interfaceC2318981FjB = this.a;
                String mPackageName = plugin.a;
                Intrinsics.checkNotNullExpressionValue(mPackageName, "mPackageName");
                PluginStateRegistry.LIZLLL(interfaceC2318981FjB, mPackageName, PluginStateRegistry.Phase.INSTALL, false);
                String str = plugin.a;
                C2320111Fl0.LJ().getClass();
                C2320111Fl0.LIZJ(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start preinstall internal plugin ");
                sb.append(plugin.a);
                PluginLogger.LIZLLL("plugin/preinstall", StringBuilderCache.release(sb));
                IPluginInternalExperiment.LIZ.getClass();
                C781702ui.LIZ().LIZJ();
            }
        }
        this.a.LIZIZ(new C2319611FkC(), false);
    }
}
