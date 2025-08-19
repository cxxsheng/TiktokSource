package com.bytedance.ies.ugc.aweme.book.book.optimize;

import X.C192253103c;
import X.C192254103d;
import X.C192272103v;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.CommentTabResponse;
import com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApiFetcher;
import com.bytedance.ies.ugc.aweme.book.book.model.VideoResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes33.dex */
public final class BookRequestPreload {
    public static final /* synthetic */ int LJFF = 0;
    public final BookDetailParams LIZ;
    public final CoroutineScope LIZIZ;
    public final Lazy LIZJ;
    public final C192253103c LIZLLL;
    public final C192254103d LJ;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.103c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.103d] */
    public BookRequestPreload(final BookDetailParams bookDetailParams) {
        this.LIZ = bookDetailParams;
        final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.LIZIZ = CoroutineScope;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 21));
        this.LIZLLL = new AbsPartRequest<VideoResponse>(CoroutineScope, bookDetailParams) { // from class: X.103c
            @Override // com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest
            public final String LIZJ() {
                return "videoTab";
            }

            @Override // com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest
            public final void LIZLLL() {
                C192272103v.LIZJ = System.currentTimeMillis();
            }

            @Override // com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest
            public final Object LIZIZ(Continuation<? super C09I5<? extends VideoResponse>> continuation) {
                return LearningBookDetailApiFetcher.LIZLLL(this.LIZIZ.getBookId(), continuation);
            }
        };
        this.LJ = new AbsPartRequest<CommentTabResponse>(CoroutineScope, bookDetailParams) { // from class: X.103d
            @Override // com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest
            public final String LIZJ() {
                return "commentTab";
            }

            @Override // com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest
            public final void LIZLLL() {
                C192272103v.LIZLLL = System.currentTimeMillis();
            }

            @Override // com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest
            public final Object LIZIZ(Continuation<? super C09I5<? extends CommentTabResponse>> continuation) {
                return LearningBookDetailApiFetcher.LIZIZ(this.LIZIZ.getBookId(), this.LIZIZ.getCid(), continuation);
            }
        };
    }

    public final void LIZ(BookDetailParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zIsRetry = params.isRetry();
        C192272103v.LIZIZ = System.currentTimeMillis();
        C192272103v.LJIIL = zIsRetry;
        ((AbsPartRequest) this.LIZJ.getValue()).LJ();
        LJ();
        LJ();
    }
}
