package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$4", f = "CloudAlbumInnerService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$uploadMediasForAlbum$4 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<Long, String> $album;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ Function1<Pair<Long, String>, Unit> $onSuccess;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$uploadMediasForAlbum$4(Pair<Long, String> pair, String str, Function1<? super Pair<Long, String>, Unit> function1, Continuation<? super CloudAlbumInnerService$uploadMediasForAlbum$4> continuation) {
        super(2, continuation);
        this.$album = pair;
        this.$enterFrom = str;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloudAlbumInnerService$uploadMediasForAlbum$4 cloudAlbumInnerService$uploadMediasForAlbum$4 = new CloudAlbumInnerService$uploadMediasForAlbum$4(this.$album, this.$enterFrom, this.$onSuccess, continuation);
        cloudAlbumInnerService$uploadMediasForAlbum$4.L$0 = obj;
        return cloudAlbumInnerService$uploadMediasForAlbum$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Unit> continuation) {
        return invoke2((List<String>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            EcMob.LJJIIZ(String.valueOf(this.$album.getFirst().longValue()), list);
            EcMob.LJIILJJIL(true, list.size(), this.$enterFrom, String.valueOf(this.$album.getFirst().longValue()), null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Upload In MediaChoose [uploadMediasForAlbum]: addAssets Success, assets is ");
            sb.append(list);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            this.$onSuccess.invoke(this.$album);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
