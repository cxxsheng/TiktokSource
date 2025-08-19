package com.ss.android.ugc.aweme.publish;

import android.content.Context;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask$assembleVideoSyntheticModel$2", f = "ImageToVideoSaveTask.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImageToVideoSaveTask$assembleVideoSyntheticModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoPublishEditModel>, Object> {
    public final /* synthetic */ VideoComposer $composer;
    public final /* synthetic */ VideoPublishEditModel $model;
    public int label;
    public final /* synthetic */ ImageToVideoSaveTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageToVideoSaveTask$assembleVideoSyntheticModel$2(ImageToVideoSaveTask imageToVideoSaveTask, VideoComposer videoComposer, VideoPublishEditModel videoPublishEditModel, Continuation<? super ImageToVideoSaveTask$assembleVideoSyntheticModel$2> continuation) {
        super(2, continuation);
        this.this$0 = imageToVideoSaveTask;
        this.$composer = videoComposer;
        this.$model = videoPublishEditModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageToVideoSaveTask$assembleVideoSyntheticModel$2(this.this$0, this.$composer, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoPublishEditModel> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BaseShortVideoContext baseShortVideoContext;
        IVideoComposerService iVideoComposerServiceVideoComposerService;
        VideoPublishEditModel videoPublishEditModel;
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
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null && (iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService()) != null) {
                Context context = this.this$0.p;
                VideoComposer videoComposer = this.$composer;
                this.label = 1;
                obj = iVideoComposerServiceVideoComposerService.composeVideoModel(context, videoComposer, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                baseShortVideoContext = null;
                if ((baseShortVideoContext instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext) == null) {
                    return null;
                }
                videoPublishEditModel.musicId = this.$model.musicId;
                return videoPublishEditModel;
            }
        }
        baseShortVideoContext = (BaseShortVideoContext) obj;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
        }
        return null;
    }
}
