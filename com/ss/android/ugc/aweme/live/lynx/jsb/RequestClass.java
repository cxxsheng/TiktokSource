package com.ss.android.ugc.aweme.live.lynx.jsb;

import X.C2321491FnE;
import X.C513001sT;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveGoodsShelvesApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RequestClass {
    public final HashMap<String, Object> LIZ;
    public final LiveGoodsShelvesApi LIZIZ;
    public final C2321491FnE LIZJ;
    public final Function1<String, Map<String, Object>> LIZLLL;

    public final void LIZ(Single<String> single, final String str, final String str2) {
        Single<String> singleObserveOn = single.subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
        final RequestClass$request$1 requestClass$request$1 = (RequestClass$request$1) new Function1<String, Map<String, Object>>() { // from class: com.ss.android.ugc.aweme.live.lynx.jsb.RequestClass$request$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, Object> invoke(String str3) {
                String it = str3;
                Intrinsics.checkNotNullParameter(it, "it");
                return C513001sT.LJII(it);
            }
        };
        Single singleObserveOn2 = singleObserveOn.map(new Function(requestClass$request$1) { // from class: X.02MB
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(requestClass$request$1, "function");
                this.a = requestClass$request$1;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.a.invoke(obj);
            }
        }).observeOn(AndroidSchedulers.mainThread());
        final Function1<Map<String, Object>, Unit> function1 = new Function1<Map<String, Object>, Unit>() { // from class: com.ss.android.ugc.aweme.live.lynx.jsb.RequestClass$request$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
                this.this$0.LIZJ.onEvent(str2, CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsKt.mapOf(TuplesKt.to("id", str), TuplesKt.to("data", map))));
                return Unit.INSTANCE;
            }
        };
        Consumer consumer = new Consumer(function1) { // from class: X.02MA
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live.lynx.jsb.RequestClass$request$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                int cronetInternalErrorCode;
                Throwable th2 = th;
                if (th2 instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) th2;
                    if (cronetIOException.getStatusCode() != 0) {
                        cronetInternalErrorCode = cronetIOException.getStatusCode();
                    } else {
                        cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
                    }
                } else {
                    cronetInternalErrorCode = -1;
                }
                this.this$0.LIZJ.onEvent(str2, CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsKt.mapOf(TuplesKt.to("id", str), TuplesKt.to("errorCode", Integer.valueOf(cronetInternalErrorCode)))));
                return Unit.INSTANCE;
            }
        };
        singleObserveOn2.subscribe(consumer, new Consumer(function12) { // from class: X.02MA
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function12, "function");
                this.a = function12;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RequestClass(HashMap<String, Object> data, LiveGoodsShelvesApi api, C2321491FnE targetView, Function1<? super String, ? extends Map<String, Object>> parseHandler) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(parseHandler, "parseHandler");
        this.LIZ = data;
        this.LIZIZ = api;
        this.LIZJ = targetView;
        this.LIZLLL = parseHandler;
    }
}
