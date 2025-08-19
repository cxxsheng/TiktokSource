package com.bytedance.ug.sdk.luckybird.incentive.taskservice.scheduler;

import X.C1137170faa;
import X.C1137200fad;
import X.C1137210fae;
import X.C1137240fah;
import X.C1137290fam;
import X.C1137370fau;
import X.C1137440fb1;
import X.C790710UtG;
import X.InterfaceC1137250fai;
import X.InterfaceC1137490fb6;
import X.InterfaceC1137500fb7;
import X.InterfaceC1137580fbF;
import X.InterfaceC782870Ugc;
import Y.AComparatorS72S0000000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyUserStateName;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.scheduler.TaskDispatcher;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.NormalSlideVideoTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayCompletedVideoTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.SlideAndPlayVideoTask;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS438S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskDispatcher {
    public static C1137290fam LJFF;
    public static volatile boolean LJI;
    public static final ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> LIZIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<InterfaceC1137500fb7> LIZJ = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, IBaseTask> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, BehaviorSubject<IBaseTask>> LJ = new ConcurrentHashMap<>();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(125));

    public static String LIZIZ() {
        InterfaceC1137250fai interfaceC1137250faiLIZ;
        C790710UtG currentScene;
        String str;
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad == null || (interfaceC1137250faiLIZ = c1137200fad.LIZ()) == null || (currentScene = interfaceC1137250faiLIZ.getCurrentScene()) == null || (str = currentScene.LIZ) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0fb2] */
    public static void LIZJ() {
        InterfaceC782870Ugc interfaceC782870UgcLIZIZ;
        InterfaceC782870Ugc interfaceC782870UgcLIZIZ2;
        InterfaceC782870Ugc interfaceC782870UgcLIZIZ3;
        InterfaceC1137250fai interfaceC1137250faiLIZ;
        if (LJI) {
            return;
        }
        LJI = true;
        TaskDataModel.LIZIZ.add(new InterfaceC1137490fb6() { // from class: X.0fao
            @Override // X.InterfaceC1137490fb6
            public final void LIZ(C1137290fam c1137290fam) {
                C1137350fas c1137350fas;
                Object obj;
                if (c1137290fam == null) {
                    C1137170faa.LIZ(4, "TaskDispatcher", "pendant component release");
                    InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
                    if (interfaceC1134780fWjLIZ != null) {
                        interfaceC1134780fWjLIZ.release();
                        return;
                    }
                    return;
                }
                C1137290fam c1137290fam2 = TaskDispatcher.LJFF;
                Object obj2 = null;
                boolean z = true;
                if (c1137290fam == c1137290fam2 && (c1137350fas = c1137290fam.LIZJ) != null && (obj = c1137350fas.LIZJ) != null) {
                    C1137350fas c1137350fas2 = c1137290fam2.LIZJ;
                    if (c1137350fas2 != null) {
                        obj2 = c1137350fas2.LIZJ;
                    }
                    if (obj.equals(obj2)) {
                        C1137170faa.LIZ(4, "TaskDispatcher", "12incentive data is same return");
                        return;
                    }
                }
                TaskDispatcher.LJFF = c1137290fam;
                ConcurrentHashMap<String, IBaseTask> concurrentHashMap = TaskDispatcher.LIZLLL;
                IBaseTask playVideoTask = concurrentHashMap.get(C1137440fb1.LIZIZ(c1137290fam));
                if (playVideoTask == null) {
                    TaskDispatcher.LJII.getValue().getClass();
                    String strLIZIZ = C1137440fb1.LIZIZ(c1137290fam);
                    switch (strLIZIZ.hashCode()) {
                        case -1658660950:
                            if (!strLIZIZ.equals("SLIDE_AND_PLAY")) {
                                return;
                            }
                            playVideoTask = new SlideAndPlayVideoTask(c1137290fam);
                            break;
                        case -489950199:
                            if (!strLIZIZ.equals("SLIDE_UP")) {
                                return;
                            }
                            playVideoTask = new NormalSlideVideoTask(c1137290fam);
                            break;
                        case 361501408:
                            if (!strLIZIZ.equals("PLAY_COMPLETED")) {
                                return;
                            }
                            playVideoTask = new PlayCompletedVideoTask(c1137290fam);
                            break;
                        case 1921254284:
                            if (!strLIZIZ.equals("NORMAL_PLAY")) {
                                return;
                            }
                            playVideoTask = new PlayVideoTask(c1137290fam);
                            break;
                        default:
                            return;
                    }
                    concurrentHashMap.put(C1137440fb1.LIZIZ(c1137290fam), playVideoTask);
                    if (playVideoTask == null) {
                        return;
                    }
                } else {
                    z = false;
                }
                ConcurrentHashMap<String, BehaviorSubject<IBaseTask>> concurrentHashMap2 = TaskDispatcher.LJ;
                BehaviorSubject<IBaseTask> behaviorSubjectCreate = concurrentHashMap2.get(C1137440fb1.LIZIZ(c1137290fam));
                if (behaviorSubjectCreate == null) {
                    behaviorSubjectCreate = BehaviorSubject.create();
                    Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                }
                behaviorSubjectCreate.onNext(playVideoTask);
                concurrentHashMap2.put(C1137440fb1.LIZIZ(c1137290fam), behaviorSubjectCreate);
                if (z) {
                    playVideoTask.LJFF(IBaseTask.STATUS.INIT);
                    C1137170faa.LIZ(3, "TaskDispatcher", "cold start dispatcherTask");
                    TaskDispatcher.LIZ(TaskDispatcher.LIZIZ());
                    return;
                }
                try {
                    playVideoTask.LIZLLL(c1137290fam);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luckybird.inc4.taskservice.sch5.TaskDispatcher$initData$1", "u", "java/lang/Exception", ProfileManager.VERSION);
                    C1137170faa.LIZ(3, "TaskDispatcher", "catch error:" + e);
                }
            }
        });
        C1137200fad c1137200fad = C1137210fae.LIZIZ;
        if (c1137200fad != null && (interfaceC1137250faiLIZ = c1137200fad.LIZ()) != 0) {
            interfaceC1137250faiLIZ.LJ(new InterfaceC1137580fbF() { // from class: X.0fb2
                @Override // X.InterfaceC1137580fbF
                public final void LIZ(C790710UtG curScene) {
                    Intrinsics.checkNotNullParameter(curScene, "curScene");
                    ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = TaskDispatcher.LIZ;
                    TaskDispatcher.LIZ(curScene.LIZ);
                }
            });
        }
        C1137200fad c1137200fad2 = C1137210fae.LIZIZ;
        if (c1137200fad2 != null && (interfaceC782870UgcLIZIZ3 = c1137200fad2.LIZIZ()) != null) {
            interfaceC782870UgcLIZIZ3.LIZJ(LuckyUserStateName.LOGIN, AFLambdaS438S0000000_25.get$arr$(4));
        }
        C1137200fad c1137200fad3 = C1137210fae.LIZIZ;
        if (c1137200fad3 != null && (interfaceC782870UgcLIZIZ2 = c1137200fad3.LIZIZ()) != null) {
            interfaceC782870UgcLIZIZ2.LIZJ(LuckyUserStateName.TEEN_MODE, AFLambdaS438S0000000_25.get$arr$(5));
        }
        C1137200fad c1137200fad4 = C1137210fae.LIZIZ;
        if (c1137200fad4 != null && (interfaceC782870UgcLIZIZ = c1137200fad4.LIZIZ()) != null) {
            interfaceC782870UgcLIZIZ.LIZJ(LuckyUserStateName.BASIC_MODE, AFLambdaS438S0000000_25.get$arr$(6));
        }
    }

    public static void LIZ(String newScene) {
        boolean z;
        C1137370fau c1137370fau;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(newScene, "newScene");
        if (newScene.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1137170faa.LIZ(6, "TaskDispatcher", "scene is empty");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatcherTask:");
        sb.append(newScene);
        C1137170faa.LIZ(3, "TaskDispatcher", StringBuilderCache.release(sb));
        LIZ.clear();
        LIZIZ.clear();
        Collection<IBaseTask> collectionValues = LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (IBaseTask iBaseTask : collectionValues) {
            C1137290fam c1137290famLIZJ = iBaseTask.LIZJ();
            if (c1137290famLIZJ != null) {
                c1137370fau = c1137290famLIZJ.LIZIZ;
            } else {
                c1137370fau = null;
            }
            if (C1137240fah.LIZ(c1137370fau, newScene)) {
                iBaseTask.LIZ(newScene);
                zLIZ = true;
            } else {
                zLIZ = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("遍历拦截之前:");
            sb2.append(iBaseTask);
            C1137170faa.LIZ(3, "TaskDispatcher", StringBuilderCache.release(sb2));
            Iterator<InterfaceC1137500fb7> it = LIZJ.iterator();
            while (it.hasNext()) {
                InterfaceC1137500fb7 next = it.next();
                Intrinsics.checkNotNull(iBaseTask);
                zLIZ = next.LIZ(iBaseTask, newScene, zLIZ);
            }
            Intrinsics.checkNotNull(iBaseTask);
            if (zLIZ) {
                ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = LIZ;
                CopyOnWriteArraySet<IBaseTask> copyOnWriteArraySet = concurrentHashMap.get(C1137440fb1.LIZ(iBaseTask.LIZJ()));
                if (copyOnWriteArraySet == null) {
                    copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                }
                copyOnWriteArraySet.add(iBaseTask);
                concurrentHashMap.put(C1137440fb1.LIZ(iBaseTask.LIZJ()), copyOnWriteArraySet);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("命中匹配:");
                sb3.append(iBaseTask);
                C1137170faa.LIZ(3, "TaskDispatcher", StringBuilderCache.release(sb3));
            } else {
                ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap2 = LIZIZ;
                CopyOnWriteArraySet<IBaseTask> copyOnWriteArraySet2 = concurrentHashMap2.get(C1137440fb1.LIZ(iBaseTask.LIZJ()));
                if (copyOnWriteArraySet2 == null) {
                    copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                }
                copyOnWriteArraySet2.add(iBaseTask);
                concurrentHashMap2.put(C1137440fb1.LIZ(iBaseTask.LIZJ()), copyOnWriteArraySet2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("没命中匹配:");
                sb4.append(iBaseTask);
                C1137170faa.LIZ(3, "TaskDispatcher", StringBuilderCache.release(sb4));
            }
        }
        ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap3 = LIZ;
        if (!concurrentHashMap3.isEmpty()) {
            ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
            for (Map.Entry<String, CopyOnWriteArraySet<IBaseTask>> entry : concurrentHashMap3.entrySet()) {
                concurrentHashMap4.put(entry.getKey(), CollectionsKt___CollectionsKt.sortedWith(entry.getValue(), new AComparatorS72S0000000_19(18)));
            }
        }
        Collection<CopyOnWriteArraySet<IBaseTask>> collectionValues2 = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Iterator<T> it2 = collectionValues2.iterator();
        while (it2.hasNext()) {
            CopyOnWriteArraySet copyOnWriteArraySet3 = (CopyOnWriteArraySet) it2.next();
            Intrinsics.checkNotNull(copyOnWriteArraySet3);
            Iterator it3 = copyOnWriteArraySet3.iterator();
            while (it3.hasNext()) {
                ((IBaseTask) it3.next()).LJFF(IBaseTask.STATUS.RUNNING);
            }
        }
        Collection<CopyOnWriteArraySet<IBaseTask>> collectionValues3 = LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        Iterator<T> it4 = collectionValues3.iterator();
        while (it4.hasNext()) {
            CopyOnWriteArraySet copyOnWriteArraySet4 = (CopyOnWriteArraySet) it4.next();
            Intrinsics.checkNotNull(copyOnWriteArraySet4);
            Iterator it5 = copyOnWriteArraySet4.iterator();
            while (it5.hasNext()) {
                ((IBaseTask) it5.next()).LJFF(IBaseTask.STATUS.IDLE);
            }
        }
    }
}
