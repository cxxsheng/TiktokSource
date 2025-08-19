package com.bytedance.android.shopping.visualsearch;

import X.C0WE7;
import X.C1E39;
import X.C1E3J;
import X.C1E3L;
import X.C325090Ci0;
import X.C328940CoD;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.shopping.base.data.LoadingStatus;
import com.bytedance.android.shopping.model.VisualSearchLogData;
import com.bytedance.android.shopping.visualsearch.data.remote.VisualSearchRequest;
import com.bytedance.android.shopping.visualsearch.data.remote.VisualSearchResponse;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VisualSearchResultFragmentViewModel extends C328940CoD {
    public final C1E3L c;
    public int d;
    public String e;
    public long f;
    public VisualSearchLogData g;
    public final QLiveData<String> h;
    public final QLiveData<String> i;
    public final QLiveData<List<C1E39>> j;
    public final QLiveData<Boolean> k;
    public final QLiveData<LoadingStatus> l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<String> f7290m;
    public final QLiveData<C0WE7<Unit>> n;
    public final QLiveData<C0WE7<String>> o;

    public VisualSearchResultFragmentViewModel() {
        final C1E3J c1e3j = new C1E3J();
        C1E3L c1e3l = new C1E3L(c1e3j) { // from class: X.1E3K
            public final C1E3J LIZ;

            @Override // X.C1E3L
            public final Single<VisualSearchResponse> LIZ(VisualSearchRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return this.LIZ.LIZ(request);
            }

            {
                Intrinsics.checkNotNullParameter(c1e3j, "remoteDataSource");
                this.LIZ = c1e3j;
            }
        };
        super(0);
        this.c = c1e3l;
        this.d = -1;
        this.g = new VisualSearchLogData("", "", "", "");
        this.h = new QLiveData<>();
        this.i = new QLiveData<>();
        this.j = new QLiveData<>();
        this.k = new QLiveData<>();
        this.l = new QLiveData<>();
        this.f7290m = new QLiveData<>();
        this.n = new QLiveData<>();
        this.o = new QLiveData<>();
    }

    public final void Yk1() {
        this.l.setValue(LoadingStatus.LOADING);
        String value = this.f7290m.getValue();
        if (value == null) {
            value = "";
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(this.c.LIZ(new VisualSearchRequest(value, this.d, this.e, this.f, this.g.getSessionId()))).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 128), 77), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 129), 77));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }
}
