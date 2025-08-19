package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes36.dex */
public final class FollowResponseRecordHandler extends FollowFeedResponseHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler", f = "FollowResponseRecordHandler.kt", i = {0}, l = {20}, m = "handle", n = {"coldStart"}, s = {"I$0"})
    /* renamed from: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FollowResponseRecordHandler.this.handle(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.follow.presenter.FollowFeedList>, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler.AnonymousClass1
            if (r0 == 0) goto L55
            r5 = r8
            com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler$handle$1 r5 = (com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L55
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L5b
            int r1 = r5.I$0
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            if (r1 == 0) goto L2b
            java.lang.String r0 = "response_end"
            X.C1233880i6Z.LIZIZ(r0)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Object r0 = r7.LIZIZ()
            com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2 r0 = (com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2) r0
            X.13x9 r0 = r0.n
            if (r0 == 0) goto L53
            boolean r1 = r0.LJIILL
            if (r1 == 0) goto L44
            java.lang.String r0 = "response_start"
            X.C1233880i6Z.LIZIZ(r0)
        L44:
            java.lang.Object r0 = r7.request()
            r5.I$0 = r1
            r5.label = r2
            java.lang.Object r0 = r7.LIZ(r0, r5)
            if (r0 != r3) goto L24
            return r3
        L53:
            r1 = 0
            goto L44
        L55:
            com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler$handle$1 r5 = new com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler$handle$1
            r5.<init>(r8)
            goto L12
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
