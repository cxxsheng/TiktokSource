package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.ShareCommentRefresher$doRefresh$2", f = "ShareCommentRefresher.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ShareCommentRefresher$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public final /* synthetic */ String $mergeShareCardCovId;
    public final /* synthetic */ long $originConvId;
    public final /* synthetic */ Message $originMessage;
    public final /* synthetic */ List<Message> $rawList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommentRefresher$doRefresh$2(long j, String str, List<Message> list, Message message, Continuation<? super ShareCommentRefresher$doRefresh$2> continuation) {
        super(2, continuation);
        this.$originConvId = j;
        this.$mergeShareCardCovId = str;
        this.$rawList = list;
        this.$originMessage = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareCommentRefresher$doRefresh$2(this.$originConvId, this.$mergeShareCardCovId, this.$rawList, this.$originMessage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLIZIZ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ShareCommentRefresher shareCommentRefresher = ShareCommentRefresher.LIZ;
            long j = this.$originConvId;
            String str = this.$mergeShareCardCovId;
            List<Message> list = this.$rawList;
            Message message = this.$originMessage;
            this.label = 1;
            objLIZIZ = shareCommentRefresher.LIZIZ(j, str, list, message, this);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLIZIZ);
    }
}
