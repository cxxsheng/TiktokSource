package com.ss.android.ugc.aweme.album.utils;

import X.C099G;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1", f = "AvAlbumMobUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $allLiveCount;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $loadAll;
    public final /* synthetic */ C099G $model;
    public final /* synthetic */ boolean $refreshAll;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1(long j, C099G c099g, int i, boolean z, boolean z2, Continuation<? super AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$model = c099g;
        this.$allLiveCount = i;
        this.$refreshAll = z;
        this.$loadAll = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1(this.$duration, this.$model, this.$allLiveCount, this.$refreshAll, this.$loadAll, continuation);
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
            final long j = this.$duration;
            final C099G c099g = this.$model;
            final int i = this.$allLiveCount;
            final boolean z = this.$refreshAll;
            final boolean z2 = this.$loadAll;
            CreativeMonitorExperiment.LJII("aweme_album_data_load_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$1$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", j);
                    creativeMobEvent.appendParam("all_count", c099g.LIZ());
                    List<MyMediaModel> list = c099g.LIZLLL;
                    Integer numValueOf3 = null;
                    if (list != null) {
                        numValueOf = Integer.valueOf(((ArrayList) list).size());
                    } else {
                        numValueOf = null;
                    }
                    creativeMobEvent.appendParam("video_count", numValueOf);
                    List<MyMediaModel> list2 = c099g.LIZJ;
                    if (list2 != null) {
                        numValueOf2 = Integer.valueOf(((ArrayList) list2).size());
                    } else {
                        numValueOf2 = null;
                    }
                    creativeMobEvent.appendParam("photo_count", numValueOf2);
                    List<MyMediaModel> list3 = c099g.LJ;
                    if (list3 != null) {
                        numValueOf3 = Integer.valueOf(list3.size());
                    }
                    creativeMobEvent.appendParam("live_cnt", numValueOf3);
                    creativeMobEvent.appendParam("all_live_count", i);
                    creativeMobEvent.appendParam("refresh_all", Boolean.valueOf(z));
                    creativeMobEvent.appendParam("status", Boolean.TRUE);
                    creativeMobEvent.appendParam("load_all", Boolean.valueOf(z2));
                    creativeMobEvent.appendParam("folder_key", c099g.LIZ);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
