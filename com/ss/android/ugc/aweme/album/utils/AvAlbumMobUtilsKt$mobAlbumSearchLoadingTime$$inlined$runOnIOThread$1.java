package com.ss.android.ugc.aweme.album.utils;

import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchLoadingTime$$inlined$runOnIOThread$1", f = "AvAlbumMobUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AvAlbumMobUtilsKt$mobAlbumSearchLoadingTime$$inlined$runOnIOThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AvAlbumModel $avAlbumModel$inlined;
    public final /* synthetic */ long $duration$inlined;
    public final /* synthetic */ String $searchClickMethod$inlined;
    public final /* synthetic */ String $searchWord$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvAlbumMobUtilsKt$mobAlbumSearchLoadingTime$$inlined$runOnIOThread$1(Continuation continuation, AvAlbumModel avAlbumModel, String str, String str2, long j) {
        super(2, continuation);
        this.$avAlbumModel$inlined = avAlbumModel;
        this.$searchWord$inlined = str;
        this.$searchClickMethod$inlined = str2;
        this.$duration$inlined = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvAlbumMobUtilsKt$mobAlbumSearchLoadingTime$$inlined$runOnIOThread$1(continuation, this.$avAlbumModel$inlined, this.$searchWord$inlined, this.$searchClickMethod$inlined, this.$duration$inlined);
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
            final AvAlbumModel avAlbumModel = this.$avAlbumModel$inlined;
            final String str = this.$searchWord$inlined;
            final String str2 = this.$searchClickMethod$inlined;
            final long j = this.$duration$inlined;
            CreativeMonitorExperiment.LJII("album_search_loading_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchLoadingTime$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    AvAlbumModel avAlbumModel2 = avAlbumModel;
                    if (avAlbumModel2 != null) {
                        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, avAlbumModel2);
                    }
                    creativeMobEvent.appendParam("search_word", str);
                    creativeMobEvent.appendParam("search_click_method", str2);
                    creativeMobEvent.appendParam("time", j);
                    AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, avAlbumModel);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
