package com.bytedance.android.shopping.anchorv3.auction.data;

import X.AnonymousClass1049;
import X.C0NTU;
import X.C104A;
import X.C1AJW;
import X.C20591615b5;
import X.C2343891GiG;
import X.C350600Di3;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.paging.LivePagedListBuilder;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.shopping.anchorv3.auction.AnchorV3AuctionOfferRecordsFragment;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionOfferRecordsPagingDataSource;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AuctionRepository {
    public final C104A LIZ;
    public final IDisposableScope LIZIZ;

    public final C350600Di3<C20591615b5> LIZ(AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams offerRecordsParams) {
        Intrinsics.checkNotNullParameter(offerRecordsParams, "offerRecordsParams");
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZIZ(50);
        c0ntu.LIZIZ = 30;
        c0ntu.LIZJ = 50;
        c0ntu.LIZLLL = false;
        C1AJW c1ajwLIZ = c0ntu.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "build(...)");
        C2343891GiG c2343891GiG = new C2343891GiG(offerRecordsParams, this.LIZ, this.LIZIZ);
        LivePagedListBuilder livePagedListBuilder = new LivePagedListBuilder(c2343891GiG, c1ajwLIZ);
        livePagedListBuilder.setInitialLoadKey(Integer.valueOf(offerRecordsParams.b));
        LiveData liveDataLIZ = livePagedListBuilder.LIZ();
        Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "build(...)");
        MutableLiveData<AuctionOfferRecordsPagingDataSource> source = c2343891GiG.LIZLLL;
        AFLambdaS411S0000000_51 transform = AFLambdaS411S0000000_51.get$arr$(45);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transform, "transform");
        LiveData liveDataSwitchMap = Transformations.switchMap(source, transform);
        MutableLiveData<AuctionOfferRecordsPagingDataSource> source2 = c2343891GiG.LIZLLL;
        AFLambdaS411S0000000_51 transform2 = AFLambdaS411S0000000_51.get$arr$(46);
        Intrinsics.checkNotNullParameter(source2, "source");
        Intrinsics.checkNotNullParameter(transform2, "transform");
        return new C350600Di3<>(liveDataLIZ, liveDataSwitchMap, Transformations.switchMap(source2, transform2), AFLambdaS349S0000000_51.get$arr$(59), new ALambdaS882S0100000_51(c2343891GiG, 157));
    }

    public AuctionRepository(AnonymousClass1049 remote, IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = remote;
        this.LIZIZ = disposableScope;
    }
}
