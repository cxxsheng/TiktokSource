package com.ss.android.ugc.aweme.feed.quick.uimodule.action;

import X.C1025120cfr;
import X.C1221200hm7;
import X.C816640Vtz;
import X.C816800VuF;
import X.C819040Vxr;
import X.InterfaceC816740Vu9;
import X.InterfaceC816750VuA;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class FeedBottomActionBaseModule extends FeedActionPriorityModule implements InterfaceC816750VuA {
    public QModel b;

    public int LJIILL() {
        return 0;
    }

    public abstract QIPresenter LJJIIZI();

    public boolean LJJIJ(QModel qModel) {
        return false;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.ENTRY_ACTION_BUTTON;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QIPresenter qIPresenterLJJIIZI = LJJIIZI();
        if (qIPresenterLJJIIZI instanceof InterfaceC816740Vu9) {
            ((InterfaceC816740Vu9) qIPresenterLJJIIZI).bindModule(this);
        }
        return qIPresenterLJJIIZI;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C816640Vtz.LIZ(this, qModel);
    }

    @Override // X.InterfaceC816630Vty
    public final void setModuleVisibility(int i) {
        getUiManager().setVisibility(getClass(), i);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public int LJJ(QModel qModel) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        int i = 8;
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            this.b = qModel;
            if (LJJIIZI() instanceof InterfaceC816740Vu9) {
                QIPresenter qIPresenterLJJIIZI = LJJIIZI();
                Intrinsics.checkNotNull(qIPresenterLJJIIZI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.action.IBottomActionPresenter");
                VideoItemParams videoItemParams = (VideoItemParams) qModel;
                if (((InterfaceC816740Vu9) qIPresenterLJJIIZI).shouldShow(videoItemParams) || LJJIJ(qModel)) {
                    i = 0;
                    if (videoItemParams != null) {
                        videoItemParams.LJZ(new C1221200hm7("", this, priority()));
                    }
                    if (C816800VuF.LIZ && videoItemParams != null && (concurrentHashMap = videoItemParams.bottomButtonVisibility) != null) {
                        concurrentHashMap.put("", Boolean.TRUE);
                    }
                }
                return i;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        if (LJJIIZI() instanceof InterfaceC816740Vu9) {
            if (i == 0) {
                QIPresenter qIPresenterLJJIIZI = LJJIIZI();
                Intrinsics.checkNotNull(qIPresenterLJJIIZI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.action.IBottomActionPresenter");
                if (((InterfaceC816740Vu9) qIPresenterLJJIIZI).getDelegate().LIZ) {
                    QIPresenter qIPresenterLJJIIZI2 = LJJIIZI();
                    Intrinsics.checkNotNull(qIPresenterLJJIIZI2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.action.IBottomActionPresenter");
                    ((InterfaceC816740Vu9) qIPresenterLJJIIZI2).getDelegate().LIZ = false;
                    return true;
                }
            }
            QModel qModel = this.b;
            if (qModel instanceof VideoItemParams) {
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
                C1025120cfr c1025120cfr = ((VideoItemParams) qModel).feedItemFragment;
                if (c1025120cfr != null && c1025120cfr.getActivity() != null) {
                    QIPresenter qIPresenterLJJIIZI3 = LJJIIZI();
                    Intrinsics.checkNotNull(qIPresenterLJJIIZI3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.action.IBottomActionPresenter");
                    if (((InterfaceC816740Vu9) qIPresenterLJJIIZI3).handleModuleVisibility(i)) {
                        return true;
                    }
                }
            }
        }
        return super.handleVisibility(i);
    }
}
