package com.ss.android.ugc.campaign.coin.task;

import X.AbstractC1107270eoM;
import X.C04CE;
import X.C0H0V;
import X.C1033403uD;
import X.C1034803uR;
import X.C1037303uq;
import X.C1039703vE;
import X.C1102720eh1;
import X.C1107600eot;
import X.C1107660eoz;
import X.C1107670ep0;
import X.C21032085r;
import X.C964640b6J;
import X.InterfaceC1039403vB;
import X.InterfaceC1102640egt;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106530enA;
import X.InterfaceC1106670enO;
import X.InterfaceC1106680enP;
import X.InterfaceC1107040enz;
import X.InterfaceC1107450eoe;
import X.InterfaceC1107740ep7;
import Y.ACallableS389S0100000_1;
import Y.AObjectS163S0100000_25;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.campaign.api.coin.bean.CoinCountDownTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.coin.service.DyDataAssistantService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS81S0100100_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class CoinTaskManager implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int z = 0;
    public final C1107600eot a;
    public final AbstractC1107270eoM b;
    public volatile String c;
    public volatile boolean d;
    public volatile boolean e;
    public final Lazy f;
    public final AtomicBoolean g;
    public volatile Function1<? super C1033403uD, Unit> h;
    public volatile Function0<Unit> i;
    public volatile Function1<? super C1033403uD, Unit> j;
    public volatile long k;
    public volatile String l;

    /* renamed from: m, reason: collision with root package name */
    public volatile String f13772m;
    public volatile String n;
    public volatile long o;
    public final HashSet<String> p;
    public long q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public String f13773t;
    public C0H0V u;
    public final InterfaceC1107740ep7 v;
    public boolean w;
    public String x;
    public final String y;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LJ() {
        CampaignLogger.INSTANCE.i("CoinTaskManager", "stopTask");
        AbstractC1107270eoM abstractC1107270eoM = this.b;
        if (abstractC1107270eoM != null) {
            abstractC1107270eoM.LIZ();
        }
        this.l = null;
        this.d = false;
        this.e = false;
        this.k = 0L;
    }

    public final void LIZ() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1107450eoe)) {
            obj = null;
        }
        InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(this, 425));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJ();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(AppContextManager.INSTANCE.getApplicationContext(), this.u);
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj == null) {
                CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            }
            Object obj2 = null;
            if (!(obj instanceof InterfaceC1107040enz)) {
                obj = null;
            }
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj3 == null) {
                CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            }
            if (obj3 instanceof InterfaceC1102640egt) {
                obj2 = obj3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.coi1", "odes", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CoinTaskManager", "Exception unregisterReceiver " + e);
        }
    }

    public final void LIZLLL(long j) {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1107450eoe)) {
            obj = null;
        }
        InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS81S0100100_25(this, j, 3));
        }
    }

    public final void LJFF(String reqFrom) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryGetTask: from ");
        sb.append(reqFrom);
        campaignLogger.i("CoinTaskManager", StringBuilderCache.release(sb));
        Object obj = null;
        if (this.d) {
            C1039703vE.LIZ.getClass();
            Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj2 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (obj2 instanceof InterfaceC1107450eoe) {
                obj = obj2;
            }
            InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZIZ(0L, new ALambdaS201S1100000_25(this, reqFrom, 16));
                return;
            }
            return;
        }
        if (this.e) {
            this.r++;
            C1039703vE.LIZ.getClass();
            Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj3 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            if (!(obj3 instanceof InterfaceC1107450eoe)) {
                obj3 = null;
            }
            InterfaceC1107450eoe interfaceC1107450eoe2 = (InterfaceC1107450eoe) obj3;
            if (interfaceC1107450eoe2 != null) {
                interfaceC1107450eoe2.LIZIZ(0L, new ALambdaS201S1100000_25(this, reqFrom, 17));
            }
            int i = this.s;
            String errorDesc = this.f13773t;
            Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
            MatchResult matchResultMatchEntire = new Regex("(.*Exception.*):.*").matchEntire(errorDesc);
            if (matchResultMatchEntire != null && (groupValues = matchResultMatchEntire.getGroupValues()) != null && groupValues.size() > 1) {
                errorDesc = groupValues.get(1);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", 0);
            eventMapBuilderNewBuilder.appendParam("error_code", i);
            eventMapBuilderNewBuilder.appendParam("error_desc", errorDesc);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_monitor_fcoin_stucked", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobUploadTaskFail", "(IILjava/lang/String;)V", "0");
            int iElapsedRealtime = (int) ((SystemClock.elapsedRealtime() - this.q) / 1000);
            int i2 = this.r;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("type", reqFrom);
            eventMapBuilderNewBuilder2.appendParam("stuck_time", iElapsedRealtime);
            eventMapBuilderNewBuilder2.appendParam("retry_times", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_monitor_fcoin_stuck_resume", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "com.ss.android.ugc.campaign.coin.CoinMobClickHelper", "mobCoinStuckResume", "(Ljava/lang/String;II)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.0enj] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0H0V, android.content.BroadcastReceiver] */
    public CoinTaskManager(C1107600eot c1107600eot, LifecycleOwner lifecycleOwner, AbstractC1107270eoM mTimerGroup) {
        ArrayList<String> arrayListLJIIJJI;
        ArrayList<String> arrayListLJIIJJI2;
        final int iLJIIL;
        ArrayList<String> arrayListLJIIJJI3;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mTimerGroup, "mTimerGroup");
        this.a = c1107600eot;
        this.b = mTimerGroup;
        this.c = "default";
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(561));
        this.g = new AtomicBoolean(false);
        this.p = new HashSet<>();
        this.s = -1;
        this.f13773t = "";
        this.x = "";
        this.y = "coin_time";
        lifecycleOwner.getLifecycle().addObserver(this);
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) (obj instanceof InterfaceC1106670enO ? obj : null);
        if (interfaceC1106670enO != 0) {
            interfaceC1106670enO.LIZIZ(lifecycleOwner, new InterfaceC1106680enP() { // from class: X.0enj
                @Override // X.InterfaceC1106680enP
                public final void onAppBackground() {
                }

                @Override // X.InterfaceC1106680enP
                public final void onAppForeground() {
                    this.LIZ.LJFF("switch_foreground");
                }
            });
        }
        if (c1107600eot != null && (arrayListLJIIJJI3 = c1107600eot.LJIIJJI()) != null && arrayListLJIIJJI3.contains("network_resume")) {
            try {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Object systemService = applicationContext.getSystemService("connectivity");
                if ((systemService instanceof ConnectivityManager) && ((ConnectivityManager) systemService) != null) {
                    ?? r2 = new BroadcastReceiver() { // from class: X.0H0V
                        public AsyncContext _async_context;

                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context, Intent intent) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ(context, intent);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public final void LIZ(Context context, Intent intent) {
                            Object systemService2;
                            ConnectivityManager connectivityManager;
                            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            Unit unit = null;
                            if (context == null) {
                                systemService2 = null;
                            } else {
                                try {
                                    systemService2 = context.getSystemService("connectivity");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.CoinTaskManager$addNetworkResumeRetry$1$1$1", "com_ss_android_ugc_campaign_coin_task_CoinTaskManager$addNetworkResumeRetry$1$1$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                    CampaignLogger.INSTANCE.e("CoinTaskManager", "Exception when receive broadcast: " + e);
                                    if (context != null) {
                                        try {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this);
                                            unit = Unit.INSTANCE;
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ta.CoinTaskManager$addNetworkResumeRetry$1$1$1", "com_ss_android_ugc_campaign_coin_task_CoinTaskManager$addNetworkResumeRetry$1$1$1__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            return;
                                        }
                                    }
                                    Result.m1866constructorimpl(unit);
                                    return;
                                }
                            }
                            if ((systemService2 instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService2) != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                                this.LIZ.LJFF("network_resume");
                            }
                        }
                    };
                    this.u = r2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, r2, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.coi1", "anetres3ret", "java/lang/Exception", ProfileManager.VERSION);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception when cold start trigger init ");
                sb2.append(e);
                campaignLogger2.e("CoinTaskManager", StringBuilderCache.release(sb2));
            }
        }
        C1107600eot c1107600eot2 = this.a;
        if (c1107600eot2 != null && (arrayListLJIIJJI2 = c1107600eot2.LJIIJJI()) != null && arrayListLJIIJJI2.contains("scroll_video") && (iLJIIL = this.a.LJIIL()) != 0) {
            C1039703vE.LIZ.getClass();
            Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inject not found: ");
                sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb3));
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) (obj2 instanceof InterfaceC1107040enz ? obj2 : null);
            if (interfaceC1103330ei0 != null) {
                interfaceC1103330ei0.LJIIL(lifecycleOwner, new Observer() { // from class: X.0eoN
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj3) {
                        String str;
                        C1104270ejW c1104270ejW = (C1104270ejW) obj3;
                        CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("videoLiveDataObserver: ");
                        sb4.append(c1104270ejW);
                        campaignLogger4.d("CoinTaskManager", StringBuilderCache.release(sb4));
                        AbstractC1107270eoM abstractC1107270eoM = this.a.b;
                        if (abstractC1107270eoM != null && abstractC1107270eoM.LIZLLL() && this.a.e) {
                            HashSet<String> hashSet = this.a.p;
                            if (c1104270ejW == null || (str = c1104270ejW.LIZ) == null) {
                                str = "";
                            }
                            hashSet.add(str);
                        }
                        int size = this.a.p.size();
                        if (size != 0 && size % iLJIIL == 0 && this.a.k + 60000 <= System.currentTimeMillis()) {
                            this.a.LJFF("scroll_video");
                        }
                    }
                });
            }
        }
        C1107600eot c1107600eot3 = this.a;
        if (c1107600eot3 != null && (arrayListLJIIJJI = c1107600eot3.LJIIJJI()) != null && arrayListLJIIJJI.contains("switch_tab")) {
            C1039703vE.LIZ.getClass();
            Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj3 == null) {
                CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inject not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb4));
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) (obj3 instanceof InterfaceC1102640egt ? obj3 : null);
            if (interfaceC1103330ei02 != null) {
                interfaceC1103330ei02.LJIIL(lifecycleOwner, new AObjectS163S0100000_25(this, 33));
            }
        }
        C1039703vE.LIZ.getClass();
        Object obj4 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class));
        if (obj4 == null) {
            CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("inject not found: ");
            sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class).getQualifiedName());
            campaignLogger5.e("CampaignServiceManager", StringBuilderCache.release(sb5));
        }
        InterfaceC1107740ep7 interfaceC1107740ep7 = (InterfaceC1107740ep7) (obj4 instanceof InterfaceC1107740ep7 ? obj4 : null);
        this.v = interfaceC1107740ep7 != null ? interfaceC1107740ep7.LIZ("CoinManager") : null;
    }

    public static void LIZIZ(CoinTaskManager coinTaskManager, boolean z2, Function1 function1, int i) {
        String reqFrom;
        boolean z3;
        C1107670ep0 value;
        String strLJIIJJI = null;
        if ((i & 2) != 0) {
            reqFrom = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            reqFrom = null;
        }
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        synchronized (coinTaskManager) {
            Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1isFromReOpenCoin=");
            sb.append(CoinHideManager.LIZ);
            campaignLogger.i("coinHideManager", StringBuilderCache.release(sb));
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj instanceof InterfaceC1106530enA)) {
                obj = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
            if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin() && !C1037303uq.LIZ()) {
                Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
                if (obj2 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                }
                if (!(obj2 instanceof InterfaceC1039403vB)) {
                    obj2 = null;
                }
                InterfaceC1039403vB interfaceC1039403vB = (InterfaceC1039403vB) obj2;
                if (interfaceC1039403vB != null && (value = interfaceC1039403vB.getValue()) != null) {
                    strLJIIJJI = value.LJIIJJI();
                }
                if (!Intrinsics.areEqual(strLJIIJJI, "unlogin_count_task")) {
                    campaignLogger.w("CoinTaskManager", "getTask: not login");
                    return;
                }
            }
            if (coinTaskManager.k + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL > System.currentTimeMillis()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getTask: retry too fast, forNotFilter:");
                sb4.append(z2);
                campaignLogger.w("CoinTaskManager", StringBuilderCache.release(sb4));
                if (!z2) {
                    return;
                }
            }
            AbstractC1107270eoM abstractC1107270eoM = coinTaskManager.b;
            if (abstractC1107270eoM != null && abstractC1107270eoM.a) {
                campaignLogger.w("CoinTaskManager", "getTask: has start task");
                return;
            }
            coinTaskManager.k = System.currentTimeMillis();
            try {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("from getTask to getTaskFromRemote, reqFrom = ");
                sb5.append(reqFrom);
                sb5.append(", canRetry = ");
                sb5.append(z3);
                campaignLogger.d("CoinTaskManager", StringBuilderCache.release(sb5));
                coinTaskManager.LIZJ(reqFrom, function1, z3, z2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.coi1", "gta", "java/lang/Exception", ProfileManager.VERSION);
                coinTaskManager.d = true;
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("CoinTaskManager getTask: throw = ");
                sb6.append(e);
                campaignLogger2.e("CoinTaskManager", StringBuilderCache.release(sb6));
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:(8:47|(1:49)|50|(1:52)|53|(1:55)(1:62)|56|(2:60|61))|(2:226|63)|(3:228|64|(2:66|67))|72|(1:74)|75|(1:77)|78|(1:82)|83|(2:85|(1:87))(0)|88|(1:90)|91|(1:93)|94|(1:96)(1:98)|97|217|99|219|100|(1:102)(1:103)|104|221|105|(1:119)(1:109)|110|(1:118)(1:114)|115|225|(6:117|215|120|(2:122|124)(1:123)|125|126)(15:127|(3:129|(1:131)(1:158)|132)|133|(2:135|(1:156)(1:139))(1:157)|140|(2:142|(1:154)(1:146))(1:155)|147|(1:161)(2:153|(1:160))|(1:163)|164|(1:195)(5:172|(5:174|(1:188)(1:178)|179|(1:190)(2:187|189)|191)|192|(2:194|196)|197)|198|223|210|211)) */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x04e6, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04e8, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04ea, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04eb, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04ed, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04ee, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02aa A[Catch: Exception -> 0x04ea, TryCatch #2 {Exception -> 0x04ea, blocks: (B:100:0x0277, B:102:0x02aa), top: B:219:0x0277 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0338 A[Catch: Exception -> 0x04e8, TryCatch #3 {Exception -> 0x04e8, blocks: (B:105:0x02b0, B:107:0x02ed, B:109:0x02f3, B:110:0x02f7, B:112:0x031b, B:114:0x0321, B:115:0x0325, B:117:0x0338), top: B:221:0x02b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0370 A[Catch: Exception -> 0x04e6, TryCatch #5 {Exception -> 0x04e6, blocks: (B:124:0x0365, B:125:0x0368, B:123:0x0361, B:127:0x0370, B:129:0x037b, B:132:0x038d, B:133:0x038f, B:135:0x0395, B:137:0x039f, B:139:0x03a5, B:140:0x03a9, B:142:0x03af, B:144:0x03b9, B:146:0x03bf, B:147:0x03c3, B:149:0x03c9, B:151:0x03d3, B:153:0x03d9, B:160:0x03f9, B:163:0x0400, B:164:0x0406, B:166:0x042b, B:169:0x0433, B:172:0x043d, B:174:0x0443, B:176:0x044d, B:178:0x0453, B:179:0x0457, B:181:0x045f, B:183:0x0469, B:185:0x046f, B:191:0x047c, B:192:0x047f, B:196:0x04d3, B:197:0x04da, B:198:0x04dc, B:195:0x04a7, B:155:0x03e0, B:157:0x03eb), top: B:225:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r31, kotlin.jvm.functions.Function1 r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.task.CoinTaskManager.LIZJ(java.lang.String, kotlin.jvm.functions.Function1, boolean, boolean):void");
    }

    public final synchronized void LJII(String pendantVersion, String reqFrom, Function1 function1, boolean z2, boolean z3) {
        String str;
        Intrinsics.checkNotNullParameter(pendantVersion, "pendantVersion");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        this.x = pendantVersion;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin() && !C1037303uq.LIZ()) {
            CampaignLogger.INSTANCE.i("CoinTaskManager", "uploadTask: not login");
            return;
        }
        String str2 = this.l;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            if (this.k + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL > System.currentTimeMillis() && !z3) {
                CampaignLogger.INSTANCE.i("CoinTaskManager", "uploadTask: retry too fast");
                if (Intrinsics.areEqual(this.f13772m, str2)) {
                    this.f13772m = "";
                }
                return;
            }
            C1107660eoz.LIZJ(Boolean.valueOf(z2), reqFrom);
            this.k = System.currentTimeMillis();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = (jCurrentTimeMillis2 - ((28800000 + jCurrentTimeMillis2) % 86400000)) / 86400000;
                if (j > C1037303uq.LIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C1037303uq.LIZ = j;
                C1033403uD c1033403uD = Server.LIZ.uploadTask(reqFrom, str2, pendantVersion, str, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode(), C04CE.LIZIZ.getPendantFoldState()).get();
                Intrinsics.checkNotNull(c1033403uD);
                LJI(c1033403uD, str2, jCurrentTimeMillis, reqFrom, z2, function1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.coi1", "upta", "java/lang/Exception", ProfileManager.VERSION);
                this.e = true;
                Object value = this.f.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((BehaviorSubject) value).onNext(new C1033403uD(new C1034803uR(0, 0L, "", 0, null, null, Boolean.FALSE, null, null, null, null, null), new C1102720eh1(null, false), 0));
                this.p.clear();
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CoinTaskManager uploadTask: throw = ");
                sb2.append(e);
                campaignLogger2.e("CoinTaskManager", StringBuilderCache.release(sb2));
                this.s = -1;
                this.f13773t = e.toString();
                this.q = SystemClock.elapsedRealtime();
                C1107660eoz.LIZIZ(null, Boolean.valueOf(z2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request error: ");
                sb3.append(e.getMessage());
                C21032085r.LIZ(-1, System.currentTimeMillis() - jCurrentTimeMillis, "/aweme/ughun/incentive/task_done/", StringBuilderCache.release(sb3));
            }
            return;
        }
        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CoinTaskManager uploadTask:  token isNullOrBlank, from ");
        sb4.append(reqFrom);
        campaignLogger3.e("CoinTaskManager", StringBuilderCache.release(sb4));
    }

    public final void LJI(C1033403uD it, String token, long j, String reqFrom, boolean z2, Function1 function1) {
        C964640b6J assistantGuide;
        Long lLJFF;
        String strLJI;
        boolean hasNext;
        CoinPendantConf coinPendantConfLIZIZ;
        CoinPendantCapsule pendantCommonCapsule;
        CoinCountDownTask countDownTask;
        CoinPendantConf coinPendantConfLIZIZ2;
        CoinCountDownTask countDownTask2;
        CoinCountDownTask countDownTask3;
        CoinCountDownTask countDownTask4;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Task.callInBackground(new ACallableS389S0100000_1(it, 43));
        IDataAssistantService iDataAssistantServiceLIZ = DyDataAssistantService.LIZ();
        CoinPendantConf coinPendantConfLIZIZ3 = it.LIZ().LIZIZ();
        String taskId = null;
        if (coinPendantConfLIZIZ3 != null) {
            assistantGuide = coinPendantConfLIZIZ3.getAssistantGuide();
        } else {
            assistantGuide = null;
        }
        iDataAssistantServiceLIZ.notifyLuckyBagGuideTime(assistantGuide);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadTask: ");
        sb.append(it);
        campaignLogger.i("CoinTaskManager", StringBuilderCache.release(sb));
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((BehaviorSubject) value).onNext(it);
        C21032085r.LIZ(it.LIZLLL(), System.currentTimeMillis() - j, "/aweme/ughun/incentive/task_done/", "");
        boolean z3 = true;
        if (it.LIZIZ().LIZIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadTask: needRetry = ");
            sb2.append(it);
            sb2.append(", canRetry = ");
            sb2.append(z2);
            campaignLogger.e("CoinTaskManager", StringBuilderCache.release(sb2));
            this.e = true;
            if (z2) {
                LJII(this.x, reqFrom, function1, false, true);
            } else {
                this.p.clear();
                this.s = it.LIZLLL();
                this.f13773t = "";
                this.q = SystemClock.elapsedRealtime();
            }
            C1107660eoz.LIZIZ(it, Boolean.valueOf(z2));
            return;
        }
        this.e = false;
        if (function1 != null) {
            function1.invoke(it);
        }
        this.r = 0;
        if (C1037303uq.LIZ()) {
            CoinPendantConf coinPendantConfLIZIZ4 = it.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ4 != null && (countDownTask4 = coinPendantConfLIZIZ4.getCountDownTask()) != null) {
                lLJFF = countDownTask4.getNextCycleTime();
            } else {
                lLJFF = null;
            }
        } else {
            lLJFF = it.LIZ().LJFF();
        }
        if (C1037303uq.LIZ()) {
            CoinPendantConf coinPendantConfLIZIZ5 = it.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ5 != null && (countDownTask3 = coinPendantConfLIZIZ5.getCountDownTask()) != null) {
                strLJI = countDownTask3.getNextToken();
            } else {
                strLJI = null;
            }
        } else {
            strLJI = it.LIZ().LJI();
        }
        if (C1037303uq.LIZ() && (coinPendantConfLIZIZ2 = it.LIZ().LIZIZ()) != null && (countDownTask2 = coinPendantConfLIZIZ2.getCountDownTask()) != null) {
            hasNext = countDownTask2.getHasNext();
            if (!hasNext) {
                C1037303uq.LIZIZ = true;
            }
        } else {
            hasNext = true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("uploadTask: success, time = ");
        sb3.append(lLJFF);
        sb3.append(", t = ");
        sb3.append(strLJI);
        sb3.append(", realHasNext = ");
        sb3.append(hasNext);
        campaignLogger.d("CoinTaskManager", StringBuilderCache.release(sb3));
        if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI) && lLJFF != null && lLJFF.longValue() > 0 && hasNext) {
            campaignLogger.i("CoinTaskManager", "uploadTask: success");
            this.l = strLJI;
            AbstractC1107270eoM abstractC1107270eoM = this.b;
            if (abstractC1107270eoM != null) {
                CoinPendantConf coinPendantConfLIZIZ6 = it.LIZ().LIZIZ();
                if (coinPendantConfLIZIZ6 != null && (countDownTask = coinPendantConfLIZIZ6.getCountDownTask()) != null) {
                    taskId = countDownTask.getTaskId();
                }
                if (!Intrinsics.areEqual(taskId, "600610") || (coinPendantConfLIZIZ = it.LIZ().LIZIZ()) == null || (pendantCommonCapsule = coinPendantConfLIZIZ.getPendantCommonCapsule()) == null || !pendantCommonCapsule.isValid()) {
                    z3 = false;
                }
                abstractC1107270eoM.LJIILIIL(z3);
            }
            CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
            if (!CrowdIncentiveService.LJFF(it.LIZ().LIZIZ(), lLJFF.longValue())) {
                LIZLLL(lLJFF.longValue());
            }
        } else {
            LIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("CoinTaskManager uploadTask: noTask = ");
            sb4.append(it);
            sb4.append(", time = ");
            sb4.append(lLJFF);
            sb4.append(", token = ");
            sb4.append(token);
            campaignLogger.e("CoinTaskManager", StringBuilderCache.release(sb4));
        }
        C1107660eoz.LIZIZ(it, Boolean.valueOf(z2));
    }
}
