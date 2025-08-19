package com.ss.android.ugc.aweme.tools.external.forward;

import X.C542300L8n;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter;
import com.ss.android.ugc.aweme.tools.external.forward.experiment.ShareStoryImageTemplateWithLinkJson;
import com.ss.android.ugc.aweme.tools.external.forward.experiment.ShareStoryImageTemplateWithoutLinkJson;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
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
import kotlin.jvm.internal.ALambdaS31S0410000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$composeAwemeShare$1$1", f = "AwemeShareVideoComposer.kt", i = {}, l = {652}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AwemeShareVideoComposerKt$composeAwemeShare$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function1<VideoComposer, Unit> $dataCallback;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ boolean $isFromLongClick;
    public final /* synthetic */ VideoShareToDailyListener $listener;
    public final /* synthetic */ String $postscript;
    public final /* synthetic */ C542300L8n $shareMemoryData;
    public final /* synthetic */ ShareVideoToStoryModel $shareVideoToStoryModel;
    public final /* synthetic */ IShareStoryService $this_apply;
    public final /* synthetic */ Pair<Float, Float> $videoSize;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AwemeShareVideoComposerKt$composeAwemeShare$1$1(ShareVideoToStoryModel shareVideoToStoryModel, IShareStoryService iShareStoryService, Context context, Pair<Float, Float> pair, String str, Aweme aweme, VideoShareToDailyListener videoShareToDailyListener, C542300L8n c542300L8n, String str2, Function1<? super VideoComposer, Unit> function1, boolean z, Continuation<? super AwemeShareVideoComposerKt$composeAwemeShare$1$1> continuation) {
        super(2, continuation);
        this.$shareVideoToStoryModel = shareVideoToStoryModel;
        this.$this_apply = iShareStoryService;
        this.$context = context;
        this.$videoSize = pair;
        this.$postscript = str;
        this.$aweme = aweme;
        this.$listener = videoShareToDailyListener;
        this.$shareMemoryData = c542300L8n;
        this.$enterFrom = str2;
        this.$dataCallback = function1;
        this.$isFromLongClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeShareVideoComposerKt$composeAwemeShare$1$1(this.$shareVideoToStoryModel, this.$this_apply, this.$context, this.$videoSize, this.$postscript, this.$aweme, this.$listener, this.$shareMemoryData, this.$enterFrom, this.$dataCallback, this.$isFromLongClick, continuation);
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
            if (!this.$shareVideoToStoryModel.getExtraInfo().containsKey("share_h5_path") && !this.$shareVideoToStoryModel.getExtraInfo().containsKey("micro_app_path")) {
                str = (String) ShareStoryImageTemplateWithoutLinkJson.LIZ.getValue();
            } else {
                str = (String) ShareStoryImageTemplateWithLinkJson.LIZ.getValue();
            }
            IDynamicLayoutService iDynamicLayoutServiceDynamicLayoutService = this.$this_apply.dynamicLayoutService();
            Context context = this.$context;
            StoryContentModel contentModel = this.$shareVideoToStoryModel.getContentModel();
            Intrinsics.checkNotNull(contentModel);
            Flow<DynamicLayout> thirdShareLayout = iDynamicLayoutServiceDynamicLayoutService.getThirdShareLayout(context, contentModel, str, this.$videoSize, this.$postscript);
            final ShareVideoToStoryModel shareVideoToStoryModel = this.$shareVideoToStoryModel;
            final Context context2 = this.$context;
            final Aweme aweme = this.$aweme;
            final VideoShareToDailyListener videoShareToDailyListener = this.$listener;
            final C542300L8n c542300L8n = this.$shareMemoryData;
            final String str2 = this.$enterFrom;
            final Function1<VideoComposer, Unit> function1 = this.$dataCallback;
            final boolean z = this.$isFromLongClick;
            FlowCollector<? super DynamicLayout> flowCollector = new FlowCollector() { // from class: X.0L7x
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String strSerialize;
                    DynamicLayout dynamicLayout = (DynamicLayout) obj2;
                    ShareVideoToStoryModel shareVideoToStoryModel2 = shareVideoToStoryModel;
                    if (dynamicLayout != null) {
                        strSerialize = SerializerUtilKt.serialize(dynamicLayout);
                    } else {
                        strSerialize = null;
                    }
                    shareVideoToStoryModel2.setDynamicLayout(strSerialize);
                    Context context3 = context2;
                    Aweme aweme2 = aweme;
                    VideoShareToDailyListener videoShareToDailyListener2 = videoShareToDailyListener;
                    C542300L8n c542300L8n2 = c542300L8n;
                    String title1 = shareVideoToStoryModel.getTitle1();
                    if (title1 == null) {
                        title1 = "";
                    }
                    new VideoSharePresenter(context3, aweme2, videoShareToDailyListener2, c542300L8n2, title1, str2, new ALambdaS31S0410000_12(function1, context2, shareVideoToStoryModel, z, aweme, 0)).LJ(shareVideoToStoryModel.getEffectId(), shareVideoToStoryModel.getBackgroundImageUrlList(), shareVideoToStoryModel.getEffectStyleIndex(), shareVideoToStoryModel);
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
