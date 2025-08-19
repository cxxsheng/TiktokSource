package com.bytedance.ies.ugc.aweme.classroom.course.video.render;

import X.C0LS6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.render.VideoRenderSizeChangePresenter$initComponent$1$4", f = "VideoRenderSizeChangePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VideoRenderSizeChangePresenter$initComponent$1$4 extends SuspendLambda implements Function2<C0LS6, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VideoRenderSizeChangePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRenderSizeChangePresenter$initComponent$1$4(VideoRenderSizeChangePresenter videoRenderSizeChangePresenter, Continuation<? super VideoRenderSizeChangePresenter$initComponent$1$4> continuation) {
        super(2, continuation);
        this.this$0 = videoRenderSizeChangePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoRenderSizeChangePresenter$initComponent$1$4 videoRenderSizeChangePresenter$initComponent$1$4 = new VideoRenderSizeChangePresenter$initComponent$1$4(this.this$0, continuation);
        videoRenderSizeChangePresenter$initComponent$1$4.L$0 = obj;
        return videoRenderSizeChangePresenter$initComponent$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0LS6 c0ls6, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0ls6, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.v0(((C0LS6) this.L$0).LIZ, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
