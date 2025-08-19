package com.bytedance.android.shopping.store.aggregate.datasource;

import X.C0E4T;
import X.C0NR5;
import X.C0NS0;
import X.C0NS3;
import X.C0NST;
import X.C0NSU;
import X.C598460NSn;
import X.C602430NdG;
import Y.AConsumerS101S0100000_14;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreAggregatePageProductListDataSource extends C0NST<StoreV2ProductItemVO> {
    public final StoreV2RequestParam LIZLLL;
    public final StoreV2ProductListResponseVO LJ;
    public final C602430NdG<List<C598460NSn>> LJFF;
    public final C602430NdG<List<C0NR5>> LJI;
    public final C602430NdG<String> LJII;
    public final boolean LJIIIIZZ;
    public final IDisposableScope LJIIIZ;
    public final Function1<StoreV2ProductListResponseVO, Unit> LJIIJ;
    public final C602430NdG<C0NS0> LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.C0NST
    public final void LJIILIIL(PositionalDataSource.LoadInitialParams params, C0NSU<StoreV2ProductItemVO> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = null;
        if (this.LJ != null && this.LIZLLL.getFirstInit()) {
            this.LIZLLL.setFirstInit(false);
            LJIILL(this.LJ, callback);
            return;
        }
        this.LJIILIIL = this.LIZLLL.getPageParam();
        if (this.LJIIIIZZ) {
            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_classification", "request_start");
        } else {
            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_live_store", "request_start");
        }
        long j = params.pageSize;
        if (this.LJIIIIZZ) {
            str = "201";
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(LJIILLIIL(j, str)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((C0NSU) callback, (C0NSU<StoreV2ProductItemVO>) this, (StoreAggregatePageProductListDataSource) 62), 45), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NSU<StoreV2ProductItemVO>) 269), 45));
        if (disposableSubscribe == null) {
            return;
        }
        DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIZ);
    }

    @Override // X.C0NST
    public final void LJIILJJIL(PositionalDataSource.LoadRangeParams params, C0NS3<StoreV2ProductItemVO> callback) {
        String str;
        Observable<StoreV2ProductListResponseDTO> observableLJIILLIIL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL.getHasMore()) {
            if (this.LJIIL) {
                observableLJIILLIIL = LJIILLIIL(params.loadSize, "202");
            } else {
                long j = params.loadSize;
                if (this.LJIIIIZZ) {
                    str = "201";
                } else {
                    str = null;
                }
                observableLJIILLIIL = LJIILLIIL(j, str);
            }
            Disposable disposableSubscribe = observableLJIILLIIL.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((C0NS3) callback, (C0NS3<StoreV2ProductItemVO>) this, (StoreAggregatePageProductListDataSource) 63), 45), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NS3<StoreV2ProductItemVO>) 270), 45));
            if (disposableSubscribe != null) {
                DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIZ);
                return;
            }
            return;
        }
        callback.LIZ(new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO r15, X.C0NSU<com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO> r16) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.aggregate.datasource.StoreAggregatePageProductListDataSource.LJIILL(com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO, X.0NSU):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO> LJIILLIIL(long r9, java.lang.String r11) {
        /*
            r8 = this;
            com.bytedance.android.ec.core.utils.JsonUtil r2 = com.bytedance.android.ec.core.utils.JsonUtil.INSTANCE
            X.0NSt r0 = com.bytedance.android.shopping.store.home.entity.ECStoreProductListConfig.Companion
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r3 = r8.LIZLLL
            java.lang.String r4 = X.C0D5A.LIZIZ()
            r0.getClass()
            java.lang.String r0 = "reqParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.shopping.store.home.entity.ECStoreProductListConfig r1 = new com.bytedance.android.shopping.store.home.entity.ECStoreProductListConfig
            r1.<init>()
            java.lang.String r0 = r3.getMaterialId()
            r1.setMaterialId(r0)
            java.lang.Long r0 = r3.getGoodsType()
            r1.setGoodsType(r0)
            java.lang.Long r0 = r3.getSortType()
            r1.setSortType(r0)
            java.lang.Integer r0 = r3.getSort()
            r1.setSort(r0)
            java.lang.String r0 = r3.getKeyWord()
            r1.setKeyWord(r0)
            java.lang.Long r0 = r3.getCursor()
            r1.setCursor(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r1.setSize(r0)
            java.lang.String r0 = r3.getTmpId()
            r1.setTmpId(r0)
            java.lang.String r0 = r3.getToken()
            r1.setToken(r0)
            java.lang.String r0 = "pass_through_api"
            java.lang.Object r0 = r3.getPassThroughParam(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.setPassThroughApi(r0)
            java.lang.String r0 = r3.getEntrances()
            r1.setEntrances(r0)
            java.lang.String r0 = r3.getCustomIds()
            r1.setCustomIds(r0)
            java.lang.Integer r0 = r3.getCustomIdType()
            r1.setCustomIdType(r0)
            java.lang.String r0 = r3.getSelectParams()
            r1.setSelectParams(r0)
            r1.setClickProducts(r4)
            java.lang.String r0 = r3.getShuffleProductIds()
            r1.setShuffleProductIds(r0)
            java.lang.Integer r0 = r3.getPickType()
            r1.setPickType(r0)
            java.lang.String r0 = r3.getTabVisitHis()
            r1.setTabVisitHis(r0)
            java.util.Map r0 = r2.convert2MapOrNull(r1)
            if (r0 == 0) goto La1
            java.util.Map r4 = kotlin.collections.MapsKt.toMutableMap(r0)
            if (r4 != 0) goto La6
        La1:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
        La6:
            com.bytedance.android.shopping.store.settings.ECShopABSettings r1 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LIZ
            r1.getClass()
            boolean r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJFF()
            r6 = r11
            if (r0 == 0) goto Le6
            X.0NSk r0 = com.bytedance.android.shopping.store.home.api.ECStoreApi.LIZ
            r0.getClass()
            com.bytedance.android.shopping.store.home.api.ECStoreApi r2 = X.C598430NSk.LIZIZ
            if (r2 == 0) goto Ld7
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r0 = r8.LIZLLL
            java.lang.String r3 = r0.getSecShopId()
            java.util.HashMap r4 = (java.util.HashMap) r4
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r0 = r8.LIZLLL
            java.lang.String r5 = r0.getPageParam()
            java.util.Map r0 = r1.LIZJ()
            java.lang.String r7 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r0)
            io.reactivex.Observable r1 = r2.getProductListByPost(r3, r4, r5, r6, r7)
        Ld5:
            if (r1 != 0) goto Le5
        Ld7:
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            io.reactivex.Observable r1 = io.reactivex.Observable.error(r0)
            java.lang.String r0 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Le5:
            return r1
        Le6:
            X.0NSk r0 = com.bytedance.android.shopping.store.home.api.ECStoreApi.LIZ
            r0.getClass()
            com.bytedance.android.shopping.store.home.api.ECStoreApi r2 = X.C598430NSk.LIZIZ
            if (r2 == 0) goto Ld7
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r0 = r8.LIZLLL
            java.lang.String r3 = r0.getSecShopId()
            java.util.HashMap r4 = (java.util.HashMap) r4
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r0 = r8.LIZLLL
            java.lang.String r5 = r0.getPageParam()
            java.util.Map r0 = r1.LIZJ()
            java.lang.String r7 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r0)
            io.reactivex.Observable r1 = r2.getProductList(r3, r4, r5, r6, r7)
            goto Ld5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.aggregate.datasource.StoreAggregatePageProductListDataSource.LJIILLIIL(long, java.lang.String):io.reactivex.Observable");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoreAggregatePageProductListDataSource(StoreV2RequestParam reqParam, StoreV2ProductListResponseVO storeV2ProductListResponseVO, C602430NdG<List<C598460NSn>> c602430NdG, C602430NdG<List<C0NR5>> c602430NdG2, QLiveData<LoadStatus> loadStatus, C602430NdG<String> c602430NdG3, boolean z, IDisposableScope disposableScope, Function1<? super StoreV2ProductListResponseVO, Unit> function1, C602430NdG<C0NS0> c602430NdG4) {
        super(loadStatus);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZLLL = reqParam;
        this.LJ = storeV2ProductListResponseVO;
        this.LJFF = c602430NdG;
        this.LJI = c602430NdG2;
        this.LJII = c602430NdG3;
        this.LJIIIIZZ = z;
        this.LJIIIZ = disposableScope;
        this.LJIIJ = function1;
        this.LJIIJJI = c602430NdG4;
        this.LJIILJJIL = true;
    }
}
