package com.ss.android.ugc.aweme.shortvideo.exclude;

import X.C09B7;
import X.C0G5F;
import X.C414420G6r;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ListViewModel<T> extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(575));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 220));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 218));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 219));

    public final C09B7<List<T>> Yk1() {
        return (C09B7) this.a.getValue();
    }

    public final void bl1(Throwable th) {
        Yk1().setValue(new ArrayList());
        C414420G6r c414420G6r = (C414420G6r) this.b.getValue();
        c414420G6r.f = th;
        c414420G6r.setValue(2);
    }

    public final void al1(List<T> list, boolean z) {
        List<T> mutableList;
        C09B7<List<T>> c09b7Yk1 = Yk1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        c09b7Yk1.setValue(mutableList);
        ((C414420G6r) this.d.getValue()).e = z;
        ((LiveData) this.d.getValue()).setValue(3);
    }

    public final void cl1(List<T> list, boolean z) {
        List<T> mutableList;
        C09B7<List<T>> c09b7Yk1 = Yk1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        c09b7Yk1.setValue(mutableList);
        ((C414420G6r) this.b.getValue()).e = z;
        ((LiveData) this.b.getValue()).setValue(3);
    }

    public static void Zk1(ListViewModel listViewModel, LifecycleOwner lifecycleOwner, C0G5F c0g5f, C0G5F c0g5f2) {
        listViewModel.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ((C414420G6r) listViewModel.b.getValue()).LIZ(lifecycleOwner, c0g5f);
        ((C414420G6r) listViewModel.d.getValue()).LIZ(lifecycleOwner, c0g5f2);
    }
}
