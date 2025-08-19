package com.ss.android.ugc.aweme.legoImp.task;

import X.C02JI;
import X.C1281180jKr;
import X.C1281190jKs;
import X.C1281200jKt;
import X.C1281210jKu;
import X.C1281220jKv;
import X.C1281230jKw;
import X.C1IIL;
import X.C1IIO;
import X.C2319031FjG;
import X.C2399631Ipy;
import X.C388601Wf;
import X.C965320b7P;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.experiment.BaselineShuntExp;
import com.ss.android.ugc.aweme.experiment.ClassDefCacheHostOptAB;
import com.ss.android.ugc.aweme.experiment.ConsecutiveFailShuntExp;
import com.ss.android.ugc.aweme.experiment.FeedCacheDuplicatesRequestShuntExp;
import com.ss.android.ugc.aweme.experiment.FeedCacheLoadMoreShuntExp;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.experiment.OpenPushFeedRequestShuntExp;
import com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt;
import com.ss.android.ugc.aweme.experiment.WebViewProcessOptShuntExp;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose;
import com.ss.android.ugc.aweme.legoImp.dex2oat.AdaptiveDowngradeService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class ExposeExperimentVidInfoTask implements LegoTask {
    public static C1281230jKw a;
    public static boolean b;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final int getPriority() {
        return -100;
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

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    public final void LIZ() {
        String str = "";
        if (b) {
            return;
        }
        try {
            C2399631Ipy.LIZ();
            C1IIO.LIZ();
            NewUserFirstLaunchOptAB.LIZ();
            PrivacyFeedDescFlashOpt.LIZ();
            C388601Wf.LIZ();
            Keva keva = JXNewUserFirstLaunchOptAB.LIZ;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            C1IIL.LIZ();
            C1IIL.LIZIZ();
            C2319031FjG.LIZ();
            ((Keva) NewUserNoDidFeedServerLaunchOpt.LIZ.getValue()).getInt("new_user_no_did_feed_server_opt_reopen_2024", -1);
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            List<Integer> list = NoDidFeedServerOptAB.LIZ;
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                callScope3.getCallResult().value = Unit.INSTANCE;
            }
            callScope3.getCallResult();
            IPluginSoLoadExperiment.CC.getInstance().LIZ();
            IPluginInstallLoadExperiment.CC.getInstance().LIZ();
            LandingPageVidExpose.INSTANCE.exposeVid(new LandingPageVidExpose.Exposer() { // from class: X.01SG
                @Override // com.ss.android.ugc.aweme.lego.experiment.LandingPageVidExpose.Exposer
                public final void exposeVid(String str2, String str3) {
                    ExperimentManager.getExperimentValue(str2, Integer.class, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperiment", 0.0d, "lego", new String[]{str2}, new ClientGroup(str3, 1.0d, 0)));
                }
            });
            String[] strArr = {"expose_push_feed_request_shunt_vid"};
            ClientGroup[] clientGroupArr = new ClientGroup[1];
            Lazy lazy = OpenPushFeedRequestShuntExp.LIZ;
            String string = Keva.getRepo("open_push_feed_request_shunt_vid").getString("vid", "");
            Lazy lazy2 = OpenPushFeedRequestShuntExp.LIZ;
            if (Intrinsics.areEqual(string, (String) lazy2.getValue())) {
                Intrinsics.checkNotNull(string);
            } else {
                if (Intrinsics.areEqual((String) lazy2.getValue(), "")) {
                    Keva.getRepo("open_push_feed_request_shunt_vid").clear();
                }
                string = "";
            }
            clientGroupArr[0] = new ClientGroup(string, 1.0d, 0);
            ExperimentManager.getExperimentValue("expose_push_feed_request_shunt_vid", Integer.class, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.experiment.OpenPushFeedRequestShuntExp", 0.0d, "feed", strArr, clientGroupArr));
            String[] strArr2 = {"web_view_process_shunt_vid"};
            ClientGroup[] clientGroupArr2 = new ClientGroup[1];
            Lazy lazy3 = WebViewProcessOptShuntExp.LIZ;
            String string2 = Keva.getRepo("web_view_process_shunt").getString("vid", "");
            Lazy lazy4 = WebViewProcessOptShuntExp.LIZ;
            if (Intrinsics.areEqual(string2, (String) lazy4.getValue())) {
                Intrinsics.checkNotNull(string2);
                str = string2;
            } else if (Intrinsics.areEqual((String) lazy4.getValue(), "")) {
                Keva.getRepo("web_view_process_shunt").clear();
            }
            clientGroupArr2[0] = new ClientGroup(str, 1.0d, 0);
            ExperimentManager.getExperimentValue("web_view_process_shunt_vid", Integer.class, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.experiment.WebViewProcessOptShuntExp", 0.0d, "launch", strArr2, clientGroupArr2));
            AdaptiveDowngradeService.LIZ();
            FeedCacheDuplicatesRequestShuntExp.LIZ();
            IPluginInternalExperiment.CC.getInstance().LIZ();
            BaselineShuntExp.LIZ();
            FeedCacheLoadMoreShuntExp.LIZ();
            DeepLinkServiceImpl.LIZ().feedRequestOptimExposeVid();
            int i = C1281210jKu.LIZ.getInt("dtrait_enable", -1);
            if (i != 0) {
                if (i == 1) {
                    ABManager.getInstance().getIntValue(true, "abtest_dtrait_exp_1", ClientExpManager.abtest_dtrait_exp_1());
                }
            } else {
                ABManager.getInstance().getIntValue(true, "abtest_dtrait_exp_0", ClientExpManager.abtest_dtrait_exp_0());
            }
            int i2 = C1281220jKv.LIZ.getInt("dtrait_lite_enable", -1);
            if (i2 != 0) {
                if (i2 == 1) {
                    ABManager.getInstance().getIntValue(true, "abtest_dtrait_lite_exp_1", ClientExpManager.abtest_dtrait_lite_exp_1());
                }
            } else {
                ABManager.getInstance().getIntValue(true, "abtest_dtrait_lite_exp_0", ClientExpManager.abtest_dtrait_lite_exp_0());
            }
            int i3 = C1281200jKt.LIZ.getInt("applog_try_wait_did_enable_opt", -1);
            if (i3 != 0) {
                if (i3 == 1) {
                    ABManager.getInstance().getIntValue(true, "abtest_applog_try_wait_init_exp_1", ClientExpManager.abtest_applog_try_wait_init_exp_1());
                }
            } else {
                ABManager.getInstance().getIntValue(true, "abtest_applog_try_wait_init_exp_0", ClientExpManager.abtest_applog_try_wait_init_exp_0());
            }
            ConsecutiveFailShuntExp.LIZ();
            ClassDefCacheHostOptAB.LIZ();
            C02JI.LIZ();
            if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                if (C965320b7P.LIZLLL) {
                    int i4 = C1281190jKs.LIZ.getInt("applog_device_register_enable_opt", -1);
                    if (i4 != 0) {
                        if (i4 == 1) {
                            ABManager.getInstance().getIntValue(true, "abtest_device_register_opt_exp_1", ClientExpManager.abtest_device_register_opt_exp_1());
                        }
                    } else {
                        ABManager.getInstance().getIntValue(true, "abtest_device_register_opt_exp_0", ClientExpManager.abtest_device_register_opt_exp_0());
                    }
                }
                if (C965320b7P.LIZJ) {
                    int i5 = C1281180jKr.LIZ.getInt("applog_device_register_enable_lite_opt", -1);
                    if (i5 != 0) {
                        if (i5 == 1) {
                            ABManager.getInstance().getIntValue(true, "abtest_device_register_opt_lite_exp_1", ClientExpManager.abtest_device_register_opt_lite_exp_1());
                        }
                    } else {
                        ABManager.getInstance().getIntValue(true, "abtest_device_register_opt_lite_exp_0", ClientExpManager.abtest_device_register_opt_lite_exp_0());
                    }
                }
            }
            IPluginExperiment.CC.getInstance().LIZ();
            b = true;
            a = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.exp27", "exp3expvid2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0jKw] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        if (!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId())) {
            LIZ();
            return;
        }
        if (a == null) {
            a = new DeviceRegisterManager.OnDeviceConfigUpdateListener(context) { // from class: X.0jKw
                @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                public final void onDidLoadLocally(boolean z) {
                    if (z) {
                        this.a.LIZ();
                    }
                }

                @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                public final void onRemoteConfigUpdate(boolean z, boolean z2) {
                    if (z) {
                        this.a.LIZ();
                    }
                }

                @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
                public final void onDeviceRegistrationInfoChanged(String str, String str2) {
                    if (!TextUtils.isEmpty(str)) {
                        this.a.LIZ();
                    }
                }
            };
        }
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(a);
    }
}
