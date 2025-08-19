package com.ss.android.ugc.aweme.emoji.store;

import X.C1742970vLg;
import X.C500500JdF;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ListViewModel<T> extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(76));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 74));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 72));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 73));

    public final NextLiveData<List<T>> Yk1() {
        return (NextLiveData) this.a.getValue();
    }

    public final C1742970vLg<T> Zk1() {
        return (C1742970vLg) this.d.getValue();
    }

    public final C1742970vLg<T> al1() {
        return (C1742970vLg) this.b.getValue();
    }

    public final void cl1(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1742970vLg<T> c1742970vLgAl1 = al1();
        c1742970vLgAl1.getClass();
        c1742970vLgAl1.LIZIZ.removeObservers(lifecycleOwner);
        C1742970vLg<T> c1742970vLgZk1 = Zk1();
        c1742970vLgZk1.getClass();
        c1742970vLgZk1.LIZIZ.removeObservers(lifecycleOwner);
        C1742970vLg c1742970vLg = (C1742970vLg) this.c.getValue();
        c1742970vLg.getClass();
        c1742970vLg.LIZIZ.removeObservers(lifecycleOwner);
    }

    public static void bl1(ListViewModel listViewModel, LifecycleOwner lifecycleOwner, C500500JdF c500500JdF, C500500JdF c500500JdF2, int i) {
        if ((i & 2) != 0) {
            c500500JdF = null;
        }
        if ((i & 4) != 0) {
            c500500JdF2 = null;
        }
        listViewModel.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (c500500JdF != null) {
            listViewModel.al1().LIZ(lifecycleOwner, c500500JdF);
        }
        if (c500500JdF2 != null) {
            listViewModel.Zk1().LIZ(lifecycleOwner, c500500JdF2);
        }
    }
}
