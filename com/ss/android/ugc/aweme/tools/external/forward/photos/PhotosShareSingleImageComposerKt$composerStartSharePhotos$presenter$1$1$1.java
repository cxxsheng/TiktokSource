package com.ss.android.ugc.aweme.tools.external.forward.photos;

import X.C0L8I;
import android.content.Context;
import com.bytedance.android.alog.Log;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.tools.external.forward.experiment.ShareStoryImageTemplateWithLinkJson;
import com.ss.android.ugc.aweme.tools.external.forward.experiment.ShareStoryImageTemplateWithoutLinkJson;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1", f = "PhotosShareSingleImageComposer.kt", i = {}, l = {657}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function1<VideoComposer, Unit> $dataCallback;
    public final /* synthetic */ Pair<Float, Float> $imageSize;
    public final /* synthetic */ boolean $isFromLongClick;
    public final /* synthetic */ C0L8I $photoInfo;
    public final /* synthetic */ String $postscript;
    public final /* synthetic */ ShareImageToStoryModel $shareImageToStoryModel;
    public final /* synthetic */ IShareStoryService $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1(ShareImageToStoryModel shareImageToStoryModel, IShareStoryService iShareStoryService, Context context, Pair<Float, Float> pair, String str, Function1<? super VideoComposer, Unit> function1, C0L8I c0l8i, boolean z, Continuation<? super PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1> continuation) {
        super(2, continuation);
        this.$shareImageToStoryModel = shareImageToStoryModel;
        this.$this_apply = iShareStoryService;
        this.$context = context;
        this.$imageSize = pair;
        this.$postscript = str;
        this.$dataCallback = function1;
        this.$photoInfo = c0l8i;
        this.$isFromLongClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1(this.$shareImageToStoryModel, this.$this_apply, this.$context, this.$imageSize, this.$postscript, this.$dataCallback, this.$photoInfo, this.$isFromLongClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            if (!this.$shareImageToStoryModel.getExtraInfo().containsKey("share_h5_path") && !this.$shareImageToStoryModel.getExtraInfo().containsKey("micro_app_path")) {
                str = (String) ShareStoryImageTemplateWithoutLinkJson.LIZ.getValue();
            } else {
                str = (String) ShareStoryImageTemplateWithLinkJson.LIZ.getValue();
            }
            IDynamicLayoutService iDynamicLayoutServiceDynamicLayoutService = this.$this_apply.dynamicLayoutService();
            Context context = this.$context;
            StoryContentModel contentModel = this.$shareImageToStoryModel.getContentModel();
            Intrinsics.checkNotNull(contentModel);
            Flow<DynamicLayout> thirdShareLayout = iDynamicLayoutServiceDynamicLayoutService.getThirdShareLayout(context, contentModel, str, this.$imageSize, this.$postscript);
            final ShareImageToStoryModel shareImageToStoryModel = this.$shareImageToStoryModel;
            final Function1<VideoComposer, Unit> function1 = this.$dataCallback;
            final Context context2 = this.$context;
            final C0L8I c0l8i = this.$photoInfo;
            final boolean z = this.$isFromLongClick;
            FlowCollector<? super DynamicLayout> flowCollector = new FlowCollector(function1, context2, c0l8i, z) { // from class: X.0L7v
                public final /* synthetic */ Function1<VideoComposer, Unit> b;
                public final /* synthetic */ C0L8I c;
                public final /* synthetic */ boolean d;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.c = c0l8i;
                    this.d = z;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String strSerialize;
                    DynamicLayout dynamicLayout = (DynamicLayout) obj2;
                    ShareImageToStoryModel shareImageToStoryModel2 = this.a;
                    if (dynamicLayout != null) {
                        strSerialize = SerializerUtilKt.serialize(dynamicLayout);
                    } else {
                        strSerialize = null;
                    }
                    shareImageToStoryModel2.setDynamicLayout(strSerialize);
                    Function1<VideoComposer, Unit> function12 = this.b;
                    ShareImageToStoryModel shareImageToStoryModel3 = this.a;
                    C0L8I c0l8i2 = this.c;
                    boolean z2 = this.d;
                    Log.i("SharePhotos", "SharePhotos-> invoke getPhotosShareViewComposer");
                    function12.invoke(VideoComposerDslKt.videoComposer(new ALambdaS41S0210000_12(shareImageToStoryModel3, c0l8i2, z2, 18)));
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (thirdShareLayout.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
