package com.ss.android.ugc.aweme.im.selectpanel;

import X.AbstractC1845140y0T;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class Loader<T, R> extends AbstractC1845140y0T<R> {
    public Function1<? super T, Boolean> LIZIZ;
    public Function1<? super List<? extends T>, ? extends List<? extends T>> LIZJ;
    public Function1<? super R, Boolean> LIZLLL;
    public Function1<? super List<? extends R>, ? extends List<? extends R>> LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(734));
    public int LJI = -1;
    public volatile boolean LJII = true;

    public abstract Function1<T, R> LJ();

    public abstract List<T> LJI();

    public abstract List<T> LJII();

    @Override // X.AbstractC1845140y0T
    public final boolean LIZ() {
        return this.LJII;
    }

    public final List<R> LJFF() {
        return LJIIIIZZ(LJI());
    }

    public final List<R> LJIIIIZZ(List<T> list) {
        boolean z;
        List<? extends R> listInvoke;
        List<? extends T> listInvoke2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.LJI > 0 && list.size() >= this.LJI) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = z;
        List<? extends T> listLIZLLL = LIZLLL(list, this.LIZIZ);
        Function1<? super List<? extends T>, ? extends List<? extends T>> function1 = this.LIZJ;
        if (function1 != null && (listInvoke2 = function1.invoke(listLIZLLL)) != null) {
            listLIZLLL = listInvoke2;
        }
        Function1<T, R> function1LJ = LJ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            R rInvoke = function1LJ.invoke(it.next());
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        List<? extends R> listLIZLLL2 = LIZLLL(arrayList, this.LIZLLL);
        Function1<? super List<? extends R>, ? extends List<? extends R>> function12 = this.LJ;
        if (function12 != null && (listInvoke = function12.invoke(listLIZLLL2)) != null) {
            listLIZLLL2 = listInvoke;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZLLL2);
    }

    public static List LIZLLL(List list, Function1 function1) {
        if (function1 != null) {
            ArrayList arrayList = new ArrayList();
            for (T t2 : list) {
                if (((Boolean) function1.invoke(t2)).booleanValue()) {
                    arrayList.add(t2);
                }
            }
            return arrayList;
        }
        return list;
    }
}
