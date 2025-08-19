package com.bytedance.android.window.shop.search.viewmodel;

import X.C1886380z4z;
import X.C612370NtI;
import X.C612440NtP;
import X.C612650Ntk;
import X.C614600Nwt;
import X.C614610Nwu;
import X.C614630Nww;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS10S2200000_14;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.window.base.repository.searchhistorydb.WindowSearchHistoryDatabase;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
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
public final class WindowSearchViewModel extends BaseViewModel {
    public String a;
    public String b;
    public ECWindowSearchParam c;
    public final QLiveData<String> d;
    public final QLiveData<String> e;
    public final C612650Ntk<String> f;
    public final QLiveData<List<C614630Nww>> g;
    public boolean h;
    public long i;
    public final QLiveData<Boolean> j;
    public final C612370NtI k;

    public WindowSearchViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = "unknown";
        this.b = "unknown";
        this.c = new ECWindowSearchParam("", "", "", "");
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
        this.f = new C612650Ntk<>(7, false);
        this.g = new QLiveData<>();
        this.h = true;
        this.i = SystemClock.elapsedRealtime();
        this.j = new QLiveData<>();
        this.k = new C612370NtI();
        SystemClock.elapsedRealtime();
        C1886380z4z.LJII.getClass();
        C612440NtP.LIZLLL("ec_shop_search_sug");
    }

    public final void Yk1(Context context) {
        Observable observableJust;
        Intrinsics.checkNotNullParameter(context, "context");
        C614610Nwu c614610Nwu = C614600Nwt.LIZIZ;
        c614610Nwu.LIZ().LIZ(context);
        C614600Nwt c614600NwtLIZ = c614610Nwu.LIZ();
        String userId = this.b;
        String storeId = this.a;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        WindowSearchHistoryDatabase windowSearchHistoryDatabase = c614600NwtLIZ.LIZ;
        if (windowSearchHistoryDatabase != null) {
            observableJust = Observable.create(new AOSubscribeS10S2200000_14(c614600NwtLIZ, windowSearchHistoryDatabase, userId, storeId, 4));
            Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
        } else {
            observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        observableJust.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 496), 102));
    }
}
