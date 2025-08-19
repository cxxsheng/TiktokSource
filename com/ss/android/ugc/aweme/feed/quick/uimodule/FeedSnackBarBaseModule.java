package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1025120cfr;
import X.InterfaceC816630Vty;
import X.InterfaceC816740Vu9;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class FeedSnackBarBaseModule extends FeedPriorityModule implements InterfaceC816630Vty {
    public final Lazy a;
    public QModel b;

    @Override // X.InterfaceC816630Vty
    public final float LIZLLL(QModel qModel) {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "FeedBottomSnackBar";
    }

    public FeedSnackBarBaseModule() {
        super((Object) null);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 475));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QIPresenter qIPresenter = (QIPresenter) this.a.getValue();
        if (qIPresenter instanceof InterfaceC816740Vu9) {
            ((InterfaceC816740Vu9) qIPresenter).bindModule(this);
        }
        return qIPresenter;
    }

    @Override // X.InterfaceC816630Vty
    public final void setModuleVisibility(int i) {
        getUiManager().setVisibility(getClass(), i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        if (this.a.getValue() instanceof InterfaceC816740Vu9) {
            QModel qModel = this.b;
            if (qModel instanceof VideoItemParams) {
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
                C1025120cfr c1025120cfr = ((VideoItemParams) qModel).feedItemFragment;
                if (c1025120cfr != null && c1025120cfr.getActivity() != null) {
                    QIPresenter qIPresenter = (QIPresenter) this.a.getValue();
                    Intrinsics.checkNotNull(qIPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.action.IBottomActionPresenter");
                    if (((InterfaceC816740Vu9) qIPresenter).handleModuleVisibility(i)) {
                        return true;
                    }
                }
            }
        }
        return super.handleVisibility(i);
    }
}
