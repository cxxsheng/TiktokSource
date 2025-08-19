package com.ss.android.ugc.aweme.lancet;

import X.C0H72;
import X.C0HSV;
import X.C13U1;
import X.C20135213jf;
import X.C20160113ng;
import Y.ACallableS397S0100000_10;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.PlayFlowExperiment;
import com.ss.android.ugc.aweme.lancet.PlayFlowLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PlayFlowLancet {

    /* loaded from: classes36.dex */
    public static class PlayFlowTask implements LegoTask {
        public static long totalBytesStart;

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
        public int targetProcess() {
            return 1;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public WorkType type() {
            return WorkType.BACKGROUND;
        }

        public static /* synthetic */ Object lambda$run$0() {
            totalBytesStart = C0HSV.LIZIZ(Process.myUid()) + C0HSV.LIZ(Process.myUid());
            return null;
        }

        public static void lambda$run$3() {
            final C20135213jf c20135213jfLIZ = C20135213jf.LIZ();
            c20135213jfLIZ.getClass();
            LivePlayer.playerService().registerPlayerEventObserver(new ILivePlayerEventObserver() { // from class: X.13jl
                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void LIZIZ(State state) {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void LIZLLL(LivePlayerClient livePlayerClient) {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void onRelease() {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void onStallEnd() {
                    InterfaceC20135413jh interfaceC20135413jh = c20135213jfLIZ.a;
                    if (interfaceC20135413jh != null) {
                        C20135513ji c20135513ji = (C20135513ji) interfaceC20135413jh;
                        if (C19576411bj.LIZ != 0) {
                            c20135513ji.LIZJ();
                        }
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void onStallStart() {
                    InterfaceC20135413jh interfaceC20135413jh = c20135213jfLIZ.a;
                    if (interfaceC20135413jh != null) {
                        C20135513ji c20135513ji = (C20135513ji) interfaceC20135413jh;
                        if (C19576411bj.LIZ != 0) {
                            c20135513ji.LIZ(false);
                        }
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
                public final void LIZJ(ILivePlayerClient iLivePlayerClient) {
                    iLivePlayerClient.getEventHub().getPlayMonitorLog().observe(iLivePlayerClient.getLifecycleOwner(), new Observer() { // from class: X.0Gzc
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            Task.callInBackground(new ACallableS397S0100000_10((JSONObject) obj, 18));
                        }
                    });
                }
            });
        }

        public static Object lambda$run$2(Task task) {
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
            if (C20160113ng.a == null) {
                synchronized (C20160113ng.class) {
                    if (C20160113ng.a == null) {
                        C20160113ng.a = new C20160113ng();
                    }
                }
            }
            iVideoPreloadManagerLIZ.LJJIJLIJ(C20160113ng.a);
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public void run(Context context) {
            final String str;
            if (ABManager.getInstance().getIntValue(true, "gecko_opt_flow_report", 31744, 1) == 1) {
                Task.call(new Callable() { // from class: X.13ni
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return PlayFlowLancet.PlayFlowTask.lambda$run$0();
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
            if (C0H72.LIZLLL()) {
                str = "app_boot_flow_monitor_new_user";
            } else if (C0H72.LJ()) {
                str = "app_boot_flow_monitor_overlay_user";
            } else {
                str = "app_boot_flow_monitor_normal_user";
            }
            PlayFlowLancet.startTrafficStats(str, true);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PlayFlowLancet$PlayFlowTask_run");
            transmitHandler.postDelayed(new Runnable() { // from class: X.13nj
                @Override // java.lang.Runnable
                public final void run() {
                    PlayFlowLancet.stopTrafficStats(str);
                }
            }, 600000L);
            if (((Boolean) PlayFlowExperiment.LIZ.getValue()).booleanValue()) {
                Task.delay(40000L).continueWith(new Continuation() { // from class: X.13nh
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        return PlayFlowLancet.PlayFlowTask.lambda$run$2(task);
                    }
                }, Task.BACKGROUND_EXECUTOR);
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "PlayFlowLancet$PlayFlowTask_run");
                transmitHandler2.postDelayed(new Runnable() { // from class: X.13nk
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayFlowLancet.PlayFlowTask.lambda$run$3();
                    }
                }, 40000L);
            }
        }
    }

    public static boolean isOpen() {
        if (ABManager.getInstance().getBooleanValue(true, "flow_monitor_ab", 31744, true)) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.getChannel().equals("douyin_outer_test") || appContextManager.getChannel().startsWith("gray_") || appContextManager.getChannel().equals("local_test") || appContextManager.getChannel().equals("debug")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void startTrafficStats(String str) {
        ApmAgent.startTrafficStats(str);
    }

    public static void stopTrafficStats(String str) {
        ApmAgent.stopTrafficStats(str);
    }

    public static String getSourceId(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Uri.parse(str).buildUpon().clearQuery().toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.pla52", "gsoid", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static void startTrafficStats(String str, boolean z) {
        ApmAgent.startTrafficStats(str, z);
        if ("app_boot_flow_monitor_new_user".equals(str)) {
            ApmAgent.addPerfTag("app_boot_new_user", "true");
        } else {
            ApmAgent.addPerfTag("app_boot_new_user", "false");
        }
    }
}
