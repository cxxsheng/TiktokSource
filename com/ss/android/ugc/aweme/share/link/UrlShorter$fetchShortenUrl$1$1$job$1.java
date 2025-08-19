package com.ss.android.ugc.aweme.share.link;

import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share.link.UrlShorter$fetchShortenUrl$1$1$job$1", f = "UrlShorter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class UrlShorter$fetchShortenUrl$1$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $boolPersist;
    public final /* synthetic */ String $channel;
    public final /* synthetic */ String $currentUrl;
    public final /* synthetic */ Ref.ObjectRef<String> $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlShorter$fetchShortenUrl$1$1$job$1(String str, String str2, boolean z, Ref.ObjectRef<String> objectRef, Continuation<? super UrlShorter$fetchShortenUrl$1$1$job$1> continuation) {
        super(2, continuation);
        this.$currentUrl = str;
        this.$channel = str2;
        this.$boolPersist = z;
        this.$url = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UrlShorter$fetchShortenUrl$1$1$job$1(this.$currentUrl, this.$channel, this.$boolPersist, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ?? LJJIIZI = ShareUtilImpl.LJJJLIIL().LJJIIZI(this.$currentUrl, this.$channel);
            if (LJJIIZI != 0) {
                this.$url.element = LJJIIZI;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
