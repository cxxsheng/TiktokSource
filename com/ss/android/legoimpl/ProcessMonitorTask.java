package com.ss.android.legoimpl;

import X.C1263520isN;
import X.C1285010jR2;
import X.C1285410jRg;
import X.C374201Qr;
import X.InterfaceC1286480jTP;
import android.content.Context;
import com.bytedance.apm.Apm;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.config.ApmStartConfig;
import com.bytedance.apm.core.IDynamicParams;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.app.launch.AppContextManagerIniter;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ProcessMonitorTask implements LegoTask {
    public final Map<Integer, String> a = MapsKt__MapsKt.mutableMapOf(new Pair(0, "Cold_Boot_Begin"), new Pair(1, "Cold_Boot_End"), new Pair(2, "Cold_Boot_End_Short"), new Pair(3, "Cold_Boot_End_Long"));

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
        return 233832439;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws JSONException {
        if (!ProcessUtils.isMainProcess(context)) {
            try {
                if (((MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.leg2.pro195", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (context != null) {
                Apm.getInstance().getClass();
                ApmDelegate.getInstance().init(context);
                if (ApmContext.isInternalTest()) {
                    C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jS4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ApmAgent.storeLogBypass("Apm#init", "Apm init");
                        }
                    });
                }
                if (C374201Qr.LIZ) {
                    C1285410jRg.LIZIZ = true;
                }
                ApmStartConfig.Builder builder = ApmStartConfig.builder();
                JSONObject headerCopy = AppLog.getHeaderCopy();
                if (headerCopy != null) {
                    builder.LIZIZ(headerCopy);
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                builder.aid(appContextManager.getAppId());
                builder.deviceId(AppLog.getServerDeviceId());
                builder.appVersion(appContextManager.getBussinessVersionName());
                builder.LIZ("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode()));
                builder.dynamicParams(new IDynamicParams() { // from class: X.0Ubv
                    @Override // com.bytedance.apm.core.IDynamicParams
                    public final String getSessionId() {
                        return "";
                    }

                    @Override // com.bytedance.apm.core.IDynamicParams
                    public final long getUid() {
                        return 0L;
                    }

                    @Override // com.bytedance.apm.core.IDynamicParams
                    public final Map<String, String> getCommonParams() {
                        HashMap map = new HashMap();
                        NetUtil.putCommonParams(map, true);
                        return map;
                    }
                });
                builder.LJIJ = new InterfaceC1286480jTP() { // from class: X.0jTV
                    @Override // X.InterfaceC1286480jTP
                    public final void onReady() {
                    }

                    @Override // X.InterfaceC1286480jTP
                    public final void onStartComplete() {
                    }
                };
                builder.channel(appContextManager.getChannel());
                builder.LJIIIZ = true;
                if (C1263520isN.LIZ()) {
                    builder.LIZIZ = true;
                }
                Apm.getInstance().start(builder.build());
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ProcessUtils.getCurProcessName(context));
            sb.append('_');
            Map<Integer, String> map = this.a;
            Object value = AppContextManagerIniter.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            sb.append(map.get(Integer.valueOf(((Keva) value).getInt("runstate", 0))));
            jSONObject2.put("process_name", StringBuilderCache.release(sb));
            MonitorUtils.monitorEvent("control_process_init_event", jSONObject2, jSONObject, null);
        }
    }
}
