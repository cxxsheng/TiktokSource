package com.ss.android.ugc.aweme.legoImp.task;

import X.AbstractC1110330etI;
import X.C1109870esY;
import X.C1109940esf;
import X.C1110210et6;
import X.C1110630etm;
import X.C1110760etz;
import X.C1111610evM;
import android.content.Context;
import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.pitaya.DesktopGuidePitayaMessageHandler;
import com.bytedance.android.ug.legacy.pitaya.SceneStrategyConfigProviderServiceImpl;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;

/* loaded from: classes19.dex */
public final class UGDesktopAppLauncherOptTask implements LegoTask {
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
        return 1;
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
    public final void run(Context context) {
        if (context == null) {
            return;
        }
        C1109870esY c1109870esY = C1109870esY.LIZ;
        boolean zBooleanValue = ((Boolean) LaunchConfigTaskOptExperiment.LJIIJ.getValue()).booleanValue();
        synchronized (c1109870esY) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.ex.des26", "isact2", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!SettingsManager.getInstance().getBooleanValue("ug_desktop_app_init_setting", true)) {
                ALog.e("DesktopAppInitHelper", "initDesktopAppTask: DesktopAppInitSettings is false,can't init!");
            } else {
                ALog.i("DesktopAppInitHelper", "initDesktopAppTask() called");
                if (C1109870esY.LIZLLL) {
                    ALog.e("DesktopAppInitHelper", "double call register!");
                } else {
                    if (!zBooleanValue) {
                        List<AbstractC1110330etI> listLIZ = new SceneStrategyConfigProviderServiceImpl().LIZ();
                        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                        new SceneStrategyConfigProviderServiceImpl();
                        C1110760etz c1110760etz = new C1110760etz();
                        new SceneStrategyConfigProviderServiceImpl();
                        C1110210et6 c1110210et6 = new C1110210et6();
                        new SceneStrategyConfigProviderServiceImpl();
                        desktopAppManager.LJIIL(c1110760etz, listLIZ, c1110210et6, new C1110630etm());
                        C1111610evM.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    } else {
                        DesktopAppManager.INSTANCE.getClass();
                        DesktopAppManager.LJIIIZ = true;
                        C1111610evM.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    }
                    IPitayaCore core = PitayaCoreFactory.getCore(C1109870esY.LIZJ);
                    core.registerMessageHandler("ug_desktop_guide", new DesktopGuidePitayaMessageHandler("ug_desktop_guide"));
                    core.registerMessageHandler("ug_guide_base_construction", new DesktopGuidePitayaMessageHandler("ug_guide_base_construction"));
                    int i = C1109940esf.LIZ;
                    EventCenter.registerJsEventSubscriber("requestDesktopAppInstall", new JsEventSubscriber() { // from class: X.0esc
                        /* JADX WARN: Removed duplicated region for block: B:11:0x003c A[PHI: r6
                          0x003c: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:10:0x003a, B:8:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:13:0x0044 A[PHI: r6
                          0x0044: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:10:0x003a, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r14) {
                            /*
                                r13 = this;
                                java.lang.String r0 = "jsEvent"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                                java.lang.String r1 = r14.getEventName()
                                java.lang.String r0 = "requestDesktopAppInstall"
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 != 0) goto L12
                                return
                            L12:
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "receiverDesktopAppInstallEvent, jsEvent is "
                                r1.append(r0)
                                r1.append(r14)
                                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                java.lang.String r0 = "DesktopTaskEventManager"
                                com.ss.android.agilelogger.ALog.i(r0, r1)
                                com.bytedance.ies.xbridge.XReadableMap r2 = r14.getParams()
                                com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r5 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData
                                java.lang.String r1 = ""
                                if (r2 == 0) goto L39
                                java.lang.String r0 = "scene_name"
                                java.lang.String r6 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                                if (r6 != 0) goto L3c
                            L39:
                                r6 = r1
                                if (r2 == 0) goto L44
                            L3c:
                                java.lang.String r0 = "enter_from"
                                java.lang.String r7 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                                if (r7 != 0) goto L45
                            L44:
                                r7 = r1
                            L45:
                                java.lang.String r1 = "none_guide"
                                if (r2 == 0) goto L51
                                java.lang.String r0 = "guide_style_type"
                                java.lang.String r8 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                                if (r8 != 0) goto L52
                            L51:
                                r8 = r1
                            L52:
                                java.lang.String r1 = "passAll"
                                if (r2 == 0) goto L5e
                                java.lang.String r0 = "pass_control_level"
                                java.lang.String r9 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                                if (r9 != 0) goto L5f
                            L5e:
                                r9 = r1
                            L5f:
                                java.lang.String r1 = "1"
                                if (r2 == 0) goto L6b
                                java.lang.String r0 = "need_loading"
                                java.lang.String r10 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                                if (r10 != 0) goto L6c
                            L6b:
                                r10 = r1
                            L6c:
                                if (r2 == 0) goto Lcf
                                java.lang.String r0 = "extra_params"
                                com.bytedance.ies.xbridge.XReadableMap r0 = r2.getMap(r0)
                                if (r0 == 0) goto Lcf
                                java.util.Map r0 = r0.toMap()
                                if (r0 == 0) goto Lcf
                                org.json.JSONObject r12 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r0)
                            L80:
                                java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "Default_"
                                r3.append(r0)
                                com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
                                java.lang.String r0 = r0.tryGetDeviceId()
                                if (r0 != 0) goto L93
                                java.lang.String r0 = "empty"
                            L93:
                                r3.append(r0)
                                r0 = 95
                                r3.append(r0)
                                long r0 = java.lang.System.currentTimeMillis()
                                r3.append(r0)
                                java.lang.String r11 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                                r4 = 0
                                if (r2 == 0) goto Lb2
                                java.lang.String r0 = "need_frequency"
                                boolean r4 = com.bytedance.ies.xbridge.XCollectionsKt.optBoolean(r2, r0, r4)
                            Lb2:
                                int r0 = X.C1109940esf.LIZ
                                com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService r3 = com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl.LJIIZILJ()
                                java.lang.String r2 = r5.LIZ
                                java.lang.String r1 = r5.getEnterFrom()
                                X.0esd r0 = new X.0esd
                                r0.<init>(r5)
                                r3.LJIILIIL(r2, r1, r0)
                                com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager r0 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.INSTANCE
                                r0.getClass()
                                com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LJIIZILJ(r4, r5)
                                return
                            Lcf:
                                r12 = 0
                                goto L80
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1109910esc.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
                        }
                    });
                    C1109870esY.LIZLLL = true;
                }
            }
        }
        DeepLinkServiceImpl.LIZ().initValuableLaunchMonitor();
        TimingManagerServiceImpl.LJI().init();
        LowMauUserOptServiceImpl.LJIIIIZZ().LJI();
    }
}
