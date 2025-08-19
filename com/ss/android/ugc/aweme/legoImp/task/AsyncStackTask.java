package com.ss.android.ugc.aweme.legoImp.task;

import X.C1243830iMc;
import X.C1245360iP5;
import X.C1249240iVL;
import X.C385001Uv;
import X.InterfaceC1243850iMe;
import X.InterfaceC1245440iPD;
import android.content.Context;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CertProviderManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.helios.statichook.api.ITraceTracker;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.timon.log.tracker.SingleThreadTraceTracker;
import com.bytedance.timon_monitor_api.pipeline.TrackerImplType;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.AsyncStackTask;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.event.EventManager;
import com.ss.android.ugc.bytex.async.stack.event.itf.IException;
import com.ss.android.ugc.bytex.async.stack.event.itf.IMonitorEvent;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS149S1200000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class AsyncStackTask implements LegoTask {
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

    @SettingsKey("async_stack_enable")
    /* loaded from: classes17.dex */
    public static final class AsyncStackEnable {

        @Group(isDefault = true)
        public static final C1249240iVL LIZ = new C1249240iVL(1, 0, 0, 1, 1, 0, 1, 1000, 0, 0);
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(734));

        public static C1249240iVL LIZ() {
            return (C1249240iVL) LIZIZ.getValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        T t2 = WorkType.BACKGROUND;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "timon_optimize_work_type", "com/ss/android/ugc/aweme/legoImp/task/TimonOptimizeWorkType", "ExpGroup2") > 0) {
            t2 = WorkType.BOOT_FINISH;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = t2;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws BPEAException {
        TrackerImplType trackerImplType;
        ConfigCenter.INSTANCE.init(new ConfigCenter.AsyncConfig() { // from class: X.0iVK
            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean handlerObjCount() {
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final int compressCount() {
                return AsyncStackTask.AsyncStackEnable.LIZ().LIZ();
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enable() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LIZIZ() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableCompress() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LIZJ() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableFixAB() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LIZLLL() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableLinkStack() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LJ() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableNodeMode() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LJFF() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableStack() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LJI() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableTestMode() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LJII() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean enableThrowableStack() {
                if (AsyncStackTask.AsyncStackEnable.LIZ().LJIIIIZZ() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final boolean isLocalTest() {
                return Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "local_test");
            }

            @Override // com.ss.android.ugc.bytex.async.stack.ConfigCenter.AsyncConfig
            public final int lastStackSize() {
                return AsyncStackTask.AsyncStackEnable.LIZ().LJIIIZ();
            }
        });
        final boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("timon_tracker_type", 0);
        IMLog.LIZ("timon_tracker_type = " + intValue);
        TrackerImplType trackerImplType2 = TrackerImplType.Empty;
        if (intValue == trackerImplType2.getType()) {
            C1245360iP5.LIZ(new ITraceTracker() { // from class: X.0iPC
                @Override // com.bytedance.helios.statichook.api.ITraceTracker
                public final void pop(int i) {
                }

                @Override // com.bytedance.helios.statichook.api.ITraceTracker
                public final void push(int i) {
                }

                @Override // com.bytedance.helios.statichook.api.ITraceTracker
                public final List<Integer> getInvokeList() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            });
            trackerImplType = trackerImplType2;
        } else {
            trackerImplType = TrackerImplType.SingleThread;
            if (intValue == trackerImplType.getType()) {
                C1245360iP5.LIZ(new SingleThreadTraceTracker());
            } else {
                trackerImplType = TrackerImplType.MultiThread;
                if (intValue == trackerImplType.getType()) {
                    C1245360iP5.LIZ(new SingleThreadTraceTracker() { // from class: X.0iPG
                        @Override // com.bytedance.timon.log.tracker.SingleThreadTraceTracker, com.bytedance.helios.statichook.api.ITraceTracker
                        public final List<Integer> getInvokeList() {
                            List list = TransmitDataHolder.getList("MultiTraceTracker_TAG");
                            if ((list instanceof List) && list != null) {
                                return list;
                            }
                            return CollectionsKt__CollectionsKt.emptyList();
                        }

                        @Override // com.bytedance.timon.log.tracker.SingleThreadTraceTracker, com.bytedance.helios.statichook.api.ITraceTracker
                        public final void pop(int i) {
                            TransmitDataHolder.restore();
                        }

                        @Override // com.bytedance.timon.log.tracker.SingleThreadTraceTracker, com.bytedance.helios.statichook.api.ITraceTracker
                        public final void push(int i) {
                            TransmitDataHolder.transmit("MultiTraceTracker_TAG", Integer.valueOf(i));
                        }
                    });
                } else {
                    trackerImplType = null;
                }
            }
        }
        if (trackerImplType != null) {
            trackerImplType2 = trackerImplType;
        }
        C1245360iP5.LIZ = trackerImplType2;
        if (a.compareAndSet(false, true)) {
            int intValue2 = SettingsManager.getInstance().getIntValue("enable_bpea_transmit", 0);
            IMLog.LIZ("enable_bpea_transmit = " + intValue2);
            if (intValue2 == 1 && ConfigCenter.enable) {
                z = true;
            }
            BPEATransmit.Companion.getClass();
            BPEATransmit.enable = z;
            CertProviderManager.INSTANCE.setCertProvider(new InterfaceC1245440iPD() { // from class: X.0iZ1
                @Override // X.InterfaceC1245440iPD
                public final Cert findCert(String token) {
                    Intrinsics.checkNotNullParameter(token, "token");
                    return TokenCert.Companion.with(token);
                }

                @Override // X.InterfaceC1245440iPD
                public final Cert findCert(String token, String str) {
                    Intrinsics.checkNotNullParameter(token, "token");
                    if (str == null) {
                        return findCert(token);
                    }
                    TokenCert tokenCertWith = TokenCert.Companion.with(token);
                    tokenCertWith.auth(str);
                    return tokenCertWith;
                }
            });
            C1243830iMc.LIZ.add(new InterfaceC1243850iMe() { // from class: X.0iMo
                @Override // X.InterfaceC1243850iMe
                public final C1243840iMd LIZ(CertContext certContext) {
                    Intrinsics.checkNotNullParameter(certContext, "certContext");
                    return new C1243840iMd(0, "ignore");
                }

                @Override // X.InterfaceC1243850iMe
                public final C1243840iMd LIZJ(CertContext certContext) {
                    Intrinsics.checkNotNullParameter(certContext, "certContext");
                    return new C1243840iMd(0, "ignore");
                }

                /* JADX WARN: Removed duplicated region for block: B:42:0x0087  */
                @Override // X.InterfaceC1243850iMe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(final com.bytedance.bpea.basics.CertContext r12) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "certContext"
                        r6 = r12
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        boolean r0 = r1
                        if (r0 != 0) goto Lb
                        return
                    Lb:
                        java.lang.String[] r1 = r6.getEntryDataTypes()
                        r5 = 1
                        r4 = 0
                        if (r1 == 0) goto L32
                        java.lang.String r0 = "latitudeAndLongitude"
                        boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
                        if (r0 != r5) goto L32
                    L1b:
                        com.bytedance.bpea.basics.Cert r0 = r6.getCert()
                        r2 = 0
                        if (r0 == 0) goto L41
                        java.lang.String r3 = r0.certToken()
                        if (r3 == 0) goto L41
                        java.lang.String r1 = "bpea-auto"
                        r0 = 2
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r1, r4, r0, r2)
                        if (r0 != r5) goto L41
                        return
                    L32:
                        java.lang.String[] r1 = r6.getEntryDataTypes()
                        if (r1 == 0) goto Ld2
                        java.lang.String r0 = "locationSDK"
                        boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
                        if (r0 != r5) goto Ld2
                        goto L1b
                    L41:
                        com.bytedance.bpea.basics.Cert r9 = r6.getCert()
                        X.0iUk r0 = com.bytedance.bpea.core.BPEATransmit.Companion
                        r0.getClass()
                        com.bytedance.bpea.basics.Cert r10 = X.C1248870iUk.LIZ()
                        if (r9 == 0) goto Ld0
                        if (r10 != 0) goto Ld0
                        r7 = 0
                    L53:
                        if (r9 == 0) goto Lce
                        java.lang.String r1 = r9.certToken()
                    L59:
                        if (r10 == 0) goto Lcc
                        java.lang.String r0 = r10.certToken()
                    L5f:
                        boolean r0 = X.C1243960iMp.LIZ(r1, r0)
                        if (r0 == 0) goto L87
                        if (r9 == 0) goto L85
                        java.lang.String r1 = r9.authKey()
                    L6b:
                        if (r10 == 0) goto L83
                        java.lang.String r0 = r10.authKey()
                    L71:
                        boolean r0 = X.C1243960iMp.LIZ(r1, r0)
                        if (r0 == 0) goto L87
                        r8 = 1
                    L78:
                        kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZ
                        com.ss.android.ugc.aweme.compliance.business.bpea.BPEAAnnotationValidator$reportEvent$1 r5 = new com.ss.android.ugc.aweme.compliance.business.bpea.BPEAAnnotationValidator$reportEvent$1
                        r5.<init>()
                        com.bytedance.timonbase.utils.TMThreadUtils.LIZ(r5)
                        return
                    L83:
                        r0 = r2
                        goto L71
                    L85:
                        r1 = r2
                        goto L6b
                    L87:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "transmit cert is incorrect, check the cert [transmitCert is : "
                        r1.append(r0)
                        if (r10 == 0) goto Lca
                        java.lang.String r0 = r10.certToken()
                    L96:
                        r1.append(r0)
                        java.lang.String r0 = ", originCert is : "
                        r1.append(r0)
                        if (r9 == 0) goto Lc8
                        java.lang.String r0 = r9.certToken()
                    La4:
                        r1.append(r0)
                        java.lang.String r0 = ", dataType : "
                        r1.append(r0)
                        java.lang.String[] r0 = r6.getEntryDataTypes()
                        if (r0 == 0) goto Lbb
                        java.lang.String r2 = java.util.Arrays.toString(r0)
                        java.lang.String r0 = "toString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    Lbb:
                        r1.append(r2)
                        r0 = 93
                        r1.append(r0)
                        com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r8 = 0
                        goto L78
                    Lc8:
                        r0 = r2
                        goto La4
                    Lca:
                        r0 = r2
                        goto L96
                    Lcc:
                        r0 = r2
                        goto L5f
                    Lce:
                        r1 = r2
                        goto L59
                    Ld0:
                        r7 = 1
                        goto L53
                    Ld2:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1243950iMo.LIZIZ(com.bytedance.bpea.basics.CertContext):void");
                }
            });
        }
        EventManager eventManager = EventManager.INSTANCE;
        eventManager.setExceptionMonitor(new IException() { // from class: com.ss.android.ugc.aweme.legoImp.task.AsyncStackTask.run.2
            @Override // com.ss.android.ugc.bytex.async.stack.event.itf.IException
            public final void monitorThrowable(Throwable throwable, String message, Map<String, String> data) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(data, "data");
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new ALambdaS149S1200000_20(throwable, (Throwable) message, (String) data, (Map<String, String>) 6));
            }
        });
        eventManager.setTransmitMonitorEvent(new IMonitorEvent() { // from class: com.ss.android.ugc.aweme.legoImp.task.AsyncStackTask.run.3
            @Override // com.ss.android.ugc.bytex.async.stack.event.itf.IMonitorEvent
            public final boolean reportMonitorEvent(final String serviceName, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final int i, final boolean z2) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.AsyncStackTask$run$3$reportMonitorEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        TMDataCollector.INSTANCE.reportMonitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3, i, z2);
                        return Unit.INSTANCE;
                    }
                });
                return true;
            }
        });
    }
}
