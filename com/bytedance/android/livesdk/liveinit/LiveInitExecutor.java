package com.bytedance.android.livesdk.liveinit;

import X.C1484630od0;
import X.C1486070ofK;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C1EQF;
import X.C1G98;
import X.C653540PdV;
import Y.ACallableS436S0100000_50;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.ILiveInitExecutor;
import com.bytedance.android.livesdk.init.InitThread;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitStatus;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.liveinit.LiveInitExecutor;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveInitExecutor implements ILiveInitExecutor {
    public static boolean calledEnsureLazy;
    public static boolean isContextInited;
    public static volatile boolean isLazyInitSuccess;
    public static volatile boolean isPreInitSuccess;
    public static final LiveInitExecutor INSTANCE = new LiveInitExecutor();
    public static final Lazy units$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(405));
    public static final Lazy completionLatch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(235));
    public static AtomicInteger completeInitStatus = new AtomicInteger(0);

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public int getInitStatus() {
        return completeInitStatus.get();
    }

    private final C1G98 getCompletionLatch() {
        return (C1G98) completionLatch$delegate.getValue();
    }

    public final ArrayList<AbsLiveInitUnit> getUnits() {
        return (ArrayList) units$delegate.getValue();
    }

    private final void beforContextInit() {
        if (isContextInited) {
            return;
        }
        C1EQF.LIZIZ(LiveInitExecutorProxy.INSTANCE.getHostService());
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        Intrinsics.checkNotNull(c1486130ofQ, "null cannot be cast to non-null type com.bytedance.android.livehostapi.IHostService");
        TTLiveSDKContext.initHostService(c1486130ofQ);
        C1484630od0.LIZ(INetworkService.class, AFLambdaS328S0000000_30.get$arr$(404));
        isContextInited = true;
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void doPreInit() {
        if (isPreInitSuccess) {
            return;
        }
        beforContextInit();
        ArrayList<AbsLiveInitUnit> units = getUnits();
        ArrayList arrayList = new ArrayList();
        Iterator<AbsLiveInitUnit> it = units.iterator();
        while (it.hasNext()) {
            AbsLiveInitUnit next = it.next();
            if (next.initPoint() == LiveInitPoint.PRE_INIT) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbsLiveInitUnit absLiveInitUnit = (AbsLiveInitUnit) it2.next();
            if (absLiveInitUnit.getInitStatus() != LiveInitStatus.INITED) {
                INSTANCE.processUnit(absLiveInitUnit, true);
            }
        }
        isPreInitSuccess = true;
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void doCompleteInit() throws InterruptedException {
        if (completeInitStatus.get() == 2) {
            return;
        }
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        String name = ThreadMethodProxy.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        liveInitAssistant.getClass();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LiveInitAssistant.LJIIJ;
        if (!copyOnWriteArrayList.contains(name)) {
            copyOnWriteArrayList.add(name);
        }
        beforContextInit();
        completeInitStatus.compareAndSet(0, 1);
        ArrayList<AbsLiveInitUnit> units = getUnits();
        ArrayList arrayList = new ArrayList();
        Iterator<AbsLiveInitUnit> it = units.iterator();
        while (it.hasNext()) {
            AbsLiveInitUnit next = it.next();
            if (next.initPoint() != LiveInitPoint.COMPLETE_AFTER) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            INSTANCE.processUnit((AbsLiveInitUnit) it2.next(), false);
        }
        getCompletionLatch().await();
        ArrayList<AbsLiveInitUnit> units2 = getUnits();
        ArrayList arrayList2 = new ArrayList();
        Iterator<AbsLiveInitUnit> it3 = units2.iterator();
        while (it3.hasNext()) {
            AbsLiveInitUnit next2 = it3.next();
            if (next2.initPoint() == LiveInitPoint.COMPLETE_AFTER) {
                arrayList2.add(next2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            INSTANCE.processUnit((AbsLiveInitUnit) it4.next(), true);
        }
        completeInitStatus.set(2);
        C653540PdV.LIZ = true;
    }

    private final void delayInit(final AbsLiveInitUnit absLiveInitUnit) {
        long jPostDelayTime = absLiveInitUnit.postDelayTime();
        final boolean zAreEqual = Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        if (jPostDelayTime <= 0) {
            postInit(absLiveInitUnit, zAreEqual);
        } else {
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.1G99
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveInitExecutor.INSTANCE.postInit(absLiveInitUnit, zAreEqual);
                }
            }, jPostDelayTime);
        }
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void doInitSpecificUnits(List<? extends LiveInitUnitKey> liveUnitKeyList) {
        AbsLiveInitUnit next;
        Intrinsics.checkNotNullParameter(liveUnitKeyList, "liveUnitKeyList");
        beforContextInit();
        for (LiveInitUnitKey liveInitUnitKey : liveUnitKeyList) {
            Iterator<AbsLiveInitUnit> it = getUnits().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getUnitKey() == liveInitUnitKey) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbsLiveInitUnit absLiveInitUnit = next;
            if (absLiveInitUnit != null && absLiveInitUnit.getInitStatus() != LiveInitStatus.INITED) {
                processUnit(absLiveInitUnit, true);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.init.ILiveInitExecutor
    public void ensureLazy(String from) {
        boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        LiveInitExecutorProxy liveInitExecutorProxy = LiveInitExecutorProxy.INSTANCE;
        String log_tag = liveInitExecutorProxy.getLOG_TAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureLazy   ");
        sb.append(from);
        sb.append("  isLazyInitSuccess = ");
        sb.append(isLazyInitSuccess);
        sb.append("  isContextInited ");
        sb.append(isContextInited);
        sb.append("  ");
        if (liveInitExecutorProxy.getHostService() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.i(log_tag, StringBuilderCache.release(sb));
        calledEnsureLazy = true;
        if (isContextInited && liveInitExecutorProxy.getHostService() != null && TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ() != null) {
            if (isLazyInitSuccess) {
                return;
            }
            ArrayList<AbsLiveInitUnit> units = getUnits();
            ArrayList arrayList = new ArrayList();
            Iterator<AbsLiveInitUnit> it = units.iterator();
            while (it.hasNext()) {
                AbsLiveInitUnit next = it.next();
                AbsLiveInitUnit absLiveInitUnit = next;
                if (absLiveInitUnit.initPoint() == LiveInitPoint.ENTER_ROOM && absLiveInitUnit.getInitStatus() != LiveInitStatus.INITED) {
                    arrayList.add(next);
                }
            }
            String log_tag2 = LiveInitExecutorProxy.INSTANCE.getLOG_TAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ensureLazy   ");
            sb2.append(from);
            sb2.append("  size = ");
            sb2.append(arrayList.size());
            ALogger.i(log_tag2, StringBuilderCache.release(sb2));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                INSTANCE.processUnit((AbsLiveInitUnit) it2.next(), true);
            }
            isLazyInitSuccess = true;
            return;
        }
        String log_tag3 = liveInitExecutorProxy.getLOG_TAG();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ensureLazy return  err   ");
        sb3.append(from);
        sb3.append("   ");
        sb3.append(TTLiveSDKContext.getHostService());
        sb3.append(" }");
        ALogger.i(log_tag3, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Incorrect condition in loop: B:26:0x00d0 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initUnit(com.bytedance.android.livesdk.init.AbsLiveInitUnit r10) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.liveinit.LiveInitExecutor.initUnit(com.bytedance.android.livesdk.init.AbsLiveInitUnit):void");
    }

    private final void processUnit(AbsLiveInitUnit absLiveInitUnit, boolean z) {
        if (absLiveInitUnit.getInitStatus() == LiveInitStatus.INITED) {
            return;
        }
        if (absLiveInitUnit.getInitStatus() == LiveInitStatus.INITING && !z) {
            return;
        }
        if (!absLiveInitUnit.needBlock() && !z && !calledEnsureLazy) {
            delayInit(absLiveInitUnit);
        } else {
            initUnit(absLiveInitUnit);
        }
    }

    public final void postInit(final AbsLiveInitUnit absLiveInitUnit, boolean z) {
        if ((!z || absLiveInitUnit.lazyInitThread() != InitThread.WITH_CALLER) && absLiveInitUnit.lazyInitThread() != InitThread.MAIN) {
            Task.callInBackground(new ACallableS436S0100000_50(absLiveInitUnit, 1));
        } else {
            GlobalHandler.LJFF(new Runnable() { // from class: X.1G9A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveInitExecutor.INSTANCE.initUnit(absLiveInitUnit);
                }
            });
        }
    }
}
