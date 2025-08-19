package com.bytedance.android.shopping.orderlist.common.repo;

import X.InterfaceC359500DwP;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonRepository {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(InterfaceC359500DwP interfaceC359500DwP, OrderCommonYataRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        OrderCommonApi.LIZ.getClass();
        Observable<SsResponse<String>> observableDoOnError = ((OrderCommonApi) ECNetworkService.INSTANCE.create("https://ec.ecombdapi.com/", OrderCommonApi.class)).getQuery(req).doOnError(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(interfaceC359500DwP, 428), 85));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public static Observable LIZIZ(InterfaceC359500DwP interfaceC359500DwP, OrderCommonYataRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        OrderCommonApi.LIZ.getClass();
        Observable<ChunkDataStream<DownLinkDataResponse>> observableDoOnError = ((OrderCommonApi) ECNetworkService.INSTANCE.create("https://ec.ecombdapi.com/", OrderCommonApi.class)).getQueryForChunk(req).doOnError(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(interfaceC359500DwP, 429), 85));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public static Observable LIZJ(Observable observable, InterfaceC359500DwP interfaceC359500DwP, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable observableDoOnNext = observable.map(new AFunctionS441S0100000_7((Function1) new ALambdaS230S0300000_7(function0, (Function0<Unit>) interfaceC359500DwP, (InterfaceC359500DwP) function1, (Function1<? super SsResponse<String>, Unit>) 24), 19)).doOnNext(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(247), 85));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
