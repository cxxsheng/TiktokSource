package com.bytedance.android.sdk.bdticketguard.init;

import X.C804610Vaa;
import X.C804620Vab;
import X.C804630Vac;
import X.C812840Vnr;
import X.C812850Vns;
import X.C812860Vnt;
import X.C812870Vnu;
import X.C812910Vny;
import X.InterfaceC812750Vni;
import X.InterfaceC812880Vnv;
import X.InterfaceC812900Vnx;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TicketInitTaskManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Map<InitTask, InterfaceC812900Vnx> LIZIZ;
    public static final Map<InitTask, ReentrantLock> LIZJ;
    public static final AtomicBoolean LIZLLL;
    public static final Map<InitTask, Long> LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final TicketInitTaskManager LJII;

    public static boolean LIZIZ() {
        Lazy lazy = LJI;
        KProperty[] kPropertyArr = LIZ;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TicketInitTaskManager.class), "enableInitOpt", "getEnableInitOpt()Z");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TicketInitTaskManager.class), "enableInitRefactor", "getEnableInitRefactor()Z");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LJII = new TicketInitTaskManager();
        LIZIZ = new ConcurrentHashMap();
        LIZJ = new ConcurrentHashMap();
        LIZLLL = new AtomicBoolean(false);
        LJ = new ConcurrentHashMap();
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(100));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(101));
        for (InitTask initTask : InitTask.values()) {
            LIZIZ.put(initTask, C812850Vns.LIZIZ);
            LIZJ.put(initTask, new ReentrantLock());
        }
    }

    public static void LIZJ() {
        long jLongValue;
        if (!LIZLLL.compareAndSet(false, true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketInitTaskManager onAllTaskCompleted, taskStates=");
        sb.append(LIZIZ);
        C812910Vny.LIZIZ("TicketInitTaskManager", StringBuilderCache.release(sb));
        if (!C804630Vac.LIZ(C804610Vaa.LIZ.LIZLLL)) {
            C804610Vaa.LIZ = C804620Vab.LIZ(C804610Vaa.LIZ, 0L, 0L, 0L, System.currentTimeMillis(), 0L, 0L, 247);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recordInitFinishTime: ");
            sb2.append(C804610Vaa.LIZ);
            sb2.append("}\n");
            sb2.append(C804610Vaa.LIZ());
            C812910Vny.LIZIZ("TicketInitTimeManager", StringBuilderCache.release(sb2));
        }
        for (InitTask initTask : InitTask.values()) {
            String type = initTask.getType();
            Long l = (Long) ((ConcurrentHashMap) LJ).get(initTask);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            String strValueOf = String.valueOf(((ConcurrentHashMap) LIZIZ).get(initTask));
            C804610Vaa.LIZ.LJI.put(type, Long.valueOf(Math.max(jLongValue, -1L)));
            C804610Vaa.LIZ.LJII.put(type, strValueOf);
        }
        Lazy lazy = LJFF;
        KProperty[] kPropertyArr = LIZ;
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        KProperty[] kPropertyArr2 = TicketGuardEventHelper.LIZ;
        JSONObject jSONObject = new JSONObject(C804610Vaa.LIZ());
        TicketGuardEventHelper.LJ.getClass();
        jSONObject.put("is_enable_init_opt", zBooleanValue ? 1 : 0);
        try {
            TicketGuardEventHelper.onEvent("bd_ticket_guard_init_finish", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardEventHelper", "monitorInitFinish", "java/lang/Exception", ProfileManager.VERSION);
            C812910Vny.LIZJ(6, "TicketGuardEventHelper", "Monitor init finish failed! ", e);
        }
    }

    public static void LIZLLL(InitTask initTask, InterfaceC812750Vni interfaceC812750Vni) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketInitTaskManager updateInitTaskState. task: ");
        sb.append(initTask);
        sb.append(", state: ");
        sb.append(interfaceC812750Vni);
        C812910Vny.LIZIZ("TicketInitTaskManager", StringBuilderCache.release(sb));
        ReentrantLock reentrantLock = (ReentrantLock) ((ConcurrentHashMap) LIZJ).get(initTask);
        if (reentrantLock != null) {
            reentrantLock.lock();
            try {
                Map<InitTask, InterfaceC812900Vnx> map = LIZIZ;
                ((ConcurrentHashMap) map).put(initTask, interfaceC812750Vni);
                if (interfaceC812750Vni instanceof InterfaceC812750Vni) {
                    LJII.getClass();
                    Collection collectionValues = ((ConcurrentHashMap) map).values();
                    if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                        LIZJ();
                    } else {
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            if (!(((InterfaceC812900Vnx) it.next()) instanceof InterfaceC812750Vni)) {
                                break;
                            }
                        }
                        LIZJ();
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public static void LIZ(InitTask initTask, Function2 function2, Function1 function1) {
        InterfaceC812750Vni interfaceC812750Vni;
        ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(initTask, function2, 7);
        ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(initTask, function2, 8);
        Map<InitTask, InterfaceC812900Vnx> map = LIZIZ;
        Object obj = ((ConcurrentHashMap) map).get(initTask);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        C812860Vnt c812860Vnt = C812860Vnt.LIZIZ;
        if (Intrinsics.areEqual(obj, c812860Vnt)) {
            aLambdaS492S0200000_19.invoke$0(true);
            return;
        }
        ReentrantLock reentrantLock = (ReentrantLock) ((ConcurrentHashMap) LIZJ).get(initTask);
        if (reentrantLock != null) {
            reentrantLock.lock();
            try {
                LJII.getClass();
                Object obj2 = ((ConcurrentHashMap) map).get(initTask);
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = (InterfaceC812900Vnx) obj2;
                if (Intrinsics.areEqual(obj3, c812860Vnt)) {
                    aLambdaS492S0200000_19.invoke$0(true);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (Intrinsics.areEqual(obj3, C812870Vnu.LIZIZ)) {
                    interfaceC812750Vni = (InterfaceC812750Vni) function1.invoke(C812840Vnr.LIZIZ);
                } else {
                    if (!(obj3 instanceof InterfaceC812880Vnv)) {
                        obj3 = null;
                    }
                    Object obj4 = (InterfaceC812880Vnv) obj3;
                    if (obj4 == null) {
                        obj4 = C812840Vnr.LIZIZ;
                    }
                    interfaceC812750Vni = (InterfaceC812750Vni) function1.invoke(obj4);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ((ConcurrentHashMap) LJ).put(initTask, Long.valueOf(jCurrentTimeMillis2));
                if (interfaceC812750Vni == null) {
                    Intrinsics.throwNpe();
                }
                LIZLLL(initTask, interfaceC812750Vni);
                if (interfaceC812750Vni instanceof C812860Vnt) {
                    aLambdaS492S0200000_19.invoke$0(false);
                } else if (interfaceC812750Vni instanceof C812840Vnr) {
                    aLambdaS544S0200000_19.invoke$0();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TicketInitTaskManager doInitialize ");
                    sb.append(initTask);
                    sb.append(" pending");
                    C812910Vny.LIZIZ("TicketInitTaskManager", StringBuilderCache.release(sb));
                }
                return;
            } finally {
                reentrantLock.unlock();
            }
        }
        aLambdaS544S0200000_19.invoke$0();
    }
}
