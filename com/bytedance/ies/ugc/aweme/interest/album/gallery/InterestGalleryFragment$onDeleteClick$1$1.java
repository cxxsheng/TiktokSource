package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment$onDeleteClick$1$1", f = "InterestGalleryFragment.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InterestGalleryFragment$onDeleteClick$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MediaInfo $mediaInfo;
    public final /* synthetic */ int $position;
    public int label;
    public final /* synthetic */ InterestGalleryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestGalleryFragment$onDeleteClick$1$1(InterestGalleryFragment interestGalleryFragment, MediaInfo mediaInfo, int i, Continuation<? super InterestGalleryFragment$onDeleteClick$1$1> continuation) {
        super(2, continuation);
        this.this$0 = interestGalleryFragment;
        this.$mediaInfo = mediaInfo;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterestGalleryFragment$onDeleteClick$1$1(this.this$0, this.$mediaInfo, this.$position, continuation);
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
            InterestGalleryFragment interestGalleryFragment = this.this$0;
            MediaInfo mediaInfo = this.$mediaInfo;
            int i2 = this.$position;
            this.label = 1;
            if (interestGalleryFragment.uV(mediaInfo, i2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
