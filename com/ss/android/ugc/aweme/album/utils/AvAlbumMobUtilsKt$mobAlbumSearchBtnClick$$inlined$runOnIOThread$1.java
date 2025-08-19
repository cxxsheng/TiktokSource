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
import kotlin.jvm.internal.ALambdaS30S2100000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchBtnClick$$inlined$runOnIOThread$1", f = "AvAlbumMobUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AvAlbumMobUtilsKt$mobAlbumSearchBtnClick$$inlined$runOnIOThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AvAlbumModel $avAlbumModel$inlined;
    public final /* synthetic */ String $searchClickMethod$inlined;
    public final /* synthetic */ String $searchWord$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvAlbumMobUtilsKt$mobAlbumSearchBtnClick$$inlined$runOnIOThread$1(Continuation continuation, AvAlbumModel avAlbumModel, String str, String str2) {
        super(2, continuation);
        this.$avAlbumModel$inlined = avAlbumModel;
        this.$searchWord$inlined = str;
        this.$searchClickMethod$inlined = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvAlbumMobUtilsKt$mobAlbumSearchBtnClick$$inlined$runOnIOThread$1(continuation, this.$avAlbumModel$inlined, this.$searchWord$inlined, this.$searchClickMethod$inlined);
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
            CreativeMonitorExperiment.LJII("album_search_btn_click", new ALambdaS30S2100000_4(this.$avAlbumModel$inlined, this.$searchWord$inlined, this.$searchClickMethod$inlined, 0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
