package com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact;

import Y.ACallableS7S1000000_19;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MusicActivityRepository {
    public static final MusicActivityRepository LIZ = new MusicActivityRepository();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(624));
    public static final HashMap<String, Boolean> LIZJ = new HashMap<>();

    public static String LIZ() {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId == null) {
            return "";
        }
        return curUserId;
    }

    public static Observable LIZIZ() {
        String strLIZ = LIZ();
        Boolean bool = LIZJ.get(strLIZ);
        if (bool != null) {
            Observable observableJust = Observable.just(bool);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        Observable observableSubscribeOn = Observable.fromCallable(new ACallableS7S1000000_19(strLIZ, 1)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNull(observableSubscribeOn);
        return observableSubscribeOn;
    }
}
