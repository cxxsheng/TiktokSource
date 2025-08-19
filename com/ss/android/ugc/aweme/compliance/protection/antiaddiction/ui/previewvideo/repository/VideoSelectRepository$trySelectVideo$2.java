package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.repository;

import X.C1314450kCW;
import X.C961940b1x;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.repository.VideoSelectRepository$trySelectVideo$2", f = "VideoSelectRepository.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {"aid", "primaryTitle", "secondaryTitle"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes22.dex */
public final class VideoSelectRepository$trySelectVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C961940b1x>, Object> {
    public final /* synthetic */ C1314450kCW $customStyle;
    public final /* synthetic */ PreviewVideoConfig $videoConfig;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ VideoSelectRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSelectRepository$trySelectVideo$2(C1314450kCW c1314450kCW, PreviewVideoConfig previewVideoConfig, VideoSelectRepository videoSelectRepository, Continuation<? super VideoSelectRepository$trySelectVideo$2> continuation) {
        super(2, continuation);
        this.$customStyle = c1314450kCW;
        this.$videoConfig = previewVideoConfig;
        this.this$0 = videoSelectRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSelectRepository$trySelectVideo$2(this.$customStyle, this.$videoConfig, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C961940b1x> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00db A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:35:0x00d2, B:36:0x00d5, B:38:0x00db, B:41:0x00fb, B:43:0x0102, B:42:0x00ff, B:45:0x0130), top: B:64:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0130 A[Catch: Exception -> 0x015b, TryCatch #1 {Exception -> 0x015b, blocks: (B:35:0x00d2, B:36:0x00d5, B:38:0x00db, B:41:0x00fb, B:43:0x0102, B:42:0x00ff, B:45:0x0130), top: B:64:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01dc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.repository.VideoSelectRepository$trySelectVideo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
