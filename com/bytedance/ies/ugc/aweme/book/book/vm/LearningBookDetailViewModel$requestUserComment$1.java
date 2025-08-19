package com.bytedance.ies.ugc.aweme.book.book.vm;

import X.C09I5;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentResponse;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApiFetcher;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel$requestUserComment$1", f = "LearningBookDetailViewModel.kt", i = {}, l = {290}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class LearningBookDetailViewModel$requestUserComment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bid;
    public int label;
    public final /* synthetic */ LearningBookDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningBookDetailViewModel$requestUserComment$1(String str, LearningBookDetailViewModel learningBookDetailViewModel, Continuation<? super LearningBookDetailViewModel$requestUserComment$1> continuation) {
        super(2, continuation);
        this.$bid = str;
        this.this$0 = learningBookDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LearningBookDetailViewModel$requestUserComment$1(this.$bid, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        boolean z;
        Integer defaultText;
        BookUserCommentStruct userComment;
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
            String str = this.$bid;
            this.label = 1;
            obj = LearningBookDetailApiFetcher.LIZJ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BookUserCommentResponse bookUserCommentResponse = (BookUserCommentResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ((C09I5) obj);
        if (bookUserCommentResponse != null && bookUserCommentResponse.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && bookUserCommentResponse.getUserComment() != null) {
            ApmAgent.monitorStatusAndEvent("learning_book_comment_refresh", 0, null, null, null);
            BookUserCommentStruct userComment2 = bookUserCommentResponse.getUserComment();
            if (userComment2 != null && (defaultText = userComment2.getDefaultText()) != null && defaultText.intValue() == 1 && (userComment = bookUserCommentResponse.getUserComment()) != null) {
                userComment.setText("");
            }
            this.this$0.A.postValue(bookUserCommentResponse.getUserComment());
            return Unit.INSTANCE;
        }
        ApmAgent.monitorStatusAndEvent("learning_book_comment_refresh", 1, null, null, null);
        return Unit.INSTANCE;
    }
}
