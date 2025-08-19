package com.bytedance.android.shopping.store.moments.viewmodel;

import X.C0NVU;
import X.C337620D5h;
import X.C599500NWn;
import Y.AActionS578S0100000_14;
import Y.AConsumerS101S0100000_14;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.hybrid.list.util.ECHybridListSession;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.moments.dto.ECStoreMomentResponse;
import com.bytedance.android.shopping.store.moments.vo.Aweme;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;

/* loaded from: classes7.dex */
public final class ECStoreMomentViewModel extends BaseViewModel {
    public ECStoreParam a;
    public StoreTabConfig b;
    public final ECHybridListSession c;
    public final MutableLiveData<Boolean> d;
    public String e;
    public final ECStoreDataSource f;
    public final QLiveData<ECStoreMomentResponse> g;
    public ECStoreMomentResponse h;
    public boolean i;
    public long j;
    public final Map<Integer, Aweme> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<LoadStatus> f7272m;

    public ECStoreMomentViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.c = new ECHybridListSession();
        this.d = new MutableLiveData<>(Boolean.TRUE);
        this.e = "";
        this.f = new ECStoreDataSource();
        this.g = new QLiveData<>();
        this.i = true;
        this.k = new LinkedHashMap();
        this.l = true;
        this.f7272m = new QLiveData<>();
    }

    public final void Zk1() {
        this.f7272m.setValue(LoadStatus.Initialize);
        ECStoreParam eCStoreParam = this.a;
        if (eCStoreParam != null) {
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LJJIIZ(this.b);
            }
            ECStoreDataSource eCStoreDataSource = this.f;
            long j = this.j;
            eCStoreDataSource.getClass();
            SchedulerUtilKt.io2main(ECStoreDataSource.LJFF(eCStoreParam, j)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, eCStoreParam, 74), 68), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 336), 68), new AActionS578S0100000_14(this, 3));
        }
    }

    public final void Yk1() {
        Long lValueOf;
        Boolean boolValueOf;
        if (!this.i) {
            return;
        }
        this.i = false;
        if (this.a == null) {
            this.f7272m.setValue(LoadStatus.InitializeError);
            this.i = true;
            return;
        }
        ECStoreMomentResponse eCStoreMomentResponse = this.h;
        if (eCStoreMomentResponse != null) {
            this.g.setValue(eCStoreMomentResponse);
            ECStoreMomentResponse eCStoreMomentResponse2 = this.h;
            if (eCStoreMomentResponse2 != null) {
                lValueOf = Long.valueOf(eCStoreMomentResponse2.getCursor());
            } else {
                lValueOf = null;
            }
            this.j = C337620D5h.LJII(lValueOf);
            ECStoreMomentResponse eCStoreMomentResponse3 = this.h;
            if (eCStoreMomentResponse3 != null) {
                boolValueOf = Boolean.valueOf(eCStoreMomentResponse3.getHasMore());
            } else {
                boolValueOf = null;
            }
            this.l = C337620D5h.LJIIIIZZ(boolValueOf);
            this.f7272m.setValue(LoadStatus.InitializeSuccess);
            this.h = null;
            this.i = true;
            return;
        }
        this.c.setHybridListNetStart(Long.valueOf(new Date().getTime()));
        if (this.j == 0) {
            Zk1();
            return;
        }
        this.f7272m.setValue(LoadStatus.LoadMoreIn);
        ECStoreParam eCStoreParam = this.a;
        if (eCStoreParam == null) {
            return;
        }
        ECStoreDataSource eCStoreDataSource = this.f;
        long j = this.j;
        eCStoreDataSource.getClass();
        SchedulerUtilKt.io2main(ECStoreDataSource.LJFF(eCStoreParam, j)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 337), 68), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 338), 68), new AActionS578S0100000_14(this, 4));
    }
}
