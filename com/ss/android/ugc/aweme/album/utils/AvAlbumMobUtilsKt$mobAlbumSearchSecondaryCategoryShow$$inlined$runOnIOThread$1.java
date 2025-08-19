package com.ss.android.ugc.aweme.album.utils;

import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS3S2101000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchSecondaryCategoryShow$$inlined$runOnIOThread$1", f = "AvAlbumMobUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AvAlbumMobUtilsKt$mobAlbumSearchSecondaryCategoryShow$$inlined$runOnIOThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AvAlbumModel $avAlbumModel$inlined;
    public final /* synthetic */ int $position$inlined;
    public final /* synthetic */ String $primaryCategoryName$inlined;
    public final /* synthetic */ String $secondaryName$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvAlbumMobUtilsKt$mobAlbumSearchSecondaryCategoryShow$$inlined$runOnIOThread$1(Continuation continuation, AvAlbumModel avAlbumModel, String str, String str2, int i) {
        super(2, continuation);
        this.$avAlbumModel$inlined = avAlbumModel;
        this.$primaryCategoryName$inlined = str;
        this.$secondaryName$inlined = str2;
        this.$position$inlined = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvAlbumMobUtilsKt$mobAlbumSearchSecondaryCategoryShow$$inlined$runOnIOThread$1(continuation, this.$avAlbumModel$inlined, this.$primaryCategoryName$inlined, this.$secondaryName$inlined, this.$position$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CreativeMonitorExperiment.LJII("album_search_mid_page_secondary_category_show", new ALambdaS3S2101000_4(this.$avAlbumModel$inlined, this.$primaryCategoryName$inlined, this.$secondaryName$inlined, this.$position$inlined, 1));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
