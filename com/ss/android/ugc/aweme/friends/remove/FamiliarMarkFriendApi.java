package com.ss.android.ugc.aweme.friends.remove;

import X.C10W0;
import Y.AConsumerS125S0100000_38;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1010000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarMarkFriendApi {
    public static final IFamiliarMarkFriendApi LIZ = (IFamiliarMarkFriendApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(IFamiliarMarkFriendApi.class);

    public static Observable LIZ(String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Observable<C10W0> observableDoOnNext = LIZ.markFriend(userId, z ? 1 : 0).subscribeOn(Schedulers.io()).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS10S1010000_38(userId, z, 1), 93));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
