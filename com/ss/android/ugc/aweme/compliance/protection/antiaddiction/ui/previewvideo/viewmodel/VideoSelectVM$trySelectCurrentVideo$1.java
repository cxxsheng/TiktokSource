package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel;

import X.C1314450kCW;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.repository.VideoSelectRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.VideoSelectVM$trySelectCurrentVideo$1", f = "VideoSelectVM.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class VideoSelectVM$trySelectCurrentVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1314450kCW $customStyle;
    public final /* synthetic */ PreviewVideoConfig $videoConfig;
    public int label;
    public final /* synthetic */ VideoSelectVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSelectVM$trySelectCurrentVideo$1(VideoSelectVM videoSelectVM, PreviewVideoConfig previewVideoConfig, C1314450kCW c1314450kCW, Continuation<? super VideoSelectVM$trySelectCurrentVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = videoSelectVM;
        this.$videoConfig = previewVideoConfig;
        this.$customStyle = c1314450kCW;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSelectVM$trySelectCurrentVideo$1(this.this$0, this.$videoConfig, this.$customStyle, continuation);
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
            VideoSelectRepository videoSelectRepository = this.this$0.a;
            PreviewVideoConfig previewVideoConfig = this.$videoConfig;
            C1314450kCW c1314450kCW = this.$customStyle;
            this.label = 1;
            obj = videoSelectRepository.LIZ(previewVideoConfig, c1314450kCW, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.b.setValue(obj);
        return Unit.INSTANCE;
    }
}
