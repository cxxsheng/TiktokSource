package com.ss.android.ugc.aweme.compliance.protection.teenmode.task;

import X.C01QW;
import X.C819790Vz4;
import Y.ACallableS397S0100000_10;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes3.dex */
public final class NetworkObserveTask implements LegoTask {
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

    public final void LIZ(Context context) {
        boolean z;
        String simpleName = Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no compliance setting in cache is ");
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZ() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        CrashlyticsWrapper.log(simpleName, StringBuilderCache.release(sb));
        CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), "try get compliance setting");
        MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class);
        if (mainTabPreferences == null) {
            return;
        }
        if (mainTabPreferences.getShouldShowPrivacyPolicyDialog(true)) {
            CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), "should show privacy dialog, do not call compliance setting");
        } else {
            Task.callInBackground(new ACallableS397S0100000_10((Function0) new ALambdaS535S0200000_10(context, this, 11), 21));
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        Object systemService;
        Context applicationContext;
        Boolean boolLIZ = C01QW.LIZ().LIZ();
        if (boolLIZ != null && !boolLIZ.booleanValue()) {
            CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), "cannot run network observer task due to downgrade");
            return;
        }
        CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), "run network observer task");
        final ConnectivityManager connectivityManager = null;
        if (context != null) {
            systemService = context.getSystemService("connectivity");
        } else {
            systemService = null;
        }
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12);
                CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), "register network callback");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(builder.build(), new ConnectivityManager.NetworkCallback() { // from class: X.0H5I
                        public AsyncContext _async_context;

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                Intrinsics.checkNotNullParameter(network, "network");
                                super.onAvailable(network);
                                this.LIZ(context);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ta.net43", "regnetcal1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), e.toString());
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(NetworkObserveTask.class).getSimpleName(), "register receiver");
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, new BroadcastReceiver() { // from class: X.0H5H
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

            public final void LIZ(Context context2, Intent intent) {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                try {
                    ConnectivityManager connectivityManager2 = connectivityManager;
                    Boolean boolValueOf = null;
                    if (connectivityManager2 != null) {
                        networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager2);
                    } else {
                        networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
                    }
                    String simpleName = Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName();
                    StringBuilder sb = new StringBuilder("network info is available status: ");
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                        boolValueOf = Boolean.valueOf(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable());
                    }
                    sb.append(boolValueOf);
                    CrashlyticsWrapper.log(simpleName, sb.toString());
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                        this.LIZ(context2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee.ta.NetworkObserveTask$registerReceiver$1", "com_ss_android_ugc_aweme_compliance_protection_teenmode_task_NetworkObserveTask$registerReceiver$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName(), e2.toString());
                }
            }
        }, intentFilter);
    }
}
