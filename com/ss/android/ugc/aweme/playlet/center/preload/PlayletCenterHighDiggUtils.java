package com.ss.android.ugc.aweme.playlet.center.preload;

import Y.AConsumerS106S0100000_19;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayletCenterHighDiggUtils {
    public static Disposable LIZ;

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_high_digg_");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(".pb");
        return StringBuilderCache.release(sb);
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_feed_cache_high_digg_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static void LIZJ(Aweme aweme) {
        if (aweme == null || !AccountProxyService.userService().isLogin()) {
            return;
        }
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZ = null;
        LIZ = Observable.just(aweme).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS911S0100000_27(aweme, 69), 184), new AConsumerS106S0100000_19((Function1) AFLambdaS353S0000000_1.get$arr$(350), 184));
    }
}
