package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.C1103190ehm;
import X.C1106400emx;
import X.C1FQA;
import X.C2310611FPs;
import X.InterfaceC1102410egW;
import X.InterfaceC1104090ejE;
import X.InterfaceC1106390emw;
import X.InterfaceC784100Uib;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantTaskFloatManager implements InterfaceC1104090ejE {
    public static final C1106400emx Companion = new Object() { // from class: X.0emx
    };
    public static Double sProcess;

    private final double getProcess(long j, long j2) {
        if (j2 != 0) {
            return (j2 - j) / j2;
        }
        return 0.0d;
    }

    @Override // X.InterfaceC1104090ejE
    public void onTriggerDateUpdate(Object obj) {
    }

    @Override // X.InterfaceC1104090ejE
    public void onEnterScene() {
        ALog.i("PendantTaskFloatManager", "onEnterScene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onExitScene() {
        ALog.i("PendantTaskFloatManager", "onExitScene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onFinish() {
        ALog.i("PendantTaskFloatManager", "onFinish");
    }

    public final InterfaceC1106390emw getIPendantVideoTaskManager() {
        C1FQA lastFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (!(lastFissionFeedPendantManager instanceof InterfaceC1106390emw)) {
            return null;
        }
        return (InterfaceC1106390emw) lastFissionFeedPendantManager;
    }

    @Override // X.InterfaceC1104090ejE
    public void onPause() {
        ALog.i("PendantTaskFloatManager", "onPause");
        InterfaceC1106390emw iPendantVideoTaskManager = getIPendantVideoTaskManager();
        if (iPendantVideoTaskManager != null) {
            iPendantVideoTaskManager.LJJI();
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause -> pendantManager = ");
        sb.append(getIPendantVideoTaskManager());
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1104090ejE
    public void onStart() {
        ALog.i("PendantTaskFloatManager", "onStart");
        InterfaceC1106390emw iPendantVideoTaskManager = getIPendantVideoTaskManager();
        if (iPendantVideoTaskManager != null) {
            iPendantVideoTaskManager.LJIILL();
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart -> pendantManager = ");
        sb.append(getIPendantVideoTaskManager());
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1104090ejE
    public void onCreate(final InterfaceC1102410egW task) {
        InterfaceC1106390emw iPendantVideoTaskManager;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(task, "task");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("PendantTaskFloatManager", "PendantTaskFloatManager -> onCreate");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantTaskFloatManager -> onCreate: pendantManager = ");
        sb.append(getIPendantVideoTaskManager());
        campaignLogger.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            ((C1103190ehm) ViewModelProviders.of(fragmentActivity).get(C1103190ehm.class)).a.postValue(task);
            campaignLogger.i("PendantTaskFloatManager", "PendantTaskFloatManager -> activity不为空");
        } else {
            campaignLogger.i("PendantTaskFloatManager", "PendantTaskFloatManager -> activity为空");
        }
        InterfaceC1106390emw iPendantVideoTaskManager2 = getIPendantVideoTaskManager();
        if ((iPendantVideoTaskManager2 != null && iPendantVideoTaskManager2.LJIJJ()) || (iPendantVideoTaskManager = getIPendantVideoTaskManager()) == null || !iPendantVideoTaskManager.LJJIII()) {
            campaignLogger.d("PendantTaskFloatManager", "PendantTaskFloatManager -> create task stop: is time limited state or shouldTiming == false");
            TaskServiceImpl.LJJII().LJIL(task);
        }
        TaskServiceImpl.LJJII().LJIIJJI(task, new InterfaceC784100Uib() { // from class: X.0efu
            @Override // X.InterfaceC784100Uib
            public final void LIZ(ITask.State originState, ITask.State destState) {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(destState, "destState");
                int i = C1101730efQ.LIZ[destState.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        CampaignLogger.INSTANCE.d("PendantTaskFloatManager", "task finish");
                        InterfaceC1106390emw iPendantVideoTaskManager3 = this.getIPendantVideoTaskManager();
                        if (iPendantVideoTaskManager3 != null) {
                            iPendantVideoTaskManager3.LJIIJJI(task);
                        }
                        this.monitorTaskState("pendant_task_finish", 0, task);
                        TaskServiceImpl.LJJII().LJIJI(task, this);
                        return;
                    }
                    return;
                }
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PendantTaskFloatManager -> task 状态异常");
                sb2.append(task.LJII().LIZJ());
                sb2.append(' ');
                campaignLogger2.d("PendantTaskFloatManager", StringBuilderCache.release(sb2));
                this.monitorTaskState("start_pendant_watch_video_task", 2, task);
                TaskServiceImpl.LJJII().LJIJI(task, this);
                campaignLogger2.d("PendantTaskFloatManager", "PendantTaskFloatManager -> 设置为正常状态 ");
                InterfaceC1106390emw iPendantVideoTaskManager4 = this.getIPendantVideoTaskManager();
                if (iPendantVideoTaskManager4 == null) {
                    return;
                }
                iPendantVideoTaskManager4.LJIIZILJ();
            }
        });
        long jLongValue = 0;
        if (task.LJIIIIZZ() > 0) {
            campaignLogger.d("PendantTaskFloatManager", "resume task from cache by code start, task.mLeftTimeUtilFinishMs = " + task.LJIIIIZZ());
            long jLJIIIIZZ = task.LJIIIIZZ();
            Long lLIZJ = task.LIZLLL().LIZJ();
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            }
            onUpdateProgress(jLJIIIIZZ, jLongValue * 1000);
            monitorTaskState("pendant_task_resumed", 0, task);
        }
        InterfaceC1106390emw iPendantVideoTaskManager3 = getIPendantVideoTaskManager();
        if (iPendantVideoTaskManager3 != null) {
            iPendantVideoTaskManager3.LJIJ(task);
        }
    }

    @Override // X.InterfaceC1104090ejE
    public void onUpdateProgress(long j, long j2) {
        double dDoubleValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateProgress passTime:");
        sb.append(j);
        sb.append(",total:");
        sb.append(j2);
        sb.append(", pendantManager = ");
        sb.append(getIPendantVideoTaskManager());
        ALog.i("PendantTaskFloatManager", StringBuilderCache.release(sb));
        sProcess = Double.valueOf(getProcess(j, j2));
        if (getIPendantVideoTaskManager() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUpdateProgress: getIPendantVideoTaskManager invoke: pendantManager = ");
            sb2.append(getIPendantVideoTaskManager());
            ALog.i("PendantTaskFloatManager", StringBuilderCache.release(sb2));
        }
        InterfaceC1106390emw iPendantVideoTaskManager = getIPendantVideoTaskManager();
        if (iPendantVideoTaskManager != null) {
            Double d = sProcess;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            iPendantVideoTaskManager.LJJIFFI(dDoubleValue);
        }
    }

    public final void monitorTaskState(String str, int i, InterfaceC1102410egW interfaceC1102410egW) {
        Object obj;
        Integer numValueOf;
        LinkedTreeMap linkedTreeMap;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strLIZLLL = interfaceC1102410egW.LJII().LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            linkedHashMap.put("activity_id", strLIZLLL);
            linkedHashMap.put("key", interfaceC1102410egW.LJII().LJIIIIZZ());
            Object objLJII = interfaceC1102410egW.LJII().LJII();
            FragmentActivity fragmentActivity = null;
            if (!(objLJII instanceof LinkedTreeMap) || (linkedTreeMap = (LinkedTreeMap) objLJII) == null || (obj = linkedTreeMap.get("duration_s")) == null) {
                obj = -1;
            }
            linkedHashMap.put("duration", obj);
            InterfaceC1106390emw iPendantVideoTaskManager = getIPendantVideoTaskManager();
            if (iPendantVideoTaskManager != null) {
                numValueOf = Integer.valueOf(iPendantVideoTaskManager.LJII());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("index", numValueOf);
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) currentActivity;
            }
            C2310611FPs.LIZ(fragmentActivity, i, str, linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.man.pen10", "motasta1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
