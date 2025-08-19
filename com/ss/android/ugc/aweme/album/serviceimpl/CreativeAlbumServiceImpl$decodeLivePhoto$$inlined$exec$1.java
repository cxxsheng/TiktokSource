package com.ss.android.ugc.aweme.album.serviceimpl;

import X.C0QQO;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapphost.AppbrandHostConstants;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$decodeLivePhoto$$inlined$exec$1", f = "CreativeAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CreativeAlbumServiceImpl$decodeLivePhoto$$inlined$exec$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $endTime$inlined;
    public final /* synthetic */ String $imagePath$inlined;
    public final /* synthetic */ String $path$inlined;
    public final /* synthetic */ long $startTime$inlined;
    public final /* synthetic */ String $videoPath$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeAlbumServiceImpl$decodeLivePhoto$$inlined$exec$1(Continuation continuation, long j, long j2, String str, String str2, String str3) {
        super(2, continuation);
        this.$endTime$inlined = j;
        this.$startTime$inlined = j2;
        this.$path$inlined = str;
        this.$imagePath$inlined = str2;
        this.$videoPath$inlined = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeAlbumServiceImpl$decodeLivePhoto$$inlined$exec$1(continuation, this.$endTime$inlined, this.$startTime$inlined, this.$path$inlined, this.$imagePath$inlined, this.$videoPath$inlined);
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
            final long j = this.$endTime$inlined;
            final long j2 = this.$startTime$inlined;
            final String str = this.$path$inlined;
            final String str2 = this.$imagePath$inlined;
            final String str3 = this.$videoPath$inlined;
            CreativeMonitorExperiment.LJII("tools_performance_separate_livephoto", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$decodeLivePhoto$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String enterFrom;
                    EditReportModel editReportModel;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", j - j2);
                    creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                    creativeMobEvent.appendParam("shoot_way", C0QQO.LIZIZ);
                    creativeMobEvent.appendParam("choose_scene", C0QQO.LIZ);
                    ShortVideoContext shortVideoContext = C0QQO.LIZLLL;
                    if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                        enterFrom = editReportModel.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    creativeMobEvent.appendParam("enter_from", enterFrom);
                    creativeMobEvent.appendParam("in_white_list_case", Boolean.valueOf(C0QQO.LIZIZ(C0QQO.LIZ)));
                    creativeMobEvent.appendParam("img_path", str2);
                    creativeMobEvent.appendParam("video_path", str3);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
