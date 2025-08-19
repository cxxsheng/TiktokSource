package com.bytedance.ies.ugc.aweme.book.book.comment.presenter;

import X.C10FX;
import X.C19254110Ee;
import com.bytedance.ies.ugc.aweme.book.book.comment.vm.CommentVM;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;

/* loaded from: classes33.dex */
public abstract class BaseCommentPresenter extends C10FX {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 12));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 11));
    public C19254110Ee d;

    public final LearningBookDetailViewModel Z() {
        return (LearningBookDetailViewModel) this.c.getValue();
    }

    public final CommentVM a0() {
        return (CommentVM) this.b.getValue();
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C19254110Ee c19254110Ee;
        getQContext().setFragment(getFragment());
        if (qModel != null) {
            if (qModel instanceof C19254110Ee) {
                c19254110Ee = (C19254110Ee) qModel;
            } else {
                c19254110Ee = null;
            }
            this.d = c19254110Ee;
        }
        super.onBind(qModel);
    }
}
