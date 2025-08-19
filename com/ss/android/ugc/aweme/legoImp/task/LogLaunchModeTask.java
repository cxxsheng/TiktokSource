package com.ss.android.ugc.aweme.legoImp.task;

import X.C0IJF;
import Y.AObjectS120S0000000_27;
import Y.AObjectS65S1200000_27;
import Y.ARunnableS147S0000000_10;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.metrics.LaunchAppEvent;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchLogRefactorType;
import com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.android.ugc.legou.shopping.api.IMallLaunchInfoService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class LogLaunchModeTask implements LegoTask {
    public final Uri a;
    public final String b;
    public final String c;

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
        return (WorkType) AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(13));
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String queryParameter;
        boolean zIsAppWidgetInstalled;
        Uri uri = this.a;
        String str = "";
        if (uri == null) {
            queryParameter = "";
        } else {
            queryParameter = uri.getQueryParameter("enter_to");
        }
        SharedPreferences sharedPreferencesLJ = C0IJF.LJIIL().LJ(ApplicationHolder.getApplication().getApplicationContext());
        long j = 0;
        if (sharedPreferencesLJ != null) {
            j = sharedPreferencesLJ.getLong("red_point_count", 0L);
        }
        ISearchWidgetService iSearchWidgetServiceLIZ = DySearchWidgetServiceImpl.LIZ();
        if (iSearchWidgetServiceLIZ != null) {
            zIsAppWidgetInstalled = iSearchWidgetServiceLIZ.isAppWidgetInstalled();
        } else {
            zIsAppWidgetInstalled = false;
        }
        ALog.i("launch_log", "run: LogLaunchModeTask");
        if (LaunchLogRefactorType.LIZ() == 1) {
            LaunchLogRefactorType.LIZIZ("launch");
            return;
        }
        if (LaunchLogRefactorType.LIZ() == 2) {
            LaunchLogRefactorType.LIZJ("launch");
            return;
        }
        LaunchAppEvent launchAppEvent = new LaunchAppEvent();
        launchAppEvent.LJIJJLI = this.c;
        launchAppEvent.LJJI = Integer.toString(1);
        if (queryParameter != null) {
            str = queryParameter;
        }
        launchAppEvent.LJIL = str;
        launchAppEvent.LJJ = Long.toString(j);
        launchAppEvent.LJJIFFI = this.b;
        launchAppEvent.LJIJJ = zIsAppWidgetInstalled;
        launchAppEvent.post();
        if (!AppContextManager.INSTANCE.isHubble()) {
            return;
        }
        try {
            DefaultHubbleSearchServiceImpl.LJIIL().onLaunchLogEvent(this.b, this.c);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.LogLaunchModeTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public LogLaunchModeTask(Uri uri, String str) {
        this.a = uri;
        this.b = str;
        this.c = "enter_launch";
        GoldBoosterDowngradeImpl.LIZ().setLaunchMethod("enter_launch");
        AwemePaasTargetUtilsKt.call(new AObjectS65S1200000_27(this, uri, str, 0));
    }

    public LogLaunchModeTask(final Uri uri, final String str, final String str2) {
        this.a = uri;
        this.b = str;
        this.c = str2;
        GoldBoosterDowngradeImpl.LIZ().setLaunchMethod(str2);
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0j4G
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final Uri uri2 = uri;
                final String str3 = str;
                final String str4 = str2;
                CallScope callScope = (CallScope) obj;
                callScope.on(5, new Runnable() { // from class: X.0j4I
                    @Override // java.lang.Runnable
                    public final void run() {
                        Uri uri3 = uri2;
                        String str5 = str3;
                        String str6 = str4;
                        IMallLaunchInfoService iMallLaunchInfoService = (IMallLaunchInfoService) ServiceManager.get().getService(IMallLaunchInfoService.class);
                        if (iMallLaunchInfoService != null) {
                            iMallLaunchInfoService.initLaunchInfo(uri3, str5, str6);
                        }
                    }
                });
                return callScope.onDefault(new ARunnableS147S0000000_10(11));
            }
        });
    }
}
