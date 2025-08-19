package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg;

import X.C373660Ee9;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.NewTopMsgServiceLogic$featureInterceptor$2$1$1", f = "NewTopMsgServiceLogic.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewTopMsgServiceLogic$featureInterceptor$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Message> $canShowMsgList;
    public final /* synthetic */ Continuation<List<C373660Ee9>> $continuation;
    public final /* synthetic */ Set<Long> $set;
    public final /* synthetic */ List<GeneralFloatingBarExtModel> $target;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewTopMsgServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewTopMsgServiceLogic$featureInterceptor$2$1$1(List<GeneralFloatingBarExtModel> list, Continuation<? super List<C373660Ee9>> continuation, Set<Long> set, NewTopMsgServiceLogic newTopMsgServiceLogic, List<Message> list2, Continuation<? super NewTopMsgServiceLogic$featureInterceptor$2$1$1> continuation2) {
        super(2, continuation2);
        this.$target = list;
        this.$continuation = continuation;
        this.$set = set;
        this.this$0 = newTopMsgServiceLogic;
        this.$canShowMsgList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewTopMsgServiceLogic$featureInterceptor$2$1$1 newTopMsgServiceLogic$featureInterceptor$2$1$1 = new NewTopMsgServiceLogic$featureInterceptor$2$1$1(this.$target, this.$continuation, this.$set, this.this$0, this.$canShowMsgList, continuation);
        newTopMsgServiceLogic$featureInterceptor$2$1$1.L$0 = obj;
        return newTopMsgServiceLogic$featureInterceptor$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<GeneralFloatingBarExtModel> list = this.$target;
            Set<Long> set = this.$set;
            NewTopMsgServiceLogic newTopMsgServiceLogic = this.this$0;
            List<Message> list2 = this.$canShowMsgList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new NewTopMsgServiceLogic$featureInterceptor$2$1$1$responseList$1$1((GeneralFloatingBarExtModel) it.next(), set, newTopMsgServiceLogic, list2, null), 3, null));
            }
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Continuation<List<C373660Ee9>> continuation = this.$continuation;
        Result.m1866constructorimpl(objAwaitAll);
        continuation.resumeWith(objAwaitAll);
        return Unit.INSTANCE;
    }
}
