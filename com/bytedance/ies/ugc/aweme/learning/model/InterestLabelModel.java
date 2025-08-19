package com.bytedance.ies.ugc.aweme.learning.model;

import X.AnonymousClass1047;
import X.C0X6E;
import X.InterfaceC2181201AHz;
import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class InterestLabelModel {
    public List<C0X6E> LIZ = new ArrayList();
    public InterfaceC2181201AHz LIZIZ;

    public final void LIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FeedLearningApi.LIZ.getClass();
        Observable<InterestLabelFetchResponse> observableSubscribeOn = AnonymousClass1047.LIZ().fetchInterestLabel().subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, (InterestLabelModel) callback, (Function0<Unit>) 7), 17), new AConsumerS133S0100000_46((Function1) AFLambdaS393S0000000_35.get$arr$(27), 17));
    }

    public final void LIZIZ(String labels, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        FeedLearningApi.LIZ.getClass();
        Observable<BaseResponse> observableSubscribeOn = AnonymousClass1047.LIZ().saveInterestLabel(labels).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, (InterestLabelModel) onSuccess, (Function0<Unit>) 8), 17), new AConsumerS133S0100000_46((Function1) new ALambdaS919S0100000_35(onFail, (Function0<Unit>) 110), 17));
    }
}
