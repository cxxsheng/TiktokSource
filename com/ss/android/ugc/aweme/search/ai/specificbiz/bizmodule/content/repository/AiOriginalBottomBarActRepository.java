package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.repository;

import X.C1075130dyW;
import X.C1075140dyX;
import Y.AConsumerS111S0100000_24;
import Y.AOSubscribeS772S0100000_24;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AiOriginalBottomBarActRepository {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        public static Disposable LIZ(Context context, C1075130dyW params, Function1 onSuccess, Function1 onFailure) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
            Observable observableCreate = Observable.create(new AOSubscribeS772S0100000_24(params, 5));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = RxExtKt.LIZ(observableCreate).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(params, (C1075130dyW) onSuccess, (Function1<? super C1075140dyX, Unit>) 133), 56), new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(onFailure, (Function1<? super Throwable, Unit>) params, (C1075130dyW) context, (Context) 50), 56));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            return disposableSubscribe;
        }
    }
}
