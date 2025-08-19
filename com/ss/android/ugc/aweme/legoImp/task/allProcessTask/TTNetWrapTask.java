package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C439990H7a;
import X.C818680VxH;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.experiment.NetworkInitOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.net.NetworkInitTask;
import com.ss.android.ugc.aweme.net.preload.TTnetSoPreloadTask;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class TTNetWrapTask implements LegoTask {
    public static volatile boolean a;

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
    public final int targetProcess() {
        return 233832447;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String curProcessName;
        T tCallInBackground;
        if (!a) {
            synchronized (TTNetWrapTask.class) {
                if (!a) {
                    if (C439990H7a.LIZJ(context)) {
                        C818680VxH.LIZ();
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        if ((((Number) NetworkInitOpt.LIZ.getValue()).intValue() & 4) > 0) {
                            tCallInBackground = Task.callInBackground(new ACallableS414S0100000_27(context, 23));
                        } else {
                            TTWebViewLegoTask.LIZJ(context);
                            tCallInBackground = Unit.INSTANCE;
                        }
                        callResult.value = tCallInBackground;
                    }
                    callScope.getCallResult();
                    if (context == null || (curProcessName = ToolUtils.getCurProcessName(context)) == null || (!StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":sandboxed_process", false, 2, (Object) null))) {
                        Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitPreloadCronet$preloadCronetSo$1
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
                            public final String key() {
                                return "InitPreloadCronet.LegoTask1";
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
                                return WorkType.BACKGROUND;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                            public final void run(Context context2) {
                                SystemClock.uptimeMillis();
                                if (CronetDepeendAdapter.LJFF()) {
                                    try {
                                        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                                        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
                                            iPluginServiceCreateIPluginServicebyMonsterPlugin.loadLibrary("com.bytedance.aweme.cronet.plugin", "sscronet");
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.all4.InitPreloadCronet$preloadCronetSo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                } else {
                                    TTnetSoPreloadTask.LIZ("sscronet");
                                }
                                SystemClock.uptimeMillis();
                            }
                        });
                        new NetworkInitTask().run();
                    }
                    a = true;
                }
            }
        }
    }
}
