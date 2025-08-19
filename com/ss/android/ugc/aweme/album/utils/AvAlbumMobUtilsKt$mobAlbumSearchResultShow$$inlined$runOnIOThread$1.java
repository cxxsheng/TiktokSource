package com.ss.android.ugc.aweme.album.utils;

import X.C099G;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchResultShow$$inlined$runOnIOThread$1", f = "AvAlbumMobUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AvAlbumMobUtilsKt$mobAlbumSearchResultShow$$inlined$runOnIOThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C099G $allAlbum$inlined;
    public final /* synthetic */ AvAlbumModel $avAlbumModel$inlined;
    public final /* synthetic */ int $contentNum$inlined;
    public final /* synthetic */ String $primaryCategoryName$inlined;
    public final /* synthetic */ int $searchMethod$inlined;
    public final /* synthetic */ String $searchWord$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvAlbumMobUtilsKt$mobAlbumSearchResultShow$$inlined$runOnIOThread$1(Continuation continuation, AvAlbumModel avAlbumModel, int i, int i2, String str, String str2, C099G c099g) {
        super(2, continuation);
        this.$avAlbumModel$inlined = avAlbumModel;
        this.$contentNum$inlined = i;
        this.$searchMethod$inlined = i2;
        this.$searchWord$inlined = str;
        this.$primaryCategoryName$inlined = str2;
        this.$allAlbum$inlined = c099g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvAlbumMobUtilsKt$mobAlbumSearchResultShow$$inlined$runOnIOThread$1(continuation, this.$avAlbumModel$inlined, this.$contentNum$inlined, this.$searchMethod$inlined, this.$searchWord$inlined, this.$primaryCategoryName$inlined, this.$allAlbum$inlined);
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
            final int i = this.$contentNum$inlined;
            final int i2 = this.$searchMethod$inlined;
            final String str = this.$searchWord$inlined;
            final String str2 = this.$primaryCategoryName$inlined;
            final C099G c099g = this.$allAlbum$inlined;
            CreativeMonitorExperiment.LJII("album_search_result_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchResultShow$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    AvAlbumMobUtilsKt.LIZ(creativeMobEvent, avAlbumModel);
                    creativeMobEvent.appendParam("content_num", i);
                    creativeMobEvent.appendParam("search_method", i2);
                    String str3 = str;
                    if (str3 != null) {
                        creativeMobEvent.appendParam("search_word", str3);
                    }
                    String str4 = str2;
                    if (str4 != null) {
                        creativeMobEvent.appendParam("primary_category_name", str4);
                    }
                    C099G c099g2 = c099g;
                    if (c099g2 != null) {
                        creativeMobEvent.appendParam("video_cnt", ((ArrayList) c099g2.LIZLLL).size());
                        creativeMobEvent.appendParam("pic_cnt", ((ArrayList) c099g2.LIZJ).size());
                        creativeMobEvent.appendParam("livephoto", c099g2.LJ.size());
                    }
                    AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, avAlbumModel);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
