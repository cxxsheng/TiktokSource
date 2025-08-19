package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl;

import X.C389910FAk;
import X.C389920FAl;
import X.C389930FAm;
import X.C390130FBg;
import X.C390150FBi;
import X.C394760FTb;
import X.C394890FTo;
import X.C395020FUb;
import X.InterfaceC390180FBl;
import X.InterfaceC394780FTd;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.DisturbStatus;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribeChangeObserverManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(166));
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(165));
        LIZIZ = lazy;
        LIZ((InterfaceC390180FBl) lazy.getValue());
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(167));
    }

    public static void LIZJ(final C394890FTo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C395020FUb c395020FUb = C395020FUb.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZJ.getValue();
        Function1<SoftReference<InterfaceC394780FTd>, Boolean> function1 = new Function1<SoftReference<InterfaceC394780FTd>, Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager$removeServiceAccountChangeObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(SoftReference<InterfaceC394780FTd> softReference) {
                boolean z;
                SoftReference<InterfaceC394780FTd> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!Intrinsics.areEqual(it.get(), listener) && it.get() != null) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        c395020FUb.getClass();
        C395020FUb.LIZLLL(copyOnWriteArrayList, function1);
    }

    public static void LIZLLL(final C389920FAl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C395020FUb c395020FUb = C395020FUb.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ.getValue();
        Function1<SoftReference<InterfaceC390180FBl>, Boolean> function1 = new Function1<SoftReference<InterfaceC390180FBl>, Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager$removeSubscribeChangeObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(SoftReference<InterfaceC390180FBl> softReference) {
                boolean z;
                SoftReference<InterfaceC390180FBl> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!Intrinsics.areEqual(it.get(), listener) && it.get() != null) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        c395020FUb.getClass();
        C395020FUb.LIZLLL(copyOnWriteArrayList, function1);
    }

    public static void LIZ(InterfaceC390180FBl listener) {
        Object obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SoftReference softReference = (SoftReference) it.next();
            if (softReference != null) {
                obj = softReference.get();
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, listener)) {
                return;
            }
        }
        ((CopyOnWriteArrayList) LIZ.getValue()).add(new SoftReference(listener));
    }

    public static C389910FAk LIZIZ(C390130FBg request) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.LIZ;
        Integer num = request.LIZIZ;
        ArrayList arrayList = null;
        if (num != null) {
            boolValueOf = Boolean.valueOf(C394760FTb.LJ(Integer.valueOf(num.intValue())));
        } else {
            boolValueOf = null;
        }
        Integer num2 = request.LIZJ;
        if (num2 != null) {
            Integer numValueOf = Integer.valueOf(num2.intValue());
            int value = DisturbStatus.UN_DISTURB.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf2 = Boolean.valueOf(z);
        } else {
            boolValueOf2 = null;
        }
        List<C390150FBi> list = request.LIZLLL;
        if (list != null) {
            arrayList = new ArrayList();
            for (C390150FBi c390150FBi : list) {
                arrayList.add(new C389930FAm(c390150FBi.LIZ, c390150FBi.LIZIZ, c390150FBi.LIZJ, C394760FTb.LJ(Integer.valueOf(c390150FBi.LIZLLL))));
            }
        }
        return new C389910FAk(str, boolValueOf, boolValueOf2, arrayList);
    }
}
