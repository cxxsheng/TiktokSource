package com.ss.android.ugc.aweme.o.share.core;

import X.InterfaceC1319850kLE;
import X.InterfaceC2178808Yt;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.o.common.viewmodel.InternalViewModelFactory;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class BaseSharePresenter extends QAsyncPresenter {
    public QModel g;
    public InterfaceC1319850kLE h;
    public ShareViewModel i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public void LJJIJ(QModel model, InterfaceC1319850kLE shareParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
    }

    public void LJJIJIIJIL(QModel model, InterfaceC1319850kLE shareParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        InterfaceC1319850kLE interfaceC1319850kLE = this.h;
        QModel qModel = this.g;
        if (qModel != null && interfaceC1319850kLE != null) {
            getQuery().LJJ(new ALambdaS302S0300000_28(this, qModel, interfaceC1319850kLE, 9));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        Object objLIZLLL;
        InterfaceC2178808Yt interfaceC2178808Yt;
        this.g = qModel;
        InterfaceC1319850kLE interfaceC1319850kLE = null;
        if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null) {
            objLIZLLL = interfaceC2178808Yt.LIZLLL();
        } else {
            objLIZLLL = null;
        }
        if (objLIZLLL instanceof InterfaceC1319850kLE) {
            interfaceC1319850kLE = (InterfaceC1319850kLE) objLIZLLL;
        }
        this.h = interfaceC1319850kLE;
        this.i = (ShareViewModel) getQContext().vmOfManager(ShareViewModel.class, InternalViewModelFactory.a);
        InterfaceC1319850kLE interfaceC1319850kLE2 = this.h;
        if (interfaceC1319850kLE2 != null && qModel != null) {
            LJJIJ(qModel, interfaceC1319850kLE2);
        }
        ShareViewModel shareViewModel = this.i;
        if (shareViewModel != null) {
            shareViewModel.e.getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1319850kLE interfaceC1319850kLE = this.h;
    }
}
