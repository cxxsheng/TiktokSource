package com.ss.android.ugc.aweme.legoImp.task;

import X.C1236250iAO;
import X.C1239070iEw;
import X.C1241340iIb;
import X.C1241840iJP;
import X.InterfaceC1237230iBy;
import X.InterfaceC1239080iEx;
import X.InterfaceC1241350iIc;
import X.InterfaceC1241360iId;
import X.InterfaceC1241370iIe;
import X.InterfaceC1248710iUU;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.ttnet.config.AppConfig;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.SecurityTask;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SecurityTask implements LegoTask {
    public static final SecurityTask a = new SecurityTask();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1240));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1239));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1241));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1238));
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final C1241340iIb g = new InterfaceC1248710iUU() { // from class: X.0iIb
        @Override // X.InterfaceC1248710iUU
        public final String proceedName() {
            return "SecurityCenter";
        }

        @Override // X.InterfaceC1248710iUU
        public final boolean jumpExportCheck(Intent intent, String source) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(source, "source");
            SecurityTask.a.getClass();
            return ((InterfaceC1241350iIc) SecurityTask.b.getValue()).jumpExportCheck(intent, source);
        }

        @Override // X.InterfaceC1248710iUU
        public final boolean jumpExportCheck(Intent[] intents, String source) {
            Intrinsics.checkNotNullParameter(intents, "intents");
            Intrinsics.checkNotNullParameter(source, "source");
            SecurityTask.a.getClass();
            return ((InterfaceC1241350iIc) SecurityTask.b.getValue()).jumpExportCheck(intents, source);
        }
    };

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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws Throwable {
        Context applicationContext;
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        if (f.compareAndSet(false, true)) {
            String str = StrategyStore.LIZLLL;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            C1236250iAO.LIZIZ(context, str, Integer.valueOf(appContextManager.getAppId()), Long.valueOf(appContextManager.getUpdateVersionCode()), TeaAgent.getServerDeviceId());
            InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
            List<String> listLJIIIIZZ = AppConfig.getInstance(context).LJIIIIZZ();
            Intrinsics.checkNotNullExpressionValue(listLJIIIIZZ, "getShareCookieHostList(...)");
            C1239070iEw.LJ(listLJIIIIZZ, "#local_share_cookies#");
            C1239070iEw.LIZ = new InterfaceC1239080iEx() { // from class: X.021H
                @Override // X.InterfaceC1239080iEx
                public final int getInt(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return SettingsManager.getInstance().getIntValue(key, 0);
                }

                @Override // X.InterfaceC1239080iEx
                public final List LIZ(List list) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(list, "default");
                    try {
                        objCreateFailure = (List) SettingsManager.getInstance().getValueSafely("#local_share_cookies#", List.class, list);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.SecurityTask$run$1", "gli", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    List list2 = (List) objCreateFailure;
                    if (list2 != null) {
                        return list2;
                    }
                    return list;
                }

                @Override // X.InterfaceC1239080iEx
                public final JsonObject LIZIZ(String key) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Object obj = null;
                    try {
                        String stringValue = SettingsManager.getInstance().getStringValue(key, "");
                        if (StringExtKt.isNotNullOrEmpty(stringValue)) {
                            objCreateFailure = new JsonParser().parse(stringValue).getAsJsonObject();
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.SecurityTask$run$1", "gjob", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    return (JsonObject) obj;
                }

                @Override // X.InterfaceC1239080iEx
                public final boolean getBoolean(String key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return SettingsManager.getInstance().getBooleanValue(key, z);
                }

                @Override // X.InterfaceC1239080iEx
                public final String getString(String key, String str2) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(str2, "default");
                    String stringValue = SettingsManager.getInstance().getStringValue(key, str2);
                    Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                    return stringValue;
                }
            };
            ((InterfaceC1241350iIc) b.getValue()).init(applicationContext);
            ((InterfaceC1241360iId) c.getValue()).init(applicationContext);
            ((InterfaceC1237230iBy) d.getValue()).init(applicationContext);
            SecurityServiceImpl.LJIIIIZZ().LJFF();
            C1241840iJP.LIZ.boostDetector();
            ((InterfaceC1241370iIe) e.getValue()).LIZ();
        }
    }
}
