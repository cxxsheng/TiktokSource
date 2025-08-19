package com.bytedance.oscar.module.manager;

import O.O;
import X.C0WE2;
import X.C0WSS;
import X.C0WST;
import X.C0WT7;
import X.C856830Xcc;
import X.C856900Xcj;
import X.InterfaceC827660WSb;
import X.InterfaceC856780XcX;
import X.InterfaceC856790XcY;
import X.InterfaceC856850Xce;
import X.InterfaceC856970Xcq;
import X.InterfaceComponentCallbacks2C856760XcV;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.component.AppComponentMgr;
import com.bytedance.oscar.common.foreground.AppForegroundMgr;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.net.NetMgr;
import com.bytedance.oscar.common.view.AppWindows;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.DispatchType;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class TaskManager {
    public static final TaskManager LJ = new TaskManager();
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final ConcurrentLinkedQueue<InterfaceC856790XcY> LIZIZ = new ConcurrentLinkedQueue<>();
    public static final ConcurrentHashMap<String, Job> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, InterfaceC856780XcX> LIZLLL = new ConcurrentHashMap<>();

    public static void LIZJ() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC856790XcY> it = LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC856790XcY next = it.next();
            if (next.getProperty().LIZ() == DispatchType.IDLE) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        AtomicInteger atomicInteger = LIZ;
        ConcurrentLinkedQueue<InterfaceC856790XcY> concurrentLinkedQueue = LIZIZ;
        atomicInteger.addAndGet(concurrentLinkedQueue.size());
        concurrentLinkedQueue.clear();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC856790XcY interfaceC856790XcY = (InterfaceC856790XcY) it2.next();
            LIZJ.put(interfaceC856790XcY.getProperty().LIZIZ, BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0WST.LIZ(interfaceC856790XcY.getProperty().LIZ()), null, new TaskManager$dispatchTasks$1$1(interfaceC856790XcY, null), 2, null));
        }
        if (arrayList.size() <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, OscarDispatcher.LIZIZ, null, new TaskManager$dispatchIdle$1(arrayList, null), 2, null);
    }

    public static void LIZ(InterfaceC856790XcY interfaceC856790XcY) {
        if (!LIZIZ.add(interfaceC856790XcY)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[addTask] error, already contain task: ");
            sb.append(interfaceC856790XcY.getProperty().LIZIZ);
            IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
            if (!C0WE2.LIZ) {
                LLog.LJIIIZ.getClass();
                C856900Xcj c856900Xcj = LLog.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OSCAR_");
                sb2.append("OscarError");
                String strRelease = StringBuilderCache.release(sb2);
                String localizedMessage = illegalStateException.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
                c856900Xcj.LIZ(strRelease, localizedMessage, new Object[0]);
                return;
            }
            throw illegalStateException;
        }
    }

    public static void LJFF(InterfaceC856780XcX interfaceC856780XcX) {
        if (interfaceC856780XcX instanceof C0WSS) {
            AppLifeCircleMgr.g.getClass();
            AppLifeCircleMgr.LIZIZ((C0WSS) interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof InterfaceComponentCallbacks2C856760XcV) {
            AppComponentMgr appComponentMgr = AppComponentMgr.d;
            synchronized (appComponentMgr) {
                AppComponentMgr.LIZ().add(interfaceC856780XcX);
                if (!AppComponentMgr.c) {
                    Context context = C0WE2.LIZIZ;
                    if (context != null) {
                        context.registerComponentCallbacks(appComponentMgr);
                    }
                    AppComponentMgr.c = true;
                }
            }
        }
        if (interfaceC856780XcX instanceof InterfaceC827660WSb) {
            AppForegroundMgr.f.getClass();
            AppForegroundMgr.LIZJ("TaskManager", (InterfaceC827660WSb) interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof InterfaceC856970Xcq) {
            NetMgr.LIZLLL.LIZ((InterfaceC856970Xcq) interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof InterfaceC856850Xce) {
            ((CopyOnWriteArraySet) C856830Xcc.LIZ).add(interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof C0WT7) {
            AppWindows.LJI.getClass();
            CopyOnWriteArrayList<C0WT7> copyOnWriteArrayList = AppWindows.LIZLLL;
            if (!copyOnWriteArrayList.contains(interfaceC856780XcX)) {
                copyOnWriteArrayList.add(interfaceC856780XcX);
            }
        }
    }

    public static void LJI(InterfaceC856780XcX interfaceC856780XcX) {
        if (interfaceC856780XcX instanceof C0WSS) {
            AppLifeCircleMgr.g.getClass();
            AppLifeCircleMgr.LIZJ((C0WSS) interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof InterfaceComponentCallbacks2C856760XcV) {
            AppComponentMgr appComponentMgr = AppComponentMgr.d;
            synchronized (appComponentMgr) {
                AppComponentMgr.LIZ().remove(interfaceC856780XcX);
                if (AppComponentMgr.c && AppComponentMgr.LIZ().size() == 0) {
                    Context context = C0WE2.LIZIZ;
                    if (context != null) {
                        context.unregisterComponentCallbacks(appComponentMgr);
                    }
                    AppComponentMgr.c = false;
                }
            }
        }
        if (interfaceC856780XcX instanceof InterfaceC827660WSb) {
            AppForegroundMgr.f.getClass();
            AppForegroundMgr.LIZLLL((InterfaceC827660WSb) interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof InterfaceC856970Xcq) {
            NetMgr.LIZLLL.LIZIZ((InterfaceC856970Xcq) interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof InterfaceC856850Xce) {
            ((CopyOnWriteArraySet) C856830Xcc.LIZ).remove(interfaceC856780XcX);
        }
        if (interfaceC856780XcX instanceof C0WT7) {
            AppWindows.LJI.getClass();
            AppWindows.LIZLLL.remove(interfaceC856780XcX);
        }
    }

    public static void LIZLLL(String str, InterfaceC856780XcX interfaceC856780XcX) {
        try {
            LLog.LJ("TaskManager", O.C("[finishTask] ", str), new Object[0]);
            if (interfaceC856780XcX != null || (interfaceC856780XcX = LIZLLL.get(str)) != null) {
                try {
                    LJI(interfaceC856780XcX);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.mod.man.TaskManager", "finishTask", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            LIZJ.remove(str);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.mod.man.TaskManager", "finishTask", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC856790XcY r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.oscar.module.manager.TaskManager$buildAndLaunch$1
            if (r0 == 0) goto L7c
            r5 = r8
            com.bytedance.oscar.module.manager.TaskManager$buildAndLaunch$1 r5 = (com.bytedance.oscar.module.manager.TaskManager$buildAndLaunch$1) r5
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
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0XcX> r2 = com.bytedance.oscar.module.manager.TaskManager.LIZLLL
            int r1 = r2.size()
            java.util.concurrent.atomic.AtomicInteger r0 = com.bytedance.oscar.module.manager.TaskManager.LIZ
            int r0 = r0.get()
            if (r1 != r0) goto L56
            com.bytedance.oscar.logger.LLog r3 = com.bytedance.oscar.logger.LLog.LJIIIZ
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
            com.bytedance.oscar.logger.LLog.LJ(r0, r2, r1)
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0XcX r2 = r7.LJFF()
            X.0WSf r0 = r2.getProperty()
            java.lang.String r1 = r0.LIZIZ
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0XcX> r0 = com.bytedance.oscar.module.manager.TaskManager.LIZLLL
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
            com.bytedance.oscar.module.manager.TaskManager$buildAndLaunch$1 r5 = new com.bytedance.oscar.module.manager.TaskManager$buildAndLaunch$1
            r5.<init>(r6, r8)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.module.manager.TaskManager.LIZIZ(X.0XcY, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2 A[Catch: all -> 0x0142, TryCatch #0 {all -> 0x0142, blocks: (B:41:0x0138, B:42:0x013b, B:17:0x0060, B:33:0x00e2, B:34:0x011a, B:36:0x0122, B:38:0x0125, B:28:0x00ca, B:29:0x00cd, B:20:0x0082, B:22:0x0089, B:24:0x00b5, B:23:0x00ad), top: B:47:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0122 A[Catch: all -> 0x0142, TryCatch #0 {all -> 0x0142, blocks: (B:41:0x0138, B:42:0x013b, B:17:0x0060, B:33:0x00e2, B:34:0x011a, B:36:0x0122, B:38:0x0125, B:28:0x00ca, B:29:0x00cd, B:20:0x0082, B:22:0x0089, B:24:0x00b5, B:23:0x00ad), top: B:47:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0125 A[Catch: all -> 0x0142, TryCatch #0 {all -> 0x0142, blocks: (B:41:0x0138, B:42:0x013b, B:17:0x0060, B:33:0x00e2, B:34:0x011a, B:36:0x0122, B:38:0x0125, B:28:0x00ca, B:29:0x00cd, B:20:0x0082, B:22:0x0089, B:24:0x00b5, B:23:0x00ad), top: B:47:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r17, X.InterfaceC856780XcX r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.module.manager.TaskManager.LJ(java.lang.String, X.0XcX, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
