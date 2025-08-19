package com.ss.android.ugc.aweme.mate.repo;

import X.C03WM;
import X.C104F;
import Y.AConsumerS125S0100000_38;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateReportRepo implements C104F {
    public static final MateReportRepo LIZ = new MateReportRepo();

    @Override // X.C104F
    public final Observable<MateReportResponse> LIZ(C03WM params) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(params, "params");
        MateReportApi mateReportApi = MateReportApi.LIZIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(params.LIZ));
        List<String> list = params.LIZIZ;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        pairArr[1] = TuplesKt.to("id_list", strJoinToString$default);
        Observable<MateReportResponse> observableDoOnNext = mateReportApi.report(MapsKt__MapsKt.mapOf(pairArr)).subscribeOn(Schedulers.io()).doOnNext(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(280), 106));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
