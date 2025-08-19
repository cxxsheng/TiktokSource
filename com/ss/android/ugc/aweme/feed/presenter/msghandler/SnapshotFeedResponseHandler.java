package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1023280cct;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class SnapshotFeedResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1023280cct Companion = new Object() { // from class: X.0cct
    };
    public static boolean isFirst = true;
    public static AtomicInteger delayCount = new AtomicInteger();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.SnapshotFeedResponseHandler", f = "SnapshotFeedResponseHandler.kt", i = {1}, l = {32, MotionEventCompat.AXIS_GENERIC_16, 50}, m = "handle", n = {"chain"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.SnapshotFeedResponseHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SnapshotFeedResponseHandler.this.handle(null, this);
        }
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.SnapshotFeedResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
