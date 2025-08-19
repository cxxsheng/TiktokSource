package com.bytedance.android.livesdk.performance.degrade;

import X.C137I;
import X.C2378081HwJ;
import X.C2378111HwM;
import X.C2378121HwN;
import X.C2378131HwO;
import X.C2378141HwP;
import X.C2378151HwQ;
import X.C2378161HwR;
import X.C282210Av2;
import X.C637000Orv;
import X.C934960aKR;
import X.C987680bhT;
import X.InterfaceC1013140cMX;
import X.InterfaceC1279060jHR;
import X.InterfaceC282230Av4;
import X.InterfaceC282240Av5;
import X.InterfaceC912590ZkM;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.aapleasure.AAPleasureRegister;
import com.bytedance.android.livesdk.performance.aapleasure.Level;
import com.bytedance.android.livesdk.performance.aapleasure.StrategyScene;
import com.bytedance.android.livesdk.performance.degrade.AAPleasureManager;
import com.bytedance.android.livesdkapi.service.IPerfBalanceService;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes49.dex */
public final class AAPleasureManager implements C137I, IPerfBalanceService {
    public final C2378111HwM a = new C2378111HwM(StrategyScene.preview);
    public final C2378131HwO b = new C2378131HwO(StrategyScene.experience);
    public final C2378151HwQ c = new C2378151HwQ(StrategyScene.power);
    public final C2378141HwP d = new C2378141HwP(StrategyScene.enhance);
    public final ExecutorService e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("aapleasure_manager"));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(205));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(445));
    public final ArrayList<Pair<String, Integer>> h = new ArrayList<>();
    public boolean i;
    public boolean j;
    public C2378121HwN k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super Integer, ? super Integer, Unit> f6893m;

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final float getHeartEffect() {
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = C2378081HwJ.LIZ;
        return C2378081HwJ.LJII;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final float getSpeedEffect() {
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = C2378081HwJ.LIZ;
        return C2378081HwJ.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final float getTimeEffect() {
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = C2378081HwJ.LIZ;
        return C2378081HwJ.LJIIIIZZ;
    }

    public AAPleasureManager() {
        System.currentTimeMillis();
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.1HwH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C935510aLK.LIZ.getValue().booleanValue()) {
                    AAPleasureRegister.LIZJ();
                    AAPleasureManager aAPleasureManager = this.a;
                    C2378071HwI c2378071HwI = new SSettingKey<C2378121HwN>() { // from class: X.1HwI
                        {
                            new C2378121HwN();
                            new C2378121HwN();
                        }
                    };
                    aAPleasureManager.k = c2378071HwI.getValue();
                    C2378121HwN c2378121HwN = this.a.k;
                    if (c2378121HwN != null && c2378121HwN.LIZJ()) {
                        C2378111HwM c2378111HwM = this.a.a;
                        c2378111HwM.getClass();
                        c2378111HwM.LIZJ = c2378071HwI.getValue();
                        this.a.a.LIZ.setPermission(1);
                        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                        if (interfaceC1279060jHRLIZ != null) {
                            this.a.LJ(interfaceC1279060jHRLIZ);
                        }
                        AnonymousClass1373.LIZJ(this.a);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final void subscribePerfCode(Function2<? super Integer, ? super Integer, Unit> perfCodeObserver) {
        Intrinsics.checkNotNullParameter(perfCodeObserver, "perfCodeObserver");
        this.f6893m = perfCodeObserver;
    }

    @Override // X.C137I
    public final void LIZIZ(C987680bhT profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!this.j) {
            LJ(profile);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final void subscribeProcess(Function1<? super Integer, Unit> processObserver) {
        Intrinsics.checkNotNullParameter(processObserver, "processObserver");
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = C2378081HwJ.LIZ;
        C2378081HwJ.LIZIZ = processObserver;
    }

    public final void LIZJ(final ArrayList<Pair<String, Integer>> arrayList) {
        final InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            if (((Boolean) this.f.getValue()).booleanValue()) {
                this.e.submit(new Runnable() { // from class: X.04Sp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(arrayList);
                        InterfaceC912590ZkM interfaceC912590ZkM = featureManager;
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            interfaceC912590ZkM.LJIILL((String) pair.getFirst(), pair.getSecond(), FeatureType.MONITOR);
                        }
                    }
                });
                return;
            }
            final ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.04Sq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<Pair<String, Integer>> arrayList3 = arrayList2;
                    InterfaceC912590ZkM interfaceC912590ZkM = featureManager;
                    Iterator<Pair<String, Integer>> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        Pair<String, Integer> next = it.next();
                        interfaceC912590ZkM.LJIILL(next.getFirst(), next.getSecond(), FeatureType.MONITOR);
                    }
                }
            });
        }
    }

    public final void LJFF(C934960aKR data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        float f = data.LJJJ;
        double d = data.LJJLIIIJ;
        float f2 = data.LJJLL;
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = C2378081HwJ.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator<C2378161HwR> it = C2378081HwJ.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C2378161HwR next = it.next();
            if (System.currentTimeMillis() - next.LIZ > 100000) {
                arrayList.add(next);
                C2378081HwJ.LJI -= next.LIZJ;
            }
        }
        C2378161HwR c2378161HwR = new C2378161HwR(jCurrentTimeMillis, f, d, f2);
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList2 = C2378081HwJ.LIZ;
        copyOnWriteArrayList2.removeAll(arrayList);
        copyOnWriteArrayList2.add(c2378161HwR);
        if (C2378081HwJ.LJI < 0.0d) {
            C2378081HwJ.LJI = 0.0d;
        }
        C2378081HwJ.LJI += d;
        boolean z2 = true;
        int size = 0;
        if (data.LJJLIIIJLLLLLLLZ < 20.0f) {
            z = true;
        } else {
            z = false;
        }
        C637000Orv.LIZLLL = z;
        C637000Orv.LJ = data.LJIIIIZZ;
        if (data.LJJLI != 2) {
            z2 = false;
        }
        int i = data.LJJJLIIL;
        C637000Orv.LIZIZ = z2;
        C637000Orv.LIZJ = i;
        if (copyOnWriteArrayList2.size() >= 5) {
            double d2 = C2378081HwJ.LJI;
            if (d2 >= 0.0d) {
                size = (int) (d2 / copyOnWriteArrayList2.size());
            }
        }
        C637000Orv.LJFF = size;
        final int iLIZ = C637000Orv.LIZ();
        if (iLIZ != this.l) {
            this.l = iLIZ;
            if (((Boolean) this.f.getValue()).booleanValue()) {
                this.e.submit(new Runnable() { // from class: X.04PT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC912590ZkM featureManager;
                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                            featureManager.LJIILL("live_resource_performance_risk", Integer.valueOf(iLIZ), FeatureType.MONITOR);
                        }
                    }
                });
            }
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.1HwK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IFeatureService iFeatureService;
                    InterfaceC912590ZkM featureManager;
                    AAPleasureManager aAPleasureManager = this.a;
                    Function2<? super Integer, ? super Integer, Unit> function2 = aAPleasureManager.f6893m;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(aAPleasureManager.b.LIZ.getActiveLevel().getLevel()), Integer.valueOf(iLIZ));
                    }
                    if (!((Boolean) this.a.f.getValue()).booleanValue() && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        featureManager.LJIILL("live_resource_performance_risk", Integer.valueOf(iLIZ), FeatureType.MONITOR);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final void updateFastModePermission(final int i) {
        C2378131HwO c2378131HwO = this.b;
        c2378131HwO.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" updatePermissionState:");
        sb.append(i);
        sb.append(' ');
        ALogger.d("AAPleasureManager", StringBuilderCache.release(sb));
        if (c2378131HwO.LIZ.getPermission() != i) {
            if (c2378131HwO.LIZ.getPermission() == 0 && c2378131HwO.LIZ.getPermission() != i && c2378131HwO.LIZ.getActiveLevel() != Level.Normal) {
                c2378131HwO.LIZ.setPermission(i);
                Collection<C282210Av2> collectionValues = AAPleasureRegister.LIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((C282210Av2) it.next()).LIZ(1);
                }
                C2378081HwJ.LIZIZ();
            } else {
                c2378131HwO.LIZ.setPermission(i);
                Function1<? super Integer, Unit> function1 = C2378081HwJ.LIZIZ;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(C2378081HwJ.LIZJ));
                }
            }
        }
        if (!((Boolean) this.f.getValue()).booleanValue()) {
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.04PU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC912590ZkM featureManager;
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        featureManager.LJIILL("live_resource_experience_permission_state", Integer.valueOf(i), FeatureType.MONITOR);
                    }
                }
            });
        } else {
            this.e.submit(new Runnable() { // from class: X.04PV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC912590ZkM featureManager;
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        featureManager.LJIILL("live_resource_experience_permission_state", Integer.valueOf(i), FeatureType.MONITOR);
                    }
                }
            });
        }
    }

    public final void LJ(InterfaceC1279060jHR perfProfile) {
        Level level;
        Pair<String, Integer> pair;
        Level level2;
        Intrinsics.checkNotNullParameter(perfProfile, "perfProfile");
        this.h.clear();
        C2378111HwM c2378111HwM = this.a;
        c2378111HwM.getClass();
        C2378121HwN c2378121HwN = c2378111HwM.LIZJ;
        if (c2378121HwN != null && c2378121HwN.LIZJ()) {
            if (c2378121HwN.LJI() == 1) {
                InterfaceC1013140cMX interfaceC1013140cMXLIZIZ = perfProfile.LIZIZ();
                if (interfaceC1013140cMXLIZIZ != null) {
                    float fLIZ = interfaceC1013140cMXLIZIZ.LIZ();
                    if (fLIZ < c2378121HwN.LIZ()) {
                        level2 = Level.Critical;
                    } else if (fLIZ < c2378121HwN.LJ()) {
                        level2 = Level.Serious;
                    } else {
                        level2 = Level.Normal;
                    }
                    pair = new Pair<>(c2378111HwM.LIZIZ, Integer.valueOf(level2.getLevel()));
                    this.h.add(pair);
                }
            } else {
                float fLIZJ = perfProfile.LIZIZ().LIZJ() - perfProfile.LIZIZ().LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("instantValue:");
                sb.append(perfProfile.LIZIZ().LIZJ());
                sb.append("， stableValue:");
                sb.append(perfProfile.LIZIZ().LIZ());
                sb.append(", diff:");
                sb.append(fLIZJ);
                ALogger.e("wujl", StringBuilderCache.release(sb));
                if (fLIZJ < c2378121HwN.LIZIZ()) {
                    level = Level.Critical;
                } else if (fLIZJ < c2378121HwN.LJFF()) {
                    level = Level.Serious;
                } else {
                    level = Level.Normal;
                }
                if (level.getLevel() < c2378111HwM.LIZLLL.getLevel()) {
                    c2378111HwM.LIZLLL = level;
                    c2378111HwM.LJ = System.currentTimeMillis();
                    pair = new Pair<>(c2378111HwM.LIZIZ, Integer.valueOf(level.getLevel()));
                } else if (level.getLevel() > c2378111HwM.LIZLLL.getLevel() && System.currentTimeMillis() - c2378111HwM.LJ > c2378121HwN.LIZLLL()) {
                    c2378111HwM.LIZLLL = level;
                    c2378111HwM.LJ = System.currentTimeMillis();
                    pair = new Pair<>(c2378111HwM.LIZIZ, Integer.valueOf(level.getLevel()));
                }
                this.h.add(pair);
            }
        }
        LIZJ(this.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r9) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.performance.degrade.AAPleasureManager.LJI(int):void");
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final boolean registerAtomicAbility(String label, String type, InterfaceC282240Av5 ability) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ability, "ability");
        if (!StringsKt__StringsJVMKt.startsWith$default(label, "live_resource_", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_resource_");
            sb.append(label);
            AAPleasureRegister.LIZIZ(StringBuilderCache.release(sb), ability);
            return true;
        }
        AAPleasureRegister.LIZIZ(label, ability);
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerfBalanceService
    public final boolean registerAtomicAbility(String label, String type, InterfaceC282230Av4 ability) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ability, "ability");
        if (!StringsKt__StringsJVMKt.startsWith$default(label, "live_resource_", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_resource_");
            sb.append(label);
            AAPleasureRegister.LIZIZ(StringBuilderCache.release(sb), ability);
            return true;
        }
        AAPleasureRegister.LIZIZ(label, ability);
        return true;
    }
}
