package com.bytedance.ies.ugc.aweme.book.book.model;

import X.C09I5;
import X.C09I9;
import X.C09IA;
import X.C103H;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApiFetcher$fetchTabComment$2", f = "LearningBookDetailApi.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class LearningBookDetailApiFetcher$fetchTabComment$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C09I5<? extends CommentTabResponse>>, Object> {
    public final /* synthetic */ String $bookId;
    public final /* synthetic */ String $cid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningBookDetailApiFetcher$fetchTabComment$2(String str, String str2, Continuation<? super LearningBookDetailApiFetcher$fetchTabComment$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$cid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LearningBookDetailApiFetcher$fetchTabComment$2(this.$bookId, this.$cid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C09I5<? extends CommentTabResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super C09I5<CommentTabResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super C09I5<CommentTabResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                LearningBookDetailApi.LIZ.getClass();
                LearningBookDetailApi learningBookDetailApiLIZ = C103H.LIZ();
                String str = this.$bookId;
                String str2 = this.$cid;
                this.label = 1;
                obj = learningBookDetailApiLIZ.fetchComment(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new C09I9((CommentTabResponse) obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.mo.LearningBookDetailApiFetcher$fetchTabComment$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return new C09IA(e);
        }
    }
}
