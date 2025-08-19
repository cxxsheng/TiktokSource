package com.ss.android.ugc.aweme.legoImp.task.memory.hprof;

import X.C1238950iEk;
import X.C1261790ipa;
import X.C1261800ipb;
import X.C1262410iqa;
import X.C1262490iqi;
import X.C1262520iql;
import X.C1262550iqo;
import X.C1262610iqu;
import X.C468000IGt;
import X.InterfaceC1262540iqn;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.apm.ApmContext;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class LikoInitTask implements LegoTask {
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
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    public static boolean LIZ() {
        return TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "qtp");
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        if (LIZ()) {
            return WorkType.MAIN;
        }
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.0iqp] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        List<String> list;
        Log.d("LikoInitTask", "OpenLiko init");
        ABManager aBManager = ABManager.getInstance();
        int i = InterfaceC1262540iqn.LIZ;
        C1262490iqi c1262490iqi = (C1262490iqi) aBManager.getValueSafely(true, "open_liko_config", 31744, C1262490iqi.class, null);
        ABManager.getInstance().getValueSafely(true, "enable_launch_hprof_dump", 31744, C1238950iEk.class, null);
        if (c1262490iqi != null && c1262490iqi.LIZ) {
            Log.d("LikoInitTask", "Open init config open");
            if (ToolUtils.isMainProcess(context) || ((list = c1262490iqi.LJII) != null && list.contains(ApmContext.getCurrentProcessName()))) {
                C1261790ipa.LIZ(context);
                C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
                C1261800ipb c1261800ipb = c1262610iqu.LIZ;
                if (c1261800ipb != null) {
                    c1261800ipb.LJI.put(2, GsonUtil.toJson(c1262490iqi));
                    c1262610iqu.LJ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Open init process:");
                sb.append(ApmContext.getCurrentProcessName());
                Log.d("LikoInitTask", StringBuilderCache.release(sb));
                long j = Long.parseLong(C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0")) * 1000;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("open liko build_time");
                sb2.append(j);
                Log.d("LikoInitTask", StringBuilderCache.release(sb2));
                int i2 = c1262490iqi.LJIIIIZZ;
                if (i2 > 0 && j + (i2 * 24 * 60 * 60 * 1000) < System.currentTimeMillis()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("open liko fail build_time too old ");
                    sb3.append(c1262490iqi.LJIIIIZZ);
                    Log.d("LikoInitTask", StringBuilderCache.release(sb3));
                } else {
                    boolean z = c1262490iqi.LJI;
                    if (!z) {
                        HprofUploadImpl.Companion companion = HprofUploadImpl.LIZ;
                        synchronized (HprofUploadImpl.class) {
                            HprofUploadImpl.LIZ.LIZIZ(context, z);
                        }
                    }
                    int i3 = c1262490iqi.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("OpenLikoWithRate");
                    sb4.append(i3);
                    ALog.i("LikoInitTask", StringBuilderCache.release(sb4));
                    if (c1262490iqi.LJ > 0) {
                        int iNextInt = new SecureRandom().nextInt(c1262490iqi.LJ);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("open_rate：gc_pre ");
                        sb5.append(i3);
                        sb5.append(" randomResult ");
                        sb5.append(iNextInt);
                        ALog.i("LikoInitTask", StringBuilderCache.release(sb5));
                        if (iNextInt == 0) {
                            C1262410iqa c1262410iqa = LikoGcMonitor.LIZ;
                            Map<Integer, Integer> map = c1262490iqi.LJFF;
                            if (map != null && !map.isEmpty()) {
                                ArrayList arrayList = new ArrayList(map.size());
                                for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                                    arrayList.add(new Triple(Integer.valueOf(entry.getKey().intValue() / 100), Integer.valueOf(entry.getKey().intValue() % 100), entry.getValue()));
                                }
                                LikoGcMonitor.LIZJ = arrayList;
                            }
                        }
                    }
                }
            }
        } else if (ToolUtils.isMainProcess(context)) {
            LIZ();
        }
        if (LIZ() && ToolUtils.isMainProcess(context)) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContextManager.getApplicationContext(), new BroadcastReceiver() { // from class: X.0irA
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
                    Map<Integer, String> map2;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        if (intent != null) {
                            if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                        } else {
                            return;
                        }
                    } else if (intent == null) {
                        return;
                    }
                    String scene = intent.getStringExtra("sub_type");
                    String mappingUrl = intent.getStringExtra("mapping_url");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (!TextUtils.isEmpty(scene) && !TextUtils.isEmpty(mappingUrl)) {
                        Intrinsics.checkNotNull(scene);
                        Intrinsics.checkNotNull(mappingUrl);
                        ExecutorService executorService = C1259060ilB.LIZ;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(mappingUrl, "mappingUrl");
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("sub_type", scene);
                        linkedHashMap.put("mapping_url", mappingUrl);
                    }
                    C1262610iqu c1262610iqu2 = C1262610iqu.LIZIZ;
                    InterfaceC1262660iqz interfaceC1262660iqzLIZ = c1262610iqu2.LIZ(2);
                    if (interfaceC1262660iqzLIZ == null || !interfaceC1262660iqzLIZ.isOpen()) {
                        Intrinsics.checkNotNull(context2);
                        C1261790ipa.LIZ(context2);
                        String json = GsonUtil.toJson(C1262490iqi.LIZ());
                        C1261800ipb c1261800ipb2 = c1262610iqu2.LIZ;
                        if (c1261800ipb2 != null && (map2 = c1261800ipb2.LJI) != null) {
                            map2.put(2, json);
                        }
                        c1262610iqu2.LJ();
                    }
                    C1259060ilB.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), 4, false, linkedHashMap);
                }
            }, new IntentFilter("com.ss.android.ugc.aweme.hprof.dump"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContextManager.getApplicationContext(), new BroadcastReceiver() { // from class: X.0irB
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (intent != null) {
                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                                HprofUploadImpl.LIZ.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), true);
                            }
                        } else if (intent != null) {
                            HprofUploadImpl.LIZ.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), true);
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            }, new IntentFilter("com.ss.android.ugc.aweme.hprof.upload"));
        }
        if (ToolUtils.isMainProcess(context)) {
            final ?? r4 = new Object() { // from class: X.0iqp
            };
            C1262550iqo c1262550iqo = (C1262550iqo) ABManager.getInstance().getValueSafely(true, "biz_custom_dump_snapshot_config", 31744, C1262550iqo.class, C1262520iql.LIZ);
            if (c1262550iqo != null && c1262550iqo.LIZ()) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.ss.aweme.hprof.custom_dump");
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0ir9
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        int iLIZIZ;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (intent != null) {
                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                            } else {
                                return;
                            }
                        } else if (intent == null) {
                            return;
                        }
                        getClass();
                        C1262550iqo c1262550iqo2 = (C1262550iqo) ABManager.getInstance().getValueSafely(true, "biz_custom_dump_snapshot_config", 31744, C1262550iqo.class, C1262520iql.LIZ);
                        if (c1262550iqo2 != null) {
                            iLIZIZ = c1262550iqo2.LIZIZ();
                            if (iLIZIZ <= 0) {
                                return;
                            }
                        } else {
                            iLIZIZ = 100;
                        }
                        if (new SecureRandom().nextInt(iLIZIZ) == 0) {
                            String stringExtra = intent.getStringExtra("sub_type");
                            Map linkedHashMap = new LinkedHashMap();
                            if (!TextUtils.isEmpty(stringExtra)) {
                                Intrinsics.checkNotNull(stringExtra);
                                linkedHashMap = C1259060ilB.LIZ(stringExtra);
                            }
                            C1259060ilB.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), 4, false, linkedHashMap);
                        }
                    }
                };
                if (context != null) {
                    LocalBroadcastManager.getInstance(context).registerReceiver(broadcastReceiver, intentFilter);
                }
            }
        }
    }
}
