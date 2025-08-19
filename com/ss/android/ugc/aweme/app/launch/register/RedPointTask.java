package com.ss.android.ugc.aweme.app.launch.register;

import X.AbstractC1021500ca1;
import X.C1021670caI;
import X.C1021780caT;
import X.C1233220i5V;
import X.C1D5T;
import X.C2248621Csz;
import Y.AObjectS525S0100000_48;
import android.content.Context;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class RedPointTask implements LegoTask {
    public static volatile boolean b = true;
    public final boolean a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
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
        if (b) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.BACKGROUND;
    }

    public final void LIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        AbstractC1021500ca1 abstractC1021500ca1;
        if (b) {
            b = false;
        }
        if (ConnectWsExperiment.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        int i = 4;
        if (!z) {
            CrashlyticsWrapper.log(4, "ws", "connectWsFromRedPointTask return cause experiment");
        } else if (C1D5T.LIZ) {
            C1D5T.LIZ = false;
            CrashlyticsWrapper.log(4, "ws", "connectWsFromRedPointTask return cause isFirstConnectWsFromRedPointTask");
        } else {
            if (ConnectWsExperiment.LIZ() != 2 && ConnectWsExperiment.LIZ() != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_background", AppMonitor.INSTANCE.isAppBackground());
            jSONObject.put("experiment_group", ConnectWsExperiment.LIZ());
            if (ConnectWsExperiment.LIZ() == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                C1D5T.LIZ("RedPointTask", z2);
                TerminalMonitor.monitorStatusRate("aweme_long_connection_on_resume", 1, jSONObject);
                MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 2, null);
            } else if (!WsServiceManager.INSTANCE.getWsMessageService().isConnected()) {
                C1D5T.LIZ("RedPointTask", z2);
                TerminalMonitor.monitorStatusRate("aweme_long_connection_on_resume", 1, jSONObject);
                MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 3, null);
            } else {
                TerminalMonitor.monitorStatusRate("aweme_long_connection_on_resume", 0, jSONObject);
            }
        }
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.app.launch.register.RedPointTask.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        if (this.a) {
            i = 5;
        }
        NoticeManager.LJIIIZ(bDNetworkTagContextProviderAdapter, true, i);
        if (MsgReachFrameConfigAB.LIZ()) {
            C2248621Csz c2248621Csz = IMsgReachService.l1;
            if (this.a) {
                abstractC1021500ca1 = C1021780caT.LIZJ;
            } else {
                abstractC1021500ca1 = C1021670caI.LIZJ;
            }
            c2248621Csz.LJIIJ(abstractC1021500ca1, null);
        }
    }

    public RedPointTask(boolean z) {
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZIZ("enable_tab_redpoint_degrade", new AObjectS525S0100000_48(this, 0));
        } else {
            C1233220i5V.LIZIZ("enable_tab_redpoint_degrade", new AObjectS525S0100000_48(this, 1));
        }
    }
}
