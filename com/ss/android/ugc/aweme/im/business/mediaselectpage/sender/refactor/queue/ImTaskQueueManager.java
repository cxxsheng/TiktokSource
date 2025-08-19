package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue;

import X.C1395310mIw;
import X.C1748690vUu;
import X.C963600b4d;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.abtest.IMQueueConfigExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.ImTaskQueueManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueConfig;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ImTaskQueueManager {
    public static final ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<QueueType, CopyOnWriteArrayList<C963600b4d>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<QueueType, QueueConfig> LIZJ;
    public static volatile boolean LIZLLL;
    public static final Lazy LJ;

    static {
        ConcurrentHashMap<QueueType, QueueConfig> concurrentHashMap = new ConcurrentHashMap<>();
        QueueConfig queueConfig = IMQueueConfigExp.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<QueueConfig> listLIZ = ((C1395310mIw) IMQueueConfigExp.LIZJ.getValue()).LIZ();
        if (listLIZ != null) {
            for (QueueConfig queueConfig2 : listLIZ) {
                QueueType queueTypeLIZIZ = queueConfig2.LIZIZ();
                if (queueTypeLIZIZ != null) {
                    linkedHashMap.put(queueTypeLIZIZ, queueConfig2);
                }
            }
        }
        concurrentHashMap.putAll(linkedHashMap);
        LIZJ = concurrentHashMap;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(946));
    }

    public static void LIZJ() {
        if (LIZLLL) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "scheduleCheckTimeoutTask isScheduleIng ", null);
            return;
        }
        ConcurrentHashMap<QueueType, CopyOnWriteArrayList<C963600b4d>> concurrentHashMap = LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            Iterator<Map.Entry<QueueType, CopyOnWriteArrayList<C963600b4d>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (C1748690vUu.LIZIZ(it.next().getValue())) {
                    long jIntValue = ((Number) LJ.getValue()).intValue();
                    IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scheduleCheckTimeoutTask  start schedule scheduleTime ");
                    sb.append(jIntValue);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    LIZLLL = true;
                    ThreadUtils.LIZJ(jIntValue * 1000, new Runnable() { // from class: X.18Sf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            for (Map.Entry<QueueType, CopyOnWriteArrayList<C963600b4d>> entry : ImTaskQueueManager.LIZIZ.entrySet()) {
                                QueueType key = entry.getKey();
                                CopyOnWriteArrayList<C963600b4d> value = entry.getValue();
                                QueueConfig queueConfig = ImTaskQueueManager.LIZJ.get(key);
                                if (queueConfig != null) {
                                    int iLIZJ = queueConfig.LIZJ();
                                    Iterator<C963600b4d> it2 = value.iterator();
                                    while (it2.hasNext()) {
                                        C963600b4d next = it2.next();
                                        if (System.currentTimeMillis() - next.LIZIZ > iLIZJ) {
                                            boolean zRemove = value.remove(next);
                                            IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("scheduleCheckTimeoutTask task is timeout, remove ");
                                            sb2.append(zRemove);
                                            sb2.append(' ');
                                            sb2.append(next.LIZ);
                                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                            if (zRemove) {
                                                ImTaskQueueManager.LIZLLL(key, "scheduleCheckTimeoutTask");
                                            }
                                        }
                                    }
                                }
                            }
                            ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap2 = ImTaskQueueManager.LIZ;
                            ImTaskQueueManager.LIZLLL = false;
                            ImTaskQueueManager.LIZJ();
                        }
                    });
                    return;
                }
            }
        }
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "scheduleCheckTimeoutTask no running task", null);
    }

    public static void LIZ(QueueType queueType, Runnable taskItem) {
        Intrinsics.checkNotNullParameter(queueType, "queueType");
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = LIZ;
        CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = concurrentHashMap.get(queueType);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            concurrentHashMap.put(queueType, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(taskItem);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addVideoUploadTask,cur task size  ");
        sb.append(copyOnWriteArrayList.size());
        sb.append(' ');
        sb.append(taskItem);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZLLL(queueType, "addTask");
    }

    public static void LIZIZ(QueueType queueType, Runnable taskItem) {
        Intrinsics.checkNotNullParameter(queueType, "queueType");
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUploadComplete  taskType ");
        sb.append(queueType);
        sb.append(" taskItem  ");
        sb.append(taskItem);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        CopyOnWriteArrayList<C963600b4d> copyOnWriteArrayList = LIZIZ.get(queueType);
        if (copyOnWriteArrayList != null) {
            Iterator<C963600b4d> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C963600b4d next = it.next();
                if (Intrinsics.areEqual(next.LIZ, taskItem)) {
                    boolean zRemove = copyOnWriteArrayList.remove(next);
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUploadComplete, remove  ");
                    sb2.append(zRemove);
                    sb2.append(" , cur running size  ");
                    sb2.append(copyOnWriteArrayList.size());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
            }
        }
        LIZLLL(queueType, "onUploadComplete");
    }

    public static void LIZLLL(QueueType queueType, String str) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRunQueueTask start, from ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ConcurrentHashMap<QueueType, CopyOnWriteArrayList<C963600b4d>> concurrentHashMap = LIZIZ;
        CopyOnWriteArrayList<C963600b4d> copyOnWriteArrayList = concurrentHashMap.get(queueType);
        CopyOnWriteArrayList<C963600b4d> copyOnWriteArrayList2 = copyOnWriteArrayList;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            concurrentHashMap.put(queueType, copyOnWriteArrayList);
        }
        QueueConfig value = LIZJ.get(queueType);
        if (value == null) {
            value = QueueConfig.LIZLLL.getValue();
        }
        int iLIZ = value.LIZ();
        CopyOnWriteArrayList<Runnable> copyOnWriteArrayList3 = LIZ.get(queueType);
        if (copyOnWriteArrayList3 != null && !copyOnWriteArrayList3.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryRunQueueTask taskList size ");
            sb2.append(copyOnWriteArrayList3.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryRunQueueTask conNum ");
            sb3.append(iLIZ);
            sb3.append(", cur running size ");
            CopyOnWriteArrayList<C963600b4d> copyOnWriteArrayList4 = copyOnWriteArrayList;
            sb3.append(copyOnWriteArrayList4.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            if (copyOnWriteArrayList4.size() < iLIZ) {
                Runnable runnable = (Runnable) CollectionsKt___CollectionsKt.first((List) copyOnWriteArrayList3);
                boolean zRemove = copyOnWriteArrayList3.remove(runnable);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("tryRunQueueTask task pop taskItem ");
                sb4.append(runnable);
                sb4.append(' ');
                sb4.append(zRemove);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                if (runnable != null) {
                    runnable.run();
                    copyOnWriteArrayList4.add(new C963600b4d(System.currentTimeMillis(), runnable));
                }
            } else {
                IMLog2.LJIIJ(iMModuleTag, "tryRunQueueTask running task is full", null);
            }
            LIZJ();
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "tryRunQueueTask taskList is empty", null);
    }
}
