package com.ss.android.ugc.aweme.services.utils;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.services.utils.ECEditModelBuilder$saveEcDraft$1$1$1", f = "ECEditModelBuilder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ECEditModelBuilder$saveEcDraft$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, String> $anchorExtra;
    public final /* synthetic */ CreationData $creationData;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECEditModelBuilder$saveEcDraft$1$1$1(CreationData creationData, HashMap<String, String> map, Continuation<? super ECEditModelBuilder$saveEcDraft$1$1$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
        this.$anchorExtra = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ECEditModelBuilder$saveEcDraft$1$1$1 eCEditModelBuilder$saveEcDraft$1$1$1 = new ECEditModelBuilder$saveEcDraft$1$1$1(this.$creationData, this.$anchorExtra, continuation);
        eCEditModelBuilder$saveEcDraft$1$1$1.L$0 = obj;
        return eCEditModelBuilder$saveEcDraft$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            if (!ECEditModelBuilder.isCommerceDetailShare(this.$creationData)) {
                awemeDraft.LLLLLLZ(50);
            }
            ECEditModelBuilder.attachCommerceAnchor(awemeDraft, this.$anchorExtra);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
