package com.ss.android.ugc.aweme.forward.comment.longpress.item;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.forward.comment.longpress.item.CommentShareFlowsKt$composeCommentContentPng$1", f = "CommentShareFlows.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_16, 51, IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {"$this$flow", "commentContentView", "$this$invokeSuspend_u24lambda_u243"}, s = {"L$0", "L$1", "L$3"})
/* loaded from: classes45.dex */
public final class CommentShareFlowsKt$composeCommentContentPng$1 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Comment $comment;
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentShareFlowsKt$composeCommentContentPng$1(Comment comment, Context context, Continuation<? super CommentShareFlowsKt$composeCommentContentPng$1> continuation) {
        super(2, continuation);
        this.$comment = comment;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommentShareFlowsKt$composeCommentContentPng$1 commentShareFlowsKt$composeCommentContentPng$1 = new CommentShareFlowsKt$composeCommentContentPng$1(this.$comment, this.$context, continuation);
        commentShareFlowsKt$composeCommentContentPng$1.L$0 = obj;
        return commentShareFlowsKt$composeCommentContentPng$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super String> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.comment.longpress.item.CommentShareFlowsKt$composeCommentContentPng$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
