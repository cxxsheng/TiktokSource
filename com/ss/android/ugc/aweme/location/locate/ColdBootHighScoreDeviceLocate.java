package com.ss.android.ugc.aweme.location.locate;

import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.utils.LazyInitUtils;
import com.ss.android.ugc.aweme.legoImp.configservice.LaunchTimeProviderServiceImpl;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.locate.ColdBootHighScoreDeviceLocate;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ColdBootHighScoreDeviceLocate {
    public static String LIZIZ;
    public static long LIZLLL;
    public static final ColdBootHighScoreDeviceLocate LIZ = new ColdBootHighScoreDeviceLocate();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);

    public static final class HighScoreDeviceLocateTask implements LegoTask {
        public final long a = System.currentTimeMillis();
        public Long b;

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
        public final String key() {
            return "ahead_locate";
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

        public final void LIZ() {
            this.b = Long.valueOf(System.currentTimeMillis());
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (!companion.isLocationEnabled()) {
                synchronized (ColdBootHighScoreDeviceLocate.LIZ) {
                    if (ColdBootHighScoreDeviceLocate.LIZIZ == null) {
                        ColdBootHighScoreDeviceLocate.LIZIZ = "bpea-try_to_locate_during_cold_boot";
                    }
                }
                LIZJ("lack of location permission", false);
                return;
            }
            SimpleLocationHelper instance = companion.getINSTANCE();
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-try_to_locate_during_cold_boot");
            tokenCertWith.auth("wwac");
            instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0iZ8
                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationSuccess(LocationResult locationResult) {
                    this.a.LIZJ(null, true);
                }

                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                public final void onLocationError(LocationException locationException) {
                    Intrinsics.checkNotNullParameter(locationException, "locationException");
                    this.a.LIZJ(locationException.toString(), false);
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            long longValue;
            Scheduler schedulerComputation = Schedulers.computation();
            Runnable runnable = new Runnable() { // from class: X.0iZ5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ColdBootHighScoreDeviceLocate.HighScoreDeviceLocateTask highScoreDeviceLocateTask = this.a;
                    highScoreDeviceLocateTask.getClass();
                    boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-try_to_locate_during_cold_boot", "wwac");
                    try {
                        highScoreDeviceLocateTask.LIZ();
                    } finally {
                        if (zTransmitTokenInfo) {
                            BPEATransmit.restore();
                        }
                    }
                }
            };
            IPerfService iPerfServiceLIZ = PerfServiceImpl.LIZ();
            if (iPerfServiceLIZ != null && iPerfServiceLIZ.newUserFirstLaunchOptEnable()) {
                longValue = 2000;
            } else {
                longValue = ABManager.getInstance().getLongValue(true, "high_locate_task_delay_time", 31744, 0L);
            }
            schedulerComputation.scheduleDirect(runnable, longValue, TimeUnit.MILLISECONDS);
        }

        public final void LIZJ(String str, boolean z) {
            String str2;
            long jLongValue;
            long jCurrentTimeMillis = System.currentTimeMillis();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilder.appendParam("success", str2);
            String str3 = "undefined";
            if (!z) {
                if (str == null) {
                    str = "undefined";
                } else if (str.length() > 100) {
                    str = str.substring(0, 100);
                    Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                }
                eventMapBuilder.appendParam("fail_reason", str);
            }
            String str4 = ColdBootHighScoreDeviceLocate.LIZIZ;
            if (str4 != null) {
                str3 = str4;
            }
            eventMapBuilder.appendParam("cert_token", str3);
            eventMapBuilder.appendParam("commit_time", this.a - ColdBootHighScoreDeviceLocate.LIZ());
            Long l = this.b;
            if (l == null) {
                jLongValue = -1;
            } else {
                jLongValue = l.longValue() - ColdBootHighScoreDeviceLocate.LIZ();
            }
            eventMapBuilder.appendParam("execute_time", jLongValue);
            eventMapBuilder.appendParam("finish_time", jCurrentTimeMillis - ColdBootHighScoreDeviceLocate.LIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("location_for_highscore_device_cold_boot_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.location.locate.ColdBootHighScoreDeviceLocate", "com.ss.android.ugc.aweme.location.locate.ColdBootHighScoreDeviceLocate$HighScoreDeviceLocateTask", "mobLocateResult", "(ZLjava/lang/String;)V", "0");
        }
    }

    public static long LIZ() {
        AtomicInteger atomicInteger = LIZJ;
        if (atomicInteger.get() < 2 && LIZLLL == 0) {
            LazyInitUtils.initValueSafe(atomicInteger, new Runnable() { // from class: X.0iZB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ColdBootHighScoreDeviceLocate.LIZLLL = LaunchTimeProviderServiceImpl.LIZ().getLaunchTime();
                }
            });
        }
        return LIZLLL;
    }
}
