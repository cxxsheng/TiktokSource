package com.ss.android.ugc.aweme.servicimpl;

import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.ClipTrimDecorationApplyHookerImpl$applyToClip$1$1", f = "ClipTrimDecorationApplyHookerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ClipTrimDecorationApplyHookerImpl$applyToClip$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ClipTrimDecoration $decoration;
    public final /* synthetic */ NLESegmentVideo $segment;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipTrimDecorationApplyHookerImpl$applyToClip$1$1(ClipTrimDecoration clipTrimDecoration, NLESegmentVideo nLESegmentVideo, Continuation<? super ClipTrimDecorationApplyHookerImpl$applyToClip$1$1> continuation) {
        super(2, continuation);
        this.$decoration = clipTrimDecoration;
        this.$segment = nLESegmentVideo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClipTrimDecorationApplyHookerImpl$applyToClip$1$1(this.$decoration, this.$segment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long duration;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("time_clip_start", String.valueOf(this.$decoration.getResourceStartTime()));
            pairArr[1] = TuplesKt.to("time_clip_end", String.valueOf(this.$decoration.getResourceEndTime()));
            pairArr[2] = TuplesKt.to("slot_start_time", String.valueOf(this.$decoration.getStartTimeInTrack()));
            pairArr[3] = TuplesKt.to("slot_end_time", String.valueOf(this.$decoration.getEndTimeInTrack()));
            String trimFrom = this.$decoration.getTrimFrom();
            if (trimFrom == null) {
                trimFrom = "";
            }
            pairArr[4] = TuplesKt.to("trim_from", trimFrom);
            NLEResourceAV aVFile = this.$segment.getAVFile();
            if (aVFile != null) {
                duration = aVFile.getDuration();
            } else {
                duration = -1;
            }
            pairArr[5] = TuplesKt.to("video_duration", String.valueOf(duration));
            iAVMobServiceProvideMobService.onEventV3("tools_video_trim_verify", MapsKt__MapsKt.mutableMapOf(pairArr));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
