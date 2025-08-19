package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0HQ8;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueDialog;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$makeCover$2", f = "AICreationQueueInfoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$makeCover$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $queueBackgroundCoverPath;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$makeCover$2(String str, AICreationQueueInfoActivity aICreationQueueInfoActivity, Continuation<? super AICreationQueueInfoActivity$makeCover$2> continuation) {
        super(2, continuation);
        this.$queueBackgroundCoverPath = str;
        this.this$0 = aICreationQueueInfoActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$makeCover$2(this.$queueBackgroundCoverPath, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<UrlModel> covers;
        UrlModel urlModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> url_list = null;
            if (C0HQ8.LJIILL(this.$queueBackgroundCoverPath)) {
                AICreationQueueInfoActivity aICreationQueueInfoActivity = this.this$0;
                AICreationQueueDialog aICreationQueueDialog = aICreationQueueInfoActivity.a;
                if (aICreationQueueDialog == null) {
                    return null;
                }
                aICreationQueueDialog.setImageExternal(aICreationQueueInfoActivity.n);
                return Unit.INSTANCE;
            }
            AICreationQueueInfoActivity aICreationQueueInfoActivity2 = this.this$0;
            AICreationQueueDialog aICreationQueueDialog2 = aICreationQueueInfoActivity2.a;
            if (aICreationQueueDialog2 == null) {
                return null;
            }
            Effect effect = aICreationQueueInfoActivity2.d;
            if (effect != null && (covers = effect.getCovers()) != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                url_list = urlModel.getUrl_list();
            }
            aICreationQueueDialog2.setImageExternal(url_list);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
