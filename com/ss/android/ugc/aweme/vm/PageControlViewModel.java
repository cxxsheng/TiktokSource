package com.ss.android.ugc.aweme.vm;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class PageControlViewModel extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public final QLiveData<Boolean> a;
    public final QLiveData<Boolean> b;
    public final QArchLiveData<Boolean> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final QLiveData<Boolean> g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public PageControlViewModel() {
        new QLiveData();
        new QLiveData();
        new QLiveData();
        new QLiveData();
        this.a = new QLiveData<>();
        this.b = new QLiveData<>();
        new QLiveData();
        new QLiveData();
        this.c = new QArchLiveData<>();
        new QArchLiveData();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(990));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(993));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(995));
        new QLiveData();
        this.g = new QLiveData<>();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(991));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(992));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(994));
        new NextLiveData();
        new NextLiveData();
    }
}
