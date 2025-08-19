package com.ss.android.ugc.aweme.memories.cloudAlbum;

import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager$requestAlbumData$1$1$1$cloudAlbumsJob$1", f = "CloudAlbumManager.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CloudAlbumManager$requestAlbumData$1$1$1$cloudAlbumsJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EcAlbumData>, Object> {
    public final /* synthetic */ Ref.LongRef $duration;
    public final /* synthetic */ boolean $isLoadMore;
    public final /* synthetic */ long $start;
    public final /* synthetic */ ICloudAlbumService $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumManager$requestAlbumData$1$1$1$cloudAlbumsJob$1(ICloudAlbumService iCloudAlbumService, boolean z, Ref.LongRef longRef, long j, Continuation<? super CloudAlbumManager$requestAlbumData$1$1$1$cloudAlbumsJob$1> continuation) {
        super(2, continuation);
        this.$this_apply = iCloudAlbumService;
        this.$isLoadMore = z;
        this.$duration = longRef;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumManager$requestAlbumData$1$1$1$cloudAlbumsJob$1(this.$this_apply, this.$isLoadMore, this.$duration, this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EcAlbumData> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            ICloudAlbumService iCloudAlbumService = this.$this_apply;
            if (this.$isLoadMore) {
                CloudAlbumManager.LIZ.getClass();
                str = CloudAlbumManager.LIZJ;
            } else {
                str = null;
            }
            this.label = 1;
            obj = iCloudAlbumService.getAlbums(str, 20, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$duration.element = System.currentTimeMillis() - this.$start;
        return obj;
    }
}
