package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request;

import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes36.dex */
public final class FetchListHandler extends FollowFeedFetchHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.FetchListHandler", f = "FetchListHandler.kt", i = {0, 0, 0, 1, 1}, l = {67, 69, 72}, m = "handle", n = {"chain", "model", "params", "chain", "params"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.FetchListHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchListHandler.this.handle(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0102 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2, com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.ss.android.ugc.aweme.mvp.TetrisBaseListModel] */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.ss.android.ugc.aweme.mvp.TetrisBaseListModel] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C20218813x9, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.FetchListHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
