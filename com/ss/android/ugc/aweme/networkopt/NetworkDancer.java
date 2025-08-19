package com.ss.android.ugc.aweme.networkopt;

import X.C13WV;
import X.C20123313hk;
import X.C20150813mB;
import X.C20151913mM;
import X.C20152213mP;
import X.C385001Uv;
import X.InterfaceC1280800jKF;
import X.InterfaceC20151013mD;
import Y.ARunnableS343S0100000_4;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouseService;
import com.ss.android.ugc.aweme.feed.service.IGoldenHouseService;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.networkopt.platform.VvRadioNetKit;
import com.ss.android.ugc.aweme.networkopt.platform.XMWeakNetKit;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NetworkDancer {
    public static NetworkDancer LJIIJJI;
    public static boolean LJIIL;
    public static final Object LJIILIIL = new Object();
    public boolean LIZ;
    public boolean LIZIZ;
    public ARunnableS343S0100000_4 LIZJ;
    public ARunnableS343S0100000_4 LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public TransmitHandler LJFF;
    public long LJI;
    public boolean LJII;
    public WeakReference<InterfaceC20151013mD> LJIIIIZZ;
    public final ArrayList<C13WV> LJIIIZ;
    public final ArrayList<InterfaceC1280800jKF> LJIIJ;

    /* loaded from: classes3.dex */
    public class WeakNetInitTask implements LegoTask {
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
            Lazy lazy = ABConfig.LIZ;
            if (((Boolean) ABConfig.LJIJ.getValue()).booleanValue()) {
                return WorkType.BOOT_FINISH;
            }
            return WorkType.BACKGROUND;
        }

        public WeakNetInitTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            final NetworkDancer networkDancer = NetworkDancer.this;
            networkDancer.getClass();
            synchronized (NetworkDancer.LJIILIIL) {
                if (NetworkDancer.LJIIL) {
                    return;
                }
                Iterator<C13WV> it = networkDancer.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL();
                }
                NetworkDancer.LJIIL = true;
                if (((Boolean) ABConfig.LJIIZILJ.getValue()).booleanValue()) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.ss.android.ugc.aweme.debug.weak.net");
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0H1m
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
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            synchronized (NetworkDancer.LJIILIIL) {
                                Iterator<C13WV> it2 = networkDancer.LJIIIZ.iterator();
                                while (it2.hasNext()) {
                                    it2.next().LJIIIZ(new Bundle());
                                }
                            }
                        }
                    };
                    if (applicationContext != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, broadcastReceiver, intentFilter, null, null);
                    }
                }
            }
        }
    }

    public static NetworkDancer LIZIZ() {
        if (LJIIJJI == null) {
            synchronized (LJIILIIL) {
                if (LJIIJJI == null) {
                    LJIIJJI = new NetworkDancer();
                }
            }
        }
        return LJIIJJI;
    }

    public final Handler LIZ() {
        if (this.LJFF == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NetworkDancer_getHandler_mHandler");
            this.LJFF = transmitHandler;
        }
        return this.LJFF;
    }

    public final void LIZJ() {
        synchronized (LJIILIIL) {
            Iterator<C13WV> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ();
            }
        }
    }

    public final void LIZLLL() {
        synchronized (LJIILIIL) {
            Iterator<C13WV> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                it.next().LJFF();
            }
        }
    }

    public NetworkDancer() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NetworkDancer_<init>_mHandler");
        this.LJFF = transmitHandler;
        this.LJI = -1L;
        this.LJII = false;
        ArrayList<C13WV> arrayList = new ArrayList<>();
        this.LJIIIZ = arrayList;
        ArrayList<InterfaceC1280800jKF> arrayList2 = new ArrayList<>();
        this.LJIIJ = arrayList2;
        C20150813mB c20150813mB = new C20150813mB();
        arrayList.add(c20150813mB);
        arrayList.add(new C20151913mM());
        arrayList.add(new VvRadioNetKit());
        arrayList.add(new C20152213mP());
        arrayList.add(new XMWeakNetKit());
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("honor_dns_opt_ab", "com/ss/android/ugc/aweme/experiment/NetNDSOptAB", "default", false)) {
            arrayList2.add(c20150813mB);
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new WeakNetInitTask());
        transaction.commit();
    }

    public final void LJ(Bundle bundle) {
        IGoldenHouseService iGoldenHouseServiceLIZIZ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("弱信号接收：");
        sb.append(bundle);
        C20123313hk.LJI(StringBuilderCache.release(sb));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldenHouseService.class, false);
        if (serviceFromMap != null) {
            iGoldenHouseServiceLIZIZ = (IGoldenHouseService) serviceFromMap;
        } else {
            iGoldenHouseServiceLIZIZ = GoldenHouseService.LIZIZ();
        }
        if (iGoldenHouseServiceLIZIZ.isEnabled()) {
            iGoldenHouseServiceLIZIZ.LIZ();
        }
        WeakReference<InterfaceC20151013mD> weakReference = this.LJIIIIZZ;
        if (weakReference != null && weakReference.get() != null) {
            this.LJIIIIZZ.get().LIZ(bundle.getInt("type", 0), bundle.getInt("enteringTime", 0), bundle.getInt("leavingTime", 0));
        }
    }
}
