package com.ss.android.ugc.aweme.location;

import X.C1251670iZG;
import X.C1251720iZL;
import X.InterfaceC1251690iZI;
import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BootStatusMonitor {
    public static final LegoTask LIZ = new LaunchStatusMonitorTask();
    public static final C1251720iZL LIZIZ = new InterfaceC1251690iZI() { // from class: X.0iZL
        @Override // X.InterfaceC1251690iZI
        public final int getBootType() {
            return PerfServiceImpl.LIZ().getBootInfo().getBootType();
        }
    };
    public static final C1251670iZG LIZJ = new IBootTypeChangeListener() { // from class: X.0iZG
        @Override // com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener
        public final void onBootTypeChanged(int i) {
            C1251660iZF.LIZJ = System.currentTimeMillis();
            synchronized (C1251650iZE.LIZ) {
                C1251650iZE.LIZIZ = null;
                C1251650iZE.LIZLLL = false;
            }
            if (i != 2 && i != 3 && i != 4) {
                return;
            }
            boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-locate_after_hot_boot_or_warm_boot", "wwac");
            try {
                if (ABManager.getInstance().getBooleanValue(true, "location_try_hot_boot_locate", 31744, false)) {
                    SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-locate_after_hot_boot_or_warm_boot");
                    tokenCertWith.auth("wwac");
                    instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0iZH
                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationError(LocationException locationException) {
                            Intrinsics.checkNotNullParameter(locationException, "locationException");
                        }

                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationSuccess(LocationResult locationResult) {
                        }
                    });
                }
            } finally {
                if (zTransmitTokenInfo) {
                    BPEATransmit.restore();
                }
            }
        }
    };

    public static final class LaunchStatusMonitorTask implements LegoTask {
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
            return WorkType.APP_BACKGROUND;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            PerfServiceImpl.LIZ().getBootInfo().addBootTypeChangeListener(BootStatusMonitor.LIZJ);
        }
    }
}
