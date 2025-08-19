package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import X.C0APH;
import X.C904480ZTn;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.util.GuideType;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class LiveTabFeedCommonViewModel extends ViewModel {
    public static final /* synthetic */ int C = 0;
    public final MutableLiveData<RevisitAreaBizTag> A;
    public final Lazy B;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final C904480ZTn<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData<Long> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Long> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C0APH> f13753m;
    public final MutableLiveData<Pair<LiveMultiTabScene, Integer>> n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Integer> p;
    public final MutableLiveData<Long> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13754t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData<Boolean> v;
    public final MutableLiveData<FeedUpShowScene> w;
    public final MutableLiveData<Long> x;
    public final MutableLiveData<GuideType> y;
    public final MutableLiveData<Long> z;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZTn, X.0ZTn<java.lang.Boolean>] */
    public LiveTabFeedCommonViewModel() {
        final Boolean bool = Boolean.FALSE;
        this.d = new MutableLiveData<T>(bool) { // from class: X.0ZTn
            public boolean a;

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                if (!this.a) {
                    super.setValue(t2);
                    this.a = true;
                }
            }
        };
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>(0);
        this.g = new MutableLiveData<>(0L);
        this.h = new MutableLiveData<>(bool);
        this.i = new MutableLiveData<>(0L);
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>(Boolean.TRUE);
        this.l = new MutableLiveData<>(-1);
        this.f13753m = new MutableLiveData<>();
        this.n = new MutableLiveData<>(null);
        this.o = new MutableLiveData<>(bool);
        this.p = new MutableLiveData<>(0);
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>(bool);
        this.s = new MutableLiveData<>(bool);
        this.f13754t = new MutableLiveData<>(bool);
        this.u = new MutableLiveData<>(bool);
        this.v = new MutableLiveData<>(bool);
        this.w = new MutableLiveData<>(FeedUpShowScene.NONE);
        this.x = new MutableLiveData<>(0L);
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1037));
    }
}
