package com.ss.android.ugc.aweme.poi.content.utils;

import com.ss.ugc.aweme.music.MusicConfigStrategy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.content.utils.PoiEditModelParser$prepareMusicResource$2$1", f = "PoiEditModelParser.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PoiEditModelParser$prepareMusicResource$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $continuation;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PoiEditModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PoiEditModelParser$prepareMusicResource$2$1(PoiEditModelParser poiEditModelParser, Continuation<? super Unit> continuation, Continuation<? super PoiEditModelParser$prepareMusicResource$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = poiEditModelParser;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PoiEditModelParser$prepareMusicResource$2$1 poiEditModelParser$prepareMusicResource$2$1 = new PoiEditModelParser$prepareMusicResource$2$1(this.this$0, this.$continuation, continuation);
        poiEditModelParser$prepareMusicResource$2$1.L$0 = obj;
        return poiEditModelParser$prepareMusicResource$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MusicConfigStrategy musicConfigStrategy;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!this.this$0.LIZIZ.getNeedLoadMusic()) {
                musicConfigStrategy = MusicConfigStrategy.NoneMusic;
            } else {
                String musicId = this.this$0.LIZIZ.getMusicId();
                if (musicId != null && musicId.length() != 0) {
                    musicConfigStrategy = MusicConfigStrategy.Specify;
                } else {
                    musicConfigStrategy = MusicConfigStrategy.Hot;
                }
            }
            if (musicConfigStrategy != MusicConfigStrategy.NoneMusic) {
                Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PoiEditModelParser$prepareMusicResource$2$1$prepareMusicSourceAsync$1(this.this$0, musicConfigStrategy, null), 3, null)};
                this.label = 1;
                if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        Continuation<Unit> continuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return unit;
    }
}
