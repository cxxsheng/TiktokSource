package com.ss.android.ugc.aweme.familiar.story.consumers;

import X.C0TQ4;
import X.C2268221DjV;
import X.C720630S8k;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onComplete$1", f = "FamiliarSaveDraftInRecordByIntentWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity$inlined;
    public final /* synthetic */ AwemeDraft $draft$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ VideoPublishEditModel $model$inlined;
    public final /* synthetic */ ShareContext $openSdkShareContext$inlined;
    public int label;
    public final /* synthetic */ C720630S8k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, VideoPublishEditModel videoPublishEditModel, ShareContext shareContext, Activity activity, AwemeDraft awemeDraft, C720630S8k c720630S8k) {
        super(2, continuation);
        this.$it = obj;
        this.$model$inlined = videoPublishEditModel;
        this.$openSdkShareContext$inlined = shareContext;
        this.$activity$inlined = activity;
        this.$draft$inlined = awemeDraft;
        this.this$0 = c720630S8k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$model$inlined, this.$openSdkShareContext$inlined, this.$activity$inlined, this.$draft$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLL();
            C0TQ4 c0tq4 = C0TQ4.LIZ;
            if (c0tq4.LJII(this.$model$inlined, this.$openSdkShareContext$inlined)) {
                C2268221DjV.LIZ().LJJLL();
                c0tq4.LJIIIZ(this.$activity$inlined, this.$draft$inlined, this.$model$inlined, 0);
            } else {
                Activity activity = this.$activity$inlined;
                CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f117741));
                C720630S8k c720630S8k = this.this$0;
                Activity activity2 = this.$activity$inlined;
                VideoPublishEditModel videoPublishEditModel = this.$model$inlined;
                ShareContext shareContext = this.$openSdkShareContext$inlined;
                c720630S8k.getClass();
                C720630S8k.LIZIZ(activity2, videoPublishEditModel, shareContext);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
