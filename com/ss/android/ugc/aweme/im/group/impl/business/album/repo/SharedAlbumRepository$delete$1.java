package com.ss.android.ugc.aweme.im.group.impl.business.album.repo;

import X.C0LT5;
import X.C0LT6;
import X.C556850Llw;
import X.C556930Lm4;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.repo.SharedAlbumRepository$delete$1", f = "SharedAlbumRepository.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SharedAlbumRepository$delete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $mediaId;
    public int label;
    public final /* synthetic */ SharedAlbumRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumRepository$delete$1(SharedAlbumRepository sharedAlbumRepository, String str, Continuation<? super SharedAlbumRepository$delete$1> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumRepository;
        this.$mediaId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumRepository$delete$1(this.this$0, this.$mediaId, continuation);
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
            if (CollectionsKt__MutableCollectionsKt.removeAll((List) this.this$0.c, (Function1) new ALambdaS64S1000000_13(this.$mediaId, 12))) {
                SharedAlbumRepository sharedAlbumRepository = this.this$0;
                MutableStateFlow<C0LT6> mutableStateFlow = sharedAlbumRepository.h;
                List<C556930Lm4> list = sharedAlbumRepository.c;
                C0LT5 c0lt5 = new C0LT5(false, list, list, sharedAlbumRepository.f);
                this.label = 1;
                if (mutableStateFlow.emit(c0lt5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("media delete error mediaId: ");
                sb.append(this.$mediaId);
                C556850Llw.LIZ(StringBuilderCache.release(sb), null);
            }
        }
        return Unit.INSTANCE;
    }
}
