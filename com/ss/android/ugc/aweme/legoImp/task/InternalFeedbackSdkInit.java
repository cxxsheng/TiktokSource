package com.ss.android.ugc.aweme.legoImp.task;

import X.C0UE8;
import X.C0UGL;
import X.C0UMQ;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.feedbackerlib.Feedbacker;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class InternalFeedbackSdkInit implements LegoTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(746));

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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        C0UMQ.LIZ.getClass();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee24.fee160", "ena", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (1 != SettingsManager.getInstance().getIntValue("open_lark_sso", 1)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ALog.d("InternalFeedbackSdk", "disable lark sso");
            return;
        }
        ALog.d("InternalFeedbackSdk", "enable lark sso, initialing ...");
        if (((List) this.a.getValue()).contains(AppContextManager.INSTANCE.getChannel())) {
            try {
                ClassLoader classLoader = InternalFeedbackSdkInit.class.getClassLoader();
                if (classLoader != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, "com.githang.statusbar.StatusBarCompat");
                }
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.int97", "ru", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                ALog.e("InternalFeedbackSdk", "class not found", e2);
            }
        }
        C0UE8 c0ue8 = C0UE8.LIZ;
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Feedbacker.IFeedbackCommonInfo iFeedbackCommonInfo = new Feedbacker.IFeedbackCommonInfo() { // from class: X.0VsP
            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final String getALogFilesDir() {
                return "";
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final C0UOB getOnFeedbackClickListener() {
                return new C0UOB() { // from class: X.0VsQ
                };
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final C0UOC getOnMediasUploadFailedListener() {
                return new C0UOC() { // from class: X.0VsR
                };
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final int getAid() {
                return AppContextManager.INSTANCE.getAppId();
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final String getAppId() {
                C815690VsS.LIZ(IaC.INSTANCE).LIZIZ().getClass();
                return "lkp18qs73lxplmz0wq";
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final String getDid() {
                String serverDeviceId = TeaAgent.getServerDeviceId();
                Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                return serverDeviceId;
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.feedbackerlib.Feedbacker.IFeedbackCommonInfo
            public final String getUserId() {
                return AccountProxyService.userService().getCurUser().getUid();
            }
        };
        boolean zEnableBoe = LocalTest.get().enableBoe();
        c0ue8.getClass();
        Feedbacker.registerLarkSSOCallback(new C0UGL() { // from class: X.0VLr
        });
        Feedbacker.init(application, true);
        Feedbacker.setIFeedbackCommonInfo(iFeedbackCommonInfo);
        if (zEnableBoe) {
            Feedbacker.switchToBoeDomain();
        } else {
            Feedbacker.switchToOnlineDomain();
        }
    }
}
