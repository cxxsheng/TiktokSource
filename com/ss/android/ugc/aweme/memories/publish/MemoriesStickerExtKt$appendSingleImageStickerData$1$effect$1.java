package com.ss.android.ugc.aweme.memories.publish;

import X.C0GU1;
import X.C428580GkX;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.publish.MemoriesStickerExtKt$appendSingleImageStickerData$1$effect$1", f = "MemoriesStickerExt.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MemoriesStickerExtKt$appendSingleImageStickerData$1$effect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Effect>, Object> {
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ C0GU1 $ep;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesStickerExtKt$appendSingleImageStickerData$1$effect$1(C0GU1 c0gu1, String str, Continuation<? super MemoriesStickerExtKt$appendSingleImageStickerData$1$effect$1> continuation) {
        super(2, continuation);
        this.$ep = c0gu1;
        this.$effectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesStickerExtKt$appendSingleImageStickerData$1$effect$1(this.$ep, this.$effectId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Effect> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            C0GU1 c0gu1 = this.$ep;
            String str = this.$effectId;
            this.label = 1;
            obj = C428580GkX.LIZJ(c0gu1, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
