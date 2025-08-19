package com.ss.android.ugc.aweme.vm;

import X.C1686330tsK;
import android.view.MotionEvent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes45.dex */
public final class RelatedVideoViewModel extends ViewModel {
    public static final /* synthetic */ int o = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(996));
    public final QLiveData<Boolean> b = new QLiveData<>();
    public final QLiveData<String> c = new QLiveData<>();
    public final NextLiveData<C1686330tsK> d;
    public final Lazy e;
    public final String f;
    public final CompositeDisposable g;
    public final QLiveData<Integer> h;
    public final QLiveData<Integer> i;
    public final QArchLiveData<DetailDataEvent> j;
    public final Lazy k;
    public final NextLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final QArchLiveData<MotionEvent> f13694m;
    public final QArchLiveData<Boolean> n;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.g.clear();
    }

    public RelatedVideoViewModel() {
        new QLiveData();
        new NextLiveData();
        this.d = new NextLiveData<>();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(997));
        this.f = "";
        this.g = new CompositeDisposable();
        new QArchLiveData();
        this.h = new QLiveData<>();
        this.i = new QLiveData<>();
        new QArchLiveData();
        this.j = new QArchLiveData<>();
        new QArchLiveData();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(605));
        this.l = new NextLiveData<>();
        new Object() { // from class: X.092C
            {
                new LinkedHashMap();
            }
        };
        new LinkedHashMap();
        this.f13694m = new QArchLiveData<>();
        this.n = new QArchLiveData<>();
        new QArchLiveData();
        new QArchLiveData();
        new QArchLiveData();
        new QArchLiveData();
        new QArchLiveData();
        new QArchLiveData();
        new ArrayList();
    }
}
