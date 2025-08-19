package com.bytedance.ies.ugc.aweme.book.book.model;

import X.C103H;
import com.GlobalProxyLancet;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes33.dex */
public final class LearningBookDetailApiFetcher {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZJ(String str, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LearningBookDetailApiFetcher$fetchUserBookComment$2(str, null), continuation);
    }

    public static Object LIZLLL(String str, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LearningBookDetailApiFetcher$fetchVideo$2("", 0, 10, str, null), continuation);
    }

    public static Object LIZIZ(String str, String str2, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LearningBookDetailApiFetcher$fetchTabComment$2(str, str2, null), continuation);
    }

    public static ListenableFuture LJ(String tabId, int i, int i2, String bookId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        LearningBookDetailApi.LIZ.getClass();
        return C103H.LIZ().fetchVideoLoadMore(tabId, i, i2, bookId);
    }

    public static Object LIZ(String str, String str2, String str3, int i, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LearningBookDetailApiFetcher$fetchBookDetail$2(str, str2, str3, i, null), continuation);
    }
}
