package com.ss.android.ugc.aweme.share.utils;

import Y.AFunctionS474S0100000_42;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.link.ShortenUrlApi;
import com.ss.android.ugc.aweme.share.DefaultShortHostServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.MaybeSource;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UrlShorter {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String origin, String str) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (StringUtilsKt.isNonNullOrEmpty(origin)) {
            Uri uri = Uri.parse(origin);
            if (uri.isOpaque() || uri.getQueryParameterNames().isEmpty()) {
                ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), origin);
                return origin;
            }
        }
        if (str == null) {
            str = DefaultShortHostServiceImpl.LIZ().belong();
        }
        MaybeSource maybeSourceSubscribeOn = ShortenUrlApi.LIZ(origin, str).map(new AFunctionS474S0100000_42(AFLambdaS401S0000000_42.get$arr$(110), 31)).LJIILL(TimeUnit.SECONDS).onErrorReturn(new AFunctionS474S0100000_42(new ALambdaS55S1000000_4(origin, 10), 31)).LJIIJJI().subscribeOn(Schedulers.io());
        maybeSourceSubscribeOn.getClass();
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        maybeSourceSubscribeOn.LIZLLL(blockingMultiObserver);
        String str2 = (String) blockingMultiObserver.blockingGet();
        Intrinsics.checkNotNull(str2);
        ShareProxyService.extService().markLocalCommand(AppContextManager.INSTANCE.getApplicationContext(), str2);
        Intrinsics.checkNotNull(str2);
        return str2;
    }
}
