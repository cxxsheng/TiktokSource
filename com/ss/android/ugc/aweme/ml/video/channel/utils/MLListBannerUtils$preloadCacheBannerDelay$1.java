package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.C1B4M;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils$preloadCacheBannerDelay$1", f = "MLListBannerUtils.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class MLListBannerUtils$preloadCacheBannerDelay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delay;
    public final /* synthetic */ List<C1B4M> $list;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLListBannerUtils$preloadCacheBannerDelay$1(long j, List<C1B4M> list, Continuation<? super MLListBannerUtils$preloadCacheBannerDelay$1> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLListBannerUtils$preloadCacheBannerDelay$1(this.$delay, this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x009c A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils$preloadCacheBannerDelay$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
