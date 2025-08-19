package com.ss.android.ugc.aweme.social.shootwaychecker;

import Y.AConsumerS110S0100000_23;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;

/* loaded from: classes17.dex */
public final class ShootWayCheckerRepo {
    public static final Lazy<Keva> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(851));

    public static final class Companion {
        public static void LIZ() {
            ((ShootWayCheckerApi) CreativeNetworkFactory.LIZ("https://creativity.bytedance.net", ShootWayCheckerApi.class, 1701, null)).getShootWayList().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(262), 74), new AConsumerS110S0100000_23((Function1) AFLambdaS362S0000000_9.get$arr$(398), 74));
        }
    }
}
