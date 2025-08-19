package com.bytedance.android.scope;

import X.C07VH;
import X.C21233917wU;
import X.C21234617wb;
import X.C21234717wc;
import X.C21234817wd;
import X.InterfaceC1530005s7;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.scope.ServiceContainer;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public final class ScopeManager {
    public static final ScopeManager LIZ = new ScopeManager();
    public static final C21234617wb LIZIZ = new C21234617wb();
    public static final C21233917wU LIZJ;
    public static final Map<InterfaceC1530005s7, C21233917wU> LIZLLL;
    public static final InterfaceC1530005s7 LJ;

    static {
        C21233917wU c21233917wU = new C21233917wU(new InterfaceC1530005s7() { // from class: com.bytedance.android.scope.ScopeManager$nodeRoot$1
            public String toString() {
                return "Root Scope";
            }
        }, null, new AObjectS46S0000000_43(BuildConfig.VERSION_CODE));
        LIZJ = c21233917wU;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(c21233917wU.LIZLLL, c21233917wU);
        LIZLLL = concurrentHashMap;
        LJ = c21233917wU.LIZLLL;
    }

    public static C21233917wU LJ(InterfaceC1530005s7 interfaceC1530005s7) {
        return (C21233917wU) ((ConcurrentHashMap) LIZLLL).get(interfaceC1530005s7);
    }

    public static Set LIZIZ(Iterable iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            Iterator it2 = linkedHashSet.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                Class<?> cls2 = (Class) it2.next();
                if (cls2.isAssignableFrom(cls)) {
                    it2.remove();
                } else if (cls.isAssignableFrom(cls2)) {
                    z = true;
                }
            }
            if (!z) {
                linkedHashSet.add(cls);
            }
        }
        return linkedHashSet;
    }

    public static List LIZLLL(InterfaceC1530005s7 interfaceC1530005s7) {
        Class<?>[] interfaces = interfaceC1530005s7.getClass().getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls : interfaces) {
            if (InterfaceC1530005s7.class.isAssignableFrom(cls)) {
                arrayList.add(cls);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return CollectionsKt__CollectionsJVMKt.listOf(interfaceC1530005s7.getClass());
        }
        return arrayList;
    }

    public void registerModule(ModuleManifest module) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(module, "module");
        C21234617wb c21234617wb = LIZIZ;
        c21234617wb.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = c21234617wb.LIZIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            for (Class<? extends InterfaceC1530005s7> cls : module.getScopes()) {
                C21234717wc c21234717wc = new C21234717wc(cls);
                HashMap map = (HashMap) c21234617wb.LIZ;
                Object linkedHashMap = map.get(c21234717wc);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    map.put(c21234717wc, linkedHashMap);
                }
                Map map2 = (Map) linkedHashMap;
                for (ServiceDescriptor serviceDescriptor : module.getServicesInScope(cls)) {
                    if (!map2.containsKey(serviceDescriptor.getServiceCls())) {
                        map2.put(serviceDescriptor.getServiceCls(), serviceDescriptor);
                    }
                }
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static Object LJFF(InterfaceC1530005s7 scope, Class serviceType) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        C21233917wU c21233917wULJ = LJ(scope);
        if (c21233917wULJ == null) {
            return null;
        }
        Object objLIZJ = c21233917wULJ.LIZJ(serviceType);
        if (!(objLIZJ instanceof C07VH)) {
            return null;
        }
        return objLIZJ;
    }

    public static Object LJI(InterfaceC1530005s7 scope, Function1 action) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(action, "action");
        C21233917wU c21233917wULJ = LJ(scope);
        if (c21233917wULJ == null) {
            return action.invoke(SequencesKt__SequencesKt.emptySequence());
        }
        ReentrantReadWriteLock.ReadLock lock = c21233917wULJ.LIZIZ.readLock();
        lock.lock();
        try {
            return action.invoke(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(c21233917wULJ.LJII.LJ), new Function1<ServiceContainer.ServiceState, C07VH>() { // from class: X.17we
                @Override // kotlin.jvm.functions.Function1
                public final C07VH invoke(ServiceContainer.ServiceState serviceState) {
                    ServiceContainer.ServiceState state = serviceState;
                    Intrinsics.checkNotNullParameter(state, "state");
                    return state.LIZJ;
                }
            }));
        } finally {
            lock.unlock();
        }
    }

    public static void LIZ(Map map, Set set) {
        C21234617wb c21234617wb = LIZIZ;
        ReentrantReadWriteLock.ReadLock lock = c21234617wb.LIZIZ.readLock();
        lock.lock();
        try {
            C21234817wd c21234817wd = c21234617wb.LIZJ;
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                LinkedHashMap<Class<? extends C07VH>, ServiceDescriptor> linkedHashMap = c21234817wd.LIZ.get(new C21234717wc((Class) it.next()));
                if (linkedHashMap != null) {
                    arrayList.add(linkedHashMap);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                map.putAll((Map) it2.next());
            }
        } finally {
            lock.unlock();
        }
    }

    public static InterfaceC1530005s7 LIZJ(InterfaceC1530005s7 scope, Class scopeCls) {
        Object next;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        C21233917wU c21233917wULJ = LJ(scope);
        if (c21233917wULJ == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(c21233917wULJ);
        Iterator it = SequencesKt__SequenceBuilderKt.sequence(new ScopeManager$ScopeNode$walkInside$1(arrayDeque, null)).iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                next = it.next();
                ScopeManager scopeManager = LIZ;
                InterfaceC1530005s7 interfaceC1530005s7 = ((C21233917wU) next).LIZLLL;
                scopeManager.getClass();
                Class<?>[] interfaces = interfaceC1530005s7.getClass().getInterfaces();
                Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
                for (Class<?> cls : interfaces) {
                    if (Intrinsics.areEqual(cls, scopeCls)) {
                        break loop0;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        C21233917wU c21233917wU = (C21233917wU) next;
        if (c21233917wU == null) {
            return null;
        }
        return c21233917wU.LIZLLL;
    }
}
