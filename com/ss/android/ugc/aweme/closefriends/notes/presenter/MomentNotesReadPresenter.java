package com.ss.android.ugc.aweme.closefriends.notes.presenter;

import X.C1853500yDx;
import X.C20693215rT;
import Y.ACallableS25S1100000_42;
import Y.AConsumerS129S0100000_42;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.ALambdaS93S1000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MomentNotesReadPresenter {
    public static String LIZ;

    public static void LIZ(C20693215rT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.LIZ;
        String str2 = params.LIZJ;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            C1853500yDx.LIZIZ.LJIIIZ(str2, str);
            if (Intrinsics.areEqual(str, LIZ)) {
                return;
            }
            Observable.fromCallable(new ACallableS25S1100000_42(params, str, 0)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS93S1000000_42(str, 1), 40), new AConsumerS129S0100000_42((Function1) new ALambdaS52S1000000_1(str, 4), 40));
            Aweme aweme = new Aweme();
            aweme.setAid(str);
            aweme.setAwemeType(params.LJIIIIZZ);
            FamiliarTabService.INSTANCE.repetitionService().setAwemeRead(aweme, "online_board");
        }
    }
}
