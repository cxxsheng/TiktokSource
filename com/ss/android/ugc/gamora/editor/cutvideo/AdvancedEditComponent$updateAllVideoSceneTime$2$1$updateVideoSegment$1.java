package com.ss.android.ugc.gamora.editor.cutvideo;

import com.ss.android.ugc.aweme.shortvideo.cut.model.StickPointVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MusicSyncData;
import com.ss.android.ugc.gamora.editor.cutvideo.controller.EditCutVideoController;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateVideoSegment$1", f = "AdvancedEditApiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateVideoSegment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<VideoSegment> $segment;
    public int label;
    public final /* synthetic */ AdvancedEditComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateVideoSegment$1(AdvancedEditComponent advancedEditComponent, List<? extends VideoSegment> list, Continuation<? super AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateVideoSegment$1> continuation) {
        super(2, continuation);
        this.this$0 = advancedEditComponent;
        this.$segment = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateVideoSegment$1(this.this$0, this.$segment, continuation);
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
            EditCutVideoController editCutVideoController = this.this$0.u;
            List<VideoSegment> list = this.$segment;
            if (list == null) {
                editCutVideoController.getClass();
            } else {
                MultiEditVideoRecordData multiEditVideoRecordData = editCutVideoController.LJ;
                if (multiEditVideoRecordData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                    multiEditVideoRecordData = null;
                }
                Intrinsics.checkNotNullParameter(multiEditVideoRecordData, "<this>");
                List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
                Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
                int i = 0;
                for (Object obj2 : segmentDataList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) obj2;
                    multiEditVideoSegmentRecordData.startTime = list.get(i).LJIIIIZZ();
                    multiEditVideoSegmentRecordData.endTime = list.get(i).LJ();
                    multiEditVideoSegmentRecordData.videoLength = list.get(i).c * 1000;
                    StickPointVideoSegment stickPointVideoSegment = list.get(i).p;
                    if (stickPointVideoSegment != null) {
                        multiEditVideoSegmentRecordData.musicSyncData = new MusicSyncData(stickPointVideoSegment.getVideoStart(), stickPointVideoSegment.getVideoEnd(), stickPointVideoSegment.getVideoDuration(), 0);
                    }
                    i = i2;
                }
                MultiEditVideoRecordData multiEditVideoRecordData2 = editCutVideoController.LJ;
                if (multiEditVideoRecordData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curRecordData");
                    multiEditVideoRecordData2 = null;
                }
                editCutVideoController.LJFF(multiEditVideoRecordData2);
            }
            this.this$0.u.LIZIZ = true;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
