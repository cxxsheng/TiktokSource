package com.bytedance.android.shopping.anchorv3.auction.data.remote;

import X.C104A;
import X.C20591615b5;
import Y.AConsumerS138S0100000_51;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.shopping.anchorv3.auction.AnchorV3AuctionOfferRecordsFragment;
import com.bytedance.android.shopping.anchorv3.auction.data.AuctionOfferRecordsRequest;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AuctionOfferRecordsPagingDataSource extends PositionalDataSource<C20591615b5> {
    public final AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams LIZJ;
    public final C104A LIZLLL;
    public final IDisposableScope LJ;
    public final MutableLiveData<PagingLoadingStatus> LJFF;
    public final MutableLiveData<LoadingStatus> LJI;

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJ(PositionalDataSource.LoadInitialParams params, PositionalDataSource.LoadInitialCallback<C20591615b5> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI.postValue(LoadingStatus.LOADING);
        C104A c104a = this.LIZLLL;
        AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams offerRecordsParams = this.LIZJ;
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(c104a.LIZ(new AuctionOfferRecordsRequest(offerRecordsParams.a, offerRecordsParams.b, ""))).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51((PositionalDataSource.LoadInitialCallback) callback, (PositionalDataSource.LoadInitialCallback<C20591615b5>) this, (AuctionOfferRecordsPagingDataSource) 14), 28), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 133), 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJ);
    }

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJJI(PositionalDataSource.LoadRangeParams params, PositionalDataSource.LoadRangeCallback<C20591615b5> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF.postValue(PagingLoadingStatus.LOADING);
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(this.LIZLLL.LIZ(new AuctionOfferRecordsRequest(this.LIZJ.a, params.startPosition, ""))).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51((PositionalDataSource.LoadRangeCallback) callback, (PositionalDataSource.LoadRangeCallback<C20591615b5>) this, (AuctionOfferRecordsPagingDataSource) 15), 28), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 134), 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJ);
    }

    public AuctionOfferRecordsPagingDataSource(AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams offerRecordsParams, C104A remoteDataSource, IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(offerRecordsParams, "offerRecordsParams");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZJ = offerRecordsParams;
        this.LIZLLL = remoteDataSource;
        this.LJ = disposableScope;
        this.LJFF = new MutableLiveData<>();
        this.LJI = new MutableLiveData<>();
    }
}
