package com.ss.android.ugc.aweme.o.comment.core.presenter;

import X.C14C6;
import X.C20289914Ko;
import X.InterfaceC20290214Kr;
import X.InterfaceC2178808Yt;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.o.comment.core.viewmodel.CommentViewModel;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class BaseCommentPresenter extends QAsyncPresenter {
    public QModel g;
    public C14C6 h;
    public CommentViewModel i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public InterfaceC20290214Kr LJJIJ() {
        return null;
    }

    public void LJJIJIIJIL(QModel model, C14C6 commentParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
    }

    public void LJJIJIL(QModel model, C14C6 commentParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        C14C6 c14c6 = this.h;
        QModel qModel = this.g;
        if (qModel != null && c14c6 != null) {
            getQuery().LJJ(new ALambdaS314S0300000_40(this, qModel, c14c6, 10));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        Object objLIZLLL;
        InterfaceC2178808Yt interfaceC2178808Yt;
        this.g = qModel;
        C14C6 c14c6 = null;
        if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null) {
            objLIZLLL = interfaceC2178808Yt.LIZLLL();
        } else {
            objLIZLLL = null;
        }
        if (objLIZLLL instanceof C14C6) {
            c14c6 = (C14C6) objLIZLLL;
        }
        this.h = c14c6;
        this.i = (CommentViewModel) getQContext().vmOfManager(CommentViewModel.class);
        C14C6 c14c62 = this.h;
        if (qModel != null && c14c62 != null) {
            LJJIJIIJIL(qModel, c14c62);
        }
        CommentViewModel commentViewModel = this.i;
        if (commentViewModel != null) {
            InterfaceC20290214Kr interfaceC20290214KrLJJIJ = LJJIJ();
            C20289914Ko c20289914Ko = commentViewModel.e;
            if (interfaceC20290214KrLJJIJ != null) {
                c20289914Ko.LIZ.add(interfaceC20290214KrLJJIJ);
            } else {
                c20289914Ko.getClass();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        C14C6 c14c6 = this.h;
    }
}
