package com.bytedance.kmp.live.room.media;

import X.C0EV9;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.room.media.MediaTopAreaElementKt$rowOne$1$1$1$3$1", f = "MediaTopAreaElement.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MediaTopAreaElementKt$rowOne$1$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Lazy<MediaTopAreaViewModel> $mediaTopAreaViewModel$delegate;
    public final /* synthetic */ ScrollState $scrollState;
    public final /* synthetic */ C0EV9<Integer> $scrollX$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaTopAreaElementKt$rowOne$1$1$1$3$1(ScrollState scrollState, Lazy<MediaTopAreaViewModel> lazy, C0EV9<Integer> c0ev9, Continuation<? super MediaTopAreaElementKt$rowOne$1$1$1$3$1> continuation) {
        super(2, continuation);
        this.$scrollState = scrollState;
        this.$mediaTopAreaViewModel$delegate = lazy;
        this.$scrollX$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaTopAreaElementKt$rowOne$1$1$1$3$1(this.$scrollState, this.$mediaTopAreaViewModel$delegate, this.$scrollX$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            if (MediaTopAreaElementKt$rowOne$1.invoke$lambda$0(this.$mediaTopAreaViewModel$delegate).isScreenPortrait() && !MediaTopAreaElementKt$rowOne$1.invoke$lambda$0(this.$mediaTopAreaViewModel$delegate).j) {
                ScrollState scrollState = this.$scrollState;
                int iInvoke$lambda$23$lambda$22$lambda$12 = MediaTopAreaElementKt$rowOne$1.invoke$lambda$23$lambda$22$lambda$12(this.$scrollX$delegate);
                this.label = 1;
                if (ScrollExtensionsKt.LIZJ(scrollState, iInvoke$lambda$23$lambda$22$lambda$12 - scrollState.LJFF(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
