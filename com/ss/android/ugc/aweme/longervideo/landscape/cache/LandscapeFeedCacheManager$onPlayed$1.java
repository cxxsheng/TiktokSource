package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C090C;
import X.C097Y;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$onPlayed$1", f = "LandscapeFeedCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$onPlayed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCacheManager$onPlayed$1(String str, Continuation<? super LandscapeFeedCacheManager$onPlayed$1> continuation) {
        super(2, continuation);
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeFeedCacheManager$onPlayed$1(this.$aid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LandscapeFeedCacheManager.LIZ.getClass();
            System.currentTimeMillis();
            String[] stringArray = LandscapeFeedCache.LIZ.getStringArray("cache_keys", new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            if (ArraysKt___ArraysKt.toList(stringArray).contains(this.$aid)) {
                LandscapeFeedCache.LIZIZ();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
                C097Y.LIZ(C090C.b, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, CoroutineStart.DEFAULT, new LandscapeCacheMonitorKt$monitorCacheConsumeAsync$$inlined$async$default$1(null));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
