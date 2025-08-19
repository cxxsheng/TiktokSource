package com.bytedance.ug.sdk.luckydog.task.newTimer;

import X.C1127650fLE;
import X.C1158070g8I;
import X.C20465214vn;
import X.C20475814xV;
import X.C20476914xg;
import X.C20477014xh;
import X.C20477714xo;
import X.C20479414y5;
import X.C20480214yD;
import X.C20480414yF;
import X.C20480714yI;
import X.C20480814yJ;
import X.C20481614yR;
import X.C20481714yS;
import X.C20481814yT;
import X.C20481914yU;
import X.InterfaceC1153320g0d;
import X.InterfaceC1153560g11;
import X.InterfaceC1222240hnn;
import X.InterfaceC1222280hnr;
import X.InterfaceC20473014x3;
import X.InterfaceC20477614xn;
import X.InterfaceC20477814xp;
import X.InterfaceC20480914yK;
import X.InterfaceC20481514yQ;
import X.InterfaceC470200IPf;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.pendant.LuckyDogPendantViewWrapper;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskSourceType;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyNewTimerManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static LuckyDogSchemaBean LIZLLL;
    public static InterfaceC1222240hnn LJ;
    public static InterfaceC1222280hnr LJFF;
    public static final CopyOnWriteArraySet<String> LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static String LJIILL;
    public static final LuckyNewTimerManager LJIILLIIL;

    public static C20481814yT LIZJ() {
        Lazy lazy = LJIIIIZZ;
        KProperty[] kPropertyArr = LIZ;
        return (C20481814yT) lazy.getValue();
    }

    public static C20481914yU LIZLLL() {
        Lazy lazy = LJII;
        KProperty[] kPropertyArr = LIZ;
        return (C20481914yU) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "timerRuleOnTeenMode", "getTimerRuleOnTeenMode()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/time/impl/LuckyTimerRuleOnTeenMode;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "timerRuleOnBasicMode", "getTimerRuleOnBasicMode()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/time/impl/LuckyTimerRuleOnBasicMode;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "timerRuleOnLogin", "getTimerRuleOnLogin()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/time/impl/LuckyTimerRuleOnLogin;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "pendantRuleOnBasicMode", "getPendantRuleOnBasicMode()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/pendant/LuckyPendantRuleOnBasicMode;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "pendantRuleOnTeenMode", "getPendantRuleOnTeenMode()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/pendant/LuckyPendantRuleOnTeenMode;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "pendantRuleOnLogin", "getPendantRuleOnLogin()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/pendant/LuckyPendantRuleOnLogin;");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "timerRuleOnBackground", "getTimerRuleOnBackground()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/time/impl/LuckyTimerRuleOnBackground;");
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LuckyNewTimerManager.class), "pendantRuleOnBackground", "getPendantRuleOnBackground()Lcom/bytedance/ug/sdk/luckydog/task/newTimer/pendant/LuckyPendantRuleOnBackground;");
        Reflection.property1(propertyReference1Impl8);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        LJIILLIIL = new LuckyNewTimerManager();
        LJI = new CopyOnWriteArraySet<>();
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(96));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(94));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(95));
        LJIIIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(90));
        LJIIJ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(92));
        LJIIJJI = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(91));
        LJIIL = lazy4;
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(93));
        LJIILIIL = lazy5;
        Lazy lazy6 = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(89));
        LJIILJJIL = lazy6;
        LuckyDogLogger.i("LuckyNewTimerManager", "init() called;");
        C1127650fLE.LIZIZ(InterfaceC20480914yK.class, new InterfaceC20480914yK() { // from class: X.12hg
            public final ConcurrentHashMap<String, Class<? extends InterfaceC20481314yO>> LIZ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<String, Class<? extends InterfaceC20481214yN>> LIZIZ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC20480914yK
            public final void LIZ(Class cls) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerPendantView() called; pendant = ");
                sb.append("crossover");
                sb.append(", clazz = ");
                sb.append(cls.getSimpleName());
                LuckyDogLogger.i("LuckyPendantViewService", StringBuilderCache.release(sb));
                if (!this.LIZ.contains("crossover")) {
                    this.LIZ.put("crossover", cls);
                }
            }

            @Override // X.InterfaceC20480914yK
            public final void LIZIZ(Class cls) {
                if (!this.LIZIZ.contains("crossover_counter")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("registerCounterPendantView() called; pendantId = ");
                    sb.append("crossover_counter");
                    sb.append(", clazz = ");
                    sb.append(cls.getSimpleName());
                    LuckyDogLogger.i("LuckyPendantViewService", StringBuilderCache.release(sb));
                    this.LIZIZ.put("crossover_counter", cls);
                }
            }

            @Override // X.InterfaceC20480914yK
            public final InterfaceC20481214yN LIZJ(String str) {
                try {
                    LuckyDogLogger.i("LuckyPendantViewService", "getCounterPendantView() called; pendantId = ".concat(str));
                    Class<? extends InterfaceC20481214yN> cls = this.LIZIZ.get(str);
                    if (cls == null) {
                        return null;
                    }
                    return cls.newInstance();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantViewService", "getCounterPendantView", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.i("LuckyPendantViewService", th.getLocalizedMessage());
                    return null;
                }
            }

            @Override // X.InterfaceC20480914yK
            public final InterfaceC20481314yO LIZLLL(String str) {
                LuckyDogLogger.i("LuckyPendantViewService", "getPendantView() called; pendantId = ".concat(str));
                try {
                    Class<? extends InterfaceC20481314yO> cls = this.LIZ.get(str);
                    if (cls == null) {
                        return null;
                    }
                    return cls.newInstance();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantViewService", "getPendantView", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.i("LuckyPendantViewService", th.getLocalizedMessage());
                    return null;
                }
            }
        });
        C1127650fLE.LIZIZ(InterfaceC1153320g0d.class, new InterfaceC1153320g0d() { // from class: X.0g0x
            public final ConcurrentHashMap<String, C1222370ho0> LIZ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<String, List<String>> LIZIZ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC1153530g0y>> LIZJ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC1153320g0d
            public final void LIZLLL(String str) {
                LIZIZ(str, null);
            }

            @Override // X.InterfaceC1153320g0d
            public final void LJ(String str) {
                LIZ(str, null);
            }

            @Override // X.InterfaceC1153320g0d
            public final void LJFF(InterfaceC1153530g0y interfaceC1153530g0y) {
                for (Map.Entry<String, CopyOnWriteArrayList<InterfaceC1153530g0y>> entry : this.LIZJ.entrySet()) {
                    if (entry.getValue().contains(interfaceC1153530g0y)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeSceneListener() scene对应的list中移除；scene = ");
                        sb.append(entry.getKey());
                        LuckyDogLogger.i("LuckySceneService", StringBuilderCache.release(sb));
                        entry.getValue().remove(interfaceC1153530g0y);
                    }
                }
            }

            public final void LJI(String str, C1222370ho0 c1222370ho0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleEnterScene() scene = ");
                sb.append(str);
                LuckyDogLogger.i("LuckySceneService", StringBuilderCache.release(sb));
                CopyOnWriteArrayList<InterfaceC1153530g0y> copyOnWriteArrayList = this.LIZJ.get(str);
                if (copyOnWriteArrayList != null) {
                    Iterator<InterfaceC1153530g0y> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LJIIIIZZ(str, c1222370ho0);
                    }
                }
            }

            public final void LJII(String str, C1222370ho0 c1222370ho0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleQuitScene() scene = ");
                sb.append(str);
                LuckyDogLogger.i("LuckySceneService", StringBuilderCache.release(sb));
                CopyOnWriteArrayList<InterfaceC1153530g0y> copyOnWriteArrayList = this.LIZJ.get(str);
                if (copyOnWriteArrayList != null) {
                    Iterator<InterfaceC1153530g0y> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LJIIJ(str, c1222370ho0);
                    }
                }
            }

            @Override // X.InterfaceC1153320g0d
            public final void LIZ(String str, C1222370ho0 c1222370ho0) {
                if (str != null) {
                    Gson gson = C1155680g4R.LIZ;
                    C1155680g4R.LIZJ("LuckyDogTimerComponent", "quitScene onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
                    this.LIZ.remove(str);
                    LJII(str, c1222370ho0);
                    Set<String> setKeySet = this.LIZJ.keySet();
                    Intrinsics.checkExpressionValueIsNotNull(setKeySet, "sceneListenerMap.keys");
                    List list = CollectionsKt___CollectionsKt.toList(setKeySet);
                    ArrayList arrayList = new ArrayList();
                    C493701pM.LIZ.getClass();
                    List listLIZ = C493601pL.LIZ(str, list, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("leaveScene() resList before = ");
                    sb.append(listLIZ);
                    LuckyDogLogger.i("LuckySceneService", StringBuilderCache.release(sb));
                    List<String> list2 = this.LIZIZ.get(str);
                    this.LIZIZ.remove(str);
                    if (list2 != null) {
                        for (Object obj : list2) {
                            Iterator<Map.Entry<String, List<String>>> it = this.LIZIZ.entrySet().iterator();
                            boolean z = true;
                            while (it.hasNext()) {
                                if (it.next().getValue().contains(obj)) {
                                    z = false;
                                }
                            }
                            if (z) {
                                ((ArrayList) listLIZ).add(obj);
                            }
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("leaveScene() resList before = ");
                    sb2.append(listLIZ);
                    LuckyDogLogger.i("LuckySceneService", StringBuilderCache.release(sb2));
                    ArrayList arrayList2 = (ArrayList) listLIZ;
                    if (!arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            if (!Intrinsics.areEqual(str2, str)) {
                                LJII(str2, this.LIZ.get(str2));
                                arrayList.add(str2);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            this.LIZ.remove(it3.next());
                        }
                    }
                }
            }

            @Override // X.InterfaceC1153320g0d
            public final void LIZIZ(String str, C1222370ho0 c1222370ho0) {
                C1222370ho0 c1222370ho02;
                C1222370ho0 c1222370ho03;
                if (str != null) {
                    Gson gson = C1155680g4R.LIZ;
                    C1155680g4R.LIZJ("LuckyDogTimerComponent", "enterScene onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str)), null);
                    ConcurrentHashMap<String, C1222370ho0> concurrentHashMap = this.LIZ;
                    if (c1222370ho0 != null) {
                        c1222370ho02 = c1222370ho0;
                    } else {
                        c1222370ho02 = new C1222370ho0(null, null, 7);
                    }
                    concurrentHashMap.put(str, c1222370ho02);
                    LJI(str, c1222370ho0);
                    Set<String> setKeySet = this.LIZJ.keySet();
                    Intrinsics.checkExpressionValueIsNotNull(setKeySet, "sceneListenerMap.keys");
                    List list = CollectionsKt___CollectionsKt.toList(setKeySet);
                    C493701pM.LIZ.getClass();
                    List<String> listLIZ = C493601pL.LIZ(str, list, true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enterScene() resList = ");
                    sb.append(listLIZ);
                    LuckyDogLogger.i("LuckySceneService", StringBuilderCache.release(sb));
                    ArrayList arrayList = (ArrayList) listLIZ;
                    if (!arrayList.isEmpty()) {
                        this.LIZIZ.put(str, listLIZ);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (!Intrinsics.areEqual(str2, str)) {
                                ConcurrentHashMap<String, C1222370ho0> concurrentHashMap2 = this.LIZ;
                                if (c1222370ho0 != null) {
                                    c1222370ho03 = c1222370ho0;
                                } else {
                                    c1222370ho03 = new C1222370ho0(null, null, 7);
                                }
                                concurrentHashMap2.put(str2, c1222370ho03);
                                LJI(str2, this.LIZ.get(str2));
                            }
                        }
                    }
                }
            }

            @Override // X.InterfaceC1153320g0d
            public final void LIZJ(InterfaceC1153530g0y interfaceC1153530g0y, List<String> list) {
                boolean z;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    LuckyDogLogger.i("LuckySceneService", "addSceneListener() scenes isNullOrEmpty");
                    return;
                }
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "addSceneListener onCall, update map of scene to listener", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scenes", list)), null);
                for (String str : list) {
                    if (this.LIZJ.containsKey(str)) {
                        CopyOnWriteArrayList<InterfaceC1153530g0y> copyOnWriteArrayList = this.LIZJ.get(str);
                        if (copyOnWriteArrayList == null) {
                            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                            this.LIZJ.put(str, copyOnWriteArrayList);
                        }
                        if (!copyOnWriteArrayList.contains(interfaceC1153530g0y)) {
                            copyOnWriteArrayList.add(interfaceC1153530g0y);
                            this.LIZJ.put(str, copyOnWriteArrayList);
                        }
                    } else {
                        CopyOnWriteArrayList<InterfaceC1153530g0y> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                        copyOnWriteArrayList2.add(interfaceC1153530g0y);
                        this.LIZJ.put(str, copyOnWriteArrayList2);
                    }
                }
                for (Map.Entry<String, C1222370ho0> entry : this.LIZ.entrySet()) {
                    String key = entry.getKey();
                    LuckyDogLogger.i("LuckySceneService", "addSceneListener() 回调当前的scene");
                    LIZIZ(key, entry.getValue());
                }
            }
        });
        C1127650fLE.LIZIZ(InterfaceC470200IPf.class, new InterfaceC470200IPf() { // from class: X.0IPb
            public final ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC470190IPe>> LIZ = new ConcurrentHashMap<>();
            public final CopyOnWriteArraySet<InterfaceC470180IPd> LIZIZ = new CopyOnWriteArraySet<>();

            @Override // X.InterfaceC470200IPf
            public final void LIZLLL(InterfaceC470180IPd interfaceC470180IPd) {
                LuckyDogLogger.i("LuckyPendantRuleService", "addRule() called;");
                if (interfaceC470180IPd != null && !this.LIZIZ.contains(interfaceC470180IPd)) {
                    this.LIZIZ.add(interfaceC470180IPd);
                }
            }

            @Override // X.InterfaceC470200IPf
            public final List<InterfaceC470180IPd> LIZJ(List<String> list) {
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    return arrayList;
                }
                Iterator<InterfaceC470180IPd> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC470180IPd next = it.next();
                    if (list.contains(next.LJFF())) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            }

            @Override // X.InterfaceC470200IPf
            public final void LIZ(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyRuleChanged() called; ruleId = ");
                sb.append(str);
                LuckyDogLogger.i("LuckyPendantRuleService", StringBuilderCache.release(sb));
                CopyOnWriteArrayList<InterfaceC470190IPe> copyOnWriteArrayList = this.LIZ.get(str);
                if (copyOnWriteArrayList != null) {
                    Iterator<InterfaceC470190IPe> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC470190IPe next = it.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("notifyRuleChanged() 执行回调onRuleChanged ruleId = ");
                        sb2.append(str);
                        LuckyDogLogger.i("LuckyPendantRuleService", StringBuilderCache.release(sb2));
                        next.LJFF(str);
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("notifyRuleChanged() list为空了 ruleId = ");
                sb3.append(str);
                LuckyDogLogger.i("LuckyPendantRuleService", StringBuilderCache.release(sb3));
            }

            @Override // X.InterfaceC470200IPf
            public final void LIZIZ(InterfaceC470190IPe interfaceC470190IPe) {
                if (interfaceC470190IPe == null) {
                    return;
                }
                for (Map.Entry<String, CopyOnWriteArrayList<InterfaceC470190IPe>> entry : this.LIZ.entrySet()) {
                    if (entry.getValue().contains(interfaceC470190IPe)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeListener() rule对应的list中移除；rule = ");
                        sb.append(entry.getKey());
                        LuckyDogLogger.i("LuckyPendantRuleService", StringBuilderCache.release(sb));
                        entry.getValue().remove(interfaceC470190IPe);
                    }
                }
            }

            @Override // X.InterfaceC470200IPf
            public final void LJ(InterfaceC470190IPe interfaceC470190IPe, List<String> list) {
                if (!list.isEmpty() && interfaceC470190IPe != null) {
                    for (String str : list) {
                        if (this.LIZ.containsKey(str)) {
                            CopyOnWriteArrayList<InterfaceC470190IPe> copyOnWriteArrayList = this.LIZ.get(str);
                            if (copyOnWriteArrayList == null) {
                                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                                this.LIZ.put(str, copyOnWriteArrayList);
                            }
                            if (!copyOnWriteArrayList.contains(interfaceC470190IPe)) {
                                copyOnWriteArrayList.add(interfaceC470190IPe);
                                this.LIZ.put(str, copyOnWriteArrayList);
                            }
                        } else {
                            CopyOnWriteArrayList<InterfaceC470190IPe> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                            copyOnWriteArrayList2.add(interfaceC470190IPe);
                            this.LIZ.put(str, copyOnWriteArrayList2);
                        }
                    }
                }
            }
        });
        C1127650fLE.LIZIZ(InterfaceC20481514yQ.class, new C1158070g8I());
        C1127650fLE.LIZIZ(InterfaceC20473014x3.class, new C20477014xh());
        C1127650fLE.LIZIZ(InterfaceC20477814xp.class, new C20476914xg());
        C1127650fLE.LIZIZ(InterfaceC20477614xn.class, new InterfaceC20477614xn() { // from class: X.0g14
            public final ConcurrentHashMap<String, List<InterfaceC1153600g15>> LIZ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<String, InterfaceC1153620g17> LIZIZ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC20477614xn
            public final void LIZ(InterfaceC1153600g15 interfaceC1153600g15) {
                if (interfaceC1153600g15 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<InterfaceC1153600g15>> entry : this.LIZ.entrySet()) {
                    String key = entry.getKey();
                    List<InterfaceC1153600g15> value = entry.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (InterfaceC1153600g15 interfaceC1153600g152 : value) {
                        if (Intrinsics.areEqual(interfaceC1153600g152, interfaceC1153600g15)) {
                            arrayList2.add(interfaceC1153600g152);
                        }
                    }
                    value.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList2));
                    if (value.isEmpty()) {
                        arrayList.add(key);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.LIZ.remove(it.next());
                }
            }

            @Override // X.InterfaceC20477614xn
            public final void LIZLLL(String str) {
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "notifyRuleMatch onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ruleId", str)), null);
                List<InterfaceC1153600g15> list = this.LIZ.get(str);
                if (list != null) {
                    for (InterfaceC1153600g15 interfaceC1153600g15 : list) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("notifyRuleMatch() 执行回调matchRule ruleId = ");
                        sb.append(str);
                        LuckyDogLogger.i("LuckyTimerRuleService", StringBuilderCache.release(sb));
                        interfaceC1153600g15.LIZ(str);
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyRuleMatch() list为空了 ruleId = ");
                sb2.append(str);
                LuckyDogLogger.i("LuckyTimerRuleService", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC20477614xn
            public final void LJ(String str) {
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "notifyRuleDisMatch onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ruleId", str)), null);
                List<InterfaceC1153600g15> list = this.LIZ.get(str);
                if (list != null) {
                    for (InterfaceC1153600g15 interfaceC1153600g15 : list) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("notifyRuleDisMatch() 执行回调disMatchRule ruleId = ");
                        sb.append(str);
                        LuckyDogLogger.i("LuckyTimerRuleService", StringBuilderCache.release(sb));
                        interfaceC1153600g15.LJ(str);
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyRuleDisMatch() list为空了 ruleId = ");
                sb2.append(str);
                LuckyDogLogger.i("LuckyTimerRuleService", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC20477614xn
            public final void LIZIZ(String str, InterfaceC1153620g17 interfaceC1153620g17) {
                if (interfaceC1153620g17 != null) {
                    LuckyDogLogger.i("LuckyTimerRuleService", "addRealRule() called;");
                    if (!this.LIZIZ.containsKey(str)) {
                        this.LIZIZ.put(str, interfaceC1153620g17);
                    }
                    if (interfaceC1153620g17.LJ()) {
                        LIZLLL(str);
                    }
                }
            }

            @Override // X.InterfaceC20477614xn
            public final ConcurrentLinkedQueue<String> LIZJ(InterfaceC1153600g15 interfaceC1153600g15, List<String> list) {
                InterfaceC1153620g17 interfaceC1153620g17;
                List<InterfaceC1153600g15> listPutIfAbsent;
                if (interfaceC1153600g15 == null) {
                    return new ConcurrentLinkedQueue<>();
                }
                ConcurrentLinkedQueue<String> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                if (list != null && !list.isEmpty()) {
                    for (String str : list) {
                        ConcurrentHashMap<String, List<InterfaceC1153600g15>> concurrentHashMap = this.LIZ;
                        List<InterfaceC1153600g15> listMutableListOf = concurrentHashMap.get(str);
                        if (listMutableListOf == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(str, (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(interfaceC1153600g15)))) != null) {
                            listMutableListOf = listPutIfAbsent;
                        }
                        List<InterfaceC1153600g15> list2 = listMutableListOf;
                        if (!list2.contains(interfaceC1153600g15)) {
                            list2.add(interfaceC1153600g15);
                        }
                        if (this.LIZIZ.containsKey(str) && (interfaceC1153620g17 = this.LIZIZ.get(str)) != null && interfaceC1153620g17.LJ()) {
                            concurrentLinkedQueue.add(str);
                        }
                    }
                    return concurrentLinkedQueue;
                }
                LuckyDogLogger.i("LuckyTimerRuleService", "addTimerHelperListener() ruleIds为空了");
                return concurrentLinkedQueue;
            }
        });
        C1127650fLE.LIZIZ(InterfaceC1153560g11.class, new InterfaceC1153560g11() { // from class: X.0g10
            public final ConcurrentLinkedQueue<String> LIZ = new ConcurrentLinkedQueue<>();
            public final ConcurrentHashMap<String, List<InterfaceC1153570g12>> LIZIZ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<String, Float> LIZJ = new ConcurrentHashMap<>();
            public final ConcurrentHashMap<String, List<String>> LIZLLL = new ConcurrentHashMap<>();

            @Override // X.InterfaceC1153560g11
            public final synchronized void updateProgress(float f) {
                for (Map.Entry<String, Float> entry : this.LIZJ.entrySet()) {
                    String key = entry.getKey();
                    float fFloatValue = entry.getValue().floatValue() - f;
                    this.LIZJ.put(key, Float.valueOf(fFloatValue));
                    if (fFloatValue <= 0) {
                        LIZJ(key);
                    }
                }
            }

            @Override // X.InterfaceC1153560g11
            public final synchronized void LIZ(InterfaceC1153570g12 interfaceC1153570g12) {
                if (interfaceC1153570g12 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<InterfaceC1153570g12>> entry : this.LIZIZ.entrySet()) {
                    String key = entry.getKey();
                    List<InterfaceC1153570g12> value = entry.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (InterfaceC1153570g12 interfaceC1153570g122 : value) {
                        if (Intrinsics.areEqual(interfaceC1153570g122, interfaceC1153570g12)) {
                            arrayList2.add(interfaceC1153570g122);
                        }
                    }
                    value.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList2));
                    if (value.isEmpty()) {
                        arrayList.add(key);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.LIZIZ.remove((String) it.next());
                }
            }

            @Override // X.InterfaceC1153560g11
            public final synchronized void LIZIZ(String str) {
                if (str == null) {
                    return;
                }
                C493601pL c493601pL = C493701pM.LIZ;
                Set<String> setKeySet = this.LIZIZ.keySet();
                Intrinsics.checkExpressionValueIsNotNull(setKeySet, "taskMap.keys");
                List list = CollectionsKt___CollectionsKt.toList(setKeySet);
                c493601pL.getClass();
                List<String> listLIZ = C493601pL.LIZ(str, list, true);
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "enableTiming onCall", MapsKt__MapsKt.mapOf(TuplesKt.to("action", str), TuplesKt.to("matchActionList", listLIZ)), null);
                if (true ^ ((ArrayList) listLIZ).isEmpty()) {
                    this.LIZLLL.put(str, listLIZ);
                    Iterator it = ((ArrayList) listLIZ).iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        List<InterfaceC1153570g12> list2 = this.LIZIZ.get(str2);
                        if (list2 != null) {
                            Iterator<T> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC1153570g12) it2.next()).LIZIZ(str2);
                            }
                        }
                    }
                }
                if (!this.LIZ.contains(str)) {
                    this.LIZ.add(str);
                }
            }

            @Override // X.InterfaceC1153560g11
            public final synchronized void LIZJ(String str) {
                if (str == null) {
                    return;
                }
                C493601pL c493601pL = C493701pM.LIZ;
                Set<String> setKeySet = this.LIZIZ.keySet();
                Intrinsics.checkExpressionValueIsNotNull(setKeySet, "taskMap.keys");
                List list = CollectionsKt___CollectionsKt.toList(setKeySet);
                c493601pL.getClass();
                List listLIZ = C493601pL.LIZ(str, list, false);
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "disableTiming onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action", str)), null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disableTiming() matchActionList before = ");
                sb.append(listLIZ);
                LuckyDogLogger.i("LuckyTimerActionService", StringBuilderCache.release(sb));
                List<String> list2 = this.LIZLLL.get(str);
                this.LIZLLL.remove(str);
                if (list2 != null) {
                    for (String str2 : list2) {
                        Iterator<Map.Entry<String, List<String>>> it = this.LIZLLL.entrySet().iterator();
                        boolean z = true;
                        while (it.hasNext()) {
                            if (it.next().getValue().contains(str2)) {
                                z = false;
                            }
                        }
                        if (z) {
                            ((ArrayList) listLIZ).add(str2);
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("disableTiming() matchActionList after = ");
                sb2.append(listLIZ);
                LuckyDogLogger.i("LuckyTimerActionService", StringBuilderCache.release(sb2));
                if (!((ArrayList) listLIZ).isEmpty()) {
                    Iterator it2 = ((ArrayList) listLIZ).iterator();
                    while (it2.hasNext()) {
                        String str3 = (String) it2.next();
                        List<InterfaceC1153570g12> list3 = this.LIZIZ.get(str3);
                        if (list3 != null) {
                            Iterator<T> it3 = list3.iterator();
                            while (it3.hasNext()) {
                                ((InterfaceC1153570g12) it3.next()).LIZJ(str3);
                            }
                        }
                    }
                }
                this.LIZ.remove(str);
                this.LIZJ.remove(str);
            }

            @Override // X.InterfaceC1153560g11
            public final synchronized List<String> LIZLLL(InterfaceC1153570g12 interfaceC1153570g12, List<String> list) {
                List<InterfaceC1153570g12> listPutIfAbsent;
                if (interfaceC1153570g12 != null) {
                    ArrayList arrayList = new ArrayList();
                    Gson gson = C1155680g4R.LIZ;
                    C1155680g4R.LIZJ("LuckyDogTimerComponent", "addActionListener onCall, update map of action to listener", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("actions", list)), null);
                    for (String str : list) {
                        ConcurrentHashMap<String, List<InterfaceC1153570g12>> concurrentHashMap = this.LIZIZ;
                        List<InterfaceC1153570g12> arrayList2 = concurrentHashMap.get(str);
                        if (arrayList2 == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayList2 = new ArrayList<>()))) != null) {
                            arrayList2 = listPutIfAbsent;
                        }
                        arrayList2.add(interfaceC1153570g12);
                        if (this.LIZ.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                    return arrayList;
                }
                return new ArrayList();
            }
        });
        InterfaceC20477614xn interfaceC20477614xn = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn != null) {
            LIZLLL().getClass();
            interfaceC20477614xn.LIZIZ("teen_mode", LIZLLL());
        }
        InterfaceC20477614xn interfaceC20477614xn2 = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn2 != null) {
            LIZJ().getClass();
            interfaceC20477614xn2.LIZIZ("basic_mode", LIZJ());
        }
        InterfaceC20477614xn interfaceC20477614xn3 = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn3 != null) {
            lazy.getValue().getClass();
            interfaceC20477614xn3.LIZIZ("login", (C20477714xo) lazy.getValue());
        }
        InterfaceC20477614xn interfaceC20477614xn4 = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn4 != null) {
            lazy5.getValue().getClass();
            interfaceC20477614xn4.LIZIZ("background", (C20479414y5) lazy5.getValue());
        }
        InterfaceC20480914yK interfaceC20480914yK = (InterfaceC20480914yK) C1127650fLE.LIZ(InterfaceC20480914yK.class);
        if (interfaceC20480914yK != null) {
            interfaceC20480914yK.LIZ(LuckyDogPendantViewWrapper.class);
        }
        InterfaceC20480914yK interfaceC20480914yK2 = (InterfaceC20480914yK) C1127650fLE.LIZ(InterfaceC20480914yK.class);
        if (interfaceC20480914yK2 != null) {
            interfaceC20480914yK2.LIZIZ(LuckyDogCounterPendantViewWrapper.class);
        }
        InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf != null) {
            interfaceC470200IPf.LIZLLL((C20481614yR) lazy2.getValue());
        }
        InterfaceC470200IPf interfaceC470200IPf2 = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf2 != null) {
            interfaceC470200IPf2.LIZLLL((C20481714yS) lazy3.getValue());
        }
        InterfaceC470200IPf interfaceC470200IPf3 = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf3 != null) {
            interfaceC470200IPf3.LIZLLL((C20480714yI) lazy4.getValue());
        }
        InterfaceC470200IPf interfaceC470200IPf4 = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf4 != null) {
            interfaceC470200IPf4.LIZLLL((C20480814yJ) lazy6.getValue());
        }
        CopyOnWriteArraySet<String> copyOnWriteArraySet = (CopyOnWriteArraySet) C20465214vn.LIZJ();
        LJI = copyOnWriteArraySet;
        String strLIZ = C20465214vn.LIZ(copyOnWriteArraySet);
        LIZJ = SharePrefHelper.getInstance().getPref("last_activity_id", "");
        if (!TextUtils.isEmpty(strLIZ)) {
            LIZIZ = strLIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reCreateTask() lastCrossToken = ");
            sb.append(LIZIZ);
            sb.append(", isEnableNewTimer = ");
            sb.append(C20475814xV.LIZ());
            LuckyDogLogger.i("LuckyNewTimerManager", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual("ack_count_type", SharePrefHelper.getInstance().getPref(strLIZ, ""))) {
                LuckyDogLogger.i("LuckyNewTimerManager", "createCountTask() called; ");
                String str = LIZIZ;
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                LIZ(str, LIZJ, LuckyCounterTaskSourceType.RECOVERY);
                return;
            }
            LuckyDogLogger.i("LuckyNewTimerManager", "createTask() called; ");
            String str2 = LIZIZ;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            LIZIZ(str2, LIZJ);
        }
    }

    public static void LIZIZ(String str, String str2) {
        if (!C20475814xV.LIZ()) {
            LuckyDogLogger.i("LuckyNewTimerManager", "createTask is LuckyNewTimerAB.isEnableNewTimer() = false");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_id", str2);
            jSONObject.put("cross_token", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.LuckyNewTimerManager", "cta", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyNewTimerManager", th.getLocalizedMessage());
        }
        InterfaceC20473014x3 interfaceC20473014x3 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
        if (interfaceC20473014x3 != null) {
            interfaceC20473014x3.LIZIZ("cross", str, jSONObject, new C20480214yD(str));
        }
    }

    public static void LJ(LuckyDogSchemaBean luckyDogSchemaBean, String str) {
        String crossToken;
        LuckyDogLogger.i("LuckyNewTimerManager", "setCrossToken() called; ");
        String str2 = null;
        if (luckyDogSchemaBean != null) {
            crossToken = luckyDogSchemaBean.getCrossToken();
        } else {
            crossToken = null;
        }
        LJIILL = crossToken;
        LIZLLL = luckyDogSchemaBean;
        if (luckyDogSchemaBean != null) {
            str2 = luckyDogSchemaBean.LIZIZ;
        }
        SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_flow_data", str2);
        if (crossToken != null) {
            SharePrefHelper.getInstance().setPref(crossToken, str);
            if (Intrinsics.areEqual(crossToken, LIZIZ)) {
                LuckyDogLogger.i("LuckyNewTimerManager", "setCrossToken() crossToken没有发生变化，return");
                return;
            }
            String str3 = LIZIZ;
            if (str3 != null) {
                LuckyDogLogger.i("LuckyNewTimerManager", "setCrossToken() 之前的crossToken不为空，移除任务 ");
                InterfaceC20473014x3 interfaceC20473014x3 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
                if (interfaceC20473014x3 != null) {
                    interfaceC20473014x3.LIZ(str3, false);
                }
                InterfaceC20477814xp interfaceC20477814xp = (InterfaceC20477814xp) C1127650fLE.LIZ(InterfaceC20477814xp.class);
                if (interfaceC20477814xp != null) {
                    interfaceC20477814xp.LIZ(str3, LuckyCounterTaskStatus.TASK_STATUS_FAILED);
                }
            }
            LIZIZ = crossToken;
            String activityId = luckyDogSchemaBean.getActivityId();
            if (activityId == null) {
                activityId = "";
            }
            LIZJ = activityId;
            SharePrefHelper.getInstance().setPref("last_activity_id", LIZJ);
            CopyOnWriteArraySet<String> copyOnWriteArraySet = LJI;
            copyOnWriteArraySet.clear();
            copyOnWriteArraySet.add(crossToken);
            C20465214vn.LIZLLL(copyOnWriteArraySet);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCrossToken() 新的crossToken = ");
            sb.append(crossToken);
            LuckyDogLogger.i("LuckyNewTimerManager", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual("ack_count_type", str)) {
                LuckyNewTimerManager luckyNewTimerManager = LJIILLIIL;
                String str4 = LIZJ;
                LuckyCounterTaskSourceType luckyCounterTaskSourceType = LuckyCounterTaskSourceType.SCHEMA;
                luckyNewTimerManager.getClass();
                LIZ(crossToken, str4, luckyCounterTaskSourceType);
                return;
            }
            LuckyNewTimerManager luckyNewTimerManager2 = LJIILLIIL;
            String str5 = LIZJ;
            luckyNewTimerManager2.getClass();
            LIZIZ(crossToken, str5);
        }
    }

    public static void LIZ(String str, String str2, LuckyCounterTaskSourceType luckyCounterTaskSourceType) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_id", str2);
            jSONObject.put("cross_token", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.LuckyNewTimerManager", "createCountTask", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyNewTimerManager", th.getLocalizedMessage());
        }
        InterfaceC20477814xp interfaceC20477814xp = (InterfaceC20477814xp) C1127650fLE.LIZ(InterfaceC20477814xp.class);
        if (interfaceC20477814xp != null) {
            interfaceC20477814xp.LIZJ(str, jSONObject, luckyCounterTaskSourceType, new C20480414yF(str));
        }
    }
}
