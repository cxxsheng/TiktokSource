package com.bytedance.android.shopping.store.home.preload.data;

import X.C599570NWu;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import io.reactivex.internal.observers.FutureObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreDataFutureManager {
    public static final Lazy<ECStoreDataFutureManager> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS311S0000000_14.get$arr$(395));
    public ECStoreParam LIZIZ;
    public FutureObserver<ECShopHeadInfoBlock> LIZJ;
    public FutureObserver<ECStorePreloadInfoResponse> LJ;
    public FutureObserver<ECStoreHomeTabResponseTabkit> LJFF;
    public FutureObserver<ECStorePreloadInfoResponse> LJII;
    public final C599570NWu LIZ = new C599570NWu();
    public final Object LIZLLL = new Object();
    public final Object LJI = new Object();

    public final void LIZJ() {
        synchronized (this.LIZLLL) {
            FutureObserver<ECShopHeadInfoBlock> futureObserver = this.LIZJ;
            if (futureObserver != null) {
                futureObserver.cancel(true);
            }
            this.LIZJ = null;
        }
        synchronized (this.LJI) {
            FutureObserver<ECStoreHomeTabResponseTabkit> futureObserver2 = this.LJFF;
            if (futureObserver2 != null) {
                futureObserver2.cancel(true);
            }
            this.LJFF = null;
        }
    }

    public final boolean LIZ(ECStoreParam storeParam) {
        String secShopId;
        FutureObserver<ECShopHeadInfoBlock> futureObserver;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        String secShopId2 = storeParam.getSecShopId();
        ECStoreParam eCStoreParam = this.LIZIZ;
        if (eCStoreParam != null) {
            secShopId = eCStoreParam.getSecShopId();
        } else {
            secShopId = null;
        }
        if (!Intrinsics.areEqual(secShopId2, secShopId) || (futureObserver = this.LIZJ) == null || futureObserver.isCancelled()) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(ECStoreParam storeParam) {
        String secShopId;
        FutureObserver<ECStoreHomeTabResponseTabkit> futureObserver;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        String secShopId2 = storeParam.getSecShopId();
        ECStoreParam eCStoreParam = this.LIZIZ;
        if (eCStoreParam != null) {
            secShopId = eCStoreParam.getSecShopId();
        } else {
            secShopId = null;
        }
        if (!Intrinsics.areEqual(secShopId2, secShopId) || (futureObserver = this.LJFF) == null || futureObserver.isCancelled()) {
            return false;
        }
        return true;
    }
}
