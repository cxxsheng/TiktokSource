package com.bytedance.android.shopping.store.aggregate.datasource;

import X.C0NR5;
import X.C0NS0;
import X.C0NS3;
import X.C0NST;
import X.C0NSU;
import X.C598420NSj;
import X.C598460NSn;
import X.C602430NdG;
import Y.AConsumerS101S0100000_14;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.api.StoreV2Api;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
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
public final class ShopAggregatePageProductListDataSource extends C0NST<StoreV2ProductItemVO> {
    public final StoreV2RequestParam LIZLLL;
    public final StoreV2ProductListResponseVO LJ;
    public final C602430NdG<List<C598460NSn>> LJFF;
    public final C602430NdG<List<C0NR5>> LJI;
    public final C602430NdG<String> LJII;
    public final IDisposableScope LJIIIIZZ;
    public final Function1<StoreV2ProductListResponseVO, Unit> LJIIIZ;
    public final C602430NdG<C0NS0> LJIIJ;

    @Override // X.C0NST
    public final void LJIILIIL(PositionalDataSource.LoadInitialParams params, C0NSU<StoreV2ProductItemVO> callback) {
        Observable<StoreV2ProductListResponseDTO> observableError;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJ != null && this.LIZLLL.getFirstInit()) {
            this.LIZLLL.setFirstInit(false);
            LJIILL(this.LJ, callback);
            return;
        }
        StoreV2Api.LIZ.getClass();
        StoreV2Api storeV2Api = C598420NSj.LIZIZ;
        if (storeV2Api == null || (observableError = storeV2Api.getProductList(this.LIZLLL.getSecAuthorId(), this.LIZLLL.getMaterialId(), this.LIZLLL.getGoodsType(), this.LIZLLL.getSortType(), this.LIZLLL.getKeyWord(), 0L, params.pageSize, this.LIZLLL.getTmpId(), this.LIZLLL.getToken(), Boolean.valueOf(this.LIZLLL.isCustom()), "product_list", (String) this.LIZLLL.getPassThroughParam("pass_through_api"), this.LIZLLL.getCustomIds(), this.LIZLLL.getCustomIdType())) == null) {
            observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Disposable disposableSubscribe = observableError.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((C0NSU) callback, (C0NSU<StoreV2ProductItemVO>) this, (ShopAggregatePageProductListDataSource) 60), 44), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NSU<StoreV2ProductItemVO>) 267), 44));
        if (disposableSubscribe == null) {
            return;
        }
        DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIIZZ);
    }

    @Override // X.C0NST
    public final void LJIILJJIL(PositionalDataSource.LoadRangeParams params, C0NS3<StoreV2ProductItemVO> callback) {
        Observable<StoreV2ProductListResponseDTO> observableError;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL.getHasMore()) {
            StoreV2Api.LIZ.getClass();
            StoreV2Api storeV2Api = C598420NSj.LIZIZ;
            if (storeV2Api == null || (observableError = storeV2Api.getProductList(this.LIZLLL.getSecAuthorId(), this.LIZLLL.getMaterialId(), this.LIZLLL.getGoodsType(), this.LIZLLL.getSortType(), this.LIZLLL.getKeyWord(), this.LIZLLL.getCursor(), params.loadSize, this.LIZLLL.getTmpId(), this.LIZLLL.getToken(), Boolean.valueOf(this.LIZLLL.isCustom()), "product_list", (String) this.LIZLLL.getPassThroughParam("pass_through_api"), this.LIZLLL.getCustomIds(), this.LIZLLL.getCustomIdType())) == null) {
                observableError = Observable.error(new Throwable());
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            Disposable disposableSubscribe = observableError.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((C0NS3) callback, (C0NS3<StoreV2ProductItemVO>) this, (ShopAggregatePageProductListDataSource) 61), 44), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NS3<StoreV2ProductItemVO>) 268), 44));
            if (disposableSubscribe != null) {
                DisposableScopeKt.addTo(disposableSubscribe, this.LJIIIIZZ);
                return;
            }
            return;
        }
        callback.LIZ(new ArrayList());
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO r6, X.C0NSU<com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO> r7) {
        /*
            r5 = this;
            kotlin.jvm.functions.Function1<com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO, kotlin.Unit> r0 = r5.LJIIIZ
            if (r0 == 0) goto L7
            r0.invoke(r6)
        L7:
            X.0NdG<java.util.List<X.0NSn>> r0 = r5.LJFF
            r4 = 0
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L1d
        L12:
            X.0NdG<java.util.List<X.0NSn>> r1 = r5.LJFF
            if (r1 == 0) goto L1d
            java.util.List r0 = r6.getGoodTypes()
            r1.LIZ(r0)
        L1d:
            X.0NdG<java.util.List<X.0NR5>> r0 = r5.LJI
            if (r0 == 0) goto L27
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L32
        L27:
            X.0NdG<java.util.List<X.0NR5>> r1 = r5.LJI
            if (r1 == 0) goto L32
            java.util.List r0 = r6.getSortTypes()
            r1.LIZ(r0)
        L32:
            java.lang.String r0 = r6.getMaterialTitle()
            boolean r0 = X.C337620D5h.LIZJ(r0)
            if (r0 == 0) goto L51
            X.0NdG<java.lang.String> r0 = r5.LJII
            if (r0 == 0) goto L46
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L51
        L46:
            X.0NdG<java.lang.String> r1 = r5.LJII
            if (r1 == 0) goto L51
            java.lang.String r0 = r6.getMaterialTitle()
            r1.LIZ(r0)
        L51:
            X.0NdG<X.0NS0> r0 = r5.LJIIJ
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L6c
        L5b:
            X.0NS0 r0 = r6.getCartsInfo()
            if (r0 == 0) goto L6c
            X.0NdG<X.0NS0> r1 = r5.LJIIJ
            if (r1 == 0) goto L6c
            X.0NS0 r0 = r6.getCartsInfo()
            r1.LIZ(r0)
        L6c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r0 = r6.getProducts()
            r1.addAll(r0)
            r0 = 0
            r7.LIZ(r0, r1)
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r1 = r5.LIZLLL
            boolean r0 = r6.getHasMore()
            r1.setHasMore(r0)
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r3 = r5.LIZLLL
            java.util.List r0 = r6.getGoodTypes()
            if (r0 == 0) goto Le0
            java.util.Iterator r2 = r0.iterator()
        L91:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lde
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0NSn r0 = (X.C598460NSn) r0
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L91
        La2:
            X.0NSn r1 = (X.C598460NSn) r1
            if (r1 == 0) goto Le0
            long r0 = r1.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        Lac:
            r3.setGoodsType(r0)
            com.bytedance.android.ec.store.common.param.StoreV2RequestParam r3 = r5.LIZLLL
            java.util.List r0 = r6.getSortTypes()
            if (r0 == 0) goto Ldb
            java.util.Iterator r2 = r0.iterator()
        Lbb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0NR5 r0 = (X.C0NR5) r0
            boolean r0 = r0.c
            if (r0 == 0) goto Lbb
            r4 = r1
        Lcd:
            X.0NR5 r4 = (X.C0NR5) r4
            if (r4 == 0) goto Ldb
            long r0 = r4.a
        Ld3:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.setSortType(r0)
            return
        Ldb:
            r0 = 0
            goto Ld3
        Lde:
            r1 = r4
            goto La2
        Le0:
            r0 = r4
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.aggregate.datasource.ShopAggregatePageProductListDataSource.LJIILL(com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO, X.0NSU):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShopAggregatePageProductListDataSource(StoreV2RequestParam reqParam, StoreV2ProductListResponseVO storeV2ProductListResponseVO, C602430NdG<List<C598460NSn>> c602430NdG, C602430NdG<List<C0NR5>> c602430NdG2, QLiveData<LoadStatus> loadStatus, C602430NdG<String> c602430NdG3, IDisposableScope disposableScope, Function1<? super StoreV2ProductListResponseVO, Unit> function1, C602430NdG<C0NS0> c602430NdG4) {
        super(loadStatus);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZLLL = reqParam;
        this.LJ = storeV2ProductListResponseVO;
        this.LJFF = c602430NdG;
        this.LJI = c602430NdG2;
        this.LJII = c602430NdG3;
        this.LJIIIIZZ = disposableScope;
        this.LJIIIZ = function1;
        this.LJIIJ = c602430NdG4;
    }
}
