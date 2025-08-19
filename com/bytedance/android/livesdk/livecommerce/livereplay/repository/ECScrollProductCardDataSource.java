package com.bytedance.android.livesdk.livecommerce.livereplay.repository;

import X.C0E5M;
import X.C0OEQ;
import X.C0OGQ;
import X.C0OGU;
import X.C0OYD;
import X.C19884812kN;
import X.C620830OGo;
import X.C620850OGq;
import X.C620920OGx;
import X.C624970OWm;
import X.InterfaceC338530D8u;
import X.InterfaceC620690OGa;
import X.InterfaceC620860OGr;
import Y.AConsumerS101S0100000_14;
import androidx.paging.PositionalDataSource;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.livereplay.model.ECScrollProductCardResponse;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS35S0301000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECScrollProductCardDataSource extends PositionalDataSource<C620830OGo> {
    public final InterfaceC620690OGa LIZJ;
    public final C620850OGq LIZLLL;
    public final InterfaceC620860OGr LJ;
    public final C0OGQ LJFF;

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJ(PositionalDataSource.LoadInitialParams params, PositionalDataSource.LoadInitialCallback<C620830OGo> callback) {
        String str;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OEQ.LIZJ().d("loadInitial");
        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
        filterNullArrayList.add(new C19884812kN("room_id", this.LIZLLL.LIZ.roomId()));
        filterNullArrayList.add(new C19884812kN("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZLLL.LIZIZ)));
        if (C624970OWm.LJII()) {
            str = "author_open_id";
        } else {
            str = "author_id";
        }
        filterNullArrayList.add(new C19884812kN(str, this.LIZLLL.LIZ.broadcastId()));
        int i = params.pageSize;
        if (i <= 0) {
            this.LJ.nc(NetState.PAGE_SIZE_ERROR);
            ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadInitial params.pageSize: ");
            sb.append(params.pageSize);
            sb.append(" is error");
            ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
            return;
        }
        int i2 = (params.LIZ / i) + 1;
        filterNullArrayList.add(new C19884812kN("page", String.valueOf(i2)));
        filterNullArrayList.add(new C19884812kN("page_size", String.valueOf(params.pageSize)));
        filterNullArrayList.add(new C19884812kN("need_page_timestamp", "true"));
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C620920OGx.LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("request_start");
        }
        InterfaceC620690OGa interfaceC620690OGa = this.LIZJ;
        if (interfaceC620690OGa != null) {
            String URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE = C0OYD.LJJJJIZL;
            Intrinsics.checkNotNullExpressionValue(URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE, "URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE");
            Observable observableLIZIZ = interfaceC620690OGa.LIZIZ(filterNullArrayList, null, ECScrollProductCardResponse.class, URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE);
            if (observableLIZIZ != null && (observableSubscribeOn = observableLIZIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS35S0301000_14(this, (ECScrollProductCardDataSource) callback, (PositionalDataSource.LoadInitialCallback<C620830OGo>) i2, (int) params, (PositionalDataSource.LoadInitialParams) 0), 21), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 71), 21))) != null) {
                C0OGU.LIZ(disposableSubscribe, this.LJFF);
            }
        }
    }

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJJI(PositionalDataSource.LoadRangeParams params, PositionalDataSource.LoadRangeCallback<C620830OGo> callback) {
        String str;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OEQ.LIZJ().d("loadRange");
        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
        filterNullArrayList.add(new C19884812kN("room_id", this.LIZLLL.LIZ.roomId()));
        filterNullArrayList.add(new C19884812kN("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZLLL.LIZIZ)));
        if (C624970OWm.LJII()) {
            str = "author_open_id";
        } else {
            str = "author_id";
        }
        filterNullArrayList.add(new C19884812kN(str, this.LIZLLL.LIZ.broadcastId()));
        int i = this.LIZLLL.LIZJ;
        if (i > 0 && params.loadSize > 0) {
            int i2 = (params.startPosition / i) + 1;
            filterNullArrayList.add(new C19884812kN("page", String.valueOf(i2)));
            filterNullArrayList.add(new C19884812kN("page_size", String.valueOf(this.LIZLLL.LIZJ)));
            filterNullArrayList.add(new C19884812kN("need_page_timestamp", "false"));
            InterfaceC620690OGa interfaceC620690OGa = this.LIZJ;
            if (interfaceC620690OGa != null) {
                String URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE = C0OYD.LJJJJIZL;
                Intrinsics.checkNotNullExpressionValue(URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE, "URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE");
                Observable observableLIZIZ = interfaceC620690OGa.LIZIZ(filterNullArrayList, null, ECScrollProductCardResponse.class, URL_GET_ECOM_REPLAY_CARD_PROMOTIONS_PAGE);
                if (observableLIZIZ != null && (observableObserveOn = observableLIZIZ.observeOn(Schedulers.io())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS35S0301000_14((PositionalDataSource.LoadRangeCallback) callback, (PositionalDataSource.LoadRangeCallback<C620830OGo>) this, (ECScrollProductCardDataSource) i2, (int) params, (PositionalDataSource.LoadRangeParams) 1), 21), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(47), 21))) != null) {
                    C0OGU.LIZ(disposableSubscribe, this.LJFF);
                    return;
                }
                return;
            }
            return;
        }
        ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRange params.loadSize: ");
        sb.append(params.loadSize);
        sb.append(" this.params.pageSize: ");
        sb.append(this.LIZLLL.LIZJ);
        sb.append(" is error");
        ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
    }

    public ECScrollProductCardDataSource(InterfaceC620690OGa interfaceC620690OGa, C620850OGq params, InterfaceC620860OGr callback, C0OGQ disposableScope) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZJ = interfaceC620690OGa;
        this.LIZLLL = params;
        this.LJ = callback;
        this.LJFF = disposableScope;
    }

    public static List LJIIL(int i, int i2, int i3, List list) {
        if (i3 <= 0) {
            ECLogService.ECLogger eCLoggerLIZJ = C0OEQ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("assertListEqualPageSize totalSize: ");
            sb.append(i3);
            sb.append(" is Error");
            ILogger.DefaultImpls.e$default(eCLoggerLIZJ, StringBuilderCache.release(sb), null, 2, null);
            return list;
        }
        int i4 = (i * i2) - i3;
        if (i4 <= 0) {
            i4 = 0;
        }
        int i5 = i2 - i4;
        ECLogService.ECLogger eCLoggerLIZJ2 = C0OEQ.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("assertListEqualPageSize the origin size: ");
        ArrayList arrayList = (ArrayList) list;
        sb2.append(arrayList.size());
        sb2.append(" page: ");
        sb2.append(i);
        sb2.append(" pageSize: ");
        sb2.append(i2);
        sb2.append(" totalSize: ");
        sb2.append(i3);
        sb2.append(" bufferSize: ");
        sb2.append(i4);
        sb2.append(" realPageSize: ");
        sb2.append(i5);
        eCLoggerLIZJ2.d(StringBuilderCache.release(sb2));
        if (arrayList.size() < i5) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            while (mutableList.size() < i5) {
                mutableList.add(new C620830OGo(true, 7));
            }
            ECLogService.ECLogger eCLoggerLIZJ3 = C0OEQ.LIZJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("assertListEqualPageSize the origin size: ");
            sb3.append(arrayList.size());
            sb3.append(" need append result size: ");
            sb3.append(mutableList.size());
            eCLoggerLIZJ3.d(StringBuilderCache.release(sb3));
            return mutableList;
        }
        if (arrayList.size() > i5) {
            List listSubList = arrayList.subList(0, i5);
            ECLogService.ECLogger eCLoggerLIZJ4 = C0OEQ.LIZJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("assertListEqualPageSize the origin size: ");
            sb4.append(arrayList.size());
            sb4.append(" need delete result size: ");
            sb4.append(listSubList.size());
            eCLoggerLIZJ4.d(StringBuilderCache.release(sb4));
            return listSubList;
        }
        return list;
    }
}
