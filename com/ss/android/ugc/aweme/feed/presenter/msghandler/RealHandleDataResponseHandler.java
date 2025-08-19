package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import java.util.List;
import java.util.ListIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes17.dex */
public final class RealHandleDataResponseHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler", f = "RealHandleDataResponseHandler.kt", i = {0, 0, 0, 0}, l = {MotionEventCompat.AXIS_BRAKE, 29}, m = "handle", n = {"this", "chain", "model", "data"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealHandleDataResponseHandler.this.handle(null, this);
        }
    }

    public RealHandleDataResponseHandler() {
        super(true);
    }

    private final void ensureNoDspUnLoadedAtRefreshTop(FeedItemList feedItemList) {
        List<Aweme> items;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
            ListIterator<Aweme> listIterator = items.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.next() == null) {
                    listIterator.remove();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler.AnonymousClass1
            if (r0 == 0) goto L9f
            r5 = r11
            com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler$handle$1 r5 = (com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r8 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 0
            r6 = 2
            r1 = 1
            if (r0 == 0) goto L3d
            if (r0 == r1) goto L29
            if (r0 != r6) goto La6
            kotlin.ResultKt.throwOnFailure(r8)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r3 = r5.L$3
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r3
            java.lang.Object r2 = r5.L$2
            X.0cYc r2 = (X.C1020630cYc) r2
            java.lang.Object r10 = r5.L$1
            X.0cY9 r10 = (X.InterfaceC1020340cY9) r10
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler r1 = (com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L76
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r0 = r10.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            java.lang.Object r2 = r10.LIZIZ()
            X.0cYc r2 = (X.C1020630cYc) r2
            DATA r3 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r3
            if (r3 == 0) goto L73
            java.util.List r0 = r3.getItems()
            if (r0 == 0) goto L73
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L73
            r0 = 0
        L5f:
            r2.LJJJLL(r0)
            r5.L$0 = r9
            r5.L$1 = r10
            r5.L$2 = r2
            r5.L$3 = r3
            r5.label = r1
            java.lang.Object r0 = r9.triggerChildren(r10, r5)
            if (r0 != r4) goto L75
            return r4
        L73:
            r0 = 1
            goto L5f
        L75:
            r1 = r9
        L76:
            X.0cYk r0 = X.C1269800j2V.LIZJ
            if (r0 == 0) goto L80
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L86
        L80:
            X.0cYg r0 = r2.LJJJJLL()
            r0.LIZIZ = r7
        L86:
            r1.ensureNoDspUnLoadedAtRefreshTop(r3)
            java.lang.Object r1 = r10.request()
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.L$2 = r0
            r5.L$3 = r0
            r5.label = r6
            java.lang.Object r0 = r10.LIZ(r1, r5)
            if (r0 != r4) goto L26
            return r4
        L9f:
            com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler$handle$1 r5 = new com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler$handle$1
            r5.<init>(r11)
            goto L12
        La6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
