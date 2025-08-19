package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic$onHasPetAIChanged$2$1", f = "PetAIServiceLogic.kt", i = {0}, l = {264}, m = "emit", n = {"it"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PetAIServiceLogic$onHasPetAIChanged$2.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1(PetAIServiceLogic$onHasPetAIChanged$2.AnonymousClass1<? super T> anonymousClass1, Continuation<? super PetAIServiceLogic$onHasPetAIChanged$2$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
