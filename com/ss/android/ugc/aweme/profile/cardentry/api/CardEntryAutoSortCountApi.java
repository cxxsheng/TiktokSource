package com.ss.android.ugc.aweme.profile.cardentry.api;

import Y.AConsumerS112S0100000_25;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.profile.cardentry.service.ICardEntryAutoSortCountService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CardEntryAutoSortCountApi {
    public static final ICardEntryAutoSortCountService LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ICardEntryAutoSortCountService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (ICardEntryAutoSortCountService) objCreate;
    }

    public static void LIZ(String uid, String cardType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        LIZ.postCardShowOrClick(uid, cardType, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Z7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(489), 97));
    }

    public static void LIZIZ(String uid, String cardType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        LIZ.postCardShowOrClick(uid, "", cardType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Z8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(490), 97));
    }
}
