package com.ss.android.ugc.aweme.legoImp.task;

import X.C0NEI;
import X.C1532120prb;
import X.C1532150pre;
import X.InterfaceC595830NIk;
import Y.ACallableS414S0100000_27;
import android.app.Application;
import android.content.Context;
import bolts.Task;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.model.HybridKitServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.BaseLandingPageCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageFlushCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPagePayCondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2670;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.nunki.LynxInitDegradeAB;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LynxServiceInitTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean(false);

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

    public static final class LynxServiceLazyInitTask implements LegoTask {
        public final Function0<Unit> a;
        public final BaseLandingPageCondition b;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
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
            return WorkType.BACKGROUND;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final Condition getCondition() {
            if (LandingPageClientExperimentValueV2670.INSTANCE.getLynxInitOpt()) {
                return this.b;
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            if (LandingPageClientExperimentValueV2670.INSTANCE.getLynxInitOpt()) {
                return this.b.getPriority();
            }
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final ScheduleType getScheduleType() {
            if (LandingPageClientExperimentValueV2670.INSTANCE.getLynxInitOpt() && (LegoTask.CC.$default$getState(this) & 3) == 0) {
                return ScheduleType.NORMAL_DEFAULT;
            }
            return ScheduleType.IMMEDIATELY;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            this.a.invoke();
        }

        public LynxServiceLazyInitTask(Function0<Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.a = block;
            this.b = new BaseLandingPageCondition(LandingPagePayCondition.INSTANCE, LandingPageFlushCondition.INSTANCE);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return DouyinLauncherFlavorService.LJJ().LIZIZ();
    }

    /* loaded from: classes7.dex */
    public static final class Companion {
        public static void LIZ() {
            if (!LynxServiceInitTask.a.compareAndSet(false, true)) {
                return;
            }
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            HybridKitServiceConfig.Builder builder = new HybridKitServiceConfig.Builder(application);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            builder.LIZIZ = String.valueOf(appContextManager.getAppId());
            builder.LIZJ = appContextManager.getVersionName();
            String deviceId = DeviceRegisterManager.getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
            builder.LIZIZ(deviceId);
            builder.LJI = false;
            builder.LJ = String.valueOf(appContextManager.getUpdateVersionCode());
            builder.LIZLLL = appContextManager.getChannel();
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            String str = C1532120prb.LIZ;
            builder.LIZ = "gecko.zijieapi.com";
            builder.LJIIIIZZ = true;
            String strLIZ = c1532150pre.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
            builder.LJII = strLIZ;
            builder.LJIIIZ = new C0NEI(new InterfaceC595830NIk() { // from class: X.0NEv
                @Override // X.InterfaceC595830NIk
                public final void LIZIZ(String extraMsg, String tag, Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LynxServiceInitTask_");
                    sb.append(tag);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLog: ");
                    sb2.append(extraMsg);
                    ALog.e(strRelease, StringBuilderCache.release(sb2), e);
                }

                @Override // X.InterfaceC595830NIk
                public final void LIZ(LogLevel logLevel, String msg, String tag) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    int i = C594880NEt.LIZ[logLevel.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("LynxServiceInitTask_");
                                    sb.append(tag);
                                    String strRelease = StringBuilderCache.release(sb);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onLog: ");
                                    sb2.append(msg);
                                    ALog.i(strRelease, StringBuilderCache.release(sb2));
                                    return;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("LynxServiceInitTask_");
                                sb3.append(tag);
                                String strRelease2 = StringBuilderCache.release(sb3);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("onLog: ");
                                sb4.append(msg);
                                ALog.v(strRelease2, StringBuilderCache.release(sb4));
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("LynxServiceInitTask_");
                            sb5.append(tag);
                            String strRelease3 = StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("onLog: ");
                            sb6.append(msg);
                            ALog.w(strRelease3, StringBuilderCache.release(sb6));
                            return;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("LynxServiceInitTask_");
                        sb7.append(tag);
                        String strRelease4 = StringBuilderCache.release(sb7);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onLog: ");
                        sb8.append(msg);
                        ALog.e(strRelease4, StringBuilderCache.release(sb8));
                        return;
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("LynxServiceInitTask_");
                    sb9.append(tag);
                    String strRelease5 = StringBuilderCache.release(sb9);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("onLog: ");
                    sb10.append(msg);
                    ALog.d(strRelease5, StringBuilderCache.release(sb10));
                }
            });
            builder.LJIIJ = AFLambdaS311S0000000_14.get$arr$(608);
            ((ILynxKitService) ServiceManager.get().getService(ILynxKitService.class)).LIZ(builder.LIZ());
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        AnnieX.INSTANCE.getClass();
        Context applicationContext = null;
        if (AnnieX.LIZLLL()) {
            if (context != null) {
                applicationContext = context.getApplicationContext();
            }
            if ((applicationContext instanceof Application) && applicationContext != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                return;
            }
            return;
        }
        if (context != null && context.getApplicationContext() != null) {
            ServiceManager.get().bind(ILynxKitService.class, new ServiceProvider() { // from class: X.0NE4
                @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
                public final Object get() {
                    return new C1562710qew();
                }
            });
            AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(1236);
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope2.getCallResult();
            if (LandingPageClientExperimentValueV2670.INSTANCE.getLynxInitOpt() && LandingPageChecker.getInstance().getLandingPage() == 3) {
                Lego.INSTANCE.commit(new LynxServiceLazyInitTask(aFLambdaS325S0000000_27));
            } else if (((Boolean) LynxInitDegradeAB.LIZ.getValue()).booleanValue()) {
                Task.call(new ACallableS414S0100000_27((Function0) aFLambdaS325S0000000_27, 21), Task.BACKGROUND_EXECUTOR);
            } else {
                aFLambdaS325S0000000_27.invoke();
            }
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope2.setHasMatched(true);
            if (!callScope2.getHasMatched()) {
                CallResult callResult2 = callScope2.getCallResult();
                aFLambdaS325S0000000_27.invoke();
                callResult2.value = r1;
            }
            callScope2.getCallResult();
        }
    }
}
