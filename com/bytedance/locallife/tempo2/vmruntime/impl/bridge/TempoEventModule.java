package com.bytedance.locallife.tempo2.vmruntime.impl.bridge;

import X.C1516910pT4;
import X.C1516920pT5;
import X.C1870370yfA;
import X.C1871370ygm;
import X.C639130OvM;
import X.InterfaceC1511650pKa;
import X.InterfaceC1869540ydp;
import X.InterfaceC1871350ygk;
import X.InterfaceC1871360ygl;
import X.InterfaceC639120OvL;
import android.content.Context;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoEventModule extends TempoBaseModule {
    public static final C1871370ygm Companion = new Object() { // from class: X.0ygm
    };
    public final InterfaceC1871350ygk eventCenter;
    public final List<String> eventList;
    public final Object lock;
    public final Object subscribeLock;
    public final Set<String> subscribedEventSet;
    public final InterfaceC639120OvL vmEventReceiver;
    public final InterfaceC1869540ydp vmRuntimeInstance;
    public final Lazy xEventCenter$delegate;

    public final InterfaceC1871360ygl getXEventCenter() {
        return (InterfaceC1871360ygl) this.xEventCenter$delegate.getValue();
    }

    @JSMethod
    public final void unregisterEventListener(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.lock) {
            this.eventList.remove(eventName);
            this.eventCenter.LIZIZ(eventName, this.vmEventReceiver);
            if (getDevToolHelper() != null) {
                TempoBaseModule.syncToDevTool$default(this, "unregisterEventListener", jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", eventName)), 0, null, null, 48, null);
            }
        }
    }

    @JSMethod
    public final void registerEventListener(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.lock) {
            if (this.eventList.contains(eventName)) {
                return;
            }
            this.eventList.add(eventName);
            this.eventCenter.LIZ(eventName, this.vmEventReceiver);
            if (getDevToolHelper() != null) {
                TempoBaseModule.syncToDevTool$default(this, "registerEventListener", jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", eventName)), 0, null, null, 48, null);
            }
        }
    }

    @JSMethod
    public final void subscribeEventMethod(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String containerID = this.vmRuntimeInstance.getContainerID();
        if (containerID == null) {
            if (getDevToolHelper() != null) {
                TempoBaseModule.syncToDevTool$default(this, "subscribeEventMethod", jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", eventName)), -1, "no containerId", null, 32, null);
                return;
            }
            return;
        }
        synchronized (this.subscribeLock) {
            this.subscribedEventSet.add(eventName);
        }
        getXEventCenter().LIZJ(eventName, containerID, this.eventCenter);
        if (getDevToolHelper() != null) {
            TempoBaseModule.syncToDevTool$default(this, "subscribeEventMethod", jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", eventName)), 0, null, null, 48, null);
        }
    }

    @JSMethod
    public final void unsubscribeEventMethod(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.vmRuntimeInstance.getContainerID() == null) {
            if (getDevToolHelper() != null) {
                TempoBaseModule.syncToDevTool$default(this, "unsubscribeEventMethod", jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", eventName)), -1, "no containerId", null, 32, null);
                return;
            }
            return;
        }
        synchronized (this.subscribeLock) {
            this.subscribedEventSet.remove(eventName);
        }
        getXEventCenter().LIZ(eventName);
        if (getDevToolHelper() != null) {
            TempoBaseModule.syncToDevTool$default(this, "unsubscribeEventMethod", jCurrentTimeMillis, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", eventName)), 0, null, null, 48, null);
        }
    }

    @JSMethod
    public final void sendEvent(ReadableMap event) {
        JavaOnlyMap javaOnlyMap;
        Map mapLIZIZ;
        Boolean boolValueOf;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool;
        boolean zBooleanValue3;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(event, "event");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean boolValueOf2 = null;
        if ((event instanceof JavaOnlyMap) && (javaOnlyMap = (JavaOnlyMap) event) != null) {
            Object obj = javaOnlyMap.get("eventName");
            if (obj != null) {
                String string = obj.toString();
                boolean zBooleanValue4 = false;
                if (string != null && string.length() != 0) {
                    Object obj2 = javaOnlyMap.get("eventParams");
                    if (obj2 != null && ReadableType.Map == javaOnlyMap.getType("eventParams")) {
                        C1516920pT5.LIZ.getClass();
                        mapLIZIZ = C1516910pT4.LIZIZ((JavaOnlyMap) obj2);
                    } else {
                        mapLIZIZ = null;
                    }
                    Object obj3 = javaOnlyMap.get("isSticky");
                    if (obj3 != null) {
                        if ((obj3 instanceof Boolean) && (bool2 = (Boolean) obj3) != null) {
                            zBooleanValue3 = bool2.booleanValue();
                        } else {
                            zBooleanValue3 = Boolean.parseBoolean(obj3.toString());
                        }
                        boolValueOf = Boolean.valueOf(zBooleanValue3);
                    } else {
                        boolValueOf = null;
                    }
                    Object obj4 = javaOnlyMap.get("onlyConsumeOnce");
                    if (obj4 != null) {
                        if ((obj4 instanceof Boolean) && (bool = (Boolean) obj4) != null) {
                            zBooleanValue2 = bool.booleanValue();
                        } else {
                            zBooleanValue2 = Boolean.parseBoolean(obj4.toString());
                        }
                        boolValueOf2 = Boolean.valueOf(zBooleanValue2);
                    }
                    InterfaceC1871350ygk interfaceC1871350ygk = this.eventCenter;
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (boolValueOf2 != null) {
                        zBooleanValue4 = boolValueOf2.booleanValue();
                    }
                    interfaceC1871350ygk.LIZJ(new C639130OvM(mapLIZIZ, string, zBooleanValue, zBooleanValue4));
                    if (getDevToolHelper() != null) {
                        C1516920pT5.LIZ.getClass();
                        TempoBaseModule.syncToDevTool$default(this, "sendEvent", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) event), 0, null, null, 48, null);
                        return;
                    }
                    return;
                }
            }
            if (getDevToolHelper() != null) {
                C1516920pT5.LIZ.getClass();
                TempoBaseModule.syncToDevTool$default(this, "sendEvent", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) event), -1, "no eventName", null, 32, null);
                return;
            }
            return;
        }
        if (getDevToolHelper() != null) {
            TempoBaseModule.syncToDevTool$default(this, "sendEvent", jCurrentTimeMillis, null, -1, "empty params", null, 32, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TempoEventModule(Context context, Object params) {
        C1870370yfA c1870370yfA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1511650pKa interfaceC1511650pKa = null;
        if ((params instanceof C1870370yfA) && (c1870370yfA = (C1870370yfA) params) != null) {
            interfaceC1511650pKa = c1870370yfA.LIZJ;
        }
        super(interfaceC1511650pKa, context);
        C1870370yfA c1870370yfA2 = (C1870370yfA) params;
        this.eventCenter = c1870370yfA2.LIZ;
        InterfaceC1869540ydp interfaceC1869540ydp = c1870370yfA2.LIZIZ;
        this.vmRuntimeInstance = interfaceC1869540ydp;
        this.vmEventReceiver = new InterfaceC639120OvL() { // from class: X.0ygj
            @Override // X.InterfaceC639120OvL
            public void onEvent(C639130OvM event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.vmRuntimeInstance.LJII(new C1874110ylC("Tempo", "triggerEvent", CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", event.LIZ), TuplesKt.to("eventParams", event.LIZIZ)))));
            }
        };
        this.eventList = new ArrayList();
        this.lock = new Object();
        this.subscribeLock = new Object();
        this.xEventCenter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(295));
        this.subscribedEventSet = new LinkedHashSet();
        interfaceC1869540ydp.LIZIZ(new ALambdaS868S0100000_37(this, 264));
    }

    @JSMethod
    public final void publishEvent(String str, ReadableMap readableMap, Boolean bool) {
        JavaOnlyMap javaOnlyMap;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((readableMap instanceof JavaOnlyMap) && (javaOnlyMap = (JavaOnlyMap) readableMap) != null) {
            if (str != null && str.length() != 0) {
                C1516920pT5.LIZ.getClass();
                getXEventCenter().LIZIZ(new C639130OvM(C1516910pT4.LIZIZ(javaOnlyMap), str, false, false), bool);
                if (getDevToolHelper() != null) {
                    TempoBaseModule.syncToDevTool$default(this, "publishEvent", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) readableMap), 0, null, null, 48, null);
                    return;
                }
                return;
            }
            if (getDevToolHelper() != null) {
                C1516920pT5.LIZ.getClass();
                TempoBaseModule.syncToDevTool$default(this, "publishEvent", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) readableMap), -1, "no eventName", null, 32, null);
                return;
            }
            return;
        }
        if (getDevToolHelper() != null) {
            TempoBaseModule.syncToDevTool$default(this, "publishEvent", jCurrentTimeMillis, null, -1, "empty params", null, 32, null);
        }
    }
}
