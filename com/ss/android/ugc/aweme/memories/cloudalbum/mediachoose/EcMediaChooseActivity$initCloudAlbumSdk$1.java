package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose;

import X.C501180JeL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity$initCloudAlbumSdk$1", f = "EcMediaChooseActivity.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EcMediaChooseActivity$initCloudAlbumSdk$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EcMediaChooseActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcMediaChooseActivity$initCloudAlbumSdk$1(EcMediaChooseActivity ecMediaChooseActivity, Continuation<? super EcMediaChooseActivity$initCloudAlbumSdk$1> continuation) {
        super(2, continuation);
        this.this$0 = ecMediaChooseActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcMediaChooseActivity$initCloudAlbumSdk$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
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
            CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) this.this$0.h.getValue();
            this.label = 1;
            obj = cloudAlbumInnerService.LJJIJL(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            EcMediaChooseActivity ecMediaChooseActivity = this.this$0;
            ecMediaChooseActivity.i = true;
            ecMediaChooseActivity.j = ((Number) pair.getFirst()).longValue();
        }
        EcMediaChooseActivity ecMediaChooseActivity2 = this.this$0;
        if (ecMediaChooseActivity2.i) {
            j = ecMediaChooseActivity2.j;
        } else {
            j = -1;
        }
        EcMob.LJJI(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcMediaChooseActivity fetched used storage is ");
        sb.append(this.this$0.j);
        sb.append(" B, fetched success? ");
        sb.append(this.this$0.i);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
