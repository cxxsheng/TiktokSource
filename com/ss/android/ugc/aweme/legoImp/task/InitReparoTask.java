package com.ss.android.ugc.aweme.legoImp.task;

import X.C01DQ;
import X.C1G7A;
import X.C464220I2f;
import X.C464250I2i;
import Y.ARunnableS36S0400000_27;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ManifestData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.IReparoConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.InitReparoTask;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class InitReparoTask implements LegoTask {
    public final String a = "fastboot";
    public final String b = "fast_boot_reparo_hot_fix_name";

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
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    public final void LIZ(final Context context) {
        System.out.print((Object) "InitReparoTask....");
        final boolean zIsMainProcess = ToolUtils.isMainProcess(ApplicationHolder.getApplication());
        C1G7A.LIZ().LIZIZ(new IReparoConfig() { // from class: X.0Hjj
            @Override // com.bytedance.reparo.IReparoConfig
            public final boolean enable() {
                return true;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final boolean isMainProcess() {
                return zIsMainProcess;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final Application getApplication() {
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                return application;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getAppId() {
                try {
                    return String.valueOf(AppContextManager.INSTANCE.getAppId());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.InitReparoTask$initReparo$1", "gappid", "java/lang/Throwable", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getChannel() {
                try {
                    return AppContextManager.INSTANCE.getChannel();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.InitReparoTask$initReparo$1", "gcha2", "java/lang/Throwable", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getDeviceId() {
                try {
                    String serverDeviceId = AppLog.getServerDeviceId();
                    Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                    return serverDeviceId;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.InitReparoTask$initReparo$1", "gdevid", "java/lang/Throwable", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getUpdateVersionCode() {
                Context applicationContext;
                try {
                    Context context2 = context;
                    if (context2 != null) {
                        applicationContext = context2.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                    String strValueOf = String.valueOf(ManifestData.getInt(applicationContext, "UPDATE_VERSION_CODE"));
                    Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                    return strValueOf;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.InitReparoTask$initReparo$1", "guvecod", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final InterfaceC459770Htk getAbiHelper(Application application) {
                final InterfaceC459770Htk abiHelper = super.getAbiHelper(application);
                return new InterfaceC459770Htk() { // from class: X.0Htj
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
                    @Override // X.InterfaceC459770Htk
                    public final int LIZ() {
                        int iLIZ;
                        InterfaceC459770Htk interfaceC459770Htk = abiHelper;
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            System.currentTimeMillis();
                            if (!C459780Htl.LIZ) {
                                iLIZ = interfaceC459770Htk.LIZ();
                            } else {
                                iLIZ = C459780Htl.LIZ(C459400Ht9.LJ());
                            }
                            System.currentTimeMillis();
                            callResult.value = Integer.valueOf(iLIZ);
                        }
                        return ((Number) callScope.getCallResult().value).intValue();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC459770Htk
                    public final String getHostAbi() {
                        T tLIZLLL;
                        InterfaceC459770Htk interfaceC459770Htk = abiHelper;
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            System.currentTimeMillis();
                            if (!C459780Htl.LIZ) {
                                tLIZLLL = interfaceC459770Htk.getHostAbi();
                            } else {
                                tLIZLLL = C459400Ht9.LIZLLL();
                            }
                            System.currentTimeMillis();
                            Intrinsics.checkNotNull(tLIZLLL);
                            callResult.value = tLIZLLL;
                        }
                        return (String) callScope.getCallResult().value;
                    }
                };
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String executePatchRequest(int i, String pluginConfigServerUrl, byte[] localPatchInfoBytes, String contentType) {
                Intrinsics.checkNotNullParameter(pluginConfigServerUrl, "pluginConfigServerUrl");
                Intrinsics.checkNotNullParameter(localPatchInfoBytes, "localPatchInfoBytes");
                Intrinsics.checkNotNullParameter(contentType, "contentType");
                System.currentTimeMillis();
                try {
                    if (!TextUtils.isEmpty(AppLog.getServerDeviceId())) {
                        String strExecutePost = NetworkUtils.executePost(i, pluginConfigServerUrl, localPatchInfoBytes, NetworkUtils.CompressType.GZIP, contentType);
                        InitReparoTask initReparoTask = this;
                        Intrinsics.checkNotNull(strExecutePost);
                        initReparoTask.LIZJ(strExecutePost);
                        return strExecutePost;
                    }
                    System.currentTimeMillis();
                    return null;
                } finally {
                    System.currentTimeMillis();
                }
            }
        });
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0ikF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                boolean zLIZ = MethodTraceLauncher.LIZ(context2);
                if (ProcessUtil.isMainProcess(context2) && AppContextManager.INSTANCE.getChannel().equals("local_test") && zLIZ) {
                    LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
                    ThreadPoolHelper.getIOExecutor().execute(new ARunnableS36S0400000_27(context2, Arrays.asList(localTestApi.getApmKeys().toArray()), Arrays.asList(localTestApi.getLibraKeys().toArray()), Arrays.asList(localTestApi.getSettingsKeys().toArray()), 0));
                }
            }
        }, 500L, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C01DQ.LIZIZ) {
                Boolean bool = C464250I2i.LIZ;
                C464220I2f.LIZIZ();
            }
            System.out.println("reparo hot fix now run");
            LIZ(context);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(String str) {
        T t2;
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.a, 1);
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data"), "patch");
                if (jSONArray != null && jSONArray.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(this.b, z);
                Objects.toString(jSONArray);
                t2 = 0;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ini10", "serep20hotfixfla", "org/json/JSONException", ProfileManager.VERSION);
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(this.b, true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                t2 = Unit.INSTANCE;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
    }
}
