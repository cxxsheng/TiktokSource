package com.ss.android.ugc.aweme.im.sdk.common;

import X.C1AZ8;
import X.C1AZ9;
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
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ListViewModel<T> extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(358));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 826));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 824));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 825));

    public final NextLiveData<List<T>> Yk1() {
        return (NextLiveData) this.a.getValue();
    }

    public final C1AZ8<T> al1() {
        return (C1AZ8) this.d.getValue();
    }

    public final C1AZ8<T> bl1() {
        return (C1AZ8) this.b.getValue();
    }

    public final void fl1() {
        al1().LIZJ(true);
    }

    public final void il1() {
        bl1().LIZJ(true);
    }

    public final List<T> Zk1() {
        List<T> value = Yk1().getValue();
        if (value == null) {
            return new ArrayList();
        }
        return value;
    }

    public final boolean isLoading() {
        if (!bl1().LIZLLL && !((C1AZ8) this.c.getValue()).LIZLLL && !al1().LIZLLL) {
            return false;
        }
        return true;
    }

    public final void el1(Throwable th) {
        al1().LIZIZ(th);
    }

    public void hl1(Throwable th) {
        Yk1().setValue(new ArrayList());
        bl1().LIZIZ(th);
    }

    public final void gl1(List<T> list, boolean z) {
        List<T> mutableList;
        NextLiveData<List<T>> nextLiveDataYk1 = Yk1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        nextLiveDataYk1.setValue(mutableList);
        al1().LIZJ = z;
        al1().LIZLLL();
    }

    public final void jl1(List<T> list, boolean z) {
        List<T> mutableList;
        NextLiveData<List<T>> nextLiveDataYk1 = Yk1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        nextLiveDataYk1.setValue(mutableList);
        bl1().LIZJ = z;
        bl1().LIZLLL();
    }

    public final void cl1(LifecycleOwner lifecycleOwner, C1AZ9<T> c1az9, C1AZ9<T> c1az92, C1AZ9<T> c1az93) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (c1az9 != null) {
            bl1().LIZ(lifecycleOwner, c1az9);
        }
        if (c1az92 != null) {
            al1().LIZ(lifecycleOwner, c1az92);
        }
        if (c1az93 != null) {
            ((C1AZ8) this.c.getValue()).LIZ(lifecycleOwner, c1az93);
        }
    }
}
