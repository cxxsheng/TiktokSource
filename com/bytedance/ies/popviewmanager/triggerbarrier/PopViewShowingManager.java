package com.bytedance.ies.popviewmanager.triggerbarrier;

import X.C112J;
import X.C11EK;
import X.C19527511Li;
import X.C856290Xbk;
import X.InterfaceC19823612aV;
import X.InterfaceC19823712aW;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PopViewShowingManager {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final AtomicInteger LJ;
    public static final AtomicInteger LJFF;
    public static final AtomicInteger LJI;
    public static long LJII;

    public static ConcurrentHashMap LIZIZ() {
        return (ConcurrentHashMap) LIZ.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(275));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(274));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(51));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(50));
        LJ = new AtomicInteger(0);
        LJFF = new AtomicInteger(0);
        LJI = new AtomicInteger(0);
    }

    public static boolean LIZJ() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        if (LIZIZ().isEmpty()) {
            return false;
        }
        Collection<C856290Xbk> collectionValues = LIZIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        for (C856290Xbk c856290Xbk : collectionValues) {
            C112J c112j = c856290Xbk.LJ.get();
            if (c112j != null && (lifecycleOwner = c112j.LIZIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED) && !c856290Xbk.LIZLLL) {
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c856290Xbk, 435));
                return true;
            }
        }
        return false;
    }

    public static boolean LIZLLL() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        Lazy lazy = LIZIZ;
        if (((ConcurrentHashMap) lazy.getValue()).isEmpty()) {
            return false;
        }
        Collection<C856290Xbk> collectionValues = ((ConcurrentHashMap) lazy.getValue()).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        for (C856290Xbk c856290Xbk : collectionValues) {
            C112J c112j = c856290Xbk.LJ.get();
            if (c112j != null && (lifecycleOwner = c112j.LIZIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c856290Xbk, 436));
                return true;
            }
        }
        return false;
    }

    public static boolean LJ() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        if (LIZIZ().isEmpty()) {
            return false;
        }
        Collection<C856290Xbk> collectionValues = LIZIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        for (C856290Xbk c856290Xbk : collectionValues) {
            C112J c112j = c856290Xbk.LJ.get();
            if (c112j != null && (lifecycleOwner = c112j.LIZIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c856290Xbk, 437));
                return true;
            }
        }
        return false;
    }

    public static void LJI() {
        if (!LIZLLL()) {
            Set set = (Set) LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(set, "<get-popViewBlockedAwakeListeners>(...)");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((InterfaceC19823612aV) it.next()).LIZ();
            }
        }
        if (!LJ()) {
            Set set2 = (Set) LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(set2, "<get-popViewWaitingAwakeListeners>(...)");
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                ((InterfaceC19823712aW) it2.next()).LIZ();
            }
        }
    }

    public static List LIZ(String registryId) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        Collection collectionValues = LIZIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C856290Xbk c856290Xbk = (C856290Xbk) obj;
            C112J c112j = c856290Xbk.LJ.get();
            if (c112j != null) {
                lifecycleOwner = c112j.LIZIZ;
            } else {
                lifecycleOwner = null;
            }
            if (!Intrinsics.areEqual(c856290Xbk.LIZIZ, registryId) && lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C856290Xbk) it.next()).LIZIZ);
        }
        return arrayList2;
    }

    public static void LJFF(String registryId, C856290Xbk popViewShowingMsg) {
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        Intrinsics.checkNotNullParameter(popViewShowingMsg, "popViewShowingMsg");
        LIZIZ().put(registryId, popViewShowingMsg);
        C11EK c11ek = popViewShowingMsg.LIZJ;
        Intrinsics.checkNotNullParameter(c11ek, "<this>");
        if ((c11ek instanceof Block) || (c11ek instanceof WaitShowAndBlock)) {
            ((ConcurrentHashMap) LIZIZ.getValue()).put(registryId, popViewShowingMsg);
        }
    }
}
