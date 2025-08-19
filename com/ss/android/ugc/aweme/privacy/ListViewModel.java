package com.ss.android.ugc.aweme.privacy;

import X.C1DCH;
import X.C970790bGE;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ListViewModel<T> extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(542));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 402));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 400));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 401));

    public final NextLiveData<List<T>> Yk1() {
        return (NextLiveData) this.a.getValue();
    }

    public final void bl1(Throwable th) {
        Yk1().setValue(new ArrayList());
        C1DCH c1dch = (C1DCH) this.b.getValue();
        c1dch.LIZLLL = th;
        c1dch.LIZIZ.setValue(2);
    }

    public final void al1(List<T> list, boolean z) {
        List<T> mutableList;
        NextLiveData<List<T>> nextLiveDataYk1 = Yk1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        nextLiveDataYk1.setValue(mutableList);
        ((C1DCH) this.d.getValue()).LIZJ = z;
        ((C1DCH) this.d.getValue()).LIZIZ.setValue(3);
    }

    public final void cl1(List<T> list, boolean z) {
        List<T> mutableList;
        NextLiveData<List<T>> nextLiveDataYk1 = Yk1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        nextLiveDataYk1.setValue(mutableList);
        ((C1DCH) this.b.getValue()).LIZJ = z;
        ((C1DCH) this.b.getValue()).LIZIZ.setValue(3);
    }

    public static void Zk1(ListViewModel listViewModel, LifecycleOwner lifecycleOwner, C970790bGE c970790bGE, C970790bGE c970790bGE2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ((C1DCH) listViewModel.b.getValue()).LIZ(lifecycleOwner, c970790bGE);
        ((C1DCH) listViewModel.d.getValue()).LIZ(lifecycleOwner, c970790bGE2);
    }
}
