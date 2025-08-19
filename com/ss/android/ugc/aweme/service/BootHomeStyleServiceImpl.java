package com.ss.android.ugc.aweme.service;

import X.C1259950imc;
import X.C2237671CbK;
import X.C2237731CbQ;
import X.C997103oM;
import X.InterfaceC2237761CbT;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.BootHomeStyleDisableRelaunchExp;
import com.ss.android.ugc.aweme.experiment.BootHomeStyleExperiment;
import com.ss.android.ugc.aweme.experiment.BootHomeStyleTaskClearExp;
import com.ss.android.ugc.aweme.experiment.BootInflateExperiment;
import com.ss.android.ugc.aweme.experiment.BusinessStyleConfig;
import com.ss.android.ugc.aweme.experiment.HomeStyleConfig;
import com.ss.android.ugc.aweme.experiment.PlayMessageScheduleExp;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.service.PlayMessageScheduler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS166S1100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BootHomeStyleServiceImpl implements BootHomeStyleService {
    public static volatile BootHomeStyleServiceImpl LJIIL;
    public final Set<String> LIZIZ = new LinkedHashSet();
    public final List<C2237671CbK> LIZJ = new ArrayList();
    public final Set<String> LIZLLL = new LinkedHashSet();
    public final List<Pair<String, InterfaceC2237761CbT>> LJ = new ArrayList();
    public final List<Pair<String, Runnable>> LJFF = new ArrayList();
    public final TransmitHandler LJI;
    public final CopyOnWriteArraySet<String> LJII;
    public int LJIIIIZZ;
    public final Map<String, Integer> LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;

    public static BootHomeStyleServiceImpl LJIILLIIL() {
        if (LJIIL == null) {
            synchronized (BootHomeStyleServiceImpl.class) {
                if (LJIIL == null) {
                    LJIIL = new BootHomeStyleServiceImpl();
                }
            }
        }
        return LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void isDebugMode() {
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final boolean LJ() {
        return BootHomeStyleExperiment.LIZJ().getFixSplashCleanMode();
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJIIIZ() {
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LIZIZ() {
        if (((Boolean) BootHomeStyleDisableRelaunchExp.LIZ.getValue()).booleanValue()) {
            LJIILL("relaunch");
        }
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final boolean LIZJ() {
        if (BootHomeStyleExperiment.LIZIZ() != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final boolean LJIIJ() {
        BusinessStyleConfig businessStyleConfigLIZ = BootHomeStyleExperiment.LIZ("side");
        if (businessStyleConfigLIZ != null && businessStyleConfigLIZ.getRecoverOnlyByUser()) {
            return true;
        }
        return false;
    }

    public BootHomeStyleServiceImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BootHomeStyleServiceImpl_<init>_mainHandler");
        this.LJI = transmitHandler;
        this.LJII = new CopyOnWriteArraySet<>();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(868));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    public final boolean LJIJ() {
        if (BootHomeStyleExperiment.LIZJ().getSkipSplash() && ((Boolean) this.LJIIJ.getValue()).booleanValue()) {
            FeedCommonLogger.LIZ.i("BootHomeStyleService", "skip splash");
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            FeedCacheLoader.LIZ.getClass();
            callResult.value = Boolean.valueOf(FeedCacheLoader.LJI(true));
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void updateSetting() {
        HomeStyleConfig homeStyleConfig = BootHomeStyleExperiment.LIZ;
        ABManager aBManager = ABManager.getInstance();
        HomeStyleConfig homeStyleConfig2 = BootHomeStyleExperiment.LIZ;
        HomeStyleConfig homeStyleConfig3 = (HomeStyleConfig) aBManager.getValueSafely(true, "boot_home_style_config", 31744, HomeStyleConfig.class, homeStyleConfig2);
        if (homeStyleConfig3 != null) {
            homeStyleConfig2 = homeStyleConfig3;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("boot_home_style_config", 0);
        if (homeStyleConfig2.getStyles() != null && (!r0.isEmpty())) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeString("config", CollectionsKt___CollectionsKt.joinToString$default(homeStyleConfig2.getStyles(), Constants.ACCEPT_TIME_SEPARATOR_SERVER, null, null, 0, null, null, 62, null));
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeLong("maxDelayTime", homeStyleConfig2.getMaxDelayTime());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("liveDataDelay", homeStyleConfig2.getLiveDataDelay());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("timeoutTrigger", homeStyleConfig2.getTimeoutTrigger());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeLong("resumeDelayTime", homeStyleConfig2.getResumeDelayTime());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("skipSplash", homeStyleConfig2.getSkipSplash());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("fixSplashCleanMode", homeStyleConfig2.getFixSplashCleanMode());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("noCacheVideoTrigger", homeStyleConfig2.getNoCacheVideoTrigger());
            return;
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.clear();
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final boolean LJFF(int i) {
        if ((BootHomeStyleExperiment.LIZJ().getLiveDataDelay() & i) == i) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final boolean LIZLLL(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        HomeStyleConfig homeStyleConfig = BootHomeStyleExperiment.LIZ;
        if (BootHomeStyleExperiment.LIZ(business) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LIZ(String... businesses) {
        Intrinsics.checkNotNullParameter(businesses, "businesses");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            for (String str : businesses) {
                if (!this.LIZLLL.contains(str)) {
                    FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("soonRunTask：");
                    sb.append(str);
                    feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
                    LJIL(str);
                    LJIJJLI(str, BootInflateExperiment.LIZ(32));
                }
            }
            return;
        }
        "soonRunTask must be called in main thread".toString();
        throw new IllegalArgumentException("soonRunTask must be called in main thread");
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJIIL(final int i) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            int i2 = this.LJIIIIZZ;
            if (i2 >= 0 && (i2 & i) != i) {
                this.LJIIIIZZ = i2 | i;
                if (i == 8 && (((Number) PlayMessageScheduleExp.LIZ.getValue()).intValue() & 2) == 2) {
                    PlayMessageScheduler.LIZ.getClass();
                    PlayMessageScheduler playMessageSchedulerLIZ = PlayMessageScheduler.Companion.LIZ();
                    FeedCacheLoader.LIZ.getClass();
                    if (playMessageSchedulerLIZ.LIZ(FeedCacheLoader.LJFF())) {
                        AsyncStackHandler.postAtFrontOfQueue(this.LJI, new Runnable() { // from class: X.1CbR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJIJI(i);
                            }
                        });
                        return;
                    }
                }
                LJIJI(i);
                return;
            }
            return;
        }
        "onSceneChange must be called in main thread".toString();
        throw new IllegalArgumentException("onSceneChange must be called in main thread");
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJIILL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            if (this.LJIIIIZZ < 0) {
                return;
            }
            this.LJIIIIZZ = -1;
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancelDelay, ");
            sb.append(reason);
            feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
            List listLIZIZ = BootHomeStyleExperiment.LIZIZ();
            if (listLIZIZ != null) {
                Iterator it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    LJIL(((BusinessStyleConfig) it.next()).getBusiness());
                }
            }
            List<BusinessStyleConfig> listLIZIZ2 = BootHomeStyleExperiment.LIZIZ();
            if (listLIZIZ2 != null) {
                for (BusinessStyleConfig businessStyleConfig : listLIZIZ2) {
                    C1259950imc c1259950imc = C997103oM.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("home_style_");
                    sb2.append(businessStyleConfig.getBusiness());
                    c1259950imc.LIZIZ(StringBuilderCache.release(sb2), reason);
                    LJIJJLI(businessStyleConfig.getBusiness(), true);
                }
                return;
            }
            return;
        }
        "cancelDelay must be called in main thread".toString();
        throw new IllegalArgumentException("cancelDelay must be called in main thread");
    }

    public final void LJIJJ(final String str) {
        final ArrayList arrayList = new ArrayList();
        this.LIZLLL.add(str);
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJ, (Function1) new Function1<Pair<? extends String, ? extends InterfaceC2237761CbT>, Boolean>() { // from class: com.ss.android.ugc.aweme.service.BootHomeStyleServiceImpl$runDelayedInitTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends InterfaceC2237761CbT> pair) {
                boolean z;
                Pair<? extends String, ? extends InterfaceC2237761CbT> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                if (Intrinsics.areEqual(it.getFirst(), str)) {
                    arrayList.add(it.getSecond());
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runInitTask ");
        sb.append(str);
        sb.append(" size: ");
        sb.append(arrayList.size());
        feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2237761CbT) it.next()).LIZ();
        }
        if (this.LJII.contains(str)) {
            return;
        }
        synchronized (this.LJFF) {
            final ArrayList arrayList2 = new ArrayList();
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJFF, (Function1) new Function1<Pair<? extends String, ? extends Runnable>, Boolean>() { // from class: com.ss.android.ugc.aweme.service.BootHomeStyleServiceImpl$runDelayedInitTask$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends Runnable> pair) {
                    boolean z;
                    Pair<? extends String, ? extends Runnable> it2 = pair;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    if (Intrinsics.areEqual(it2.getFirst(), str)) {
                        arrayList2.add(it2.getSecond());
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            });
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((Runnable) it2.next()).run();
            }
            FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("businessFinishSet size: ");
            sb2.append(arrayList2.size());
            sb2.append(", pendingSize: ");
            sb2.append(((ArrayList) this.LJFF).size());
            feedCommonLogger2.i("BootHomeStyleService", StringBuilderCache.release(sb2));
            this.LJII.add(str);
        }
    }

    public final void LJIL(String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.LIZJ) {
            this.LIZIZ.add(str);
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZJ, (Function1) new ALambdaS166S1100000_41(str, (String) arrayList, (List<C2237671CbK>) 3));
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runPreloadTask ");
        sb.append(str);
        sb.append(" size: ");
        sb.append(arrayList.size());
        feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final C2237671CbK c2237671CbK = (C2237671CbK) it.next();
            FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("runTask ");
            sb2.append(c2237671CbK.LIZ);
            sb2.append(" scheduleType: ");
            sb2.append(c2237671CbK.LIZJ);
            feedCommonLogger2.i("BootHomeStyleService", StringBuilderCache.release(sb2));
            int i = c2237671CbK.LIZJ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        c2237671CbK.LIZIZ.LIZ();
                    } else {
                        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.1CbP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c2237671CbK.LIZIZ.LIZ();
                            }
                        });
                    }
                } else {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.1CbO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c2237671CbK.LIZIZ.LIZ();
                        }
                    });
                }
            } else if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                c2237671CbK.LIZIZ.LIZ();
            } else {
                this.LJI.post(new Runnable() { // from class: X.1CbN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2237671CbK.LIZIZ.LIZ();
                    }
                });
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e5, code lost:
    
        if (2 == r11) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(int r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.BootHomeStyleServiceImpl.LJIJI(int):void");
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJI(int i, String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        if (!((Boolean) BootHomeStyleTaskClearExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyOnCreate, fragment=");
        sb.append(fragmentName);
        sb.append(", hash=");
        sb.append(i);
        feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
        this.LJIIIZ.put(fragmentName, Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJIILIIL(Runnable task, final String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(task, "task");
        final C2237731CbQ c2237731CbQ = new C2237731CbQ(task);
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            LJIIZILJ(business, c2237731CbQ);
        } else {
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", new Throwable(), "delayInitTask call not in main");
            this.LJI.post(new Runnable() { // from class: X.1CbM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIZILJ(business, c2237731CbQ);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJII(String business, String reason) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            if (this.LIZLLL.contains(business)) {
                return;
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("home_style_");
            sb.append(business);
            c1259950imc.LIZIZ(StringBuilderCache.release(sb), reason);
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("immediatelyRunTask：");
            sb2.append(business);
            feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb2));
            LJIL(business);
            LJIJJLI(business, true);
            return;
        }
        "immediatelyRunTask must be called in main thread".toString();
        throw new IllegalArgumentException("immediatelyRunTask must be called in main thread");
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final boolean LJIIJJI(Runnable task, String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(task, "task");
        C2237731CbQ c2237731CbQ = new C2237731CbQ(task);
        if (BootHomeStyleExperiment.LIZ(business) != null && LJIJ() && this.LJIIIIZZ >= 0) {
            synchronized (this.LIZJ) {
                if (!this.LIZIZ.contains(business)) {
                    ((ArrayList) this.LIZJ).add(new C2237671CbK(c2237731CbQ, business));
                    return true;
                }
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delayPreloadTask add fail ");
                sb.append(business);
                sb.append(" run");
                feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
                c2237731CbQ.LIZ();
                return false;
            }
        }
        c2237731CbQ.LIZ();
        return false;
    }

    public final void LJIJJLI(final String str, boolean z) {
        long delayTime;
        BusinessStyleConfig businessStyleConfigLIZ = BootHomeStyleExperiment.LIZ(str);
        if (businessStyleConfigLIZ != null && businessStyleConfigLIZ.getRecoverOnlyByUser()) {
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("runInitTask call, but ");
            sb.append(str);
            sb.append(" recoverOnlyByUser = true");
            feedCommonLogger.w("BootHomeStyleService", StringBuilderCache.release(sb));
            return;
        }
        BusinessStyleConfig businessStyleConfigLIZ2 = BootHomeStyleExperiment.LIZ(str);
        if (businessStyleConfigLIZ2 != null) {
            delayTime = businessStyleConfigLIZ2.getDelayTime();
        } else {
            delayTime = 0;
        }
        if (z || (delayTime == 0 && Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())))) {
            LJIJJ(str);
        } else {
            this.LJI.postDelayed(new Runnable() { // from class: X.1CbS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJ(str);
                }
            }, delayTime);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJIILJJIL(Runnable task, String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(task, "task");
        BusinessStyleConfig businessStyleConfigLIZ = BootHomeStyleExperiment.LIZ(business);
        if (businessStyleConfigLIZ != null && businessStyleConfigLIZ.getRecoverOnlyByUser()) {
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delayAsyncInitTask not add, ");
            sb.append(business);
            sb.append(" recoverOnlyByUser = true");
            feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
            return;
        }
        if (LIZLLL(business) && LJIJ() && !this.LJII.contains(business)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.LJFF) {
                if (!this.LJII.contains(business)) {
                    ((ArrayList) this.LJFF).add(new Pair(business, task));
                    return;
                } else {
                    FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delayAsyncInitTask cost ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    feedCommonLogger2.i("BootHomeStyleService", StringBuilderCache.release(sb2));
                    task.run();
                    return;
                }
            }
        }
        task.run();
    }

    public final void LJIIZILJ(String str, InterfaceC2237761CbT interfaceC2237761CbT) {
        boolean z;
        BusinessStyleConfig businessStyleConfigLIZ = BootHomeStyleExperiment.LIZ(str);
        boolean z2 = true;
        if (businessStyleConfigLIZ != null && businessStyleConfigLIZ.getRecoverOnlyByUser()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delayInitTask not add, ");
            sb.append(str);
            sb.append(" recoverOnlyByUser = true");
            feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
            return;
        }
        if (businessStyleConfigLIZ == null || !LJIJ() || this.LJIIIIZZ < 0) {
            z2 = false;
        }
        if (!z2) {
            FeedCommonLogger feedCommonLogger2 = FeedCommonLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delayInitTask ");
            sb2.append(str);
            sb2.append(" run");
            feedCommonLogger2.i("BootHomeStyleService", StringBuilderCache.release(sb2));
            interfaceC2237761CbT.LIZ();
            return;
        }
        if (!this.LIZLLL.contains(str)) {
            ((ArrayList) this.LJ).add(TuplesKt.to(str, interfaceC2237761CbT));
            return;
        }
        FeedCommonLogger feedCommonLogger3 = FeedCommonLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("delayInitTask add fail ");
        sb3.append(str);
        sb3.append(" run");
        feedCommonLogger3.i("BootHomeStyleService", StringBuilderCache.release(sb3));
        interfaceC2237761CbT.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.BootHomeStyleService
    public final void LJIIIIZZ(int i, String fragmentName) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        if (!((Boolean) BootHomeStyleTaskClearExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyOnDestroyView, fragment=");
        sb.append(fragmentName);
        sb.append(", hash=");
        sb.append(i);
        feedCommonLogger.i("BootHomeStyleService", StringBuilderCache.release(sb));
        Integer num = (Integer) ((LinkedHashMap) this.LJIIIZ).get(fragmentName);
        if (num != null && num.intValue() == i) {
            this.LJIIIZ.remove(fragmentName);
            if (this.LJIIIIZZ < 0) {
                return;
            }
            feedCommonLogger.i("BootHomeStyleService", "notifyOnDestroyView clear tasks");
            List listLIZIZ = BootHomeStyleExperiment.LIZIZ();
            int iHashCode = fragmentName.hashCode();
            if (iHashCode != -944794165) {
                if (iHashCode != 1098676856) {
                    if (iHashCode == 1142609737 && fragmentName.equals("MainFragment") && listLIZIZ != null) {
                        arrayList = new ArrayList();
                        for (Object obj : listLIZIZ) {
                            if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"top_tab", "top_left", "top_right", "interactive"}).contains(((BusinessStyleConfig) obj).getBusiness())) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        return;
                    }
                } else if (fragmentName.equals("MainPageFragment") && listLIZIZ != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : listLIZIZ) {
                        if (CollectionsKt__CollectionsJVMKt.listOf("bottom_tab").contains(((BusinessStyleConfig) obj2).getBusiness())) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    return;
                }
            } else if (fragmentName.equals("MainRootFragment") && listLIZIZ != null) {
                arrayList = new ArrayList();
                for (Object obj3 : listLIZIZ) {
                    if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"side", "profile"}).contains(((BusinessStyleConfig) obj3).getBusiness())) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final String business = ((BusinessStyleConfig) it.next()).getBusiness();
                this.LIZLLL.add(business);
                CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJ, (Function1) new Function1<Pair<? extends String, ? extends InterfaceC2237761CbT>, Boolean>() { // from class: com.ss.android.ugc.aweme.service.BootHomeStyleServiceImpl$cancelInitTaskWithoutRun$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends InterfaceC2237761CbT> pair) {
                        Pair<? extends String, ? extends InterfaceC2237761CbT> it2 = pair;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return Boolean.valueOf(Intrinsics.areEqual(it2.getFirst(), business));
                    }
                });
                FeedCommonLogger.LIZ.i("BootHomeStyleService", "cancelInitTaskWithoutRun");
                if (!this.LJII.contains(business)) {
                    synchronized (this.LJFF) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJFF, (Function1) new Function1<Pair<? extends String, ? extends Runnable>, Boolean>() { // from class: com.ss.android.ugc.aweme.service.BootHomeStyleServiceImpl$cancelInitTaskWithoutRun$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends Runnable> pair) {
                                Pair<? extends String, ? extends Runnable> it2 = pair;
                                Intrinsics.checkNotNullParameter(it2, "it");
                                return Boolean.valueOf(Intrinsics.areEqual(it2.getFirst(), business));
                            }
                        });
                        this.LJII.add(business);
                    }
                }
            }
        }
    }
}
