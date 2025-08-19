package com.ss.android.ugc.aweme.frontier.ws.task;

import X.C0VYM;
import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WebSocketTask implements LegoTask {
    public static final Companion Companion = new Companion();
    public static volatile boolean isConnected;

    public static final class Companion {
    }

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
        if (WsConnectCostOpAb.INSTANCE.enableTaskWorkTypeBackground()) {
            return WorkType.BACKGROUND;
        }
        return WorkType.BOOT_FINISH;
    }

    private final void finishDelay() {
        try {
            WsServiceManager.INSTANCE.getWsChannelBridgeService().finishDelay();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.ta.web70", "fin1del1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void connectWS() {
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
        String strTryGetInstallId = deviceidManager.tryGetInstallId();
        if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0 && strTryGetInstallId != null && strTryGetInstallId.length() != 0) {
            WsServiceManager.INSTANCE.getWsMessageService().connectMessageWS("WebSocketTask");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deviceId:");
        sb.append(strTryGetDeviceId);
        sb.append(" or iid:");
        sb.append(strTryGetInstallId);
        sb.append(" is empty!");
        CrashlyticsWrapper.log(6, "ws", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public void run(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CrashlyticsWrapper.log("WebSocketTask");
        if (!isConnected) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.task.WebSocketTask.run.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WebSocketTask webSocketTask = WebSocketTask.this;
                    Context context2 = context;
                    synchronized (WebSocketTask.class) {
                        if (!WebSocketTask.isConnected && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                            webSocketTask.connectWebSocket(context2);
                            WebSocketTask.isConnected = true;
                        }
                    }
                }
            });
        }
    }

    private final void runAfterTokenReady(final Function0<? extends Object> function0) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C0VYM c0vym = new C0VYM() { // from class: com.ss.android.ugc.aweme.frontier.ws.task.WebSocketTask$runAfterTokenReady$listener$1
            @Override // X.C0VYM
            public void onInitComplete() {
                if (atomicBoolean.getAndSet(true)) {
                    return;
                }
                IMLog.i("WebSocketTask", "token ready, start init");
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                final Function0<Object> function02 = function0;
                defaultExecutor.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.task.WebSocketTask$runAfterTokenReady$listener$1$onInitComplete$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function02.invoke();
                    }
                });
                AccountProxyService.get().removeTokenInitListener(this);
            }
        };
        AccountProxyService.get().addTokenInitListener(c0vym);
        if (!TTTokenManager.LIZ || atomicBoolean.getAndSet(true)) {
            return;
        }
        IMLog.i("WebSocketTask", "has init, start init");
        function0.invoke();
        AccountProxyService.get().removeTokenInitListener(c0vym);
    }

    public final void connectWebSocket(Context context) {
        if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
            runAfterTokenReady(new ALambdaS573S0200000_48(context, this, 19));
        } else {
            WsChannelBridgeService wsChannelBridgeService = WsServiceManager.INSTANCE.getWsChannelBridgeService();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            wsChannelBridgeService.init((Application) applicationContext);
            connectWS();
            finishDelay();
        }
        MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 1, null);
    }
}
