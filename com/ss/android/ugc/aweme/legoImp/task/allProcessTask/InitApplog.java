package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C01E7;
import X.C0IC1;
import X.C0IC8;
import X.C0IC9;
import X.C21650219hR;
import X.C21651219hb;
import X.C21652919hs;
import X.C21657219iZ;
import X.C21657819if;
import X.C21658119ii;
import X.C21684019mt;
import X.C21684319mw;
import X.C21685819nB;
import X.C282410AvM;
import X.C334301Bi;
import X.C338701Da;
import X.C339801Dl;
import X.C341601Ed;
import X.C709802j7;
import X.C937170aO0;
import X.InterfaceC21653019ht;
import X.InterfaceC21657519ic;
import X.InterfaceC21657619id;
import Y.AConsumerS132S0100000_45;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.pitaya.api.PitayaProxy;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.AppLogDatabaseErrorHandlerOpt;
import com.ss.android.ugc.aweme.experiment.AppLogEventCacheOptConfigExperiment;
import com.ss.android.ugc.aweme.experiment.AppLogFullExceptionOptExperiment;
import com.ss.android.ugc.aweme.experiment.AppLogInitOptAB;
import com.ss.android.ugc.aweme.experiment.AppLogJsonObjectOptAB;
import com.ss.android.ugc.aweme.experiment.AppLogMemoryOptAB;
import com.ss.android.ugc.aweme.experiment.AppLogThreadOptAB;
import com.ss.android.ugc.aweme.experiment.AppLogWalOptExperiment;
import com.ss.android.ugc.aweme.experiment.AppLogWcdbOptExperiment;
import com.ss.android.ugc.aweme.experiment.ApplogCacheConfig;
import com.ss.android.ugc.aweme.experiment.ApplogDelayFilterLoadOptExperiment;
import com.ss.android.ugc.aweme.experiment.ApplogDelayLoadEventSamplingOpt;
import com.ss.android.ugc.aweme.experiment.ApplogLaunchCacheExperiment;
import com.ss.android.ugc.aweme.experiment.ApplogPreFilterOptExperiment;
import com.ss.android.ugc.aweme.experiment.LaunchABCallOpt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS404S0000000_45;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes41.dex */
public final class InitApplog implements LegoTask {
    public static final /* synthetic */ int g = 0;
    public volatile boolean d;
    public volatile boolean a = true;
    public volatile C0IC9 b = new C0IC1<Boolean>() { // from class: X.0IC9
        @Override // X.C0IC1
        public final Boolean LIZIZ() {
            return Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
        }
    };
    public volatile C0IC8 c = new C0IC1<Boolean>() { // from class: X.0IC8
        @Override // X.C0IC1
        public final Boolean LIZIZ() {
            return Boolean.valueOf(TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn());
        }
    };
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(647));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(369));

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
        return 233832447;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public static void LIZ() {
        int iLIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (iLIZ = AppLogInitOptAB.LIZ() / 10000) > 50) {
                C21684019mt.LJIIIZ = iLIZ;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static final class Companion {
        public static void LIZ() {
            boolean z;
            int iIntValue;
            int i;
            final long j;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            DBHelper.sDatabaseErrorHandler = ((Number) AppLogDatabaseErrorHandlerOpt.LIZ.getValue()).intValue();
            DBHelper.useWcdb = ((Boolean) AppLogWcdbOptExperiment.LIZ.getValue()).booleanValue();
            DBHelper.walCleanTime = ((Number) AppLogWalOptExperiment.LIZ.getValue()).longValue();
            DBHelper.mmapSize = ((Number) C341601Ed.LIZ.getValue()).longValue();
            DBHelper.closeSynchronous = ((Boolean) C338701Da.LIZ.getValue()).booleanValue();
            if (C709802j7.LIZIZ()) {
                if (((Number) AppLogThreadOptAB.LIZ.getValue()).intValue() != 0) {
                    C21657219iZ.LJ = C21657819if.LIZ;
                    C21657219iZ.LIZLLL = true;
                }
                if (((Number) AppLogMemoryOptAB.LIZ.getValue()).intValue() != 0) {
                    C21657219iZ.LIZIZ = true;
                }
                if (((Number) AppLogJsonObjectOptAB.LIZ.getValue()).intValue() != 0) {
                    C21657219iZ.LIZJ = true;
                }
                if (((Boolean) AppLogFullExceptionOptExperiment.LIZ.getValue()).booleanValue()) {
                    C21657219iZ.LIZ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC21657619id() { // from class: X.0fHL
                        @Override // X.InterfaceC21657619id
                        public final boolean LIZ(int i2) {
                            if (i2 == 1) {
                                DiskCacheService.LJII().LJ("applog_db_full", null);
                                return true;
                            }
                            return false;
                        }
                    });
                }
            }
            C937170aO0.LIZIZ();
            boolean zLIZ = C334301Bi.LIZ();
            if (zLIZ) {
                ToolUtils.isMainProcess(ApplicationHolder.getApplication());
            }
            if (!zLIZ && C709802j7.LIZIZ()) {
                Object value = AppLogEventCacheOptConfigExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ApplogCacheConfig applogCacheConfig = (ApplogCacheConfig) value;
                int i2 = -1;
                if (applogCacheConfig != null) {
                    i = applogCacheConfig.maxEventCacheSize;
                } else {
                    i = -1;
                }
                DBHelper.maxCacheEventSize = i;
                if (i > 0) {
                    HashSet hashSet = new HashSet();
                    hashSet.add("launch");
                    hashSet.add("terminate");
                    DBHelper.immediatelyEventSet = hashSet;
                }
                final long j2 = -1;
                if (applogCacheConfig != null) {
                    j = applogCacheConfig.eventTime;
                    j2 = applogCacheConfig.miscLogTime;
                    i2 = applogCacheConfig.maxMiscLogCacheSize;
                } else {
                    j = -1;
                }
                DBHelper.maxMiscLogCacheSize = i2;
                if (applogCacheConfig != null) {
                    z2 = applogCacheConfig.useTransactionEvent;
                } else {
                    z2 = false;
                }
                DBHelper.useTransactionInsert = z2;
                if (applogCacheConfig != null) {
                    z3 = applogCacheConfig.useTransactionMiscLog;
                } else {
                    z3 = false;
                }
                DBHelper.useTransactionInsertMiscLog = z3;
                if (DBHelper.maxCacheEventSize > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                C21658119ii.LIZ = z4;
                if (DBHelper.maxMiscLogCacheSize > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                C21658119ii.LIZIZ = z5;
                DBHelper.sEventCacheListener = new InterfaceC21657519ic() { // from class: X.19lN
                    public Disposable LIZ;
                    public Disposable LIZIZ;
                    public final C21674419lL LIZJ = C21674419lL.a;
                    public final C21674519lM LIZLLL = C21674519lM.a;

                    @Override // X.InterfaceC21657519ic
                    public final void LIZ() {
                        if (j > 0) {
                            Disposable disposable = this.LIZ;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            this.LIZ = null;
                        }
                    }

                    @Override // X.InterfaceC21657519ic
                    public final void LIZLLL() {
                        if (j2 > 0) {
                            Disposable disposable = this.LIZIZ;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            this.LIZIZ = null;
                        }
                    }

                    @Override // X.InterfaceC21657519ic
                    public final void LIZIZ() {
                        long j3 = j;
                        if (j3 > 0 && this.LIZ == null) {
                            this.LIZ = Observable.interval(j3, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(this.LIZJ);
                        }
                    }

                    @Override // X.InterfaceC21657519ic
                    public final void LIZJ() {
                        long j3 = j2;
                        if (j3 > 0 && this.LIZIZ == null) {
                            this.LIZIZ = Observable.interval(j3, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(this.LIZLLL);
                        }
                    }
                };
            }
            if (C709802j7.LIZIZ() && (iIntValue = ((Number) ApplogLaunchCacheExperiment.LIZ.getValue()).intValue()) > 0) {
                C21650219hR.LIZ = new C21651219hb(iIntValue);
            }
            if (((Boolean) ApplogDelayFilterLoadOptExperiment.LIZ.getValue()).booleanValue()) {
                AppLog.userLoadFilterOpt = true;
            }
            if (((Number) ApplogDelayLoadEventSamplingOpt.LIZ.getValue()).intValue() > 0) {
                AppLog.lazyLoadEventSampling = true;
            }
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EnableAppLogAndBDTracker", 1);
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
                z = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("enable_appLog_and_bdtracker", false);
            } else {
                z = false;
            }
            AppLog.setSwitchToBdtracker(zLIZ, z);
            int iIntValue2 = ((Number) C339801Dl.LIZ.getValue()).intValue();
            if (iIntValue2 == 1 || iIntValue2 == 3) {
                DBHelper.setLaunchRepeatable(false);
            }
            if (iIntValue2 == 2 || iIntValue2 == 3) {
                DBHelper.setTerminateRepeatable(false);
            }
            if (zLIZ && ((Number) C01E7.LIZ.getValue()).intValue() > 0) {
                com.bytedance.applog.AppLog.setFlushAsyncDefault(true);
            }
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EnableAppLogAndBDTracker", 1);
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 != null && kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getBoolean("enable_appLog_and_bdtracker_ignore_event", false)) {
                AppLog.setUploadOldAndIgnoreEvent(true);
            }
            Lazy lazy = ApplogPreFilterOptExperiment.LIZ;
            if (((Number) lazy.getValue()).intValue() != 0) {
                C282410AvM.LIZIZ = true;
                C21652919hs.LIZIZ = new InterfaceC21653019ht() { // from class: X.0iii
                    @Override // X.InterfaceC21653019ht
                    public final boolean filter(String str) {
                        if (str == null) {
                            return false;
                        }
                        if (!C282410AvM.LIZ.containsKey(str)) {
                            return PitayaProxy.isValidEvent(str);
                        }
                        return true;
                    }
                };
                C21652919hs.LIZ = ((Number) lazy.getValue()).intValue();
            }
            if (LaunchABCallOpt.LIZ() || C21685819nB.LIZJ()) {
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                AppMonitorProcessHelper processHelper = appMonitor.getProcessHelper();
                if (processHelper != null) {
                    Observable<C21684319mw> observableShare = processHelper.LIZIZ.share();
                    Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
                    observableShare.subscribe(new AConsumerS132S0100000_45((Function1) AFLambdaS404S0000000_45.get$arr$(3), 2));
                }
                AppMonitorProcessHelper processHelper2 = appMonitor.getProcessHelper();
                if (processHelper2 != null) {
                    Observable<C21684319mw> observableShare2 = processHelper2.LIZJ.share();
                    Intrinsics.checkNotNullExpressionValue(observableShare2, "share(...)");
                    observableShare2.subscribe(new AConsumerS132S0100000_45((Function1) AFLambdaS404S0000000_45.get$arr$(4), 2));
                }
            }
        }
    }

    @Subscribe
    public final void onGuestModeChanged(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.d = event.getStatus();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x07ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0493  */
    /* JADX WARN: Type inference failed for: r0v299, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v302, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 1988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitApplog.run(android.content.Context):void");
    }
}
