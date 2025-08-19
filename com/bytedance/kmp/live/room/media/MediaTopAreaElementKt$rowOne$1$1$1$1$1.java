package com.bytedance.kmp.live.room.media;

import X.AnonymousClass0974;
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

@DebugMetadata(c = "com.bytedance.kmp.live.room.media.MediaTopAreaElementKt$rowOne$1$1$1$1$1", f = "MediaTopAreaElement.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MediaTopAreaElementKt$rowOne$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<Boolean> $marqueeRunning$delegate;
    public final /* synthetic */ Lazy<MediaTopAreaViewModel> $mediaTopAreaViewModel$delegate;
    public final /* synthetic */ String $realTitle;
    public final /* synthetic */ ScrollState $scrollState;
    public final /* synthetic */ AnonymousClass0974<String> $showTitle$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaTopAreaElementKt$rowOne$1$1$1$1$1(String str, ScrollState scrollState, Lazy<MediaTopAreaViewModel> lazy, AnonymousClass0974<String> anonymousClass0974, AnonymousClass0974<Boolean> anonymousClass09742, Continuation<? super MediaTopAreaElementKt$rowOne$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$realTitle = str;
        this.$scrollState = scrollState;
        this.$mediaTopAreaViewModel$delegate = lazy;
        this.$showTitle$delegate = anonymousClass0974;
        this.$marqueeRunning$delegate = anonymousClass09742;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaTopAreaElementKt$rowOne$1$1$1$1$1(this.$realTitle, this.$scrollState, this.$mediaTopAreaViewModel$delegate, this.$showTitle$delegate, this.$marqueeRunning$delegate, continuation);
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
            if (!MediaTopAreaElementKt$rowOne$1.invoke$lambda$0(this.$mediaTopAreaViewModel$delegate).isScreenPortrait()) {
                this.$showTitle$delegate.setValue(this.$realTitle);
                this.$marqueeRunning$delegate.setValue(Boolean.valueOf(false));
                MediaTopAreaElementKt$rowOne$1.invoke$lambda$0(this.$mediaTopAreaViewModel$delegate).j = true;
                ScrollState scrollState = this.$scrollState;
                this.label = 1;
                if (ScrollExtensionsKt.LIZJ(scrollState, 0 - scrollState.LJFF(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
