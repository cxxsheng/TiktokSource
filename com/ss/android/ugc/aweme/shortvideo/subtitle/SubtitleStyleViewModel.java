package com.ss.android.ugc.aweme.shortvideo.subtitle;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SubtitleStyleViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(919));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(918));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(917));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(916));

    public final MutableLiveData<Integer> Yk1() {
        return (MutableLiveData) this.d.getValue();
    }

    public final MutableLiveData<Integer> Zk1() {
        return (MutableLiveData) this.c.getValue();
    }

    public final MutableLiveData<Integer> al1() {
        return (MutableLiveData) this.b.getValue();
    }

    public final MutableLiveData<String> bl1() {
        return (MutableLiveData) this.a.getValue();
    }

    public final void cl1(int i, int i2, int i3, String fontType) {
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        bl1().setValue(fontType);
        al1().setValue(Integer.valueOf(i));
        Zk1().setValue(Integer.valueOf(i2));
        Yk1().setValue(Integer.valueOf(i3));
    }
}
