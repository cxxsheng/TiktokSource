package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import cn.ever.cloud.sdk.exception.EcException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$3", f = "CloudAlbumInnerService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$uploadMediasForAlbum$3 extends SuspendLambda implements Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Pair<? extends InnerUploadErr, ? extends Throwable>, Unit> $onFailure;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$uploadMediasForAlbum$3(Function1<? super Pair<? extends InnerUploadErr, ? extends Throwable>, Unit> function1, Continuation<? super CloudAlbumInnerService$uploadMediasForAlbum$3> continuation) {
        super(2, continuation);
        this.$onFailure = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloudAlbumInnerService$uploadMediasForAlbum$3 cloudAlbumInnerService$uploadMediasForAlbum$3 = new CloudAlbumInnerService$uploadMediasForAlbum$3(this.$onFailure, continuation);
        cloudAlbumInnerService$uploadMediasForAlbum$3.L$0 = obj;
        return cloudAlbumInnerService$uploadMediasForAlbum$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Pair<? extends InnerUploadErr, ? extends Throwable> pair, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Pair<? extends InnerUploadErr, ? extends Throwable> pair = (Pair) this.L$0;
            Throwable th = (Throwable) pair.getSecond();
            if (th instanceof EcException) {
                numBoxInt = Boxing.boxInt(((EcException) th).getCode());
            } else {
                numBoxInt = null;
            }
            EcMob.LJIIJ(null, numBoxInt, th.getMessage(), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Upload In MediaChoose [uploadMediasForAlbum]: createAlbum fail, errMsg: ");
            sb.append(((Throwable) pair.getSecond()).getMessage());
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            this.$onFailure.invoke(pair);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
