package com.bytedance.qss.common.manager;

import X.C0WT1;
import X.C0WT3;
import X.C827710WSg;
import X.C856710XcQ;
import X.C856860Xcf;
import X.InterfaceC827880WSx;
import X.InterfaceC856650XcK;
import X.InterfaceC856670XcM;
import X.InterfaceC856720XcR;
import X.InterfaceComponentCallbacks2C856640XcJ;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.component.AppComponentMgr;
import com.bytedance.qss.common.foreground.AppForegroundMgr;
import com.bytedance.qss.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.threads.DispatchType;
import com.bytedance.qss.threads.QssDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class TaskManager {
    public static final TaskManager LJ = new TaskManager();
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final ConcurrentLinkedQueue<InterfaceC856650XcK> LIZIZ = new ConcurrentLinkedQueue<>();
    public static final ConcurrentHashMap<String, Job> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, InterfaceC856670XcM> LIZLLL = new ConcurrentHashMap<>();

    public static void LIZJ() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC856650XcK> it = LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC856650XcK next = it.next();
            if (next.getProperty().LIZ.getValue() == DispatchType.IDLE) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        AtomicInteger atomicInteger = LIZ;
        ConcurrentLinkedQueue<InterfaceC856650XcK> concurrentLinkedQueue = LIZIZ;
        atomicInteger.addAndGet(concurrentLinkedQueue.size());
        concurrentLinkedQueue.clear();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC856650XcK interfaceC856650XcK = (InterfaceC856650XcK) it2.next();
            LIZJ.put(interfaceC856650XcK.getProperty().LIZIZ, BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C827710WSg.LIZ((DispatchType) interfaceC856650XcK.getProperty().LIZ.getValue()), null, new TaskManager$dispatchTasks$1$1(interfaceC856650XcK, null), 2, null));
        }
        if (arrayList.size() <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, QssDispatcher.LIZ, null, new TaskManager$dispatchIdle$1(arrayList, null), 2, null);
    }

    public static void LIZ(InterfaceC856650XcK interfaceC856650XcK) {
        if (!LIZIZ.add(interfaceC856650XcK)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[addTask] error, already contain task: ");
            sb.append(interfaceC856650XcK.getProperty().LIZIZ);
            IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
            if (!C0WT1.LIZ) {
                LLog.LJ.getClass();
                C856860Xcf c856860Xcf = LLog.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("QSS_");
                sb2.append("QssCheckError");
                StringBuilderCache.release(sb2);
                String localizedMessage = illegalStateException.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
                c856860Xcf.LIZ(localizedMessage, new Object[0]);
                return;
            }
            throw illegalStateException;
        }
    }

    public static void LJFF(InterfaceC856670XcM interfaceC856670XcM) {
        if (interfaceC856670XcM instanceof InterfaceC827880WSx) {
            Lazy lazy = AppLifeCircleMgr.a;
            AppLifeCircleMgr.LIZIZ((InterfaceC827880WSx) interfaceC856670XcM);
        }
        if (interfaceC856670XcM instanceof InterfaceComponentCallbacks2C856640XcJ) {
            AppComponentMgr appComponentMgr = AppComponentMgr.c;
            synchronized (appComponentMgr) {
                AppComponentMgr.LIZ().add(interfaceC856670XcM);
                if (!AppComponentMgr.b) {
                    Context context = C0WT1.LIZIZ;
                    if (context != null) {
                        context.registerComponentCallbacks(appComponentMgr);
                    }
                    AppComponentMgr.b = true;
                }
            }
        }
        if (interfaceC856670XcM instanceof C0WT3) {
            Lazy lazy2 = AppForegroundMgr.a;
            AppForegroundMgr.LIZ("TaskManager", (C0WT3) interfaceC856670XcM);
        }
        if (interfaceC856670XcM instanceof InterfaceC856720XcR) {
            ((CopyOnWriteArraySet) C856710XcQ.LIZ).add(interfaceC856670XcM);
        }
    }

    public static void LJI(InterfaceC856670XcM interfaceC856670XcM) {
        if (interfaceC856670XcM instanceof InterfaceC827880WSx) {
            Lazy lazy = AppLifeCircleMgr.a;
            AppLifeCircleMgr.LIZJ((InterfaceC827880WSx) interfaceC856670XcM);
        }
        if (interfaceC856670XcM instanceof InterfaceComponentCallbacks2C856640XcJ) {
            AppComponentMgr appComponentMgr = AppComponentMgr.c;
            synchronized (appComponentMgr) {
                AppComponentMgr.LIZ().remove(interfaceC856670XcM);
                if (AppComponentMgr.b && AppComponentMgr.LIZ().size() == 0) {
                    Context context = C0WT1.LIZIZ;
                    if (context != null) {
                        context.unregisterComponentCallbacks(appComponentMgr);
                    }
                    AppComponentMgr.b = false;
                }
            }
        }
        if (interfaceC856670XcM instanceof C0WT3) {
            Lazy lazy2 = AppForegroundMgr.a;
            AppForegroundMgr.LIZIZ((C0WT3) interfaceC856670XcM);
        }
        if (interfaceC856670XcM instanceof InterfaceC856720XcR) {
            ((CopyOnWriteArraySet) C856710XcQ.LIZ).remove(interfaceC856670XcM);
        }
    }

    public static void LIZLLL(String str, InterfaceC856670XcM interfaceC856670XcM) {
        try {
            LLog lLog = LLog.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[finishTask] ");
            sb.append(str);
            lLog.getClass();
            LLog.LIZJ("TaskManager", StringBuilderCache.release(sb), new Object[0]);
            if (interfaceC856670XcM != null || (interfaceC856670XcM = LIZLLL.get(str)) != null) {
                try {
                    LJ.getClass();
                    LJI(interfaceC856670XcM);
                } catch (Throwable unused) {
                }
            }
            LIZJ.remove(str);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC856650XcK r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.qss.common.manager.TaskManager$buildAndLaunch$1
            if (r0 == 0) goto L7c
            r5 = r8
            com.bytedance.qss.common.manager.TaskManager$buildAndLaunch$1 r5 = (com.bytedance.qss.common.manager.TaskManager$buildAndLaunch$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L59
            if (r0 != r3) goto L82
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0XcM> r2 = com.bytedance.qss.common.manager.TaskManager.LIZLLL
            int r1 = r2.size()
            java.util.concurrent.atomic.AtomicInteger r0 = com.bytedance.qss.common.manager.TaskManager.LIZ
            int r0 = r0.get()
            if (r1 != r0) goto L56
            com.bytedance.qss.logger.LLog r3 = com.bytedance.qss.logger.LLog.LJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[buildAndLaunch] "
            r1.append(r0)
            int r0 = r2.size()
            r1.append(r0)
            java.lang.String r0 = " tasks all done"
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r3.getClass()
            java.lang.String r0 = "TaskManager"
            com.bytedance.qss.logger.LLog.LIZJ(r0, r2, r1)
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0XcM r2 = r7.LJFF()
            X.0WSz r0 = r2.getProperty()
            java.lang.String r1 = r0.LIZIZ
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0XcM> r0 = com.bytedance.qss.common.manager.TaskManager.LIZLLL
            r0.put(r1, r2)
            r5.L$0 = r6
            r5.L$1 = r7
            r5.L$2 = r2
            r5.L$3 = r1
            r5.label = r3
            java.lang.Object r0 = r6.LJ(r1, r2, r5)
            if (r0 != r4) goto L22
            return r4
        L7c:
            com.bytedance.qss.common.manager.TaskManager$buildAndLaunch$1 r5 = new com.bytedance.qss.common.manager.TaskManager$buildAndLaunch$1
            r5.<init>(r6, r8)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.qss.common.manager.TaskManager.LIZIZ(X.0XcK, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:41:0x013d, B:42:0x0140, B:17:0x0060, B:33:0x00e7, B:34:0x011f, B:36:0x0127, B:38:0x012a, B:28:0x00cf, B:29:0x00d2, B:20:0x0087, B:22:0x008e, B:24:0x00ba, B:23:0x00b2), top: B:46:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0127 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:41:0x013d, B:42:0x0140, B:17:0x0060, B:33:0x00e7, B:34:0x011f, B:36:0x0127, B:38:0x012a, B:28:0x00cf, B:29:0x00d2, B:20:0x0087, B:22:0x008e, B:24:0x00ba, B:23:0x00b2), top: B:46:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012a A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:41:0x013d, B:42:0x0140, B:17:0x0060, B:33:0x00e7, B:34:0x011f, B:36:0x0127, B:38:0x012a, B:28:0x00cf, B:29:0x00d2, B:20:0x0087, B:22:0x008e, B:24:0x00ba, B:23:0x00b2), top: B:46:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r17, X.InterfaceC856670XcM r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.qss.common.manager.TaskManager.LJ(java.lang.String, X.0XcM, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
