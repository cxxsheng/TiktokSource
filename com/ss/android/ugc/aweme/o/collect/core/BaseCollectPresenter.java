package com.ss.android.ugc.aweme.o.collect.core;

import X.InterfaceC1319840kLD;
import X.InterfaceC1341570kuG;
import X.InterfaceC2178808Yt;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.o.collect.util.CollectEventDispatcher;
import com.ss.android.ugc.aweme.o.common.viewmodel.InternalViewModelFactory;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class BaseCollectPresenter extends QAsyncPresenter {
    public QModel g;
    public InterfaceC1319840kLD h;
    public CollectViewModel i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    public InterfaceC1341570kuG LJJIJ() {
        return null;
    }

    public void LJJIJIIJIL(QModel model, InterfaceC1319840kLD collectParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
    }

    public void LJJIJIL(QModel model, InterfaceC1319840kLD collectParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
    }

    public void LJJIJL(QModel model, InterfaceC1319840kLD collectParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        InterfaceC1319840kLD interfaceC1319840kLD = this.h;
        QModel qModel = this.g;
        if (qModel != null && interfaceC1319840kLD != null) {
            getQuery().LJJ(new ALambdaS302S0300000_28(this, qModel, interfaceC1319840kLD, 7));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        Object objLIZLLL;
        InterfaceC2178808Yt interfaceC2178808Yt;
        this.g = qModel;
        InterfaceC1319840kLD interfaceC1319840kLD = null;
        if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null) {
            objLIZLLL = interfaceC2178808Yt.LIZLLL();
        } else {
            objLIZLLL = null;
        }
        if (objLIZLLL instanceof InterfaceC1319840kLD) {
            interfaceC1319840kLD = (InterfaceC1319840kLD) objLIZLLL;
        }
        this.h = interfaceC1319840kLD;
        this.i = (CollectViewModel) getQContext().vmOfManager(CollectViewModel.class, InternalViewModelFactory.a);
        InterfaceC1319840kLD interfaceC1319840kLD2 = this.h;
        if (interfaceC1319840kLD2 != null && qModel != null) {
            LJJIJIL(qModel, interfaceC1319840kLD2);
        }
        CollectViewModel collectViewModel = this.i;
        if (collectViewModel != null) {
            InterfaceC1341570kuG interfaceC1341570kuGLJJIJ = LJJIJ();
            CollectEventDispatcher collectEventDispatcher = collectViewModel.e;
            if (interfaceC1341570kuGLJJIJ == null) {
                collectEventDispatcher.getClass();
            } else {
                if (((ArrayList) collectEventDispatcher.LIZ).contains(interfaceC1341570kuGLJJIJ)) {
                    return;
                }
                ((ArrayList) collectEventDispatcher.LIZ).add(interfaceC1341570kuGLJJIJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1319840kLD interfaceC1319840kLD = this.h;
        if (qModel != null && interfaceC1319840kLD != null) {
            LJJIJIIJIL(qModel, interfaceC1319840kLD);
        }
    }
}
