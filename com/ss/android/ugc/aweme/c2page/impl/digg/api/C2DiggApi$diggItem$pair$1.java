package com.ss.android.ugc.aweme.c2page.impl.digg.api;

import X.C1BC6;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi$diggItem$pair$1", f = "C2DiggApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class C2DiggApi$diggItem$pair$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<String, Integer>>, Object> {
    public final /* synthetic */ Ref.IntRef $channelId;
    public final /* synthetic */ Ref.ObjectRef<String> $cityCode;
    public final /* synthetic */ C1BC6 $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DiggApi$diggItem$pair$1(C1BC6 c1bc6, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Continuation<? super C2DiggApi$diggItem$pair$1> continuation) {
        super(2, continuation);
        this.$param = c1bc6;
        this.$channelId = intRef;
        this.$cityCode = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2DiggApi$diggItem$pair$1(this.$param, this.$channelId, this.$cityCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return FeedActionApi.LIZJ(this.$param.LIZIZ, this.$channelId.element, this.$param.LIZ.getAid(), this.$cityCode.element);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
