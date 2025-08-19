package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020690cYi;
import X.C1020750cYo;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes17.dex */
public final class AwemeAidLastResortHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1020690cYi Companion = new Object() { // from class: X.0cYi
    };
    public int lastResortAid;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeAidLastResortHandler", f = "AwemeAidLastResortHandler.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_14}, m = "handle", n = {"chain"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeAidLastResortHandler$handle$1, reason: invalid class name */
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
            return AwemeAidLastResortHandler.this.handle(null, this);
        }
    }

    public AwemeAidLastResortHandler() {
        super(true);
        this.lastResortAid = 666;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeAidLastResortHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
