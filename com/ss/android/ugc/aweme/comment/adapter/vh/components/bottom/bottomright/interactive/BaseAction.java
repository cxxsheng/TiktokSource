package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive;

import X.AbstractC1040350d4Q;
import X.C1040300d4L;
import X.C1043690d9o;
import X.C925940a5t;
import X.InterfaceC1040320d4N;
import Y.AConsumerS111S0100000_24;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class BaseAction implements InterfaceC1040320d4N {
    public AbstractC1040350d4Q<?> LIZ;
    public StateViewModel<?> LIZIZ;
    public CommentRoot<?> LIZJ;
    public VideoCommentPageParam LIZLLL;
    public ICommentItem LJ;
    public Comment LJFF;
    public Disposable LJI;

    public abstract void LJFF(Comment comment);

    @Override // X.InterfaceC1040320d4N
    public final void onUnBind() {
        Disposable disposable = this.LJI;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LJI;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LJI = null;
        }
    }

    @Override // X.InterfaceC1040320d4N
    public final void LIZIZ(C1040300d4L params) {
        Comment comment;
        Observable observableLIZ;
        Observable observableDoAfterNext;
        CommentItemViewState commentItemViewState;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params.LIZJ;
        this.LIZJ = params.LIZ;
        this.LIZLLL = params.LIZIZ;
        ICommentItem iCommentItem = params.LIZLLL;
        this.LJ = iCommentItem;
        this.LIZIZ = params.LJ;
        Disposable disposableSubscribe = null;
        if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        this.LJFF = comment;
        if (comment != null && (observableLIZ = C1043690d9o.LIZ(comment)) != null) {
            final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 152);
            Observable observableFilter = observableLIZ.filter(new Predicate(aLambdaS908S0100000_24) { // from class: X.0d4V
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS908S0100000_24, "function");
                    this.a = aLambdaS908S0100000_24;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null) {
                final ALambdaS961S0100000_24 aLambdaS961S0100000_24 = new ALambdaS961S0100000_24(this, 9);
                Observable observableDistinctUntilChanged = observableFilter.distinctUntilChanged(new BiPredicate(aLambdaS961S0100000_24) { // from class: X.0d4U
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS961S0100000_24, "function");
                        this.LIZ = aLambdaS961S0100000_24;
                    }

                    @Override // io.reactivex.functions.BiPredicate
                    public final /* synthetic */ boolean test(Object obj, Object obj2) {
                        return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
                    }
                });
                if (observableDistinctUntilChanged != null && (observableDoAfterNext = observableDistinctUntilChanged.doAfterNext(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 153), 4))) != null) {
                    C925940a5t c925940a5t = Functions.LIZLLL;
                    disposableSubscribe = observableDoAfterNext.subscribe(c925940a5t, c925940a5t);
                }
            }
        }
        this.LJI = disposableSubscribe;
    }
}
