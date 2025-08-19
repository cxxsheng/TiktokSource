package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.C0R93;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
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
import kotlin.jvm.internal.ALambdaS6S1500000_12;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share_story.new_arch.task.DataProcessTask$run$1", f = "DataProcessTask.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DataProcessTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ VideoShareToDailyListener $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ ShareDataInput $shareDataInput;
    public final /* synthetic */ ShareDataOutput $shareDataOutput;
    public final /* synthetic */ ShareVideoToStoryModel $storyModel;
    public final /* synthetic */ Pair<Float, Float> $videoSize;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataProcessTask$run$1(Context context, Aweme aweme, Pair<Float, Float> pair, ShareVideoToStoryModel shareVideoToStoryModel, VideoShareToDailyListener videoShareToDailyListener, ShareDataInput shareDataInput, ShareDataOutput shareDataOutput, String str, C0R93 c0r93, Continuation<? super DataProcessTask$run$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$aweme = aweme;
        this.$videoSize = pair;
        this.$storyModel = shareVideoToStoryModel;
        this.$callback = videoShareToDailyListener;
        this.$shareDataInput = shareDataInput;
        this.$shareDataOutput = shareDataOutput;
        this.$creationId = str;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataProcessTask$run$1(this.$context, this.$aweme, this.$videoSize, this.$storyModel, this.$callback, this.$shareDataInput, this.$shareDataOutput, this.$creationId, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IShareStoryService iShareStoryServiceShareStoryService;
        IDynamicLayoutService iDynamicLayoutServiceDynamicLayoutService;
        Flow<DynamicLayout> feedShareLayout;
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
            if (iExternalService != null && (iShareStoryServiceShareStoryService = iExternalService.shareStoryService()) != null && (iDynamicLayoutServiceDynamicLayoutService = iShareStoryServiceShareStoryService.dynamicLayoutService()) != null && (feedShareLayout = iDynamicLayoutServiceDynamicLayoutService.getFeedShareLayout(this.$context, this.$aweme, this.$videoSize, "")) != null) {
                final ShareVideoToStoryModel shareVideoToStoryModel = this.$storyModel;
                final Aweme aweme = this.$aweme;
                final Context context = this.$context;
                final VideoShareToDailyListener videoShareToDailyListener = this.$callback;
                final ShareDataInput shareDataInput = this.$shareDataInput;
                final ShareDataOutput shareDataOutput = this.$shareDataOutput;
                final String str = this.$creationId;
                final C0R93 c0r93 = this.$nodeCallback;
                FlowCollector<? super DynamicLayout> flowCollector = new FlowCollector() { // from class: X.0L8k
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
                        ShareVideoToStoryModel shareVideoToStoryModel2 = shareVideoToStoryModel;
                        if (dynamicLayout != null) {
                            strSerialize = SerializerUtilKt.serialize(dynamicLayout);
                        } else {
                            strSerialize = null;
                        }
                        shareVideoToStoryModel2.setDynamicLayout(strSerialize);
                        shareVideoToStoryModel.setUnmodifiablePublishParams(ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJJLL(aweme));
                        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJJL(context, null, aweme, videoShareToDailyListener, shareVideoToStoryModel, shareDataInput.getBizData().getEnterFrom(), new ALambdaS6S1500000_12(shareDataInput, shareDataOutput, shareVideoToStoryModel, aweme, str, c0r93, 4), false);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (feedShareLayout.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
