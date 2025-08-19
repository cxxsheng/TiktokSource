package com.ss.android.ugc.aweme.legoImp.task;

import X.C1271890j5s;
import X.C1EI9;
import X.InterfaceC1238620iED;
import Y.AObjectS120S0000000_27;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.experiment.FixInitSkinTask;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3030;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.configservice.ThemeSwitchShowInitConfigService;
import com.ss.android.ugc.aweme.legoImp.task.InitSkinTask;
import com.ss.android.ugc.aweme.setting.SkinTaskHubbleAb;
import com.ss.android.ugc.aweme.setting.SkinTaskJxAb;
import com.ss.android.ugc.aweme.setting.ThemeSwitchShow;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class InitSkinTask implements LegoTask {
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
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(11))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.01Un
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final Context context2 = context;
                CallScope callScope = (CallScope) obj;
                callScope.on(2, new Runnable() { // from class: X.01Um
                    @Override // java.lang.Runnable
                    public final void run() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                        InitSkinTask.LIZJ(context2);
                    }
                });
                callScope.on(4, new Runnable() { // from class: X.01RM
                    @Override // java.lang.Runnable
                    public final void run() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                        Context context3 = context2;
                        if (!SkinTaskJxAb.INSTANCE.getEnable() && !AppContextManager.INSTANCE.isPreinstall()) {
                            InitSkinTask.LIZ(context3);
                        } else {
                            InitSkinTask.LIZJ(context3);
                        }
                    }
                });
                return callScope.onDefault(new Runnable() { // from class: X.01Uo
                    @Override // java.lang.Runnable
                    public final void run() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                        Context context3 = context2;
                        if (!SkinTaskHubbleAb.INSTANCE.getEnable() && !AppContextManager.INSTANCE.isPreinstall()) {
                            InitSkinTask.LIZ(context3);
                        } else {
                            InitSkinTask.LIZJ(context3);
                        }
                    }
                });
            }
        });
    }

    public static void LIZJ(Context context) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        TiktokSkinHelper.initSkinConfig(context, ((Boolean) FixInitSkinTask.LIZ.getValue()).booleanValue());
        InterfaceC1238620iED interfaceC1238620iED = new InterfaceC1238620iED() { // from class: X.0iEC
        };
        C1EI9.LIZJ("dux.ThemeHelper", "setting delegate of IContextLoader..");
        C1271890j5s.LIZ = interfaceC1238620iED;
    }

    public static void LIZ(Context context) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        if (!((Boolean) LaunchConfigTaskOptExperiment3030.LIZJ.getValue()).booleanValue()) {
            int iIntValue = new ThemeSwitchShowInitConfigService().getExperimentValue().intValue();
            ThemeSwitchShow themeSwitchShow = ThemeSwitchShow.INSTANCE;
            themeSwitchShow.setExperimentValue(iIntValue);
            themeSwitchShow.registerGetExperimentCallback(new ThemeSwitchShowInitConfigService().getExperimentValueFunc());
        }
        TiktokSkinHelper.initSkinConfig(context, ((Boolean) FixInitSkinTask.LIZ.getValue()).booleanValue());
    }
}
