package com.bytedance.objectcontainer;

import X.AbstractC680330Qfc;
import X.AbstractC716790RxK;
import X.C02OG;
import X.C02OH;
import X.C02ZU;
import X.C550301yU;
import X.C656302aU;
import X.C709350RlK;
import X.C709360RlL;
import X.C709370RlM;
import X.C709380RlN;
import X.C709870RmA;
import X.C710110RmY;
import X.C716760RxH;
import X.C716770RxI;
import X.C716850RxQ;
import X.InterfaceC709390RlO;
import X.InterfaceC709650Rlo;
import X.InterfaceC709880RmB;
import X.InterfaceC716840RxP;
import Y.ARunnableS353S0100000_17;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.objectcontainer.exceptions.CircleDependencyException;
import com.bytedance.objectcontainer.exceptions.ContainerInternalException;
import com.bytedance.objectcontainer.exceptions.DependencyDuplicateException;
import com.bytedance.objectcontainer.exceptions.DependencyNotRegisteredException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class ObjectContainer {
    public static final C656302aU LJIJ = new C656302aU();
    public final Name LIZ;
    public final boolean LIZIZ;
    public final InterfaceC716840RxP LIZJ;
    public final Map<C550301yU, AbstractC716790RxK<?>> LIZLLL;
    public final Map<Class<Object>, Object> LJ;
    public final Map<C02ZU, Map<?, AbstractC716790RxK<?>>> LJFF;
    public final Map<C02OG, List<AbstractC716790RxK<?>>> LJI;
    public final Map<C02OH, Set<AbstractC716790RxK<?>>> LJII;
    public final Map<C550301yU, C716850RxQ> LJIIIIZZ = new LinkedHashMap();
    public final Map<C550301yU, Object> LJIIIZ = new HashMap();
    public final C709370RlM LJIIJ = new C709370RlM(this);
    public final C709380RlN LJIIJJI = new C709380RlN(this);
    public final C709360RlL LJIIL = new C709360RlL(this);
    public final Map<C550301yU, List<InterfaceC709880RmB<?>>> LJIILIIL = new HashMap();
    public final Set<C550301yU> LJIILJJIL = new HashSet();
    public volatile RuntimeException LJIILL = null;
    public final C709350RlK LJIILLIIL = new InterfaceC709390RlO() { // from class: X.0RlK
        @Override // X.InterfaceC709390RlO
        public final void LIZ(C550301yU c550301yU, Object obj, boolean z) {
        }
    };
    public final C709870RmA LJIIZILJ = new InterfaceC709390RlO() { // from class: X.0RmA
        @Override // X.InterfaceC709390RlO
        public final void LIZ(C550301yU c550301yU, Object obj, boolean z) {
            List list;
            if (((HashMap) this.LIZ.LJIILIIL).size() != 0 && !((HashSet) this.LIZ.LJIILJJIL).contains(c550301yU) && (list = (List) ((HashMap) this.LIZ.LJIILIIL).get(c550301yU)) != null && list.size() > 0) {
                if (list.size() == 1) {
                    ((InterfaceC709880RmB) list.get(0)).LIZ((Class) c550301yU.LIZ, obj, z);
                    return;
                }
                Iterator it = new ArrayList(list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC709880RmB) it.next()).LIZ((Class) c550301yU.LIZ, obj, z);
                }
            }
        }
    };
    public final ObjectContainer parentObjectContainer;

    public interface Name {
        StackTraceElement[] LIZ();

        void LIZIZ(StackTraceElement[] stackTraceElementArr);

        Name getParentName();

        Object getValue();
    }

    public final ObjectContainer LJIIJ() {
        return this.parentObjectContainer;
    }

    public final String LIZIZ() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.LIZ.getValue().toString());
        sb.append("(*)");
        for (Name parentName = this.LIZ.getParentName(); parentName != null; parentName = parentName.getParentName()) {
            sb.append(" -> ");
            sb.append(parentName.getValue().toString());
        }
        return sb.toString();
    }

    public final <T> T LJI(Class<T> cls) {
        return (T) LJII(null, cls);
    }

    public final <T> T LJIIL(Class<T> cls) {
        return (T) LJIILIIL(null, cls);
    }

    public final boolean LIZLLL(Class cls) {
        return LIZJ(new C550301yU(null, cls));
    }

    public final <T> void LIZ(C550301yU c550301yU) {
        if (this.LIZLLL.get(c550301yU) != null) {
            ((HashSet) this.LJIILJJIL).add(c550301yU);
            return;
        }
        ObjectContainer objectContainer = this.parentObjectContainer;
        if (objectContainer == null) {
            return;
        }
        objectContainer.LIZ(c550301yU);
    }

    public final boolean LIZJ(C550301yU c550301yU) {
        if (this.LIZLLL.get(c550301yU) != null) {
            return true;
        }
        ObjectContainer objectContainer = this.parentObjectContainer;
        if (objectContainer != null) {
            return objectContainer.LIZJ(c550301yU);
        }
        return false;
    }

    public final <T> C710110RmY<T> LJIIJJI(C550301yU c550301yU) {
        AbstractC716790RxK<?> abstractC716790RxK = this.LIZLLL.get(c550301yU);
        if (abstractC716790RxK != null) {
            return new C710110RmY<>(this, abstractC716790RxK, this.LJIIZILJ);
        }
        ObjectContainer objectContainer = this.parentObjectContainer;
        if (objectContainer != null) {
            return objectContainer.LJIIJJI(c550301yU);
        }
        return null;
    }

    public final <T> void LJIILLIIL(C550301yU c550301yU) {
        if (this.LIZLLL.get(c550301yU) != null) {
            ((HashSet) this.LJIILJJIL).remove(c550301yU);
            return;
        }
        ObjectContainer objectContainer = this.parentObjectContainer;
        if (objectContainer == null) {
            return;
        }
        objectContainer.LJIILLIIL(c550301yU);
    }

    public final AbstractC680330Qfc LJIIIZ(Type type) {
        AbstractC680330Qfc abstractC680330QfcLJIILJJIL = LJIILJJIL(type);
        if (abstractC680330QfcLJIILJJIL != null) {
            return abstractC680330QfcLJIILJJIL;
        }
        throw new DependencyNotRegisteredException(String.format("Dependency not registered %s \n ObjectContainer dependency hierarchy: %s", new C550301yU(null, type).LIZ(), LIZIZ()));
    }

    public final AbstractC680330Qfc LJIILJJIL(Type type) {
        if (type == ObjectContainer.class) {
            if (TextUtils.isEmpty(null)) {
                return new AbstractC680330Qfc<Object>() { // from class: X.0RxM
                    @Override // X.AbstractC680330Qfc
                    public final Object LIZ() {
                        return this.LIZIZ;
                    }
                };
            }
            throw new IllegalArgumentException("ObjectContainer.class should not contain name");
        }
        final C550301yU c550301yU = new C550301yU(null, type);
        final C710110RmY c710110RmYLJIIJJI = LJIIJJI(c550301yU);
        if (c710110RmYLJIIJJI == null) {
            return null;
        }
        return new AbstractC680330Qfc<Object>() { // from class: X.0RxJ
            @Override // X.AbstractC680330Qfc
            public final Object LIZ() {
                ObjectContainer objectContainer = this.LIZLLL;
                C550301yU c550301yU2 = c550301yU;
                final C710110RmY c710110RmY = c710110RmYLJIIJJI;
                Object objLJ = objectContainer.LJ(c550301yU2, new InterfaceC709650Rlo() { // from class: X.0RxS
                    @Override // X.InterfaceC709650Rlo
                    public final C710110RmY provide() {
                        return c710110RmY;
                    }
                });
                if (objLJ != null) {
                    return objLJ;
                }
                throw new ContainerInternalException("impossible");
            }
        };
    }

    public final <T> T LJ(C550301yU c550301yU, InterfaceC709650Rlo<C710110RmY<T>> interfaceC709650Rlo) {
        if (this.LJIILL == null) {
            try {
                return (T) LJFF(c550301yU, interfaceC709650Rlo);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.obj2.obj3", "cva", "java/lang/RuntimeException", ProfileManager.VERSION);
                this.LJIILL = e;
                C656302aU c656302aU = LJIJ;
                AsyncStackHandler.postAtFrontOfQueue(c656302aU.LIZ, new ARunnableS353S0100000_17(e, 17));
                throw e;
            }
        }
        throw this.LJIILL;
    }

    public final Object LJII(String str, Type type) {
        if (this.LJIILL == null) {
            try {
                return LJIIIIZZ(str, type);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.obj2.obj3", "g", "java/lang/RuntimeException", ProfileManager.VERSION);
                this.LJIILL = e;
                C656302aU c656302aU = LJIJ;
                AsyncStackHandler.postAtFrontOfQueue(c656302aU.LIZ, new ARunnableS353S0100000_17(e, 16));
                throw e;
            }
        }
        throw this.LJIILL;
    }

    public final Object LJIILIIL(String str, Type type) {
        if (type == ObjectContainer.class) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            throw new IllegalArgumentException("ObjectContainer.class should not contain name");
        }
        C550301yU c550301yU = new C550301yU(str, type);
        final C710110RmY c710110RmYLJIIJJI = LJIIJJI(c550301yU);
        return LJ(c550301yU, new InterfaceC709650Rlo() { // from class: X.0RxO
            @Override // X.InterfaceC709650Rlo
            public final C710110RmY provide() {
                C710110RmY c710110RmY = c710110RmYLJIIJJI;
                C656302aU c656302aU = ObjectContainer.LJIJ;
                return c710110RmY;
            }
        });
    }

    public final <T> boolean LJIILL(C550301yU c550301yU, InterfaceC709880RmB<T> interfaceC709880RmB) {
        if (this.LIZLLL.get(c550301yU) != null) {
            List arrayList = (List) ((HashMap) this.LJIILIIL).get(c550301yU);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.LJIILIIL).put(c550301yU, arrayList);
            }
            arrayList.add(interfaceC709880RmB);
            return true;
        }
        ObjectContainer objectContainer = this.parentObjectContainer;
        if (objectContainer != null) {
            return objectContainer.LJIILL(c550301yU, interfaceC709880RmB);
        }
        return false;
    }

    public final <T> boolean LJIIZILJ(C550301yU c550301yU, InterfaceC709880RmB<T> interfaceC709880RmB) {
        if (this.LIZLLL.get(c550301yU) != null) {
            List list = (List) ((HashMap) this.LJIILIIL).get(c550301yU);
            if (list == null) {
                return false;
            }
            return list.remove(interfaceC709880RmB);
        }
        ObjectContainer objectContainer = this.parentObjectContainer;
        if (objectContainer == null) {
            return false;
        }
        return objectContainer.LJIIZILJ(c550301yU, interfaceC709880RmB);
    }

    public final Object LJIIIIZZ(String str, Type type) {
        Object objLJIILIIL = LJIILIIL(str, type);
        if (objLJIILIIL != null) {
            return objLJIILIIL;
        }
        StringBuilder sb = new StringBuilder();
        C550301yU c550301yU = new C550301yU(str, type);
        if (this.LJIIIIZZ.size() > 0) {
            for (C550301yU c550301yU2 : ((LinkedHashMap) this.LJIIIIZZ).keySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c550301yU2.LIZ());
                sb2.append("\n ╚> ");
                sb.append(StringBuilderCache.release(sb2));
            }
            sb.append(c550301yU.LIZ());
            throw new DependencyNotRegisteredException(String.format("Dependency not registered: \n %s \n ObjectContainer dependency hierarchy: %s", sb.toString(), LIZIZ()));
        }
        sb.append(c550301yU.LIZ());
        throw new DependencyNotRegisteredException(String.format("Dependency not registered %s \n ObjectContainer dependency hierarchy: %s", sb.toString(), LIZIZ()));
    }

    public final synchronized <T> T LJFF(C550301yU c550301yU, InterfaceC709650Rlo<C710110RmY<T>> interfaceC709650Rlo) {
        T t2 = (T) ((HashMap) this.LJIIIZ).get(c550301yU);
        if (t2 != null) {
            return t2;
        }
        C710110RmY<?> c710110RmYProvide = interfaceC709650Rlo.provide();
        if (c710110RmYProvide == null) {
            return null;
        }
        AbstractC716790RxK<T> abstractC716790RxK = c710110RmYProvide.LIZIZ;
        if (abstractC716790RxK == null) {
            return null;
        }
        boolean z = false;
        if (this.LJIIIIZZ.containsKey(c550301yU)) {
            Set<C550301yU> setKeySet = ((LinkedHashMap) this.LJIIIIZZ).keySet();
            StringBuilder sb = new StringBuilder();
            for (C550301yU c550301yU2 : setKeySet) {
                C716850RxQ c716850RxQ = (C716850RxQ) ((LinkedHashMap) this.LJIIIIZZ).get(c550301yU2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c550301yU2.LIZ());
                sb2.append(" ");
                sb2.append(c716850RxQ.LIZ);
                sb2.append("\n ╚> ");
                sb.append(StringBuilderCache.release(sb2));
            }
            sb.append(c550301yU.LIZ());
            throw new CircleDependencyException(String.format("circle dependency: \n %s", sb.toString()));
        }
        if (abstractC716790RxK instanceof C716770RxI) {
            this.LJIIIIZZ.put(c550301yU, new C716850RxQ("singleton"));
        } else {
            this.LJIIIIZZ.put(c550301yU, new C716850RxQ(""));
        }
        T tLIZIZ = abstractC716790RxK.LIZIZ(this.LIZJ.LIZ(c710110RmYProvide));
        if (tLIZIZ != null) {
            if (!((HashMap) this.LJIIIZ).containsKey(c550301yU)) {
                if (abstractC716790RxK instanceof C716770RxI) {
                    ((HashMap) this.LJIIIZ).put(c550301yU, tLIZIZ);
                }
                abstractC716790RxK.LIZ(this, tLIZIZ);
                if (abstractC716790RxK instanceof C716770RxI) {
                    ((HashMap) this.LJIIIZ).remove(c550301yU);
                }
                this.LJIIIIZZ.remove(c550301yU);
                InterfaceC709390RlO interfaceC709390RlO = c710110RmYProvide.LIZJ;
                if (interfaceC709390RlO != null) {
                    if (this.LJIIIIZZ.size() != 0) {
                        z = true;
                    }
                    interfaceC709390RlO.LIZ(c550301yU, tLIZIZ, z);
                }
                return tLIZIZ;
            }
            throw new ContainerInternalException("Why duplicate key!!!");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Provider should return nonnull value ");
        sb3.append(abstractC716790RxK);
        throw new NullPointerException(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0RlK] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0RmA] */
    public ObjectContainer(Name name, ObjectContainer objectContainer, boolean z, C716760RxH... c716760RxHArr) {
        this.LIZ = name;
        this.parentObjectContainer = objectContainer;
        this.LIZIZ = z;
        if (z) {
            this.LIZJ = new InterfaceC716840RxP() { // from class: X.0RxL
                @Override // X.InterfaceC716840RxP
                public final ObjectContainer LIZ(C710110RmY c710110RmY) {
                    ObjectContainer objectContainer2 = this.LIZ;
                    C656302aU c656302aU = ObjectContainer.LJIJ;
                    objectContainer2.getClass();
                    ObjectContainer objectContainer3 = c710110RmY.LIZ;
                    if (objectContainer3.LIZIZ) {
                        return objectContainer3;
                    }
                    return objectContainer2;
                }
            };
        } else {
            this.LIZJ = new InterfaceC716840RxP() { // from class: X.0RxN
                @Override // X.InterfaceC716840RxP
                public final ObjectContainer LIZ(C710110RmY c710110RmY) {
                    ObjectContainer objectContainer2 = this.LIZ;
                    C656302aU c656302aU = ObjectContainer.LJIJ;
                    objectContainer2.getClass();
                    return objectContainer2;
                }
            };
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        for (C716760RxH c716760RxH : c716760RxHArr) {
            for (Map.Entry entry : ((LinkedHashMap) c716760RxH.LIZJ).entrySet()) {
                if (!linkedHashMap.containsKey(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("duplicate already contain ");
                    sb.append(((C550301yU) entry.getKey()).LIZ());
                    sb.append(" ");
                    sb.append(entry.getValue());
                    throw new DependencyDuplicateException(StringBuilderCache.release(sb));
                }
            }
            for (Map.Entry entry2 : ((LinkedHashMap) c716760RxH.LIZLLL).entrySet()) {
                if (!linkedHashMap2.containsKey(entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("duplicate already contain ");
                    sb2.append(entry2.getKey());
                    sb2.append(" ");
                    sb2.append(entry2.getValue());
                    throw new DependencyDuplicateException(StringBuilderCache.release(sb2));
                }
            }
            for (Map.Entry entry3 : ((LinkedHashMap) c716760RxH.LJ).entrySet()) {
                if (!linkedHashMap3.containsKey(entry3.getKey())) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("duplicate already contain ");
                    sb3.append(entry3.getKey());
                    sb3.append(" ");
                    sb3.append(entry3.getValue());
                    throw new DependencyDuplicateException(StringBuilderCache.release(sb3));
                }
            }
            for (Map.Entry entry4 : ((LinkedHashMap) c716760RxH.LJI).entrySet()) {
                if (!linkedHashMap4.containsKey(entry4.getKey())) {
                    linkedHashMap4.put(entry4.getKey(), entry4.getValue());
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("duplicate already contain ");
                    sb4.append(entry4.getKey());
                    sb4.append(" ");
                    sb4.append(entry4.getValue());
                    throw new DependencyDuplicateException(StringBuilderCache.release(sb4));
                }
            }
            for (Map.Entry entry5 : ((LinkedHashMap) c716760RxH.LJFF).entrySet()) {
                if (!linkedHashMap5.containsKey(entry5.getKey())) {
                    linkedHashMap5.put(entry5.getKey(), entry5.getValue());
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("duplicate already contain ");
                    sb5.append(entry5.getKey());
                    sb5.append(" ");
                    sb5.append(entry5.getValue());
                    throw new DependencyDuplicateException(StringBuilderCache.release(sb5));
                }
            }
        }
        this.LIZLLL = Collections.unmodifiableMap(linkedHashMap);
        this.LJ = Collections.unmodifiableMap(linkedHashMap2);
        this.LJFF = Collections.unmodifiableMap(linkedHashMap3);
        this.LJI = Collections.unmodifiableMap(linkedHashMap4);
        this.LJII = Collections.unmodifiableMap(linkedHashMap5);
    }
}
