package com.ss.android.ugc.aweme.utils;

import Y.AConsumerS183S0000000_20;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class LocationStateHelper {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile long LIZLLL;
    public static volatile boolean LJ;

    static {
        new LocationStateHelper();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (!LIZIZ) {
            return true;
        }
        if (((Boolean) LocationStateOptAB.LIZLLL.getValue()).booleanValue() && LIZ) {
            return true;
        }
        long jLongValue = ((Number) LocationStateOptAB.LJFF.getValue()).longValue();
        if (jLongValue > 0 && System.currentTimeMillis() - LIZLLL > jLongValue) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LocationStateOptAB.isCacheEnable()) {
            if (LIZ()) {
                synchronized (Reflection.getOrCreateKotlinClass(LocationStateHelper.class)) {
                    if (LIZ()) {
                        if (!LIZJ) {
                            Lego.INSTANCE.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.utils.LocationStateHelper$initBasicMonitor$1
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
                                public final void run(Context context) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), new BroadcastReceiver() { // from class: X.0Gzr
                                        public AsyncContext _async_context;

                                        @Override // android.content.BroadcastReceiver
                                        public final void onReceive(Context context2, Intent intent) {
                                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                            try {
                                                LIZ(context2, intent);
                                            } finally {
                                                CallbackContextCarrier.restore(zReplay);
                                            }
                                        }

                                        public static void LIZ(Context context2, Intent intent) {
                                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                                PlayerJatoHelper.onReceiverReceive();
                                            }
                                            Intrinsics.checkNotNullParameter(context2, "context");
                                            Intrinsics.checkNotNullParameter(intent, "intent");
                                            if (TextUtils.equals("android.location.MODE_CHANGED", intent.getAction())) {
                                                LocationStateHelper.dispatchStateChanged("receiver");
                                            }
                                        }
                                    }, new IntentFilter("android.location.MODE_CHANGED"));
                                }
                            });
                            if (((Boolean) LocationStateOptAB.LIZLLL.getValue()).booleanValue()) {
                                AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(Schedulers.io()).subscribe(new AConsumerS183S0000000_20(1));
                            }
                            LIZJ = true;
                        }
                        LJ = SimpleLocationHelper.Companion.isLocationEnabled(ApplicationHolder.getApplication().getApplicationContext());
                        long jCurrentTimeMillis = 0;
                        if (((Number) LocationStateOptAB.LJFF.getValue()).longValue() > 0) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        LIZLLL = jCurrentTimeMillis;
                        LIZIZ = true;
                    }
                }
            }
            return LJ;
        }
        return SimpleLocationHelper.Companion.isLocationEnabled();
    }

    @JvmStatic
    public static final void dispatchStateChanged(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (Reflection.getOrCreateKotlinClass(LocationStateHelper.class)) {
            LIZIZ = false;
        }
    }
}
