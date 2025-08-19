package com.bytedance.android.shopping.store.search.viewmodel;

import X.C1886380z4z;
import X.C602430NdG;
import X.C612440NtP;
import X.C612450NtQ;
import X.C614440Nwd;
import X.C614540Nwn;
import X.C614550Nwo;
import X.C614810NxE;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS10S2200000_14;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.shopping.store.repository.searchhistorydb.StoreSearchHistoryDatabase;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSearchViewModel extends BaseViewModel {
    public String a;
    public String b;
    public ECShopSearchParam c;
    public final QLiveData<String> d;
    public final QLiveData<String> e;
    public final QLiveData<String> f;
    public final C602430NdG<String> g;
    public final QLiveData<List<C614440Nwd>> h;
    public boolean i;
    public long j;
    public final QLiveData<Boolean> k;
    public final C612450NtQ l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<C614810NxE> f7276m;
    public long n;
    public long o;
    public final C1886380z4z p;

    public ShopSearchViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = "unknown";
        this.b = "unknown";
        this.c = new ECShopSearchParam("", "", "", "");
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new C602430NdG<>(7, false);
        this.h = new QLiveData<>();
        this.i = true;
        this.j = SystemClock.elapsedRealtime();
        this.k = new QLiveData<>();
        this.l = new C612450NtQ();
        this.f7276m = new QLiveData<>();
        this.n = SystemClock.elapsedRealtime();
        C1886380z4z.LJII.getClass();
        this.p = C612440NtP.LIZLLL("ec_shop_search_sug");
    }

    public final void Yk1(Context context) {
        Observable observableJust;
        Intrinsics.checkNotNullParameter(context, "context");
        C614540Nwn c614540Nwn = C614550Nwo.LIZIZ;
        c614540Nwn.LIZ().LIZ(context);
        C614550Nwo c614550NwoLIZ = c614540Nwn.LIZ();
        String userId = this.b;
        String storeId = this.a;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        StoreSearchHistoryDatabase storeSearchHistoryDatabase = c614550NwoLIZ.LIZ;
        if (storeSearchHistoryDatabase != null) {
            observableJust = Observable.create(new AOSubscribeS10S2200000_14(c614550NwoLIZ, storeSearchHistoryDatabase, userId, storeId, 0));
            Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
        } else {
            observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        observableJust.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 344), 73));
    }
}
