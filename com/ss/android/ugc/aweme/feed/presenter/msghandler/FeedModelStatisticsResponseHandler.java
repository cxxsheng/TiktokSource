package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes17.dex */
public final class FeedModelStatisticsResponseHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler", f = "FeedModelStatisticsResponseHandler.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GAS, 24}, m = "handle", n = {"chain", "model"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeedModelStatisticsResponseHandler.this.handle(null, this);
        }
    }

    public FeedModelStatisticsResponseHandler() {
        super(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler.AnonymousClass1
            if (r0 == 0) goto L6b
            r7 = r10
            com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler$handle$1 r7 = (com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler.AnonymousClass1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6b
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            java.lang.String r4 = "homepage_hot"
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L2a
            if (r0 == r2) goto L47
            if (r0 != r3) goto L71
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r1 = r9.LIZIZ()
            X.0cdB r1 = (X.AbstractC1023460cdB) r1
            int r0 = r1.getListQueryType()
            com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper.LIZIZ(r0, r4, r2)
            r7.L$0 = r9
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r0 = r8.triggerChildren(r9, r7)
            if (r0 != r5) goto L52
            return r5
        L47:
            java.lang.Object r1 = r7.L$1
            X.0cdB r1 = (X.AbstractC1023460cdB) r1
            java.lang.Object r9 = r7.L$0
            X.0cY9 r9 = (X.InterfaceC1020340cY9) r9
            kotlin.ResultKt.throwOnFailure(r6)
        L52:
            int r0 = r1.getListQueryType()
            com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper.LIZ(r0, r4)
            java.lang.Object r1 = r9.request()
            r0 = 0
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r3
            java.lang.Object r0 = r9.LIZ(r1, r7)
            if (r0 != r5) goto L27
            return r5
        L6b:
            com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler$handle$1 r7 = new com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler$handle$1
            r7.<init>(r10)
            goto L12
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
