package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.C0R93;
import X.C1093580eSH;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.forward.entrance.ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.share_story.new_arch.task.CoverGenerateTask;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share_story.new_arch.task.CoverGenerateTask$run$2", f = "CoverGenerateTask.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CoverGenerateTask$run$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UploadAuthKeyConfig $authKeyConfig;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ Ref.IntRef $endColor;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ ShareDataOutput $shareDataOutput;
    public final /* synthetic */ Ref.IntRef $startColor;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverGenerateTask$run$2(Context context, Aweme aweme, Ref.IntRef intRef, Ref.IntRef intRef2, String str, C0R93 c0r93, ShareDataOutput shareDataOutput, UploadAuthKeyConfig uploadAuthKeyConfig, Continuation<? super CoverGenerateTask$run$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$aweme = aweme;
        this.$startColor = intRef;
        this.$endColor = intRef2;
        this.$creationId = str;
        this.$nodeCallback = c0r93;
        this.$shareDataOutput = shareDataOutput;
        this.$authKeyConfig = uploadAuthKeyConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverGenerateTask$run$2(this.$context, this.$aweme, this.$startColor, this.$endColor, this.$creationId, this.$nodeCallback, this.$shareDataOutput, this.$authKeyConfig, continuation);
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
            ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1 shareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1LJII = C1093580eSH.LIZIZ.LIZIZ().LJII(this.$context, this.$startColor.element, this.$aweme, this.$endColor.element);
            final Aweme aweme = this.$aweme;
            final String str = this.$creationId;
            final C0R93 c0r93 = this.$nodeCallback;
            final ShareDataOutput shareDataOutput = this.$shareDataOutput;
            final UploadAuthKeyConfig uploadAuthKeyConfig = this.$authKeyConfig;
            FlowCollector<? super String> flowCollector = new FlowCollector() { // from class: X.0L7m
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    UrlModel originCover;
                    String uri;
                    String value = (String) obj2;
                    String aid = aweme.getAid();
                    String str2 = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[success ");
                    sb.append(value);
                    sb.append(']');
                    C0LAA.LIZIZ(aid, str2, "CoverGenerateTask", StringBuilderCache.release(sb), false);
                    if (value != null && value.length() != 0) {
                        Video video = aweme.getVideo();
                        if (video != null && (originCover = video.getOriginCover()) != null && (uri = originCover.getUri()) != null) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            if (!StringsKt__StringsKt.isBlank(uri)) {
                                C542040L7n.LIZ.put(uri, value);
                            }
                        }
                        C0LAA.LIZIZ(aweme.getAid(), str, "CoverGenerateTask", "[done. flow task]", false);
                        CoverGenerateTask.LIZLLL(shareDataOutput, c0r93, uploadAuthKeyConfig, value);
                        return Unit.INSTANCE;
                    }
                    C0LAA.LIZIZ(aweme.getAid(), str, "CoverGenerateTask", "coverPath generated failed", true);
                    c0r93.LIZIZ(null, false);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (shareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1LJII.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
