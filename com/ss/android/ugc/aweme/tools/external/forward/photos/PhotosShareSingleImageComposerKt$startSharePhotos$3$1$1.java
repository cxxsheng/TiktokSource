package com.ss.android.ugc.aweme.tools.external.forward.photos;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$startSharePhotos$3$1$1", f = "PhotosShareSingleImageComposer.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PhotosShareSingleImageComposerKt$startSharePhotos$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ VideoShareToDailyListener $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $dailyPhotosSharePos;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ String $enterMethod;
    public final /* synthetic */ Pair<Float, Float> $imageSize;
    public final /* synthetic */ boolean $isFromLongClick;
    public final /* synthetic */ String $postscript;
    public final /* synthetic */ ShareImageToStoryModel $shareImageToStoryModel;
    public final /* synthetic */ IShareStoryService $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosShareSingleImageComposerKt$startSharePhotos$3$1$1(IShareStoryService iShareStoryService, Context context, Aweme aweme, Pair<Float, Float> pair, String str, ShareImageToStoryModel shareImageToStoryModel, int i, String str2, String str3, VideoShareToDailyListener videoShareToDailyListener, boolean z, Continuation<? super PhotosShareSingleImageComposerKt$startSharePhotos$3$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = iShareStoryService;
        this.$context = context;
        this.$aweme = aweme;
        this.$imageSize = pair;
        this.$postscript = str;
        this.$shareImageToStoryModel = shareImageToStoryModel;
        this.$dailyPhotosSharePos = i;
        this.$enterFrom = str2;
        this.$enterMethod = str3;
        this.$callback = videoShareToDailyListener;
        this.$isFromLongClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotosShareSingleImageComposerKt$startSharePhotos$3$1$1(this.$this_apply, this.$context, this.$aweme, this.$imageSize, this.$postscript, this.$shareImageToStoryModel, this.$dailyPhotosSharePos, this.$enterFrom, this.$enterMethod, this.$callback, this.$isFromLongClick, continuation);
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
            Flow<DynamicLayout> feedShareLayout = this.$this_apply.dynamicLayoutService().getFeedShareLayout(this.$context, this.$aweme, this.$imageSize, this.$postscript);
            final ShareImageToStoryModel shareImageToStoryModel = this.$shareImageToStoryModel;
            final Aweme aweme = this.$aweme;
            final Context context = this.$context;
            final int i2 = this.$dailyPhotosSharePos;
            final String str = this.$enterFrom;
            final String str2 = this.$enterMethod;
            final VideoShareToDailyListener videoShareToDailyListener = this.$callback;
            final boolean z = this.$isFromLongClick;
            FlowCollector<? super DynamicLayout> flowCollector = new FlowCollector(aweme, context, i2, str, str2, videoShareToDailyListener, z) { // from class: X.0L8m
                public final /* synthetic */ Aweme b;
                public final /* synthetic */ Context c;
                public final /* synthetic */ int d;
                public final /* synthetic */ String e;
                public final /* synthetic */ VideoShareToDailyListener f;

                {
                    this.f = videoShareToDailyListener;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String strSerialize;
                    View viewFindViewById;
                    Constraints constraints;
                    Align top;
                    DynamicLayout dynamicLayout = (DynamicLayout) obj2;
                    if (dynamicLayout != null && (viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer")) != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                        top.setOffset(Boxing.boxFloat(-100.0f));
                    }
                    ShareImageToStoryModel shareImageToStoryModel2 = this.a;
                    if (dynamicLayout != null) {
                        strSerialize = SerializerUtilKt.serialize(dynamicLayout);
                    } else {
                        strSerialize = null;
                    }
                    shareImageToStoryModel2.setDynamicLayout(strSerialize);
                    this.a.setUnmodifiablePublishParams(FowardUtilKt.LIZLLL(this.b));
                    PhotosShareSingleImageComposerKt.LJIIL(this.c, this.a, this.d, this.e, this.f, false);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (feedShareLayout.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
