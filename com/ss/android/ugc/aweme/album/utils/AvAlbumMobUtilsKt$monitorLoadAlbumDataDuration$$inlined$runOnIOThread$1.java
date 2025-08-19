package com.ss.android.ugc.aweme.album.utils;

import X.C099G;
import X.C535720Ksx;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoDatabase;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$$inlined$runOnIOThread$1", f = "AvAlbumMobUtils.kt", i = {}, l = {1165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$$inlined$runOnIOThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration$inlined;
    public final /* synthetic */ boolean $loadAll$inlined;
    public final /* synthetic */ C099G $model$inlined;
    public final /* synthetic */ boolean $refreshAll$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$$inlined$runOnIOThread$1(Continuation continuation, long j, C099G c099g, boolean z, boolean z2) {
        super(2, continuation);
        this.$duration$inlined = j;
        this.$model$inlined = c099g;
        this.$refreshAll$inlined = z;
        this.$loadAll$inlined = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$$inlined$runOnIOThread$1(continuation, this.$duration$inlined, this.$model$inlined, this.$refreshAll$inlined, this.$loadAll$inlined);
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
            Lazy lazy = AlbumLivePhotoRepo.LIZ;
            Lazy<AlbumLivePhotoDatabase> lazy2 = AlbumLivePhotoDatabase.LIZ;
            int iLIZLLL = C535720Ksx.LIZ().LIZJ().LIZLLL();
            CoroutineContext coroutineContextPlus = Dispatchers.getMain().plus((CoroutineContext) AlbumExecutors.LIZLLL.getValue());
            AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1 avAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1 = new AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1(this.$duration$inlined, this.$model$inlined, iLIZLLL, this.$refreshAll$inlined, this.$loadAll$inlined, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineContextPlus, avAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
